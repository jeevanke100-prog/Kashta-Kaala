package com.example.security.kashtakaala.auth

import com.google.firebase.auth.FirebaseAuth

/**
 * Debug helper for Firebase authentication testing
 * Remove this file in production
 */
object AuthDebugHelper {
    
    /**
     * Clear any existing user session for testing
     * Call this before testing authentication flow
     */
    fun clearExistingSession() {
        try {
            FirebaseAuth.getInstance().signOut()
        } catch (e: Exception) {
            // Ignore errors during debug cleanup
        }
    }
    
    /**
     * Check if there's an existing user session
     */
    fun hasExistingSession(): Boolean {
        return FirebaseAuth.getInstance().currentUser != null
    }
    
    /**
     * Get current user email for debugging
     */
    fun getCurrentUserEmail(): String? {
        return FirebaseAuth.getInstance().currentUser?.email
    }
}
