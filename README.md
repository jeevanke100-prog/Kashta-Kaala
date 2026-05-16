# KashtaKaala 🪑

A modern Android application designed for professional carpenters and furniture makers. KashtaKaala provides a digital design catalog, material estimator, and price calculator to streamline the furniture design and quotation process.

## 📱 Project Description

KashtaKaala is a comprehensive mobile application that helps carpenters and furniture designers:
- Browse curated furniture designs from a daily-updated catalog
- Estimate material costs and quantities for custom furniture projects
- Calculate accurate price quotes for clients
- Manage a portfolio of completed projects
- Save favorite designs for quick reference

The app features a clean, modern UI built with Jetpack Compose and integrates with Firebase for cloud storage and authentication.

## 🚀 Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 11 or higher
- Android SDK 36
- Minimum SDK 24 (Android 7.0)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/jeevanke100-prog/KashtaKaala.git
   cd KashtaKaala
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned repository directory

3. **Configure Firebase (Optional)**
   - Create a Firebase project at [console.firebase.google.com](https://console.firebase.google.com)
   - Add an Android app with package name `com.example.security.kashtakaala`
   - Download `google-services.json` and place it in `app/` directory
   - Enable Firebase Authentication, Firestore, and Storage

4. **Sync Gradle**
   - Android Studio will automatically prompt to sync Gradle
   - Click "Sync Now" or use `File > Sync Project with Gradle Files`

5. **Build and Run**
   - Connect an Android device or start an emulator
   - Click the Run button in Android Studio or use `./gradlew installDebug`

## ✨ Features

### 🎨 Design Catalog
- **Daily Curated Designs**: 10 new furniture images from Unsplash every day
- **Smart Filtering**: Filter by category (Sofa, Bed, Table, Chair, Cabinet, Shelf)
- **Search Functionality**: Search by title, style, or material
- **Fallback System**: Automatic image replacement if loading fails
- **Favorites**: Save designs to your favorites list

### 📏 Material Estimator
- **Custom Dimensions**: Input length, width, and height for furniture pieces
- **Material Selection**: Choose from various wood types and materials
- **Quantity Calculator**: Automatically calculate required materials
- **Cost Estimation**: Get real-time cost estimates based on material prices

### 💰 Price Calculator
- **Quote Generation**: Create professional price quotes for clients
- **Multiple Items**: Add multiple furniture pieces to a single quote
- **Custom Pricing**: Adjust labor costs, profit margins, and discounts
- **PDF Export**: Generate and share quotes as PDF documents

### 📁 Portfolio Management
- **Project Gallery**: Save and organize completed projects
- **Before/After Photos**: Document transformations
- **Client Information**: Store client details with projects
- **Share Portfolio**: Export and share your work with potential clients

### 🔐 Authentication
- **Secure Login**: Email/password authentication
- **User Profiles**: Personalized user experience
- **Data Sync**: Cloud synchronization across devices

## 🎯 Usage Details

### Daily Design Catalog
The design catalog automatically refreshes with 10 new furniture images every day. Images are sourced from Unsplash and include:
- Modern sofas, beds, tables, chairs, cabinets, and shelves
- Various styles: Scandinavian, Industrial, Luxury, Minimalist
- Different materials: Teak Wood, Oak, Walnut, Metal, Velvet, Leather

### Material Estimation
1. Navigate to "Material Estimator" from the home screen
2. Select furniture type and enter dimensions
3. Choose material type and quality
4. View calculated material requirements and costs

### Price Quotes
1. Go to "Price Calculator" from the home screen
2. Add items to your quote with dimensions and materials
3. Adjust labor costs and profit margins
4. Generate and share the final quote

### Portfolio
1. Access "My Portfolio" from the home screen
2. Add new projects with photos and descriptions
3. Organize projects by category or client
4. Share your portfolio with clients

## 📸 Screenshots

### Home Screen
- Clean dashboard with quick access to all features
- Featured designs carousel
- Professional carpenter tips

### Design Catalog
- Grid view of daily curated furniture designs
- Category filters and search functionality
- Favorite button for quick access

### Material Estimator
- Dimension input fields
- Material selection dropdowns
- Real-time cost calculations

### Price Calculator
- Item list with individual pricing
- Total cost breakdown
- Quote generation and sharing

### Portfolio
- Project gallery view
- Add/edit project functionality
- Client information management

## 🛠️ Technologies Used

- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern UI framework
- **AndroidX** - Android Jetpack libraries
- **Navigation Compose** - In-app navigation
- **Firebase** - Backend services (Auth, Firestore, Storage)
- **Room** - Local database
- **Gson** - JSON serialization
- **OkHttp** - HTTP client
- **Coil** - Image loading
- **Material Design 3** - UI components

