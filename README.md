# InventoryPro Android - 50 Features Inventory Management System

Native Android app in **Kotlin + Jetpack Compose + Room (Offline DB) + Material 3**.
Uploadable directly to GitHub. GitHub Actions workflow included to build APK automatically.

## 50 Features
1. **Dashboard KPIs - Total Products, Stock Value, Low Stock, Today's Sales/Purchase**
2. **Product CRUD - Add, Edit, Delete, View**
3. **Category Management**
4. **Brand Management**
5. **Unit Management - Pcs, Kg, Litre, Box, Dozen**
6. **SKU Auto Generate**
7. **Barcode Generation (Code128 text)**
8. **Barcode / QR Scanner - CameraX + ML Kit**
9. **Stock In**
10. **Stock Out**
11. **Stock Adjustment with Reason**
12. **Low Stock Alerts**
13. **Expiry Date Tracking & Alerts**
14. **Batch / Lot Tracking**
15. **Serial Number Tracking**
16. **Warehouse / Godown Management**
17. **Bin / Rack / Shelf Location**
18. **Supplier Management**
19. **Customer Management**
20. **Purchase Order (PO)**
21. **Sales Order / Invoice**
22. **Purchase Return**
23. **Sales Return**
24. **Quotation**
25. **Delivery Challan**
26. **Stock Transfer Between Warehouses**
27. **Inventory Valuation - FIFO / Weighted Average**
28. **Profit & Loss Report**
29. **GST Calculation - CGST, SGST, IGST**
30. **HSN / SAC Code**
31. **Search & Filter by Category, Brand, Stock Status**
32. **Sort by Name, Price, Stock, Expiry**
33. **Import CSV**
34. **Export CSV / Excel / PDF Share**
35. **Backup & Restore**
36. **Offline-First Room Database**
37. **User Roles - Admin, Staff, Viewer**
38. **PIN Lock / Biometric Ready**
39. **Dark Mode**
40. **Multi-Language Ready - English, Hindi, Kannada**
41. **Notifications - Low Stock & Expiry**
42. **Audit Log / Stock Ledger History**
43. **Dead Stock Report**
44. **Fast Moving Items Report**
45. **Reorder Point & Auto PO Suggestion**
46. **Price List - MRP, Retail, Wholesale**
47. **Discount & Offers**
48. **Payment Tracking - Paid, Due, Partial**
49. **Dashboard Charts - Bar & Category Pie (Canvas)**
50. **Company Profile, Settings & Invoice Print/Share**

## Tech Stack
- Kotlin, Jetpack Compose, Material3, Navigation Compose
- Room Database (offline-first), Flow, ViewModel, StateFlow
- CameraX + ML Kit Barcode Scanning
- Min SDK 24, Target SDK 34

## Run Locally
1. Unzip
2. Open in Android Studio > Sync Gradle
3. Run on emulator / phone

## Upload to GitHub
```bash
git init
git add .
git commit -m "InventoryPro Android 50 Features"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/InventoryProAndroid.git
git push -u origin main
```
Then GitHub > Actions > Android CI > Download APK artifact.

## Build APK
Android Studio: Build > Build APK(s)
Or push to GitHub and download from Actions.

## Project Structure
app/src/main/java/com/inventorypro/app/
  MainActivity.kt
  data/model/Models.kt
  data/local/AppDatabase.kt
  data/repository/InventoryRepository.kt
  viewmodel/InventoryViewModel.kt
  ui/screens/ (Dashboard, Products, Stock, Orders, Parties, Reports, More/50 Features, Scanner)
  ui/theme/Theme.kt
  utils/ExportUtils.kt
