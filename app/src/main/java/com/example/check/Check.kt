package com.example.check

import android.content.Context
import android.graphics.Bitmap
import com.facesdk.facerecognitionsdk.kit.FaceDetectionParam
import com.facesdk.facerecognitionsdk.kit.FaceDetector
import com.facesdk.facerecognitionsdk.kit.FaceEngine

// Claim holder check. Activate once, then call compare() from a background thread.
object Check {
    private const val LICENSE = "PUT_YOUR_KEY_HERE" // don't commit this

    fun start(context: Context) {
        FaceEngine.start(context, LICENSE) { code -> println("engine status: $code") }
    }

    fun compare(a: Bitmap, b: Bitmap): Float? {
        val fa = FaceDetector.detect(a, FaceDetectionParam.allAttributes()).firstOrNull() ?: return null
        val fb = FaceDetector.detect(b, FaceDetectionParam.allAttributes()).firstOrNull() ?: return null
        val ta = FaceDetector.template(a, fa) ?: return null
        val tb = FaceDetector.template(b, fb) ?: return null
        return FaceDetector.similarity(ta, tb)
    }
}
