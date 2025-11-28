package p128OoO0OoO0;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.oOooOoOooO;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;

/* renamed from: OoO0ƊOoO0јƊ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final C1256oOooOoOooO f3685O00ooO00oo = new C1256oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final List f3686O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ContentResolver f3687oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f3688oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1256oOooOoOooO f3689oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo f3690oOooooOooo;

    public O000oO000o(List list, oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, ContentResolver contentResolver) {
        this(list, f3685O00ooO00oo, oooooooooo, interfaceC1233oOooooOooo, contentResolver);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InputStream m3058oOOoooOOoo(Uri uri) throws Throwable {
        String strM3061oOooooOooo = m3061oOooooOooo(uri);
        if (TextUtils.isEmpty(strM3061oOooooOooo)) {
            return null;
        }
        File fileM3072oOooooOooo = this.f3689oOooOoOooO.m3072oOooooOooo(strM3061oOooooOooo);
        if (!m3059oOoOoOoO(fileM3072oOooooOooo)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM3072oOooooOooo);
        try {
            return this.f3687oOOoooOOoo.openInputStream(uriFromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m3059oOoOoOoO(File file) {
        return this.f3689oOooOoOooO.m3071oOooOoOooO(file) && 0 < this.f3689oOooOoOooO.m3070oOoOoOoO(file);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m3060oOooOoOooO(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f3687oOOoooOOoo.openInputStream(uri);
                int iM6821oOooooOooo = oOooOoOooO.m6821oOooooOooo(this.f3686O000oO000o, inputStreamOpenInputStream, this.f3688oOoOoOoO);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iM6821oOooooOooo;
            } catch (IOException | NullPointerException e) {
                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                    Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e);
                }
                if (inputStreamOpenInputStream == null) {
                    return -1;
                }
                try {
                    inputStreamOpenInputStream.close();
                    return -1;
                } catch (IOException unused2) {
                    return -1;
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x001b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:28), block:B:11:0x001b */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m3061oOooooOooo(android.net.Uri r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            r1 = 0
            OoO0ƊOoO0јƊ.oOOooşoOOooವş r2 = r6.f3690oOooooOooo     // Catch: java.lang.Throwable -> L25 java.lang.SecurityException -> L27
            android.database.Cursor r2 = r2.mo3062oOooOoOooO(r7)     // Catch: java.lang.Throwable -> L25 java.lang.SecurityException -> L27
            if (r2 == 0) goto L1f
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L1d
            if (r3 == 0) goto L1f
            r3 = 0
            java.lang.String r7 = r2.getString(r3)     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L1d
            r2.close()
            return r7
        L1a:
            r7 = move-exception
            r1 = r2
            goto L4a
        L1d:
            r3 = move-exception
            goto L29
        L1f:
            if (r2 == 0) goto L24
            r2.close()
        L24:
            return r1
        L25:
            r7 = move-exception
            goto L4a
        L27:
            r3 = move-exception
            r2 = r1
        L29:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L1a
            if (r4 == 0) goto L44
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r4.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = "Failed to query for thumbnail for Uri: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L1a
            r4.append(r7)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L1a
            android.util.Log.d(r0, r7, r3)     // Catch: java.lang.Throwable -> L1a
        L44:
            if (r2 == 0) goto L49
            r2.close()
        L49:
            return r1
        L4a:
            if (r1 == 0) goto L4f
            r1.close()
        L4f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p128OoO0OoO0.O000oO000o.m3061oOooooOooo(android.net.Uri):java.lang.String");
    }

    public O000oO000o(List list, C1256oOooOoOooO c1256oOooOoOooO, oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, ContentResolver contentResolver) {
        this.f3689oOooOoOooO = c1256oOooOoOooO;
        this.f3690oOooooOooo = oooooooooo;
        this.f3688oOoOoOoO = interfaceC1233oOooooOooo;
        this.f3687oOOoooOOoo = contentResolver;
        this.f3686O000oO000o = list;
    }
}
