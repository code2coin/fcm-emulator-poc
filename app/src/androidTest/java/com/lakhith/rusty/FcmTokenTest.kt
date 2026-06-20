package com.lakhith.rusty

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.android.gms.tasks.Tasks
import com.google.firebase.messaging.FirebaseMessaging
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.TimeUnit

/**
 * Proof that FCM works on a Google-Play-Services emulator image: fetch a REAL
 * FCM registration token. On a bare AOSP image (no Play Services) this throws
 * SERVICE_NOT_AVAILABLE and fails — which is exactly the point being proven.
 */
@RunWith(AndroidJUnit4::class)
class FcmTokenTest {

    @Test
    fun fcmRegistrationTokenIsObtained() {
        val token = Tasks.await(
            FirebaseMessaging.getInstance().token,
            120, TimeUnit.SECONDS
        )
        Log.i("FCM_POC", "REAL_FCM_TOKEN=$token")
        assertNotNull("FCM token must not be null", token)
        assertTrue("FCM token must be non-empty", token.isNotEmpty())
    }
}
