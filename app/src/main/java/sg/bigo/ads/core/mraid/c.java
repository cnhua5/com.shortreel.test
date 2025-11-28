package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.applog.util.WebViewJsUtil;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import sg.bigo.ads.core.mraid.a.a;
import sg.bigo.ads.core.mraid.h;
import sg.bigo.ads.core.mraid.p;

/* loaded from: classes7.dex */
public final class c {

    @Nullable
    b a;

    @Nullable
    sg.bigo.ads.common.ac.a b;
    boolean c;
    public boolean d;

    @NonNull
    private final n e;

    @NonNull
    private final h f;

    @Nullable
    private C0839c g;
    private final WebViewClient h;

    /* renamed from: sg.bigo.ads.core.mraid.c$1 */
    public class AnonymousClass1 extends sg.bigo.ads.core.h.c {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.core.h.c
        public final void a(WebView webView, String str, String str2) {
            super.a(webView, str, str2);
            b bVar = c.this.a;
            if (bVar == null || !(bVar instanceof a)) {
                return;
            }
            ((a) bVar).a(str, str2);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage) {
            b bVar = c.this.a;
            return bVar != null ? bVar.d() : super.onConsoleMessage(consoleMessage);
        }

        @Override // sg.bigo.ads.core.h.c, android.webkit.WebChromeClient
        public final boolean onJsAlert(@NonNull WebView webView, @NonNull String str, @NonNull String str2, @NonNull JsResult jsResult) {
            b bVar = c.this.a;
            return bVar != null ? bVar.a(jsResult) : super.onJsAlert(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$2 */
    public class AnonymousClass2 implements View.OnTouchListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            c.this.b.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$3 */
    public class AnonymousClass3 implements C0839c.a {
        public AnonymousClass3() {
        }

        @Override // sg.bigo.ads.core.mraid.c.C0839c.a
        public final void a(sg.bigo.ads.core.mraid.b bVar) {
            b bVar2 = c.this.a;
            if (bVar2 != null) {
                bVar2.a(bVar);
            }
        }

        @Override // sg.bigo.ads.core.mraid.c.C0839c.a
        public final void a(boolean z) {
            b bVar = c.this.a;
            if (bVar != null) {
                bVar.a(z);
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$4 */
    public class AnonymousClass4 extends k {
        public AnonymousClass4() {
        }

        @Override // sg.bigo.ads.core.mraid.k, sg.bigo.ads.core.h.d
        public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
            c cVar = c.this;
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", (renderProcessGoneDetail == null || !renderProcessGoneDetail.didCrash()) ? "Render process is gone" : "Render process has crashed");
            cVar.a();
            b bVar = cVar.a;
            if (bVar != null) {
                bVar.c();
            }
        }

        @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
        public final void onPageFinished(@NonNull WebView webView, @NonNull String str) {
            super.onPageFinished(webView, str);
            c cVar = c.this;
            if (cVar.c) {
                return;
            }
            cVar.c = true;
            b bVar = cVar.a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(@NonNull WebView webView, int i, @NonNull String str, @NonNull String str2) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Error: ".concat(String.valueOf(str)));
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(@NonNull WebView webView, String str) {
            return c.this.d(str);
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$5 */
    public class AnonymousClass5 implements h.c {
        final /* synthetic */ g a;

        public AnonymousClass5(g gVar) {
            gVar = gVar;
        }

        @Override // sg.bigo.ads.core.mraid.h.c
        public final void a(d dVar) {
            c.this.a(gVar, dVar.getMessage());
        }
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$6 */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g.UNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g.EXPAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[g.USE_CUSTOM_CLOSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[g.OPEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[g.SET_ORIENTATION_PROPERTIES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[g.PLAY_VIDEO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.STORE_PICTURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.CREATE_CALENDAR_EVENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[g.UNSPECIFIED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public interface a extends b {
        void a(String str, String str2);
    }

    public interface b {
        void a();

        void a(int i, int i2, int i3, int i4, @NonNull a.EnumC0838a enumC0838a, boolean z);

        void a(String str);

        void a(String str, @Nullable sg.bigo.ads.common.i iVar);

        void a(String str, boolean z);

        void a(sg.bigo.ads.core.mraid.b bVar);

        void a(boolean z);

        void a(boolean z, i iVar);

        boolean a(@NonNull JsResult jsResult);

        void b();

        void b(boolean z);

        void c();

        boolean d();

        void e();

        void f();
    }

    /* renamed from: sg.bigo.ads.core.mraid.c$c */
    public static class C0839c extends sg.bigo.ads.core.h.b {
        boolean a;

        @Nullable
        private a b;

        @Nullable
        private p c;
        private sg.bigo.ads.common.i d;

        /* renamed from: sg.bigo.ads.core.mraid.c$c$1 */
        public class AnonymousClass1 implements p.b {
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.core.mraid.p.b
            public final void a(boolean z, sg.bigo.ads.core.mraid.b bVar) {
                C0839c.this.setMraidViewable(z);
                C0839c.a(C0839c.this, bVar);
            }
        }

        /* renamed from: sg.bigo.ads.core.mraid.c$c$a */
        public interface a {
            void a(sg.bigo.ads.core.mraid.b bVar);

            void a(boolean z);
        }

        private C0839c(Context context) {
            super(context);
            this.d = new sg.bigo.ads.common.i();
            this.c = new p(this);
            this.c.d = new p.b() { // from class: sg.bigo.ads.core.mraid.c.c.1
                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.core.mraid.p.b
                public final void a(boolean z, sg.bigo.ads.core.mraid.b bVar) {
                    C0839c.this.setMraidViewable(z);
                    C0839c.a(C0839c.this, bVar);
                }
            };
        }

        public static /* synthetic */ void a(C0839c c0839c, sg.bigo.ads.core.mraid.b bVar) {
            a aVar = c0839c.b;
            if (aVar != null) {
                aVar.a(bVar);
            }
        }

        public void setMraidViewable(boolean z) {
            if (this.a == z) {
                return;
            }
            this.a = z;
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(z);
            }
        }

        @Override // sg.bigo.ads.core.h.e, android.webkit.WebView
        public final void destroy() {
            super.destroy();
            setWebChromeClient(null);
            setWebViewClient(null);
            this.c = null;
            this.b = null;
        }

        @Nullable
        public final sg.bigo.ads.common.i getClickPoints() {
            return this.d;
        }

        @Override // android.webkit.WebView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 1) {
                this.d.b = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            if (motionEvent.getActionMasked() == 0) {
                this.d.a = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        public final void onVisibilityChanged(@NonNull View view, int i) {
            super.onVisibilityChanged(view, i);
            if (this.c == null) {
                setMraidViewable(i == 0);
            } else if (i != 0) {
                setMraidViewable(false);
            }
        }

        public final void setVisibilityChangedListener(@Nullable a aVar) {
            this.b = aVar;
        }

        public /* synthetic */ C0839c(Context context, byte b) {
            this(context);
        }
    }

    public c(@Nullable n nVar) {
        this(nVar, new h());
    }

    private static int a(int i, int i2) throws d {
        if (i < i2 || i > 100000) {
            throw new d("Integer parameter out of range: ".concat(String.valueOf(i)));
        }
        return i;
    }

    @NonNull
    private static String b(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    private boolean d() {
        sg.bigo.ads.common.ac.a aVar = this.b;
        if (aVar != null) {
            return this.d ? aVar.a.a : aVar.a();
        }
        return false;
    }

    private static String e(String str) throws d {
        if (str != null) {
            return str;
        }
        throw new d("Parameter cannot be null");
    }

    private static int f(@NonNull String str) throws d {
        try {
            return Integer.parseInt(str, 10);
        } catch (NumberFormatException unused) {
            throw new d("Invalid numeric parameter: ".concat(String.valueOf(str)));
        }
    }

    private static boolean g(String str) throws d {
        if ("true".equals(str)) {
            return true;
        }
        if ("false".equals(str)) {
            return false;
        }
        throw new d("Invalid boolean parameter: ".concat(String.valueOf(str)));
    }

    public final void c(@NonNull String str) {
        if (this.g == null) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Attempted to inject Javascript into MRAID WebView while was not attached:\n\t".concat(String.valueOf(str)));
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "MraidBridge", "Injecting Javascript into MRAID WebView:\n\t".concat(String.valueOf(str)));
            this.g.loadUrl(WebViewJsUtil.JS_URL_PREFIX.concat(String.valueOf(str)));
        }
    }

    @VisibleForTesting
    private c(@Nullable n nVar, @NonNull h hVar) {
        this.d = false;
        this.h = new k() { // from class: sg.bigo.ads.core.mraid.c.4
            public AnonymousClass4() {
            }

            @Override // sg.bigo.ads.core.mraid.k, sg.bigo.ads.core.h.d
            public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                c cVar = c.this;
                sg.bigo.ads.common.t.a.a(0, "MraidBridge", (renderProcessGoneDetail == null || !renderProcessGoneDetail.didCrash()) ? "Render process is gone" : "Render process has crashed");
                cVar.a();
                b bVar = cVar.a;
                if (bVar != null) {
                    bVar.c();
                }
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            public final void onPageFinished(@NonNull WebView webView, @NonNull String str) {
                super.onPageFinished(webView, str);
                c cVar = c.this;
                if (cVar.c) {
                    return;
                }
                cVar.c = true;
                b bVar = cVar.a;
                if (bVar != null) {
                    bVar.a();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(@NonNull WebView webView, int i, @NonNull String str, @NonNull String str2) {
                sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Error: ".concat(String.valueOf(str)));
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(@NonNull WebView webView, String str) {
                return c.this.d(str);
            }
        };
        this.e = nVar;
        this.f = hVar;
    }

    @NonNull
    private static String a(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    public final void b(String str) {
        C0839c c0839c = this.g;
        if (c0839c == null) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "MRAID bridge called setContentHtml while WebView was not attached");
        } else {
            this.c = false;
            c0839c.loadUrl(str);
        }
    }

    public final boolean c() {
        return this.g != null;
    }

    @VisibleForTesting
    public final boolean d(String str) throws d {
        Map<String, String> mapA;
        i iVar;
        String str2;
        StringBuilder sb;
        b bVar;
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return true;
            }
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (AppLovinMediationProvider.MOPUB.equals(scheme)) {
                if ("failLoad".equals(host) && this.e == n.INLINE && (bVar = this.a) != null) {
                    bVar.b();
                }
                return true;
            }
            if (d() && !"mraid".equals(scheme)) {
                try {
                    sb = new StringBuilder("mraid://open?url=");
                    str2 = str;
                } catch (UnsupportedEncodingException unused) {
                    str2 = str;
                }
                try {
                    sb.append(URLEncoder.encode(str2, "UTF-8"));
                    uri = Uri.parse(sb.toString());
                    host = uri.getHost();
                    scheme = uri.getScheme();
                } catch (UnsupportedEncodingException unused2) {
                    sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Invalid MRAID URL encoding: ".concat(String.valueOf(str2)));
                    a(g.OPEN, "Non-mraid URL is invalid");
                    return false;
                }
            }
            if (!"mraid".equals(scheme)) {
                sg.bigo.ads.common.ac.a aVar = this.b;
                return aVar != null && aVar.a();
            }
            g gVarA = g.a(host);
            try {
                mapA = a(uri);
                if (gVarA.a(this.e) && !d()) {
                    throw new d("Cannot execute this command unless the user clicks");
                }
            } catch (IllegalArgumentException e) {
                e = e;
                a(gVarA, e.getMessage());
                c("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(gVarA.l) + ")");
                return true;
            } catch (d e2) {
                e = e2;
                a(gVarA, e.getMessage());
                c("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(gVarA.l) + ")");
                return true;
            }
            if (this.a == null) {
                throw new d("Invalid state to execute this command");
            }
            if (this.g == null) {
                throw new d("The current WebView is being destroyed");
            }
            switch (AnonymousClass6.a[gVarA.ordinal()]) {
                case 1:
                    this.a.f();
                    break;
                case 2:
                    int iA = a(f(mapA.get("width")), 0);
                    int iA2 = a(f(mapA.get("height")), 0);
                    int iA3 = a(f(mapA.get("offsetX")), -100000);
                    int iA4 = a(f(mapA.get("offsetY")), -100000);
                    String str3 = mapA.get("customClosePosition");
                    a.EnumC0838a enumC0838a = a.EnumC0838a.TOP_RIGHT;
                    if (!TextUtils.isEmpty(str3)) {
                        if (str3.equals("top-left")) {
                            enumC0838a = a.EnumC0838a.TOP_LEFT;
                        } else if (!str3.equals("top-right")) {
                            if (str3.equals("center")) {
                                enumC0838a = a.EnumC0838a.CENTER;
                            } else if (str3.equals("bottom-left")) {
                                enumC0838a = a.EnumC0838a.BOTTOM_LEFT;
                            } else if (str3.equals("bottom-right")) {
                                enumC0838a = a.EnumC0838a.BOTTOM_RIGHT;
                            } else if (str3.equals("top-center")) {
                                enumC0838a = a.EnumC0838a.TOP_CENTER;
                            } else {
                                if (!str3.equals("bottom-center")) {
                                    throw new d("Invalid close position: ".concat(str3));
                                }
                                enumC0838a = a.EnumC0838a.BOTTOM_CENTER;
                            }
                        }
                    }
                    this.a.a(iA, iA2, iA3, iA4, enumC0838a, a(mapA.get("allowOffscreen"), true));
                    this.a.b(false);
                    break;
                case 3:
                    this.a.e();
                    break;
                case 4:
                    this.a.a(mapA.get("url"), a(mapA));
                    break;
                case 5:
                    this.a.b(a(mapA));
                    break;
                case 6:
                    this.a.a(e(mapA.get("url")), this.g.getClickPoints());
                    break;
                case 7:
                    boolean zG = g(mapA.get("allowOrientationChange"));
                    String str4 = mapA.get("forceOrientation");
                    if ("portrait".equals(str4)) {
                        iVar = i.PORTRAIT;
                    } else if ("landscape".equals(str4)) {
                        iVar = i.LANDSCAPE;
                    } else {
                        if (!"none".equals(str4)) {
                            throw new d("Invalid orientation: ".concat(String.valueOf(str4)));
                        }
                        iVar = i.NONE;
                    }
                    this.a.a(zG, iVar);
                    break;
                case 8:
                    this.a.a(e(mapA.get(VideoThumbInfo.KEY_URI)));
                    break;
                case 9:
                    String strE = e(mapA.get(VideoThumbInfo.KEY_URI));
                    h hVar = this.f;
                    Context context = this.g.getContext();
                    AnonymousClass5 anonymousClass5 = new h.c() { // from class: sg.bigo.ads.core.mraid.c.5
                        final /* synthetic */ g a;

                        public AnonymousClass5(g gVarA2) {
                            gVar = gVarA2;
                        }

                        @Override // sg.bigo.ads.core.mraid.h.c
                        public final void a(d dVar) {
                            c.this.a(gVar, dVar.getMessage());
                        }
                    };
                    if (!h.c(context)) {
                        sg.bigo.ads.common.t.a.a(0, "MraidBridge", "Error downloading file - the device does not have an SD card mounted, or the Android permission is not granted.");
                        throw new d("Error downloading file  - the device does not have an SD card mounted, or the Android permission is not granted.");
                    }
                    if (!(context instanceof Activity)) {
                        Toast.makeText(context, "Downloading image", 0).show();
                        hVar.a(context, strE, anonymousClass5);
                        break;
                    } else {
                        new AlertDialog.Builder(context).setTitle("Save Image").setMessage("Download image to Picture gallery?").setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).setPositiveButton("Okay", new DialogInterface.OnClickListener() { // from class: sg.bigo.ads.core.mraid.h.3
                            final /* synthetic */ Context a;
                            final /* synthetic */ String b;
                            final /* synthetic */ c c;

                            public AnonymousClass3(Context context2, String strE2, c anonymousClass52) {
                                context = context2;
                                str = strE2;
                                cVar = anonymousClass52;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                h.this.a(context, str, cVar);
                            }
                        }).setCancelable(true).show();
                        break;
                    }
                case 10:
                    h.a(this.g.getContext(), mapA);
                    break;
                case 11:
                    throw new d("Unspecified MRAID Javascript command");
            }
            c("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(gVarA2.l) + ")");
            return true;
        } catch (Exception unused3) {
            return true;
        }
    }

    @NonNull
    private static Map<String, String> a(@NonNull Uri uri) {
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, TextUtils.join(",", uri.getQueryParameters(str)));
        }
        return map;
    }

    public final boolean b() {
        C0839c c0839c = this.g;
        return c0839c != null && c0839c.a;
    }

    @Nullable
    public static C0839c a(@NonNull Context context) {
        try {
            return new C0839c(context, (byte) 0);
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(3000, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_OUTLET_DB_VALUE, Log.getStackTraceString(e));
            return null;
        }
    }

    public final void a() {
        C0839c c0839c = this.g;
        if (c0839c != null) {
            c0839c.setOnTouchListener(null);
            this.g.setVisibilityChangedListener(null);
            this.g.destroy();
            this.g = null;
        }
    }

    public final void a(@NonNull String str) {
        if (this.g == null) {
            sg.bigo.ads.common.t.a.a(0, "MraidBridge", "MRAID bridge called setContentHtml before WebView was attached");
            return;
        }
        this.c = false;
        sg.bigo.ads.common.t.a.a(0, 3, "MraidBridge", "MraidBridge setContentHtml");
        this.g.loadDataWithBaseURL("https://mraid.bigo.sg", str, "text/html", null, null);
    }

    public final void a(sg.bigo.ads.core.mraid.b bVar) {
        StringBuilder sb = new StringBuilder("mraidbridge.notifyExposureChangeEvent(");
        sb.append(String.valueOf(bVar.a) + ", " + sg.bigo.ads.core.mraid.b.a(bVar.b) + ", " + sg.bigo.ads.core.mraid.b.a(bVar.c));
        sb.append(");");
        c(sb.toString());
    }

    public final void a(@NonNull C0839c c0839c) {
        this.g = c0839c;
        c0839c.getSettings().setJavaScriptEnabled(true);
        if (this.e == n.INTERSTITIAL) {
            c0839c.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.g.setScrollContainer(false);
        this.g.setVerticalScrollBarEnabled(false);
        this.g.setHorizontalScrollBarEnabled(false);
        this.g.setBackgroundColor(0);
        this.g.setWebViewClient(this.h);
        this.g.setWebChromeClient(new sg.bigo.ads.core.h.c() { // from class: sg.bigo.ads.core.mraid.c.1
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.core.h.c
            public final void a(WebView webView, String str, String str2) {
                super.a(webView, str, str2);
                b bVar = c.this.a;
                if (bVar == null || !(bVar instanceof a)) {
                    return;
                }
                ((a) bVar).a(str, str2);
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage) {
                b bVar = c.this.a;
                return bVar != null ? bVar.d() : super.onConsoleMessage(consoleMessage);
            }

            @Override // sg.bigo.ads.core.h.c, android.webkit.WebChromeClient
            public final boolean onJsAlert(@NonNull WebView webView, @NonNull String str, @NonNull String str2, @NonNull JsResult jsResult) {
                b bVar = c.this.a;
                return bVar != null ? bVar.a(jsResult) : super.onJsAlert(webView, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
            }
        });
        this.b = new sg.bigo.ads.common.ac.a(this.g.getContext());
        this.g.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.core.mraid.c.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                c.this.b.onTouchEvent(motionEvent);
                int action = motionEvent.getAction();
                if ((action != 0 && action != 1) || view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            }
        });
        this.g.setVisibilityChangedListener(new C0839c.a() { // from class: sg.bigo.ads.core.mraid.c.3
            public AnonymousClass3() {
            }

            @Override // sg.bigo.ads.core.mraid.c.C0839c.a
            public final void a(sg.bigo.ads.core.mraid.b bVar) {
                b bVar2 = c.this.a;
                if (bVar2 != null) {
                    bVar2.a(bVar);
                }
            }

            @Override // sg.bigo.ads.core.mraid.c.C0839c.a
            public final void a(boolean z) {
                b bVar = c.this.a;
                if (bVar != null) {
                    bVar.a(z);
                }
            }
        });
    }

    public final void a(@NonNull g gVar, @NonNull String str) {
        c("window.mraidbridge.notifyErrorEvent(" + JSONObject.quote(gVar.l) + ", " + JSONObject.quote(str) + ")");
    }

    public final void a(@NonNull j jVar) {
        String str;
        StringBuilder sb = new StringBuilder("mraidbridge.setScreenSize(");
        sb.append(b(jVar.b));
        sb.append(");mraidbridge.setMaxSize(");
        sb.append(b(jVar.d));
        sb.append(");mraidbridge.setCurrentPosition(");
        sb.append(a(jVar.f));
        sb.append(");mraidbridge.setDefaultPosition(");
        sb.append(a(jVar.h));
        sb.append(");mraidbridge.setCurrentAppOrientation(");
        C0839c c0839c = this.g;
        if (c0839c == null) {
            str = "";
        } else {
            Context context = c0839c.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            String str2 = context.getResources().getConfiguration().orientation == 2 ? "landscape" : "portrait";
            boolean z = false;
            if (activity == null) {
                sg.bigo.ads.common.t.a.a(0, 3, "MraidBridge", "Context is not an Activity, set locked to false");
            } else if (activity.getRequestedOrientation() != -1) {
                z = true;
            }
            str = "'" + str2 + "', " + z;
        }
        sb.append(str);
        sb.append(")");
        c(sb.toString());
        c("mraidbridge.notifySizeChangeEvent(" + b(jVar.f) + ")");
    }

    public final void a(n nVar) {
        c("mraidbridge.setPlacementType(" + JSONObject.quote(nVar.toString().toLowerCase(Locale.US)) + ")");
    }

    public final void a(o oVar) {
        c("mraidbridge.setState(" + JSONObject.quote(oVar.toString().toLowerCase(Locale.US)) + ")");
    }

    public final void a(boolean z) {
        c("mraidbridge.setIsViewable(" + z + ")");
    }

    public final void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        c("mraidbridge.setSupports(" + z + "," + z2 + "," + z3 + "," + z4 + "," + z5 + ")");
    }

    private static boolean a(@Nullable String str, boolean z) {
        return str == null ? z : g(str);
    }

    private static boolean a(@NonNull Map<String, String> map) {
        return a(map.get("shouldUseCustomClose"), false);
    }
}
