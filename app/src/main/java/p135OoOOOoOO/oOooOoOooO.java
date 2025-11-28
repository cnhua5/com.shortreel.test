package p135OoOOOoOO;

import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.browser.trusted.sharing.ShareTarget;
import com.shortreel.base.util.view.SuperTextView.oOooOoOooO;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import p142OoOoOoOo.AbstractC1335oOooooOooo;
import p142OoOoOoOo.oOoOoOoO;

/* renamed from: OoOO̬OoOOઋ̬.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public class oOooOoOooO implements InterfaceC1274oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final int f3859oOoOoOoO = (int) (Runtime.getRuntime().maxMemory() / 1024);

    /* renamed from: oOooOęoOooOၑę */
    public final LruCache f3860oOooOoOooO = new C0046oOooOoOooO(this, f3859oOoOoOoO / 4);

    /* renamed from: oOoooĚoOoooюĚ */
    public Handler f3861oOooooOooo = new Handler(Looper.getMainLooper());

    /* renamed from: OoOO̬OoOOઋ̬.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public class C0046oOooOoOooO extends LruCache {
        public C0046oOooOoOooO(oOooOoOooO oooooooooo, int i) {
            super(i);
        }

        @Override // android.util.LruCache
        /* renamed from: oOooOęoOooOၑę */
        public int sizeOf(String str, byte[] bArr) {
            if (bArr == null) {
                return 0;
            }
            return bArr.length / 1024;
        }
    }

    /* renamed from: OoOO̬OoOOઋ̬.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public class oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ oOooOoOooO.InterfaceC0453oOooOoOooO f3862O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ String f3864oOOoooOOoo;

        /* renamed from: OoOO̬OoOOઋ̬.oOooOęoOooOၑę$oOoooĚoOoooюĚ$oOooOęoOooOၑę */
        public class RunnableC0047oOooOoOooO implements Runnable {

            /* renamed from: oOOooşoOOooವş */
            public final /* synthetic */ Drawable f3866oOOoooOOoo;

            public RunnableC0047oOooOoOooO(Drawable drawable) {
                this.f3866oOOoooOOoo = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                oOooooOooo.this.f3862O000oO000o.mo12406oOooOoOooO(this.f3866oOOoooOOoo);
            }
        }

        public oOooooOooo(String str, oOooOoOooO.InterfaceC0453oOooOoOooO interfaceC0453oOooOoOooO) {
            this.f3864oOOoooOOoo = str;
            this.f3862O000oO000o = interfaceC0453oOooOoOooO;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(this.f3864oOOoooOOoo)) {
                    return;
                }
                String strM3526oOooOoOooO = AbstractC1335oOooooOooo.m3526oOooOoOooO(this.f3864oOOoooOOoo);
                byte[] bArrM3231O000oO000o = (byte[]) oOooOoOooO.this.f3860oOooOoOooO.get(strM3526oOooOoOooO);
                if (bArrM3231O000oO000o == null && (bArrM3231O000oO000o = oOooOoOooO.m3231O000oO000o(this.f3864oOOoooOOoo)) != null) {
                    oOooOoOooO.this.f3860oOooOoOooO.put(strM3526oOooOoOooO, bArrM3231O000oO000o);
                }
                if (bArrM3231O000oO000o == null) {
                    return;
                }
                oOooOoOooO.this.f3861oOooooOooo.post(new RunnableC0047oOooOoOooO(new BitmapDrawable(Resources.getSystem(), BitmapFactory.decodeByteArray(bArrM3231O000oO000o, 0, bArrM3231O000oO000o.length))));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static byte[] m3231O000oO000o(String str) throws Throwable {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, ":/-![].,%?&=")).openConnection();
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (httpURLConnection.getResponseCode() != 200) {
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        inputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    @Override // p135OoOOOoOO.InterfaceC1274oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo3235oOooOoOooO(String str, oOooOoOooO.InterfaceC0453oOooOoOooO interfaceC0453oOooOoOooO) {
        oOoOoOoO.m3524oOooooOooo(new oOooooOooo(str, interfaceC0453oOooOoOooO));
    }
}
