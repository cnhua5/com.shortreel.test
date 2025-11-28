package com.bytedance.sdk.component.rb.gff.kg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class fxn {
    public static final ImageView.ScaleType fxn = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config kg = Bitmap.Config.ARGB_4444;
    private final int bh;
    private final Bitmap.Config gff;
    private int hm;
    private int rb;

    /* renamed from: sg, reason: collision with root package name */
    private final int f20024sg;
    private final ImageView.ScaleType tw;
    private final int jq = 3840;
    private final int hie = 104857600;

    public fxn(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.gff = config;
        this.hm = i;
        this.rb = i2;
        this.tw = scaleType;
        this.bh = i3;
        this.f20024sg = i4;
        fxn(i, i2);
    }

    public static int fxn(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(i / i3, i2 / i4);
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(Math.max(i, i2) / Math.max(i5, i6), Math.min(i, i2) / Math.min(i5, i6)));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    private static int fxn(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i != 0 || i2 != 0) {
            if (scaleType != ImageView.ScaleType.FIT_XY) {
                if (i == 0) {
                    return (int) (i3 * (i2 / i4));
                }
                if (i2 == 0) {
                    return i;
                }
                double d = i4 / i3;
                if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                    double d2 = i2;
                    return ((double) i) * d < d2 ? (int) (d2 / d) : i;
                }
                double d3 = i2;
                return ((double) i) * d > d3 ? (int) (d3 / d) : i;
            }
            if (i != 0) {
                return i;
            }
        }
        return i3;
    }

    public Bitmap fxn(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.hm == 0 && this.rb == 0) {
            options.inPreferredConfig = this.gff;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iFxn = fxn(this.hm, this.rb, i, i2, this.tw);
            int iFxn2 = fxn(this.rb, this.hm, i2, i, this.tw);
            options.inJustDecodeBounds = false;
            options.inSampleSize = fxn(i, i2, iFxn, iFxn2, this.bh, this.f20024sg);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iFxn || bitmapDecodeByteArray.getHeight() > iFxn2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iFxn, iFxn2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 104857600) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    private void fxn(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.hm = 3840;
                this.rb = (i2 * 3840) / i;
                return;
            } else {
                this.hm = (i * 3840) / i2;
                this.rb = 3840;
                return;
            }
        }
        if (i > 3840) {
            this.hm = 3840;
            this.rb = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.hm = (i * 3840) / i2;
            this.rb = 3840;
        }
    }
}
