package p043O0ooO0oo;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.AbstractC2434O0oooO0ooo;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.o000o000;
import com.thinkup.core.common.n0.o;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0ooŵO0ooॷŵ.O0OOoŨO0OOoચŨ */
/* loaded from: classes3.dex */
public class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę */
    public final O0O0oO0O0o f1126oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O00ooO00oo f1127oOooooOooo;

    /* renamed from: O0ooŵO0ooॷŵ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f1128oOooOoOooO;

        static {
            int[] iArr = new int[oOoOoOoO.values().length];
            f1128oOooOoOooO = iArr;
            try {
                iArr[oOoOoOoO.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1128oOooOoOooO[oOoOoOoO.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public O0OOoO0OOo(O0O0oO0O0o o0O0oO0O0o, O00ooO00oo o00ooO00oo) {
        this.f1126oOooOoOooO = o0O0oO0O0o;
        this.f1127oOooooOooo = o00ooO00oo;
    }

    /* renamed from: O000oŠO000o͗Š */
    public final o000o000 m927O000oO000o(Context context, String str, InputStream inputStream, String str2, String str3) throws NoSuchAlgorithmException {
        o000o000 o000o000VarM929O0O0oO0O0o;
        oOoOoOoO oooooooo;
        O0O0oO0O0o o0O0oO0O0o;
        if (str2 == null) {
            str2 = o.o0o;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            O000oO000o.m1627oOooOoOooO("Handling zip response.");
            oOoOoOoO oooooooo2 = oOoOoOoO.ZIP;
            o000o000VarM929O0O0oO0O0o = m929O0O0oO0O0o(context, str, inputStream, str3);
            oooooooo = oooooooo2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            O000oO000o.m1627oOooOoOooO("Handling gzip response.");
            oooooooo = oOoOoOoO.GZIP;
            o000o000VarM929O0O0oO0O0o = m930oOOoooOOoo(str, inputStream, str3);
        } else {
            O000oO000o.m1627oOooOoOooO("Received json response.");
            oooooooo = oOoOoOoO.JSON;
            o000o000VarM929O0O0oO0O0o = m928O00ooO00oo(str, inputStream, str3);
        }
        if (str3 != null && o000o000VarM929O0O0oO0O0o.m6129oOooooOooo() != null && (o0O0oO0O0o = this.f1126oOooOoOooO) != null) {
            o0O0oO0O0o.m923O00ooO00oo(str, oooooooo);
        }
        return o000o000VarM929O0O0oO0O0o;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final o000o000 m928O00ooO00oo(String str, InputStream inputStream, String str2) {
        O0O0oO0O0o o0O0oO0O0o;
        return (str2 == null || (o0O0oO0O0o = this.f1126oOooOoOooO) == null) ? AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(inputStream, null) : AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(new FileInputStream(o0O0oO0O0o.m924O0O0oO0O0o(str, inputStream, oOoOoOoO.JSON).getAbsolutePath()), str);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final o000o000 m929O0O0oO0O0o(Context context, String str, InputStream inputStream, String str2) {
        O0O0oO0O0o o0O0oO0O0o;
        return (str2 == null || (o0O0oO0O0o = this.f1126oOooOoOooO) == null) ? AbstractC2434O0oooO0ooo.m5992OoO0OoO0(context, new ZipInputStream(inputStream), null) : AbstractC2434O0oooO0ooo.m5992OoO0OoO0(context, new ZipInputStream(new FileInputStream(o0O0oO0O0o.m924O0O0oO0O0o(str, inputStream, oOoOoOoO.ZIP))), str);
    }

    /* renamed from: oOOooşoOOooವş */
    public final o000o000 m930oOOoooOOoo(String str, InputStream inputStream, String str2) {
        O0O0oO0O0o o0O0oO0O0o;
        return (str2 == null || (o0O0oO0O0o = this.f1126oOooOoOooO) == null) ? AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(new GZIPInputStream(inputStream), null) : AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(new GZIPInputStream(new FileInputStream(o0O0oO0O0o.m924O0O0oO0O0o(str, inputStream, oOoOoOoO.GZIP))), str);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public o000o000 m931oOoOoOoO(Context context, String str, String str2) {
        C2427O0OooO0Ooo c2427O0OooO0OooM932oOooOoOooO = m932oOooOoOooO(context, str, str2);
        if (c2427O0OooO0OooM932oOooOoOooO != null) {
            return new o000o000(c2427O0OooO0OooM932oOooOoOooO);
        }
        O000oO000o.m1627oOooOoOooO("Animation for " + str + " not found in cache. Fetching from network.");
        return m933oOooooOooo(context, str, str2);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final C2427O0OooO0Ooo m932oOooOoOooO(Context context, String str, String str2) {
        O0O0oO0O0o o0O0oO0O0o;
        Pair pairM926oOooOoOooO;
        o000o000 o000o000VarM5992OoO0OoO0;
        if (str2 == null || (o0O0oO0O0o = this.f1126oOooOoOooO) == null || (pairM926oOooOoOooO = o0O0oO0O0o.m926oOooOoOooO(str)) == null) {
            return null;
        }
        oOoOoOoO oooooooo = (oOoOoOoO) pairM926oOooOoOooO.first;
        InputStream inputStream = (InputStream) pairM926oOooOoOooO.second;
        int i = oOooOoOooO.f1128oOooOoOooO[oooooooo.ordinal()];
        if (i == 1) {
            o000o000VarM5992OoO0OoO0 = AbstractC2434O0oooO0ooo.m5992OoO0OoO0(context, new ZipInputStream(inputStream), str2);
        } else if (i != 2) {
            o000o000VarM5992OoO0OoO0 = AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(inputStream, str2);
        } else {
            try {
                o000o000VarM5992OoO0OoO0 = AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(new GZIPInputStream(inputStream), str2);
            } catch (IOException e) {
                o000o000VarM5992OoO0OoO0 = new o000o000((Throwable) e);
            }
        }
        if (o000o000VarM5992OoO0OoO0.m6129oOooooOooo() != null) {
            return (C2427O0OooO0Ooo) o000o000VarM5992OoO0OoO0.m6129oOooooOooo();
        }
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final o000o000 m933oOooooOooo(Context context, String str, String str2) throws IOException {
        o000o000 o000o000Var;
        O000oO000o.m1627oOooOoOooO("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                oOOoooOOoo ooooooooooMo919oOooOoOooO = this.f1127oOooooOooo.mo919oOooOoOooO(str);
                if (ooooooooooMo919oOooOoOooO.isSuccessful()) {
                    o000o000Var = m927O000oO000o(context, str, ooooooooooMo919oOooOoOooO.mo936OOoOOOoO(), ooooooooooMo919oOooOoOooO.mo935O0oooO0ooo(), str2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Completed fetch from network. Success: ");
                    sb.append(o000o000Var.m6129oOooooOooo() != null);
                    O000oO000o.m1627oOooOoOooO(sb.toString());
                } else {
                    o000o000Var = new o000o000((Throwable) new IllegalArgumentException(ooooooooooMo919oOooOoOooO.mo934O0o0OO0o0O()));
                }
                try {
                    ooooooooooMo919oOooOoOooO.close();
                    return o000o000Var;
                } catch (IOException e) {
                    O000oO000o.m1625oOOoooOOoo("LottieFetchResult close failed ", e);
                    return o000o000Var;
                }
            } catch (Exception e2) {
                o000o000 o000o000Var2 = new o000o000((Throwable) e2);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e3) {
                        O000oO000o.m1625oOOoooOOoo("LottieFetchResult close failed ", e3);
                    }
                }
                return o000o000Var2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                closeable.close();
                throw th;
            } catch (IOException e4) {
                O000oO000o.m1625oOOoooOOoo("LottieFetchResult close failed ", e4);
                throw th;
            }
        }
    }
}
