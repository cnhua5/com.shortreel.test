package p001O000O000;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.stats.CodePackage;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.keystore.impl.Transformation;
import com.thinkup.expressad.foundation.on.o;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import p256oOO0oOO0.O000oO000o;

/* renamed from: O000ʟO000ǖʟ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C0845oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final String[] f24oOoOoOoO = {ProxyConfig.MATCH_ALL_SCHEMES, "FCM", CodePackage.GCM, ""};

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final SharedPreferences f25oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f26oOooooOooo;

    public C0845oOooooOooo(O000oO000o o000oO000o) {
        this.f25oOooOoOooO = o000oO000o.m18028O0o0OO0o0O().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f26oOooooOooo = m35oOooooOooo(o000oO000o);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m34oOoOoOoO(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m35oOooooOooo(O000oO000o o000oO000o) {
        String strM18043oOOoooOOoo = o000oO000o.m18030O0oOoO0oOo().m18043oOOoooOOoo();
        if (strM18043oOOoooOOoo != null) {
            return strM18043oOOoooOOoo;
        }
        String strM18044oOoOoOoO = o000oO000o.m18030O0oOoO0oOo().m18044oOoOoOoO();
        if (!strM18044oOoOoOoO.startsWith("1:") && !strM18044oOoOoOoO.startsWith("2:")) {
            return strM18044oOoOoOoO;
        }
        String[] strArrSplit = strM18044oOoOoOoO.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final PublicKey m36O000oO000o(String str) {
        try {
            return KeyFactory.getInstance(Transformation.ALGORITHM_RSA).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            Log.w("ContentValues", "Invalid key stored " + e);
            return null;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String m37O00ooO00oo() {
        synchronized (this.f25oOooOoOooO) {
            try {
                String strM38O0O0oO0O0o = m38O0O0oO0O0o();
                if (strM38O0O0oO0O0o != null) {
                    return strM38O0O0oO0O0o;
                }
                return m39O0OOoO0OOo();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String m38O0O0oO0O0o() {
        String string;
        synchronized (this.f25oOooOoOooO) {
            string = this.f25oOooOoOooO.getString("|S|id", null);
        }
        return string;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final String m39O0OOoO0OOo() {
        synchronized (this.f25oOooOoOooO) {
            try {
                String string = this.f25oOooOoOooO.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM36O000oO000o = m36O000oO000o(string);
                if (publicKeyM36O000oO000o == null) {
                    return null;
                }
                return m34oOoOoOoO(publicKeyM36O000oO000o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String m40O0Oo0O0Oo0() {
        synchronized (this.f25oOooOoOooO) {
            try {
                for (String str : f24oOoOoOoO) {
                    String string = this.f25oOooOoOooO.getString(m42oOooOoOooO(this.f26oOooooOooo, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m41oOOoooOOoo(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String m41oOOoooOOoo(String str) {
        try {
            return new JSONObject(str).getString(BidResponsed.KEY_TOKEN);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String m42oOooOoOooO(String str, String str2) {
        return "|T|" + str + o.moon + str2;
    }
}
