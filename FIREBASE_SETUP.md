# Firebase Authentication Setup for Kashta-Kala

## Overview
Your Kashta-Kala app already has Firebase authentication integrated. This guide will help you complete the setup in the Firebase console.

## ✅ Already Completed
- Firebase dependencies are added to `build.gradle.kts`
- `google-services.json` file is configured
- Login and Signup screens are implemented with Firebase Auth
- Authentication state management is set up
- Logout functionality is added to the Home screen

## 🔧 Firebase Console Setup Required

### 1. Enable Authentication Methods
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Select your project: `kashta-kala-f094b`
3. Navigate to **Authentication** → **Sign-in method**
4. Enable **Email/Password** authentication
5. Save your changes

### 2. Configure Authentication Settings
- In Authentication → **Settings**, configure:
  - **Email templates** (optional, for password reset emails)
  - **Authorized domains** (add your app domains if needed)

## 🚀 Testing the Authentication Flow

### Test User Registration
1. Run the app
2. Click "Sign Up" on the login screen
3. Enter a valid email and password (min 6 characters)
4. Verify successful registration and navigation to Home screen

### Test User Login
1. Log out from the Home screen (click profile icon → Logout)
2. Use the registered credentials to log back in
3. Verify successful login and navigation to Home screen

### Test Authentication State
- The app should automatically redirect to Home screen if user is already logged in
- Logout should redirect to Login screen
- App should remember login state across app restarts

## 📱 Key Features Implemented

### Authentication Manager (`AuthManager.kt`)
- Centralized authentication logic
- Coroutines-based async operations
- Error handling with Result types
- State management with Compose

### Navigation Integration
- Automatic routing based on authentication state
- Protected routes for authenticated users
- Proper back stack management

### UI Components
- Login screen with email/password fields
- Signup screen with validation
- Logout functionality in Home screen
- Loading states and error messages

## 🔐 Security Features
- Password strength validation (Firebase enforces min 6 characters)
- Secure token-based authentication
- Automatic session management
- Protected routes

## 📋 Dependencies Used
```kotlin
// Firebase Authentication
implementation(libs.firebase.auth)

// Firebase BOM for version management
implementation(platform(libs.firebase.bom))

// Google Services plugin
alias(libs.plugins.google.services)
```

## 🐛 Troubleshooting

### Common Issues
1. **"Email already in use"**: User already exists, try logging in instead
2. **"Invalid email"**: Ensure email format is correct
3. **"Weak password"**: Password must be at least 6 characters
4. **"Network error"**: Check internet connection

### Debug Mode
Enable Firebase debug logging by adding this to your `AndroidManifest.xml`:
```xml
<meta-data android:name="firebase_analytics_collection_enabled" android:value="true" />
```

## 📞 Firebase Support
- Firebase Documentation: https://firebase.google.com/docs/auth
- Firebase Support: https://firebase.google.com/support

## 🔄 Next Steps
1. Enable Email/Password authentication in Firebase console
2. Test the complete authentication flow
3. Consider adding social login options (Google, Facebook)
4. Implement email verification for enhanced security
5. Add password reset functionality

The authentication system is ready to use once you enable Email/Password authentication in your Firebase console!
