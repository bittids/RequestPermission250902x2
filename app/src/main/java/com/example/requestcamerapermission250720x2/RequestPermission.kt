package com.example.requestcamerapermission250720x2

import android.Manifest
import android.app.Activity
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class RequestPermission {
    // this code is the copilot answer in
    //https://www.bing.com/search?q=android+componentactivity+request+permission+example&form=QBLH&sp=-1&ghc=1&lq=0&pq=android+componentactivity+request+permission+example&sc=6-52&qs=n&sk=&cvid=FC893D5D8A044C4BBA9AE6C6D297E508
    fun funRequestPermission(
        cActivity: Activity,
        requestPermissionLauncher: ActivityResultLauncher<String>
    ) {
        // val c = context
        when {
            // Check if permission is already granted
            ContextCompat.checkSelfPermission(cActivity, Manifest.permission.CAMERA)
                    == android.content.pm.PackageManager.PERMISSION_GRANTED -> {
                Toast.makeText(cActivity, "Permission already granted!", Toast.LENGTH_SHORT).show()
            }
            // Show rationale if needed
            ActivityCompat.shouldShowRequestPermissionRationale(
                cActivity,
                Manifest.permission.CAMERA
            ) -> {
                Toast.makeText(
                    cActivity,
                    "Camera permission is needed to take photos.",
                    Toast.LENGTH_LONG
                ).show()
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            }

            else -> {
                // Directly request permission
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }
}