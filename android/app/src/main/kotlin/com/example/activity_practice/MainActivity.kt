package com.example.activity_practice

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import io.flutter.embedding.android.FlutterFragmentActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity: FlutterFragmentActivity() {
    private val CHANNEL = "com.example.app/activity_practice"
    private lateinit var methodChannel: MethodChannel

    private lateinit var unityResultLauncher: ActivityResultLauncher<Intent>

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        methodChannel = MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL)

        unityResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val returnMessage = result.data?.getStringExtra("RETURN_MESSAGE_KEY")

                methodChannel.invokeMethod("onUnityActivityFinished", returnMessage)
            } else {
                methodChannel.invokeMethod("onUnityActivityFinished", "Activity closed without result.")
            }
        }

        methodChannel.setMethodCallHandler { call, result ->
            if (call.method == "launchUnityHost") {

                val token = call.argument<String>("token")
                val username = call.argument<String>("username")

                val intent = Intent(this, TestHostActivity::class.java).apply {
                    putExtra("TOKEN_KEY", token)
                    putExtra("USERNAME_KEY", username)
                }

                unityResultLauncher.launch(intent)

                result.success(true)
            } else {
                result.notImplemented()
            }
        }
    }
}
