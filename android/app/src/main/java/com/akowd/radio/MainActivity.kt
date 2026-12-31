package com.akowd.radio
import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.WindowManager
import android.webkit.PermissionRequest
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
  if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
   requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 1)
  val web = WebView(this)
  web.settings.javaScriptEnabled = true
  web.settings.domStorageEnabled = true
  web.settings.mediaPlaybackRequiresUserGesture = false
  web.webViewClient = WebViewClient()
  web.webChromeClient = object : WebChromeClient() {
   override fun onPermissionRequest(request: PermissionRequest) {
    runOnUiThread { request.grant(request.resources) }
   }
  }
  setContentView(web)
  web.loadUrl("https://akowdnet-beep.github.io/radio-test/")
 }
}
