package com.bytedance.sdk.component.rb.hm.gff.kg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes3.dex */
public class kg {
    public static final ImageView.ScaleType fxn = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config kg = Bitmap.Config.ARGB_4444;
    private final int bh;
    private final Bitmap.Config gff;
    private int hm;
    private int rb;

    /* renamed from: sg, reason: collision with root package name */
    private final int f20032sg;
    private final ImageView.ScaleType tw;
    private final int jq = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
    private final int hie = AVLogger.LEVEL_LOG_FATAL;

    public kg(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.gff = config;
        this.hm = i;
        this.rb = i2;
        this.tw = scaleType;
        this.bh = i3;
        this.f20032sg = i4;
        fxn(i, i2);
    }

    private static int fxn(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (i3 * (i2 / i4));
        }
        if (i2 == 0) {
            return i;
        }
        double d = i4 / i3;
        double d2 = i2;
        return ((double) i) * d > d2 ? (int) (d2 / d) : i;
    }

    public static int fxn(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(i / i3, i2 / i4);
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(Math.max(i, i2) / Math.max(i5, i6), Math.min(i, i2) / Math.min(i5, i6)));
        }
        return Integer.highestOneBit((int) dMin);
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
            int iFxn = fxn(this.hm, this.rb, i, i2);
            int iFxn2 = fxn(this.rb, this.hm, i2, i);
            options.inJustDecodeBounds = false;
            options.inSampleSize = fxn(i, i2, iFxn, iFxn2, this.bh, this.f20032sg);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iFxn || bitmapDecodeByteArray.getHeight() > iFxn2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iFxn, iFxn2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 83886080) {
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
        if (i > 1280 && i2 > 1280) {
            if (i > i2) {
                this.hm = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
                this.rb = (i2 * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i;
                return;
            } else {
                this.hm = (i * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i2;
                this.rb = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
                return;
            }
        }
        if (i > 1280) {
            this.hm = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
            this.rb = (i2 * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i;
        } else if (i2 > 1280) {
            this.hm = (i * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i2;
            this.rb = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
        }
    }
}
