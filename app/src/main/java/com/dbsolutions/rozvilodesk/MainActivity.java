package com.dbsolutions.rozvilodesk;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.View;
import android.webkit.*;
import android.widget.*;
public class MainActivity extends Activity {
 private static final String HOME="https://rozvilo-recruitment-desk.bubblytoast32768.chatgpt.site/";
 private WebView web; private ValueCallback<Uri[]> upload; private static final int PICK_FILE=101;
 private void external(Uri uri) { try { Intent i=new Intent(Intent.ACTION_VIEW,uri); i.addCategory(Intent.CATEGORY_BROWSABLE); startActivity(i); } catch(Exception e) { Toast.makeText(this,"Browser unavailable",Toast.LENGTH_LONG).show(); } }
 @Override public void onCreate(Bundle state) { super.onCreate(state);
  getWindow().setStatusBarColor(Color.rgb(9,29,51));getWindow().setNavigationBarColor(Color.rgb(9,29,51));
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(Color.rgb(9,29,51));
  LinearLayout toolbar=new LinearLayout(this);toolbar.setPadding(16,8,16,8);toolbar.setGravity(android.view.Gravity.CENTER_VERTICAL);
  TextView title=new TextView(this);title.setText("R  ROZVILO DESK");title.setTextColor(Color.WHITE);title.setTextSize(17);title.setTypeface(null,1);toolbar.addView(title,new LinearLayout.LayoutParams(0,-2,1));
  Button browser=new Button(this);browser.setText("Login / Browser");browser.setAllCaps(false);browser.setOnClickListener(v->external(Uri.parse(HOME)));toolbar.addView(browser);root.addView(toolbar);
  web=new WebView(this);root.addView(web,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);
  WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  CookieManager.getInstance().setAcceptCookie(true);CookieManager.getInstance().setAcceptThirdPartyCookies(web,true);
  web.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest req) {Uri u=req.getUrl();String h=u.getHost();if(h==null)return false;
    if(h.equals("auth.openai.com")||h.endsWith(".auth.openai.com")){external(u);Toast.makeText(MainActivity.this,"Sign in using Chrome. ChatGPT Sites may not support in-app login.",Toast.LENGTH_LONG).show();return true;}
    if(h.endsWith("chatgpt.site")||h.endsWith("openai.com")||h.endsWith("chatgpt.com"))return false;
    external(u);return true;
   }
   @Override public void onReceivedError(WebView v,WebResourceRequest r,WebResourceError e){if(r.isForMainFrame())Toast.makeText(MainActivity.this,"Unable to load dashboard. Check network.",Toast.LENGTH_LONG).show();}
  });
  web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> cb,FileChooserParams p){if(upload!=null)upload.onReceiveValue(null);upload=cb;try{startActivityForResult(p.createIntent(),PICK_FILE);return true;}catch(Exception e){upload=null;return false;}}});
  web.loadUrl(HOME);
 }
 @Override protected void onActivityResult(int r,int result,Intent data){super.onActivityResult(r,result,data);if(r==PICK_FILE&&upload!=null){upload.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result,data));upload=null;}}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(web!=null)web.destroy();super.onDestroy();}
}