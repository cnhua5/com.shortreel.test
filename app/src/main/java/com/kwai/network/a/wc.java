package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class wc implements xc {
    public final boolean a;

    public static class a {
        public final int a;
        public final boolean b;

        public a() {
            this.a = 0;
            this.b = false;
        }

        public a(int i, boolean z) {
            this.a = i;
            this.b = z;
        }
    }

    public static class b {
        public final pc a;
        public final a b;

        public b(pc pcVar, a aVar) {
            this.a = pcVar;
            this.b = aVar;
        }
    }

    public wc(boolean z) {
        this.a = z;
    }

    public nb a(yc ycVar) {
        nb nbVar = new nb();
        InputStream inputStreamA = ycVar.f.a(ycVar.b, ycVar.g);
        if (inputStreamA == null) {
            jd.b("No stream for image [%s]", ycVar.a);
            return null;
        }
        try {
            ob obVar = ycVar.j;
            if (obVar != null && obVar.a(ycVar.b, inputStreamA, nbVar)) {
                f.a(inputStreamA);
                return nbVar;
            }
            b bVarA = a(inputStreamA, ycVar);
            if (inputStreamA.markSupported()) {
                try {
                    inputStreamA.reset();
                } catch (IOException unused) {
                }
            } else {
                f.a(inputStreamA);
                inputStreamA = ycVar.f.a(ycVar.b, ycVar.g);
            }
            nbVar.a = BitmapFactory.decodeStream(inputStreamA, null, a(bVarA.a, ycVar));
            f.a(inputStreamA);
            Bitmap bitmap = nbVar.a;
            if (bitmap == null) {
                jd.b("Image can't be decoded [%s]", ycVar.a);
            } else {
                a aVar = bVarA.b;
                int i = aVar.a;
                boolean z = aVar.b;
                Matrix matrix = new Matrix();
                oc ocVar = ycVar.d;
                if (ocVar == oc.EXACTLY || ocVar == oc.EXACTLY_STRETCHED) {
                    pc pcVar = new pc(bitmap.getWidth(), bitmap.getHeight(), i);
                    float fB = id.b(pcVar, ycVar.c, ycVar.e, ocVar == oc.EXACTLY_STRETCHED);
                    if (Float.compare(fB, 1.0f) != 0) {
                        matrix.setScale(fB, fB);
                        if (this.a) {
                            jd.a("Scale subsampled image (%1$s) to %2$s (scale = %3$.5f) [%4$s]", pcVar, new pc((int) (pcVar.a * fB), (int) (pcVar.b * fB)), Float.valueOf(fB), ycVar.a);
                        }
                    }
                }
                if (z) {
                    matrix.postScale(-1.0f, 1.0f);
                    if (this.a) {
                        jd.a("Flip image horizontally [%s]", ycVar.a);
                    }
                }
                if (i != 0) {
                    matrix.postRotate(i);
                    if (this.a) {
                        jd.a("Rotate image on %1$d° [%2$s]", Integer.valueOf(i), ycVar.a);
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                if (bitmapCreateBitmap != bitmap) {
                    bitmap.recycle();
                }
                nbVar.a = bitmapCreateBitmap;
            }
            return nbVar;
        } catch (Throwable th) {
            f.a(inputStreamA);
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.kwai.network.a.wc.b a(java.io.InputStream r5, com.kwai.network.a.yc r6) {
        /*
            r4 = this;
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 1
            r0.inJustDecodeBounds = r1
            r2 = 0
            android.graphics.BitmapFactory.decodeStream(r5, r2, r0)
            java.lang.String r5 = r6.b
            boolean r6 = r6.h
            if (r6 == 0) goto L55
            java.lang.String r6 = r0.outMimeType
            java.lang.String r2 = "image/jpeg"
            boolean r6 = r2.equalsIgnoreCase(r6)
            if (r6 == 0) goto L55
            com.kwai.network.a.bd$a r6 = com.kwai.network.a.bd.a.c(r5)
            com.kwai.network.a.bd$a r2 = com.kwai.network.a.bd.a.FILE
            if (r6 != r2) goto L55
            r6 = 0
            android.media.ExifInterface r3 = new android.media.ExifInterface     // Catch: java.io.IOException -> L45
            java.lang.String r2 = r2.a(r5)     // Catch: java.io.IOException -> L45
            r3.<init>(r2)     // Catch: java.io.IOException -> L45
            java.lang.String r2 = "Orientation"
            int r5 = r3.getAttributeInt(r2, r1)     // Catch: java.io.IOException -> L45
            switch(r5) {
                case 1: goto L4e;
                case 2: goto L4f;
                case 3: goto L41;
                case 4: goto L42;
                case 5: goto L3e;
                case 6: goto L3a;
                case 7: goto L3b;
                case 8: goto L38;
                default: goto L37;
            }
        L37:
            goto L4e
        L38:
            r1 = r6
            goto L3e
        L3a:
            r1 = r6
        L3b:
            r6 = 90
            goto L4f
        L3e:
            r6 = 270(0x10e, float:3.78E-43)
            goto L4f
        L41:
            r1 = r6
        L42:
            r6 = 180(0xb4, float:2.52E-43)
            goto L4f
        L45:
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r1 = "Can't read EXIF tags from file [%s]"
            com.kwai.network.a.jd.c(r1, r5)
        L4e:
            r1 = r6
        L4f:
            com.kwai.network.a.wc$a r5 = new com.kwai.network.a.wc$a
            r5.<init>(r6, r1)
            goto L5a
        L55:
            com.kwai.network.a.wc$a r5 = new com.kwai.network.a.wc$a
            r5.<init>()
        L5a:
            com.kwai.network.a.wc$b r6 = new com.kwai.network.a.wc$b
            com.kwai.network.a.pc r1 = new com.kwai.network.a.pc
            int r2 = r0.outWidth
            int r0 = r0.outHeight
            int r3 = r5.a
            r1.<init>(r2, r0, r3)
            r6.<init>(r1, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.wc.a(java.io.InputStream, com.kwai.network.a.yc):com.kwai.network.a.wc$b");
    }

    public BitmapFactory.Options a(pc pcVar, yc ycVar) {
        int iA;
        oc ocVar = ycVar.d;
        if (ocVar == oc.NONE) {
            iA = 1;
        } else if (ocVar == oc.NONE_SAFE) {
            iA = id.a(pcVar);
        } else {
            iA = id.a(pcVar, ycVar.c, ycVar.e, ocVar == oc.IN_SAMPLE_POWER_OF_2);
        }
        if (iA > 1 && this.a) {
            jd.a("Subsample original image (%1$s) to %2$s (scale = %3$d) [%4$s]", pcVar, new pc(pcVar.a / iA, pcVar.b / iA), Integer.valueOf(iA), ycVar.a);
        }
        BitmapFactory.Options options = ycVar.i;
        options.inSampleSize = iA;
        return options;
    }
}
