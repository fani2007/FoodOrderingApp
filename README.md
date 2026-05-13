# Food Ordering App — UTP TI-B

Aplikasi Android sederhana untuk pemesanan makanan. Dibangun dengan **Jetpack Compose**, **state-based (in-memory)**, **tanpa database**.

## 🚀 Cara Menjalankan (Android Studio)

1. **Extract** ZIP ini.
2. Buka **Android Studio** → **File → Open** → pilih folder `FoodOrderingApp` → klik **OK**.
3. Klik **Trust Project** saat muncul prompt.
4. Tunggu **Gradle sync** selesai (otomatis berjalan saat project pertama kali dibuka — Android Studio akan otomatis menggenerate `gradle-wrapper.jar` dan mengunduh dependency Compose/Navigation; butuh koneksi internet).
5. Pilih emulator/device (min Android 7.0 / API 24) → klik **Run ▶**.

---

## 🗺️ Alur Aplikasi (3 Halaman)

```
┌────────────────────┐      ┌────────────────────┐      ┌──────────────────────┐
│  Menu List Screen  │─────▶│  Menu Detail Screen│      │ Order Summary Screen │
│                    │      │                    │      │                      │
│ • LazyColumn menu  │      │ • Detail item      │      │ • Daftar item dipesan│
│ • Tombol +/- inline│      │ • Tombol +/- besar │      │ • Total item & harga │
│ • Cart icon (top)  │◀─────│ • Catatan dapur    │      │ • Tombol +/- per item│
│ • "Lihat Pesanan"  │      │ • "Lihat Ringkasan"│      │ • Empty state        │
└────────┬───────────┘      └────────┬───────────┘      │ • Tombol Clear All   │
         │                           │                  │ • Tombol Checkout    │
         │                           │                  └──────────▲───────────┘
         │                           │                             │
         └───────────────────────────┴─────────────────────────────┘
                            Navigate ke Order Summary
```

Semua halaman share **OrderState** yang sama → ubah quantity di mana saja, langsung sinkron.

---

## ✅ Pemenuhan Terms & Conditions UTP

| Ketentuan | Status | Lokasi di Project |
|---|---|---|
| Jetpack Compose | ✓ | Semua UI di `ui/screens/` |
| Tanpa database / local storage | ✓ | Hanya `mutableStateListOf` runtime |
| Navigation Compose | ✓ | `navigation/FoodAppNavHost.kt` (3 route) |
| Minimal 2 halaman | ✓ | **3 halaman**: List, Detail, OrderSummary |
| `remember` | ✓ | semua screen (derivedStateOf, entry lookup) |
| `mutableStateListOf` | ✓ | `model/OrderState.kt` baris 28 |
| `rememberSaveable` | ✓ | searchQuery (list), note (detail), showClearDialog (summary) |
| State hoisting | ✓ | `OrderState` di-hoist di `FoodAppNavHost`, semua screen hanya terima param & callback |
| UI interaktif & reactive | ✓ | Total item / total harga update otomatis di semua screen |
| Data in-memory | ✓ | `sampleMenu` hardcoded + state runtime |

## ✅ Pemenuhan Detail Feature

1. **Menu List Screen** (`MenuListScreen.kt`) — `LazyColumn` menampilkan nama, harga, jumlah pesanan saat ini. Bonus: search bar + cart icon dengan badge.
2. **Menu Detail Screen** (`MenuDetailScreen.kt`) — menampilkan nama, harga, jumlah pesanan, deskripsi, subtotal. Perubahan tercermin di halaman lain.
3. **Order Summary** (`OrderSummaryScreen.kt`) — **halaman terpisah** yang menampilkan total item, total harga, dan daftar lengkap item yang dipesan (realtime).
4. **Product Interaction** — Tombol `+` dan `−` di **ketiga screen**. Tombol `−` di-**disabled** otomatis saat quantity = 0, jadi **tidak bisa negatif**.
5. **Empty State** — Tulisan **"No orders yet"** muncul di:
   - Bottom bar Menu List (saat belum ada pesanan)
   - Tengah Order Summary Screen (dengan ikon + tombol "Pilih Menu")
6. **Navigation** — Route `menu_detail/{itemId}` + `order_summary` di `navigation/Screen.kt`.

---

## 📂 Struktur Project

```
app/src/main/java/com/example/foodordering/
├── MainActivity.kt
├── model/
│   ├── FoodItem.kt          # data class + sampleMenu (in-memory)
│   └── OrderState.kt        # mutableStateListOf, state hoisting class
├── navigation/
│   ├── Screen.kt            # sealed class: MenuList, MenuDetail, OrderSummary
│   └── FoodAppNavHost.kt    # NavHost dengan 3 route, OrderState di-hoist di sini
└── ui/
    ├── theme/               # Color, Type, Theme (Material 3)
    └── screens/
        ├── MenuListScreen.kt        # LazyColumn + search + tombol "Lihat Pesanan"
        ├── MenuDetailScreen.kt      # Detail + quantity + notes + tombol "Lihat Ringkasan"
        ├── OrderSummaryScreen.kt    # Halaman ke-3 (BARU)
        └── Formatting.kt            # helper formatRupiah()
```

## 🔧 Konfigurasi Teknis

- **Kotlin** 1.9.22
- **Compose BOM** 2024.02.00
- **AGP** 8.2.2
- **Gradle** 8.4
- **minSdk** 24 (Android 7.0)
- **targetSdk / compileSdk** 34 (Android 14)

## 💡 Cara Kerja State Management

```
FoodAppNavHost (top-level)
       │
       │  orderState = rememberOrderState(menu)   ← di-create di sini
       │
       ├──> MenuListScreen(orderState, onItemClick, onSummaryClick)
       │         └─ baca orderState.orders
       │         └─ panggil orderState.increment(id)
       │
       ├──> MenuDetailScreen(itemId, orderState, onBack, onSummaryClick)
       │         └─ baca orderState.entryOf(itemId)
       │         └─ panggil orderState.increment(id) / decrement(id)
       │
       └──> OrderSummaryScreen(orderState, onBack)
                 └─ baca orderState.orders, totalItems, totalPrice
                 └─ panggil orderState.increment/decrement/clear
```

Karena `OrderState` di-hoist di NavHost dan `orders` adalah `mutableStateListOf`, perubahan di **screen mana pun** langsung memicu recomposition di **screen lain** — true reactive cross-screen state.
