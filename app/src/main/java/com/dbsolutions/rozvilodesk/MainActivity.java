package com.dbsolutions.rozvilodesk;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
public class MainActivity extends Activity {
 private static final String HOME="https://rozvilo-recruitment-desk.bubblytoast32768.chatgpt.site/";
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  // ChatGPT Sites may require browser-based OpenAI authentication.
  // WebView sessions are isolated from Chrome, so launch the dashboard in the system browser.
  try {
   Intent browser = new Intent(Intent.ACTION_VIEW, Uri.parse(HOME));
   browser.addCategory(Intent.CATEGORY_BROWSABLE);
   startActivity(browser);
  } catch (Exception e) {
   Toast.makeText(this,"No browser available to open Rozvilo Desk",Toast.LENGTH_LONG).show();
  }
  finish();
 }
}