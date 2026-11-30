package com.kingside.daman;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.JavascriptInterface;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle saved) {
  super.onCreate(saved);
  web = new WebView(this);
  WebSettings s = web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true);
  web.addJavascriptInterface(new DataBridge(), "AndroidBridge");
  setContentView(web); web.loadUrl("file:///android_asset/index.html");
 }
 private class DataBridge {
  @JavascriptInterface public String getHistory() {
   HttpURLConnection c = null;
   try {
    URL u = new URL("https://draw.ar-lottery01.com/WinGo/WinGo_1M/GetHistoryIssuePage.json?pageNo=1&pageSize=100");
    c = (HttpURLConnection)u.openConnection(); c.setRequestMethod("GET"); c.setConnectTimeout(12000); c.setReadTimeout(12000);
    c.setRequestProperty("Accept","application/json"); c.setRequestProperty("User-Agent","Mozilla/5.0 Android");
    InputStream in=c.getInputStream(); ByteArrayOutputStream out=new ByteArrayOutputStream(); byte[] buf=new byte[8192]; int n;
    while((n=in.read(buf))>0) out.write(buf,0,n); in.close(); return out.toString("UTF-8");
   } catch(Exception e) { return "{\"error\":\"" + e.getClass().getSimpleName() + ": " + String.valueOf(e.getMessage()).replace("\"","'") + "\"}"; }
   finally { if(c!=null)c.disconnect(); }
  }
 }
 @Override public void onBackPressed() { if(web!=null && web.canGoBack()) web.goBack(); else super.onBackPressed(); }
}
