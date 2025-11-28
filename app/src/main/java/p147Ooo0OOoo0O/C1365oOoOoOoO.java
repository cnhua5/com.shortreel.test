package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import p118Oo0oOOo0oO.O0O0oO0O0o;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p118Oo0oOOo0oO.O0o00O0o00;
import p118Oo0oOOo0oO.oOoOoOoO;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;

/* renamed from: Ooo0OƗOoo0OઘƗ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1365oOoOoOoO implements O0o00O0o00 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4343oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final O0O0oO0O0o f4342oOooooOooo = O0O0oO0O0o.m2621O00ooO00oo("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final O0O0oO0O0o f4341oOoOoOoO = O0O0oO0O0o.m2620O000oO000o("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    public C1365oOoOoOoO(InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f4343oOooOoOooO = interfaceC1233oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Bitmap.CompressFormat m3672oOOoooOOoo(Bitmap bitmap, O0OOoO0OOo o0OOoO0OOo) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) o0OOoO0OOo.m2631oOoOoOoO(f4341oOoOoOoO);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #4 {all -> 0x0056, blocks: (B:3:0x0021, B:16:0x0052, B:32:0x0070, B:34:0x0076, B:38:0x00c2, B:39:0x00c5, B:29:0x006b), top: B:49:0x0021 }] */
    @Override // p118Oo0oOOo0oO.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo2636oOooOoOooO(p127OoO0oOoO0o.OOo0OOo0 r8, java.io.File r9, p118Oo0oOOo0oO.O0OOoO0OOo r10) {
        /*
            r7 = this;
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r8 = r8.get()
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            android.graphics.Bitmap$CompressFormat r1 = r7.m3672oOOoooOOoo(r8, r10)
            int r2 = r8.getWidth()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r8.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "encode: [%dx%d] %s"
            p181o00Ooo00Oo.AbstractC6166oOooooOooo.m16159oOOoooOOoo(r4, r2, r3, r1)
            long r2 = p180o00OOo00OO.O00ooO00oo.m16089oOooooOooo()     // Catch: java.lang.Throwable -> L56
            Oo0oOƆOo0oOࡂƆ.O0O0oŦO0O0oࢼŦ r4 = p147Ooo0OOoo0O.C1365oOoOoOoO.f4342oOooooOooo     // Catch: java.lang.Throwable -> L56
            java.lang.Object r4 = r10.m2631oOoOoOoO(r4)     // Catch: java.lang.Throwable -> L56
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L56
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L56
            r5 = 0
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            OoO0OƌOoO0Oҏƌ.oOoooĚoOoooюĚ r9 = r7.f4343oOooOoOooO     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            if (r9 == 0) goto L4b
            com.bumptech.glide.load.data.oOoOŞoOoO๓Ş r9 = new com.bumptech.glide.load.data.oOoOŞoOoO๓Ş     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            OoO0OƌOoO0Oҏƌ.oOoooĚoOoooюĚ r5 = r7.f4343oOooOoOooO     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            r9.<init>(r6, r5)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            r5 = r9
            goto L4c
        L44:
            r8 = move-exception
            r5 = r6
            goto Lc0
        L48:
            r9 = move-exception
            r5 = r6
            goto L5d
        L4b:
            r5 = r6
        L4c:
            r8.compress(r1, r4, r5)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            r5.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            r5.close()     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L58
            goto L58
        L56:
            r8 = move-exception
            goto Lc6
        L58:
            r9 = 1
            goto L6f
        L5a:
            r8 = move-exception
            goto Lc0
        L5c:
            r9 = move-exception
        L5d:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L69
            java.lang.String r4 = "Failed to encode Bitmap"
            android.util.Log.d(r0, r4, r9)     // Catch: java.lang.Throwable -> L5a
        L69:
            if (r5 == 0) goto L6e
            r5.close()     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L6e
        L6e:
            r9 = 0
        L6f:
            r4 = 2
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L56
            if (r4 == 0) goto Lbc
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L56
            r4.<init>()     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = "Compressed with type: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L56
            r4.append(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.String r1 = " of size "
            r4.append(r1)     // Catch: java.lang.Throwable -> L56
            int r1 = p180o00OOo00OO.O0o00O0o00.m16109O0OOoO0OOo(r8)     // Catch: java.lang.Throwable -> L56
            r4.append(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.String r1 = " in "
            r4.append(r1)     // Catch: java.lang.Throwable -> L56
            double r1 = p180o00OOo00OO.O00ooO00oo.m16088oOooOoOooO(r2)     // Catch: java.lang.Throwable -> L56
            r4.append(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.String r1 = ", options format: "
            r4.append(r1)     // Catch: java.lang.Throwable -> L56
            Oo0oOƆOo0oOࡂƆ.O0O0oŦO0O0oࢼŦ r1 = p147Ooo0OOoo0O.C1365oOoOoOoO.f4341oOoOoOoO     // Catch: java.lang.Throwable -> L56
            java.lang.Object r10 = r10.m2631oOoOoOoO(r1)     // Catch: java.lang.Throwable -> L56
            r4.append(r10)     // Catch: java.lang.Throwable -> L56
            java.lang.String r10 = ", hasAlpha: "
            r4.append(r10)     // Catch: java.lang.Throwable -> L56
            boolean r8 = r8.hasAlpha()     // Catch: java.lang.Throwable -> L56
            r4.append(r8)     // Catch: java.lang.Throwable -> L56
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Throwable -> L56
            android.util.Log.v(r0, r8)     // Catch: java.lang.Throwable -> L56
        Lbc:
            p181o00Ooo00Oo.AbstractC6166oOooooOooo.m16157O000oO000o()
            return r9
        Lc0:
            if (r5 == 0) goto Lc5
            r5.close()     // Catch: java.lang.Throwable -> L56 java.io.IOException -> Lc5
        Lc5:
            throw r8     // Catch: java.lang.Throwable -> L56
        Lc6:
            p181o00Ooo00Oo.AbstractC6166oOooooOooo.m16157O000oO000o()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p147Ooo0OOoo0O.C1365oOoOoOoO.mo2636oOooOoOooO(OoO0oƋOoO0oǯƋ.OOo0ŻOOo0૭Ż, java.io.File, Oo0oOƆOo0oOࡂƆ.O0OOoŨO0OOoચŨ):boolean");
    }

    @Override // p118Oo0oOOo0oO.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public oOoOoOoO mo2635oOooooOooo(O0OOoO0OOo o0OOoO0OOo) {
        return oOoOoOoO.TRANSFORMED;
    }
}
