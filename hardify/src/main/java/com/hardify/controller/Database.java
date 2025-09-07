package com.hardify.controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;
import com.google.cloud.firestore.WriteResult;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.hardify.Model.AddProductModel;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public class Database {

    public static Firestore db;

    /**
     * Initializes the connection between this Java application and Firebase.
     * Loads Firebase service account credentials from a JSON file,
     * sets up Firebase using those credentials, and gets the Firestore database
     * instance.
     * This setup is required before accessing or using Firebase Firestore in the
     * app.
     */

    public static void initializeFireBase() {

        FileInputStream serviceAccount = null;
        try {
            serviceAccount = new FileInputStream(
                    "src//main//resources//hardify-48e17-firebase-adminsdk-fbsvc-08192def54.json");
        } catch (FileNotFoundException e) {
            System.out.println("Firebase service account file not found.");
        }

        FirebaseOptions options = null;
        try {
            options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();
        } catch (IOException e) {
            System.out.println("Failed to load Firebase credentials.");
        }

        FirebaseApp.initializeApp(options);
        db = com.google.firebase.cloud.FirestoreClient.getFirestore();

        System.out.println("FireBase Initialized");

    }

    /**
     * Adds a new user to the 'users' collection in Firestore.
     * Stores the user's username, email, and default role as 'User'.
     */

    // Add User
    public static void addUser(String username, String email) {

        Map<String, Object> userData = new HashMap<>();
        userData.put("username", username);
        userData.put("email", email);
        userData.put("role", "User");

        ApiFuture<WriteResult> result = db.collection("users").document(username).set(userData);
        try {
            System.out.println("User added at: " + result.get().getUpdateTime());
        } catch (Exception e) {
            System.out.println("Failed to add user: " + username);
        }
    }

    /**
     * Adds a new vendor to the 'vendors' collection in Firestore.
     * Stores the vendor's username, email, company name, and sets the role as
     * 'Vendor'.
     * The company name is used as the document ID for uniqueness.
     */

    // Add Vendor
    public static void addVendor(String username, String email, String companyName) {

        Map<String, Object> vendorData = new HashMap<>();
        vendorData.put("username", username);
        vendorData.put("email", email);
        vendorData.put("companyName", companyName);
        vendorData.put("role", "Vendor");
        ApiFuture<WriteResult> result = db.collection("vendors").document(companyName).set(vendorData);
        try {
            System.out.println("Vendor added at: " + result.get().getUpdateTime());
        } catch (Exception e) {
            System.out.println("Failed to add vendor: " + companyName);
        }
    }

    /**
     * Adds a customer order to Firestore.
     * Saves order details in the 'customerBills' collection using orderId as the
     * document ID.
     * Also pushes the same order to each vendor's 'orders' subcollection for
     * tracking.
     * Includes customer info, order breakdown, items, and status ("Pending").
     * Displays a confirmation alert after successful upload.
     */

    // Confirm Order
    public static void addOrder(String orderId, String txnId, String name, String phone, String address, String method,
            double subtotal, double tax, double total, String date, List<Map<String, Object>> items,
            String companyName, String email) {

        Map<String, Object> bill = new HashMap<>();
        bill.put("orderId", orderId);
        bill.put("transactionId", txnId);
        bill.put("customerName", name);
        bill.put("customerPhone", phone);
        bill.put("customerAddress", address);
        bill.put("paymentMethod", method);
        bill.put("subtotal", subtotal);
        bill.put("tax", tax);
        bill.put("total", total);
        bill.put("date", date);
        bill.put("items", items);
        bill.put("companyName", companyName);
        bill.put("email", email);
        bill.put("status", "Pending");

        ApiFuture<WriteResult> result = db.collection("customerBills").document(orderId).set(bill);

        try {
            for (Map<String, Object> item : items) {
                String vendor = (String) item.get("CompanyName");
                if (vendor != null && !vendor.isEmpty()) {
                    db.collection("vendors")
                            .document(vendor.replace(" ", "_")) // consistent with your docId logic
                            .collection("orders")
                            .document(orderId)
                            .set(bill); // Same bill for each vendor involved
                }
                System.out.println("✅ Order uploaded at: " + result.get().getUpdateTime());
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Order Confirmed");
                alert.setHeaderText("Order ID: " + orderId);
                alert.setContentText("Total: ₹" + total);
                alert.show();
            }
        } catch (Exception ex) {
            System.out.println("Failed to upload order: " + orderId);

        }
    }

    public static void addProduct(String name, String desc, String price,
            String qty, String category, String imgUrl, String productId, String companyName) {

        Map<String, Object> product = new HashMap<>();
        product.put("Name", name);
        product.put("Description", desc);
        product.put("Price", price);
        product.put("Quantity", qty);
        product.put("Category", category);
        product.put("ImageUrl", imgUrl);
        product.put("ProductId", productId);
        product.put("CompanyName", companyName);

        // 🔥 Structure: vendors/{companyName}/vendorAddedProducts/{productId}
        ApiFuture<WriteResult> result = db.collection("addproducts").document(productId).set(product);
        // use set() for creation

        try {
            System.out.println("Product added at: " + result.get().getUpdateTime());

            // ✅ ADD ACTIVITY LOG HERE
            Map<String, Object> log = new HashMap<>();
            log.put("vendorName", companyName);
            log.put("message", "Added new product: " + name);
            log.put("icon", "➕");
            log.put("timestamp", Timestamp.now());

            db.collection("inventoryLogs").add(log);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Product Added");
            alert.setHeaderText("Product Id: " + productId);
            alert.show();

        } catch (Exception e) {
            System.out.println("❌ Failed to add product: " + e.getMessage());
        }
    }

    public static void saveStoreProfile(Map<String, String> stringData) {

        // String username = stringData.getOrDefault("info:Store Name", "default_user")
        // .replace(" ", "_");

        Map<String, Object> data = new HashMap<>(stringData);

        // DocumentReference vendorRef = db.collection("vendors").document(username);
        String companyName = stringData.get("info:Store Name");
        if (companyName == null || companyName.trim().isEmpty()) {
            System.out.println("❌ Store Name is required to save profile.");
            return;
        }
        String docId = companyName.replace(" ", "_");
        DocumentReference vendorRef = db.collection("vendors").document(docId);

        try {
            // Attempt to update the document
            ApiFuture<WriteResult> future = vendorRef.update(data);

            // Optional: block to get result or handle failure
            vendorRef.set(data, SetOptions.merge()).get();
            WriteResult result = future.get();
            System.out.println("✅ Store profile updated at: " + result.getUpdateTime());

        } catch (Exception e) {
            System.err.println("⚠️ Update failed: " + e.getMessage());

            // Optional fallback: if doc doesn't exist, create it
            try {
                vendorRef.set(data, SetOptions.merge()).get();
                System.out.println("✅ Store profile created with merge fallback.");
            } catch (Exception ex) {
                System.err.println("❌ Even fallback failed: " + ex.getMessage());
            }
        }

    }

    public static void addUserProfileImg(String username, String imgUrl) {

        Map<String, Object> data = new HashMap<>();
        data.put("profileImage", imgUrl);

        try {
            db.collection("users").document(username).update(data);
            System.out.println("Profile Image updated");
        } catch (Exception e) {
            System.out.println("Unable to add user profile image");
        }
    }

    public static void addVendorProfileImg(String company, String imgurl) {

        Map<String, Object> data = new HashMap<>();
        data.put("vendorImage", imgurl);

        try {
            db.collection("vendors").document(company).update(data);
            System.out.println("Profile Image updated");
        } catch (Exception e) {
            System.out.println("Unable to add vendor profile image");
        }
    }

    public static List<Map<String, Object>> getAllProducts(String Collection)
            throws InterruptedException, ExecutionException {
        List<QueryDocumentSnapshot> documents = db.collection(Collection).get().get().getDocuments();

        List<Map<String, Object>> productdata = new ArrayList<>();

        for (int i = 0; i < documents.size(); i++) {

            QueryDocumentSnapshot document = documents.get(i);

            String name = document.getString("Name");
            String Price = document.getString("Price");
            String description = document.getString("Description");
            String img = document.getString("ImageUrl");

            System.out.println(name);
            System.out.println(Price);
            System.out.println(description);
            System.out.println(img);

            Map<String, Object> map = new HashMap<>();
            map.put("Name", name);
            map.put("Price", Price);
            map.put("Description", description);
            map.put("ImageUrl", img);

            productdata.add(map);

        }

        return productdata;
    }

    public static List<Map<String, Object>> getAllVendors() {
        List<Map<String, Object>> vendors = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("vendors").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (DocumentSnapshot doc : documents) {
                Map<String, Object> data = doc.getData();
                data.put("documentId", doc.getId()); // helpful for navigation
                vendors.add(data);
            }
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Failed to load vendors");
        }
        return vendors;
    }

    public static List<Map<String, Object>> getProductsByVendor(String vendorName) {
        List<Map<String, Object>> products = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("addproducts")
                    .whereEqualTo("CompanyName", vendorName) // Make sure "Vendor" field exists in each product
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (DocumentSnapshot doc : documents) {
                Map<String, Object> data = doc.getData();
                data.put("productId", doc.getId()); // Optional: include productId for use in detail pages
                products.add(data);
            }
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Unable to get products by Vendor's");
        }
        return products;
    }

    public static List<Map<String, Object>> getOrdersByCompany(String companyName) {
        List<Map<String, Object>> orderList = new ArrayList<>();
        try {

            System.out.println("🔍 Fetching orders for company: " + companyName); // ✅ Debug company name
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("companyName", companyName) // Assumes you store company name in each order
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            System.out.println("📦 Total Orders Found: " + documents.size()); // ✅ Debug number of orders

            for (QueryDocumentSnapshot doc : documents) {
                orderList.add(doc.getData());
            }
        } catch (Exception e) {
            System.out.println("❌ Error fetching orders for vendor: " + companyName);
        }

        return orderList;
    }

    public static void updateOrderStatus(String orderId, String newStatus) {
        try {
            db.collection("customerBills")
                    .document(orderId)
                    .update("status", newStatus)
                    .get(); // Or add callback listener if preferred
            System.out.println("Status updated for " + orderId);
        } catch (Exception e) {
            System.out.println("Error updating order status:");
        }
    }

    public static Map<String, Integer> getOrderStats() {
        Map<String, Integer> stats = new HashMap<>();
        int total = 0, pending = 0, completed = 0;

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills").get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                total++;
                String status = doc.getString("status"); // Assumes status field is stored in Firestore
                if ("Completed".equalsIgnoreCase(status)) {
                    completed++;
                } else {
                    pending++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        stats.put("total", total);
        stats.put("pending", pending);
        stats.put("completed", completed);

        return stats;
    }

    public static String getCompanyNameByEmail(String email) {
        try {
            CollectionReference vendors = db.collection("vendors");
            ApiFuture<QuerySnapshot> future = vendors.get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                String storedEmail = doc.getString("email");
                if (storedEmail != null && storedEmail.equalsIgnoreCase(email)) {
                    return doc.getId(); // This is the company name
                }
            }
        } catch (Exception e) {
            System.out.println("Could'n fetch company name");
        }
        return null;

    }

    public static List<Map<String, Object>> getVendorOrders(String companyName) {
        List<Map<String, Object>> orders = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("vendors")
                    .document(companyName.replace(" ", "_"))
                    .collection("orders")
                    .get();

            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                orders.add(doc.getData());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orders;
    }

    //

    public static List<Map<String, Object>> getOrdersByVendor(String vendorName) {
        List<Map<String, Object>> vendorOrders = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                String companyName = (String) doc.get("companyName");
                System.out.println("Firestore companyName: " + companyName + " | VendorName: " + vendorName); // 🔍
                                                                                                              // Debug

                if (companyName != null && vendorName.equalsIgnoreCase(companyName)) {
                    Map<String, Object> data = doc.getData();
                    data.put("orderId", doc.getId());
                    vendorOrders.add(data);
                }
            }
        } catch (Exception e) {
            System.out.println("Could'n fetch orders by vendor");
        }

        return vendorOrders;
    }

    public static Map<String, Double> getUserOrderSummary(String username) {
        Map<String, Double> stats = new HashMap<>();
        double totalProcessed = 0;
        double netRevenue = 0;
        double pendingPayout = 0;

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills").get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                String name = doc.getString("customerName");
                if (name != null && name.equalsIgnoreCase(username)) {
                    double total = doc.getDouble("total");
                    String status = doc.getString("status");

                    totalProcessed += total;
                    if ("Completed".equalsIgnoreCase(status)) {
                        netRevenue += total;
                    } else if ("Pending".equalsIgnoreCase(status)) {
                        pendingPayout += total;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        stats.put("totalProcessed", totalProcessed);
        stats.put("netRevenue", netRevenue);
        stats.put("pendingPayout", pendingPayout);
        return stats;
    }

    public static Map<String, Double> getVendorOrderSummary(String vendorName) {
        Map<String, Double> stats = new HashMap<>();
        double totalProcessed = 0;
        double netRevenue = 0;
        double pendingPayout = 0;

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills").get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                List<Map<String, Object>> items = (List<Map<String, Object>>) doc.get("items");
                String status = doc.getString("status");
                if (items != null) {
                    for (Map<String, Object> item : items) {
                        String itemVendor = (String) item.get("vendor");
                        if (vendorName.equalsIgnoreCase(itemVendor)) {
                            Double price = (Double) item.get("price");
                            if (price != null) {
                                totalProcessed += price;
                                if ("Completed".equalsIgnoreCase(status)) {
                                    netRevenue += price;
                                } else {
                                    pendingPayout += price;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        stats.put("totalProcessed", totalProcessed);
        stats.put("netRevenue", netRevenue);
        stats.put("pendingPayout", pendingPayout);
        return stats;
    }

    public static List<Map<String, Object>> getVendorInventory(String vendorName)
            throws ExecutionException, InterruptedException {
        CollectionReference productsRef = db.collection("addproducts");
        Query query = productsRef.whereEqualTo("CompanyName", vendorName); // or "companyName"

        ApiFuture<QuerySnapshot> querySnapshot = query.get();
        List<Map<String, Object>> inventoryList = new ArrayList<>();

        for (DocumentSnapshot doc : querySnapshot.get().getDocuments()) {
            inventoryList.add(doc.getData());
        }

        return inventoryList;
    }

    public static List<Map<String, Object>> getRecentInventoryLogs(String vendorName) throws Exception {
        CollectionReference logsRef = db.collection("inventoryLogs");

        // Query logs where vendorName matches, ordered by timestamp descending
        Query query = logsRef
                .whereEqualTo("vendorName", vendorName)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .limit(5); // Fetch 5 latest logs

        ApiFuture<QuerySnapshot> future = query.get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

        List<Map<String, Object>> logs = new ArrayList<>();
        for (DocumentSnapshot doc : documents) {
            logs.add(doc.getData());
        }

        return logs;
    }

    public static Map<String, Integer> getInventorySummary(String companyName) throws Exception {
        Map<String, Integer> summary = new HashMap<>();
        int total = 0;
        int inStock = 0;
        int lowStock = 0;
        int outOfStock = 0;

        ApiFuture<QuerySnapshot> future = db.collection("addproducts")
                .whereEqualTo("CompanyName", companyName)
                .get();

        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        total = documents.size();

        for (QueryDocumentSnapshot doc : documents) {
            String qtyStr = doc.getString("Quantity");
            int qty = 0;
            try {
                qty = Integer.parseInt(qtyStr);
            } catch (Exception e) {
                qty = 0;
            }

            if (qty == 0)
                outOfStock++;
            else if (qty < 10)
                lowStock++;
            else
                inStock++;
        }

        summary.put("total", total);
        summary.put("inStock", inStock);
        summary.put("lowStock", lowStock);
        summary.put("outOfStock", outOfStock);

        return summary;
    }

    public static Map<String, Object> getVendorProfile(String companyName) {
        try {
            DocumentReference docRef = db.collection("vendors").document(companyName);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            DocumentSnapshot document = future.get();

            if (document.exists()) {
                return document.getData();
            } else {
                System.out.println("No such vendor profile exists in Firestore.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }

    public static void addInventoryLog(String companyName, Map<String, Object> log) {
        db.collection("inventoryLogs")
                .document(companyName)
                .collection("logs")
                .add(log);
    }

    public static List<Map<String, Object>> getVendorProducts(String companyName) {
        List<Map<String, Object>> productList = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("addproducts")
                    .whereEqualTo("CompanyName", companyName) // Assuming "vendor" field exists
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : documents) {
                productList.add(doc.getData());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return productList;
    }

    public static void deleteProductById(String productId) {
        try {
            db.collection("addproducts")
                    .document(productId)
                    .delete();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateProduct(String productId, String name, String price, String stock) {
        Map<String, Object> updates = new HashMap<>();
        updates.put("Name", name);
        updates.put("Price", price);
        updates.put("Quantity", stock);

        db.collection("addproducts").document(productId).update(updates);
    }

    public static List<AddProductModel> getAllProducts() {
        List<AddProductModel> productList = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("addproducts").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : documents) {
                Map<String, Object> data = doc.getData();
                AddProductModel product = new AddProductModel();
                product.setName((String) data.get("Name"));
                product.setPrice((String) data.get("Price"));
                product.setQty((String) data.get("Quantity"));
                product.setCategory((String) data.get("Category"));
                product.setImgUrl((String) data.get("ImageUrl"));
                product.setProductId((String) data.get("ProductId"));
                product.setCompanyName((String) data.get("CompanyName"));

                productList.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return productList;
    }

    public static Map<String, Map<String, Object>> calculateProductSalesForVendor(String vendorName) {
        Map<String, Map<String, Object>> salesData = new HashMap<>();

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("companyName", vendorName)
                    .get();

            List<QueryDocumentSnapshot> orders = future.get().getDocuments();

            for (QueryDocumentSnapshot order : orders) {
                List<Map<String, Object>> items = (List<Map<String, Object>>) order.get("items");

                for (Map<String, Object> item : items) {
                    String name = item.get("name").toString();
                    int quantity = ((Number) item.get("quantity")).intValue();
                    double price = ((Number) item.get("price")).doubleValue();

                    if (!salesData.containsKey(name)) {
                        Map<String, Object> stats = new HashMap<>();
                        stats.put("sold", quantity);
                        stats.put("revenue", quantity * price);
                        salesData.put(name, stats);
                    } else {
                        Map<String, Object> stats = salesData.get(name);
                        int prevSold = (int) stats.get("sold");
                        double prevRevenue = (double) stats.get("revenue");

                        stats.put("sold", prevSold + quantity);
                        stats.put("revenue", prevRevenue + (quantity * price));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return salesData;
    }

    public static int getRecentOrdersCount(String vendorName, int daysBack) {
        int count = 0;

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("companyName", vendorName)
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            for (QueryDocumentSnapshot doc : documents) {
                String dateStr = doc.getString("date");
                if (dateStr != null) {
                    LocalDate orderDate = LocalDate.parse(dateStr, formatter);
                    if (!orderDate.isBefore(today.minusDays(daysBack))) {
                        count++;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    public static int getTotalProcessedSales(String vendorName) {
        int totalSales = 0;

        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("companyName", vendorName)
                    .whereEqualTo("status", "Completed")
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                Long total = doc.getLong("total");
                if (total != null) {
                    totalSales += total;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return totalSales;
    }

    public static int getNetRevenue(String vendorName) {
        int total = getTotalProcessedSales(vendorName); // Uses existing method
        int platformFee = (int) (total * 0.10); // Assuming 10% fee
        return total - platformFee;
    }

    public static List<Map<String, Object>> getUserOrderHistoryByEmail(String name) {
        List<Map<String, Object>> orderList = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("customerName", name)
                    .whereEqualTo("status", "Completed")
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : documents) {
                orderList.add(doc.getData());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orderList;
    }

    public static List<Map<String, Object>> getCustomerBillsByEmail(String customerName) {
        List<Map<String, Object>> bills = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("customerName", customerName)
                    .whereEqualTo("status", "Pending")
                    .get();

            for (QueryDocumentSnapshot doc : future.get().getDocuments()) {
                bills.add(doc.getData());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bills;
    }

    public static List<Map<String, Object>> getRecommendedProducts() {
        List<Map<String, Object>> productList = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = db.collection("addproducts").limit(4).get(); // Adjust limit if needed
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (DocumentSnapshot doc : documents) {
                productList.add(doc.getData());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return productList;
    }

    public static void addToFavorites(String username, Map<String, Object> productData) {
        String productId = (String) productData.get("productId");
        if (productId != null) {
            try {
                ApiFuture<WriteResult> future = db.collection("userFavorites")
                        .document(username)
                        .update(productId, productData);

                // Wait for the write to complete
                WriteResult result = future.get();
                System.out.println("Added to favorites at: " + result.getUpdateTime());

            } catch (Exception e) {
                System.out.println("Error adding to favorites: " + e.getMessage());

                // If the document doesn't exist yet, create it
                try {
                    Map<String, Object> initialData = new HashMap<>();
                    initialData.put(productId, productData);
                    db.collection("userFavorites").document(username).set(initialData).get();
                    System.out.println("Favorites document created and item added.");
                } catch (Exception ex) {
                    System.out.println("Failed to create favorites doc: " + ex.getMessage());
                }
            }
        }
    }

    public static void removeFromFavorites(String username, String productName) {
        Map<String, Object> updates = new HashMap<>();
        updates.put(productName, FieldValue.delete());

        try {
            db.collection("userFavorites")
                    .document(username)
                    .update(updates);
            System.out.println("Removed from favorites: " + productName);
        } catch (Exception e) {
            System.out.println("Error removing from favorites: " + e.getMessage());
        }
    }

    public static boolean isFavorite(String username, String productName) {
        try {
            DocumentSnapshot doc = db.collection("userFavorites")
                    .document(username)
                    .get()
                    .get();

            if (doc.exists()) {
                Map<String, Object> data = doc.getData();
                if (data != null) {
                    for (Object value : data.values()) {
                        if (value instanceof Map) {
                            Map<String, Object> product = (Map<String, Object>) value;
                            String name = (String) product.get("Name"); // <-- FIXED
                            if (productName.equalsIgnoreCase(name)) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error checking favorite: " + e.getMessage());
        }
        return false;
    }

    public static List<Map<String, Object>> getUserFavorites(String username) {
        List<Map<String, Object>> favoriteProducts = new ArrayList<>();
        try {
            DocumentSnapshot doc = db.collection("userFavorites").document(username).get().get();
            if (doc.exists()) {
                Map<String, Object> allFavorites = doc.getData();
                if (allFavorites != null) {
                    for (Object value : allFavorites.values()) {
                        if (value instanceof Map) {
                            Map<String, Object> product = (Map<String, Object>) value;
                            System.out.println("Fetched Favorite: " + product);
                            favoriteProducts.add(product);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error fetching favorites: " + e.getMessage());
        }
        return favoriteProducts;
    }

    public static void getVendorRecentOrders(String vendorName, Consumer<List<Map<String, Object>>> callback) {

        new Thread(() -> {
            try {
                ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                        .whereEqualTo("companyName", vendorName)
                        .limit(5) // No .orderBy("date")
                        .get();

                List<QueryDocumentSnapshot> documents = future.get().getDocuments();
                List<Map<String, Object>> orders = new ArrayList<>();

                for (QueryDocumentSnapshot doc : documents) {
                    orders.add(doc.getData());
                }

                System.out.println("Fetched orders: " + orders.size());
                callback.accept(orders);

            } catch (Exception e) {
                e.printStackTrace();
                callback.accept(Collections.emptyList());
            }
        }).start();
    }

    public static void getFavouriteProductsByUser(String username, Consumer<List<Map<String, Object>>> callback) {

        new Thread(() -> {
            try {
                DocumentReference docRef = db.collection("userFavorites").document(username);
                DocumentSnapshot docSnap = docRef.get().get();

                List<Map<String, Object>> favourites = (List<Map<String, Object>>) docSnap.get("favourites");
                if (favourites == null)
                    favourites = new ArrayList<>();

                callback.accept(favourites);
            } catch (Exception e) {
                e.printStackTrace();
                callback.accept(Collections.emptyList());
            }
        }).start();
    }

    public static void fetchSalesTrendData(String vendorName, Consumer<Map<Integer, Double>> callback) {
        new Thread(() -> {
            Map<Integer, Double> salesMap = new TreeMap<>();
            Calendar cal = Calendar.getInstance();

            Date now = new Date();
            cal.setTime(now);
            cal.add(Calendar.DAY_OF_YEAR, -7);
            Date sevenDaysAgo = cal.getTime();

            try {
                ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                        .whereEqualTo("companyName", vendorName)
                        .get();

                QuerySnapshot querySnapshot = future.get();

                for (DocumentSnapshot doc : querySnapshot.getDocuments()) {
                    Object dateField = doc.get("date");
                    Date orderDate = null;

                    // Handle Timestamp or String
                    if (dateField instanceof com.google.cloud.Timestamp) {
                        orderDate = ((com.google.cloud.Timestamp) dateField).toDate();
                    } else if (dateField instanceof String) {
                        try {
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                            orderDate = sdf.parse((String) dateField);
                        } catch (Exception e) {
                            System.out.println("Date parse error: " + e.getMessage());
                        }
                    }

                    Double total = doc.getDouble("total");

                    if (orderDate != null && total != null && orderDate.after(sevenDaysAgo)) {
                        long diffInMillis = orderDate.getTime() - sevenDaysAgo.getTime();
                        int dayDiff = (int) (diffInMillis / (1000 * 60 * 60 * 24)) + 1;

                        salesMap.put(dayDiff, salesMap.getOrDefault(dayDiff, 0.0) + total);
                    }
                }

                Platform.runLater(() -> callback.accept(salesMap));

            } catch (Exception e) {
                System.out.println("Error fetching sales trend: " + e.getMessage());
                Platform.runLater(() -> callback.accept(Collections.emptyMap()));
            }
        }).start();
    }

    public static void fetchOrderStatusData(String vendorName, Consumer<Map<String, Integer>> callback) {
        Map<String, Integer> statusCountMap = new HashMap<>();

        try {
            // Add debug logging
            System.out.println("🔍 Starting query for vendor: " + vendorName);
            System.out.println("🔍 Database instance: " + (db != null ? "Connected" : "NULL"));

            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("companyName", vendorName)
                    .get();

            QuerySnapshot snapshot = future.get();

            // Debug: Check if query returned any documents
            System.out.println("📊 Total documents found: " + snapshot.size());

            if (snapshot.isEmpty()) {
                System.out.println("⚠️ No documents found for vendor: " + vendorName);

                // Let's check what vendors actually exist
                checkAvailableVendors();
            }

            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                // Debug: Print document ID and all fields
                System.out.println("📄 Document ID: " + doc.getId());
                System.out.println("📄 Document data: " + doc.getData());

                String status = doc.getString("status");
                String companyName = doc.getString("companyName");

                System.out.println("🏢 Company: " + companyName);
                System.out.println("📋 Status: " + status);

                if (status != null && !status.trim().isEmpty()) {
                    statusCountMap.put(status, statusCountMap.getOrDefault(status, 0) + 1);
                    System.out.println("✅ Added status: " + status + " (count: " + statusCountMap.get(status) + ")");
                } else {
                    System.out.println("❌ Status is null or empty for document: " + doc.getId());
                }
            }

            System.out.println("📈 Final status count map: " + statusCountMap);
            callback.accept(statusCountMap);

        } catch (Exception e) {
            System.out.println("💥 Error fetching status counts: " + e.getMessage());
            e.printStackTrace(); // Print full stack trace
            callback.accept(Collections.emptyMap());
        }
    }

    public static void testSpecificDocument(String documentId) {
        try {
            System.out.println("🔍 Testing document: " + documentId);

            DocumentReference docRef = db.collection("customerBills").document(documentId);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            DocumentSnapshot document = future.get();

            if (document.exists()) {
                System.out.println("✅ Document exists!");
                System.out.println("📄 Document data: " + document.getData());

                String companyName = document.getString("companyName");
                String status = document.getString("status");

                System.out.println("🏢 Company: " + companyName);
                System.out.println("📋 Status: " + status);

            } else {
                System.out.println("❌ Document does not exist!");
            }

        } catch (Exception e) {
            System.out.println("💥 Error: " + e.getMessage());
        }
    }

    // Helper method to check what vendors exist in the database
    private static void checkAvailableVendors() {
        try {
            System.out.println("🔍 Checking available vendors in database...");

            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .limit(10) // Get first 10 documents
                    .get();

            QuerySnapshot snapshot = future.get();

            Set<String> uniqueVendors = new HashSet<>();
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                String companyName = doc.getString("companyName");
                if (companyName != null) {
                    uniqueVendors.add(companyName);
                }
                System.out.println("📄 Sample document: " + doc.getData());
            }

            System.out.println("🏢 Available vendors: " + uniqueVendors);

        } catch (Exception e) {
            System.out.println("💥 Error checking vendors: " + e.getMessage());
        }
    }

    public static void updateDashboardStats(String vendorName, Label ordersLabel, Label deliveriesLabel,
            Label customersLabel, Label salesLabel) {
        try {
            ApiFuture<QuerySnapshot> future = db.collection("customerBills")
                    .whereEqualTo("companyName", vendorName)
                    .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            int totalOrders = documents.size();
            int completedDeliveries = 0;
            int totalSales = 0;
            Set<String> uniqueCustomers = new HashSet<>();

            for (QueryDocumentSnapshot doc : documents) {
                String status = doc.getString("status");
                if ("Completed".equalsIgnoreCase(status)) {
                    completedDeliveries++;
                }

                Number totalAmount = doc.getDouble("total");
                if (totalAmount != null) {
                    totalSales += totalAmount.intValue();
                }

                String customerName = doc.getString("customerName");
                if (customerName != null) {
                    uniqueCustomers.add(customerName);
                }
            }

            // Now update the labels dynamically
            ordersLabel.setText(String.valueOf(totalOrders));
            deliveriesLabel.setText(String.valueOf(completedDeliveries));
            salesLabel.setText("₹" + totalSales);
            customersLabel.setText(String.valueOf(uniqueCustomers.size()));

            System.out.println("Dashboard stats updated");

        } catch (Exception e) {
            System.out.println("Error fetching dashboard data: " + e.getMessage());
        }
    }

    public static void getVendorPaymentSummary(String vendorName, Label totalSalesLabel, Label netRevenueLabel,
            Label pendingPayoutLabel) {

        CollectionReference ordersRef = db.collection("customerBills");
        Query query = ordersRef.whereEqualTo("companyName", vendorName);

        ApiFuture<QuerySnapshot> future = query.get();

        new Thread(() -> {
            try {
                double totalSales = 0;
                double pending = 0;

                List<QueryDocumentSnapshot> docs = future.get().getDocuments();
                for (QueryDocumentSnapshot doc : docs) {
                    double amount = doc.getDouble("total") != null ? doc.getDouble("total") : 0;
                    totalSales += amount;

                    String status = doc.getString("status");
                    if ("Pending".equalsIgnoreCase(status)) {
                        pending += amount;
                    }
                }

                final double finalTotalSales = totalSales;
                final double finalPending = pending;
                final double finalNetRevenue = totalSales - pending;

                // Update UI thread
                Platform.runLater(() -> {
                    totalSalesLabel.setText("₹" + String.format("%.2f", finalTotalSales));
                    netRevenueLabel.setText("₹" + String.format("%.2f", finalNetRevenue));
                    pendingPayoutLabel.setText("₹" + String.format("%.2f", finalPending));
                });

            } catch (Exception e) {
                System.out.println("Error in getVendorPaymentSummary: " + e.getMessage());
            }
        }).start();

    }

    // Replace with your actual SID and TOKEN
    public static final String ACCOUNT_SID = "ACc78dcfc4381d9461c2d5aa34e56a5220";
    public static final String AUTH_TOKEN = "96687ea90f4ba4c653989f637cd90696";
    public static final String TWILIO_WHATSAPP_NUMBER = "whatsapp:+14155238886"; // Sandbox default

    public static void sendWhatsAppMessage(String toPhoneNumber, String body) {
        try {
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

            Message message = Message.creator(
                    new com.twilio.type.PhoneNumber("whatsapp:" + toPhoneNumber),
                    new com.twilio.type.PhoneNumber(TWILIO_WHATSAPP_NUMBER),
                    body)
                    .create();

            System.out.println("WhatsApp message sent: SID = " + message.getSid());
        } catch (Exception e) {
            System.out.println("Failed to send WhatsApp message: " + e.getMessage());
        }
    }

}
