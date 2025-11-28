package com.shortreel.drama.work.webview;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.common.base.OOo0OOo0;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.drama.databinding.ReelactPageWebBinding;
import java.lang.reflect.InvocationTargetException;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;

/* loaded from: classes6.dex */
public class SimpleWebActivityM extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactPageWebBinding f14751O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f14752O0OOoO0OOo = 0;

    /* renamed from: com.shortreel.drama.work.webview.SimpleWebActivityM$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends WebViewClient {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f14753oOooOoOooO;

        public oOooOoOooO(SimpleWebActivityM simpleWebActivityM, String str) {
            this.f14753oOooOoOooO = str;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            webView.loadUrl(this.f14753oOooOoOooO);
            return true;
        }
    }

    /* renamed from: com.shortreel.drama.work.webview.SimpleWebActivityM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5520oOooooOooo extends WebChromeClient {
        public C5520oOooooOooo() {
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            if (SimpleWebActivityM.this.f14751O0O0oO0O0o != null && !TextUtils.equals(str, "404")) {
                SimpleWebActivityM.this.f14751O0O0oO0O0o.f14399oOoOoOoO.setText(str);
            }
            super.onReceivedTitle(webView, str);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1) {
            this.f14752O0OOoO0OOo++;
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactPageWebBinding reelactPageWebBinding = this.f14751O0O0oO0O0o;
        if (reelactPageWebBinding != null && view == reelactPageWebBinding.f14401oOooooOooo) {
            finish();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        ReelactPageWebBinding reelactPageWebBindingM12539oOoOoOoO = ReelactPageWebBinding.m12539oOoOoOoO(getLayoutInflater());
        this.f14751O0O0oO0O0o = reelactPageWebBindingM12539oOoOoOoO;
        setContentView(reelactPageWebBindingM12539oOoOoOoO.getRoot());
        UiUtils.m12254oOooooOooo(this.f14751O0O0oO0O0o.f14398oOOoooOOoo);
        viewClick(this.f14751O0O0oO0O0o.f14401oOooooOooo);
        String stringExtra = getIntent().getStringExtra("url");
        WebSettings settings = this.f14751O0O0oO0O0o.f14397O000oO000o.getSettings();
        settings.setMixedContentMode(0);
        settings.setDomStorageEnabled(true);
        settings.setSavePassword(false);
        settings.setSaveFormData(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setDatabasePath(getDir("databases", 0).getPath());
        settings.setGeolocationDatabasePath(getDir("geolocation", 0).getPath());
        this.f14751O0O0oO0O0o.f14397O000oO000o.setWebViewClient(new oOooOoOooO(this, stringExtra));
        this.f14751O0O0oO0O0o.f14397O000oO000o.setWebChromeClient(new C5520oOooooOooo());
        if (OOo0OOo0.m10724oOooooOooo(stringExtra)) {
            return;
        }
        this.f14751O0O0oO0O0o.f14397O000oO000o.loadUrl(stringExtra);
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14751O0O0oO0O0o = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
