package com.dbsolutions.rozvilodesk;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
import android.widget.*;
public class MainActivity extends Activity {
 private static final String HOME="https://rozvilo-recruitment-desk.bubblytoast32768.chatgpt.site/";
 private WebView web; private ValueCallback<Uri[]> upload;
 private static final int PICK_FILE=101;
 @Override public void onCreate(Bundle state){super.onCreate(state);
  web=new WebView(this); setContentView(web);
  web.setBackgroundColor(0xFF071D2B);
  WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(true); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  web.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ Uri u=r.getUrl(); String host=u.getHost(); if(("https".equals(u.getScheme()) || "http".equals(u.getScheme())) && host!=null && (host.endsWith("chatgpt.site") || host.endsWith("openai.com") || host.endsWith("chatgpt.com")))return false;
    try {startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){Toast.makeText(MainActivity.this,"Cannot open link",Toast.LENGTH_SHORT).show();} return true; }
   @Override public void onReceivedError(WebView v, WebResourceRequest req, WebResourceError err){ if(req.isForMainFrame()) Toast.makeText(MainActivity.this,"Connection failed. Check internet or site availability.",Toast.LENGTH_LONG).show(); }
  });
  web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> cb,FileChooserParams p){if(upload!=null)upload.onReceiveValue(null);upload=cb;try{startActivityForResult(p.createIntent(),PICK_FILE);return true;}catch(Exception e){upload=null;return false;}}});
  web.loadUrl(HOME);
 }
 @Override protected void onActivityResult(int req,int result,Intent data){super.onActivityResult(req,result,data);if(req==PICK_FILE && upload!=null){upload.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result,data));upload=null;}}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}