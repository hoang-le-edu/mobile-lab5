# Bài 4: ViewPager2 với Fragments - Implementation Guide

## ✅ Đã hoàn thành

### 1. **Cập nhật Menu**
- ✅ Đổi tên "Bài 1" → "Bài 1 + 2 + 3: Animation & Transition"
- ✅ Ẩn "Bài 3" khỏi menu chính
- ✅ Giữ lại "Bài 4: ViewPager2 với Fragments"

### 2. **Thêm Dependencies**
- ✅ Thêm ViewPager2 library vào `build.gradle.kts`
```kotlin
implementation("androidx.viewpager2:viewpager2:1.0.0")
```

### 3. **Tạo Layouts**
- ✅ `fragment_elizabeth.xml` - Màn hình thứ nhất (màu tím nhạt)
- ✅ `fragment_catherine.xml` - Màn hình thứ hai (màu xanh nhạt)
- ✅ `activity_lab4.xml` - Layout chứa ViewPager2

### 4. **Tạo Fragment Classes**
- ✅ `ElizabethFragment.java` - Fragment hiển thị thông tin Elizabeth Johnson
- ✅ `CatherineFragment.java` - Fragment hiển thị thông tin Catherine Johnson

### 5. **Tạo ViewPager Adapter**
- ✅ `ViewPagerAdapter.java` - Adapter quản lý 2 fragments

### 6. **Implement Lab4Activity**
- ✅ `Lab4Activity.java` - Activity chính với ViewPager2

## 📱 Cấu trúc màn hình

### Fragment 1: Elizabeth Johnson
```
┌─────────────────────────────────┐
│ ViewPager2Example              │ ← Purple Toolbar (#7B1FA2)
├─────────────────────────────────┤
│                                 │
│   ┌─────────────────────────┐   │
│   │  Elizabeth Johnson      │   │ ← Green header
│   └─────────────────────────┘   │
│                                 │
│   Position: Project Manager     │
│   Email: elizabeth@example.com  │
│                                 │
│                                 │ ← Light Purple BG (#E1BEE7)
└─────────────────────────────────┘
```

### Fragment 2: Catherine Johnson
```
┌─────────────────────────────────┐
│ ViewPager2Example              │ ← Purple Toolbar (#7B1FA2)
├─────────────────────────────────┤
│                                 │
│   ┌─────────────────────────┐   │
│   │  Catherine Johnson      │   │ ← Green header
│   └─────────────────────────┘   │
│                                 │
│   Position: President of Sales  │
│   Email: catherine@example.com  │
│                                 │
│                                 │ ← Light Cyan BG (#B2DFDB)
└─────────────────────────────────┘
```

## 🎯 Cách sử dụng

1. **Từ menu chính:**
   - Chọn "Bài 4: ViewPager2 với Fragments"

2. **Trong Lab4Activity:**
   - **Vuốt từ phải sang trái** → Chuyển sang màn hình Catherine
   - **Vuốt từ trái sang phải** → Quay lại màn hình Elizabeth
   - ViewPager2 tự động có hiệu ứng transition mượt mà

## 📂 Files đã tạo/chỉnh sửa

### Java Classes:
- ✅ `MainActivity.java` - Cập nhật menu
- ✅ `Lab4Activity.java` - Activity chính
- ✅ `ElizabethFragment.java` - Fragment 1
- ✅ `CatherineFragment.java` - Fragment 2
- ✅ `ViewPagerAdapter.java` - Adapter

### Layout Files:
- ✅ `activity_main.xml` - Menu đã cập nhật
- ✅ `activity_lab4.xml` - Layout với ViewPager2
- ✅ `fragment_elizabeth.xml` - Layout fragment 1
- ✅ `fragment_catherine.xml` - Layout fragment 2

### Resources:
- ✅ `strings.xml` - Thêm strings cho Lab 4
- ✅ `build.gradle.kts` - Thêm ViewPager2 dependency

## 🔧 Build & Run

1. **Sync Gradle:**
```bash
./gradlew build
```

2. **Hoặc trong Android Studio:**
   - File → Sync Project with Gradle Files
   - Build → Rebuild Project

3. **Run:**
   - Chọn device/emulator
   - Click Run (Shift + F10)

## 🎨 Màu sắc sử dụng

| Element | Color Code | Description |
|---------|------------|-------------|
| Toolbar | #7B1FA2 | Purple |
| Elizabeth BG | #E1BEE7 | Light Purple |
| Catherine BG | #B2DFDB | Light Cyan |
| Name Header | #C5E1A5 | Light Green |
| Elizabeth Text | #4A148C | Deep Purple |
| Catherine Text | #00695C | Deep Teal |

## ✨ Features

- ✅ ViewPager2 với 2 fragments
- ✅ Swipe gesture để chuyển màn hình
- ✅ Smooth transition animation
- ✅ Different color schemes cho mỗi fragment
- ✅ Responsive layout
- ✅ Material Design styling

## 🎓 Kiến thức áp dụng

1. **ViewPager2**: Modern replacement cho ViewPager cũ
2. **Fragments**: Modular UI components
3. **FragmentStateAdapter**: Quản lý lifecycle của fragments
4. **Swipe gestures**: Tương tác người dùng
5. **Material Design**: UI/UX best practices

## 📌 Lưu ý

- ViewPager2 tự động xử lý animation và transitions
- Fragments có lifecycle riêng biệt
- Adapter cache fragments để tối ưu performance
- Có thể thêm nhiều fragments bằng cách tăng `getItemCount()`

