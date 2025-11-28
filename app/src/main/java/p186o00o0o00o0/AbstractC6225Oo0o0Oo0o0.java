package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: o00o0Ʃo00o0శƩ.Oo0o0ȳOo0o0ۋȳ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6225Oo0o0Oo0o0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static volatile String f16609oOooOoOooO;

    /* renamed from: o00o0Ʃo00o0శƩ.Oo0o0ȳOo0o0ۋȳ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements Callable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ C6322oooooooo f16610O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Context f16611oOOoooOOoo;

        public oOooOoOooO(Context context, C6322oooooooo c6322oooooooo) {
            this.f16611oOOoooOOoo = context;
            this.f16610O000oO000o = c6322oooooooo;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String call() {
            AdvertisingIdClient.Info advertisingIdInfo;
            if (TextUtils.isEmpty(AbstractC6225Oo0o0Oo0o0.f16609oOooOoOooO)) {
                synchronized (AbstractC6225Oo0o0Oo0o0.class) {
                    if (!TextUtils.isEmpty(AbstractC6225Oo0o0Oo0o0.f16609oOooOoOooO)) {
                        return AbstractC6225Oo0o0Oo0o0.f16609oOooOoOooO;
                    }
                    try {
                        advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f16611oOOoooOOoo);
                    } catch (Throwable th) {
                        if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                            LoggerImpl.global().error("Query Gaid failed", th, new Object[0]);
                        }
                    }
                    String id = advertisingIdInfo != null ? advertisingIdInfo.getId() : null;
                    if (TextUtils.isEmpty(id)) {
                        id = this.f16610O000oO000o.f16903O00ooO00oo.getString("google_aid", null);
                    } else if (!TextUtils.equals(this.f16610O000oO000o.f16903O00ooO00oo.getString("google_aid", null), id)) {
                        C6322oooooooo c6322oooooooo = this.f16610O000oO000o;
                        if (!TextUtils.isEmpty(id) && c6322oooooooo != null) {
                            c6322oooooooo.f16903O00ooO00oo.putString("google_aid", id);
                        }
                    }
                    AbstractC6225Oo0o0Oo0o0.f16609oOooOoOooO = id;
                }
            }
            return AbstractC6225Oo0o0Oo0o0.f16609oOooOoOooO;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16497oOooOoOooO(Context context, C6322oooooooo c6322oooooooo) {
        return (String) OO0oOOO0oO.f16512oOooOoOooO.submit(new oOooOoOooO(context, c6322oooooooo)).get(c6322oooooooo.f16918oOoOoOoO.getGaidTimeOutMilliSeconds(), TimeUnit.MILLISECONDS);
    }
}
