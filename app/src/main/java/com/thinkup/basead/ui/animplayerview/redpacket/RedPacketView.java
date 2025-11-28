package com.thinkup.basead.ui.animplayerview.redpacket;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.thinkup.core.common.ooo.o0o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes7.dex */
public class RedPacketView extends View {
    public static final String TAG = "RedPacketView";
    private static final int oo = 400;
    protected double m;
    private List<Integer> m0;
    private int mm;
    private int mn;
    private Paint mo;
    protected final List<o> n;
    private int n0;
    private int nm;
    private Bitmap nn;
    private int no;
    protected double o;
    Random o0;
    private boolean o00;
    private final Matrix om;
    private final Map<Integer, Float> on;

    public RedPacketView(Context context) {
        this(context, null);
    }

    private o m(Bitmap bitmap) {
        return new o(getContext(), bitmap, this.o, this.m, this.no);
    }

    private void o() {
        Paint paint = new Paint();
        this.mo = paint;
        paint.setFilterBitmap(true);
        this.mo.setDither(true);
        this.mo.setAntiAlias(true);
        setLayerType(2, null);
        this.o0 = new Random(System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:7:0x000f, B:10:0x002a, B:12:0x002e, B:14:0x0034, B:17:0x005a, B:18:0x0060, B:20:0x0064, B:22:0x007b, B:25:0x0083, B:27:0x0087, B:35:0x00a6, B:37:0x00da, B:39:0x00ea, B:41:0x0105, B:43:0x0109, B:44:0x0110, B:45:0x0119, B:47:0x0120, B:48:0x0126, B:50:0x0131, B:51:0x013a, B:53:0x0140, B:54:0x0145, B:30:0x008f, B:32:0x0097, B:34:0x00a0, B:55:0x0155, B:56:0x015e, B:58:0x0162, B:60:0x0168, B:61:0x016e, B:63:0x0174, B:65:0x0180, B:67:0x0188, B:69:0x0192, B:70:0x0195), top: B:76:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:7:0x000f, B:10:0x002a, B:12:0x002e, B:14:0x0034, B:17:0x005a, B:18:0x0060, B:20:0x0064, B:22:0x007b, B:25:0x0083, B:27:0x0087, B:35:0x00a6, B:37:0x00da, B:39:0x00ea, B:41:0x0105, B:43:0x0109, B:44:0x0110, B:45:0x0119, B:47:0x0120, B:48:0x0126, B:50:0x0131, B:51:0x013a, B:53:0x0140, B:54:0x0145, B:30:0x008f, B:32:0x0097, B:34:0x00a0, B:55:0x0155, B:56:0x015e, B:58:0x0162, B:60:0x0168, B:61:0x016e, B:63:0x0174, B:65:0x0180, B:67:0x0188, B:69:0x0192, B:70:0x0195), top: B:76:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initRedPacketList(android.graphics.Bitmap r13) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.animplayerview.redpacket.RedPacketView.initRedPacketList(android.graphics.Bitmap):void");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o next;
        Bitmap bitmapN;
        super.onDraw(canvas);
        Iterator<o> it = this.n.iterator();
        while (it.hasNext() && (bitmapN = (next = it.next()).n()) != null) {
            this.om.setTranslate((-next.m()) >> 1, (-next.o()) >> 1);
            this.om.postRotate(next.oo());
            this.om.postTranslate((next.m() >> 1) + next.o, (next.o() >> 1) + next.m);
            canvas.drawBitmap(bitmapN, this.om, this.mo);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.no = getMeasuredWidth();
        this.nm = getMeasuredHeight();
    }

    public void release() {
        this.o00 = false;
        try {
            Bitmap bitmap = this.nn;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.nn.recycle();
            }
            Iterator<o> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().o0();
            }
            this.n.clear();
            Map<Integer, Float> map = this.on;
            if (map != null) {
                map.clear();
            }
            List<Integer> list = this.m0;
            if (list != null) {
                list.clear();
            }
        } catch (Exception e) {
            Log.e(TAG, "release failed: " + e.getMessage());
        }
    }

    public RedPacketView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int m() {
        return o0o.o(getContext(), 5.0f);
    }

    public RedPacketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 0.15d;
        this.m = 0.2d;
        this.om = new Matrix();
        this.n = new ArrayList();
        this.on = new HashMap();
        Paint paint = new Paint();
        this.mo = paint;
        paint.setFilterBitmap(true);
        this.mo.setDither(true);
        this.mo.setAntiAlias(true);
        setLayerType(2, null);
        this.o0 = new Random(System.currentTimeMillis());
    }

    private void o(Canvas canvas) {
        o next;
        Bitmap bitmapN;
        Iterator<o> it = this.n.iterator();
        while (it.hasNext() && (bitmapN = (next = it.next()).n()) != null) {
            this.om.setTranslate((-next.m()) >> 1, (-next.o()) >> 1);
            this.om.postRotate(next.oo());
            this.om.postTranslate((next.m() >> 1) + next.o, (next.o() >> 1) + next.m);
            canvas.drawBitmap(bitmapN, this.om, this.mo);
        }
    }

    private void o(Bitmap bitmap) {
        int height = (int) (this.nm / (((this.no * this.m) * bitmap.getHeight()) / bitmap.getWidth()));
        this.n0 = height;
        this.mn = 3;
        this.mm = (height * 12) / 9;
    }

    private static int o(int i) {
        int i2 = i % 4;
        if (i2 == 0) {
            return (i / 4) * 9;
        }
        if (i2 == 1) {
            return ((i / 4) * 9) + 2;
        }
        if (i2 == 2) {
            return ((i / 4) * 9) + 4;
        }
        return i2 == 3 ? ((i / 4) * 9) + 8 : i2;
    }

    private void o(o oVar, int i) {
        Float f;
        if (oVar.m() <= 0 || oVar.o() <= 0) {
            return;
        }
        int i2 = i % 4;
        if (i2 == 0) {
            i2 = (i / 4) * 9;
        } else if (i2 == 1) {
            i2 = ((i / 4) * 9) + 2;
        } else if (i2 == 2) {
            i2 = ((i / 4) * 9) + 4;
        } else if (i2 == 3) {
            i2 = ((i / 4) * 9) + 8;
        }
        int i3 = this.mn;
        int i4 = i2 / i3;
        int i5 = i2 % i3;
        int i6 = this.no / i3;
        int i7 = this.nm / this.n0;
        int iM = oVar.m();
        int iO = oVar.o();
        oVar.o = (i5 * i6) + ((i6 - iM) >> 1);
        int iNextInt = this.o0.nextInt(21) - 10;
        int i8 = iO / 3;
        int iNextInt2 = this.o0.nextInt(i8) + i8;
        if (i4 > 0 && (f = this.on.get(Integer.valueOf(i2 - this.mn))) != null) {
            float fFloatValue = f.floatValue() + iNextInt2 + iNextInt;
            oVar.m = fFloatValue;
            if ((this.nm - fFloatValue) - m() < iO) {
                if (this.m0 == null) {
                    this.m0 = new ArrayList();
                }
                this.m0.add(Integer.valueOf(i));
            }
        }
        if (oVar.m == 0.0f) {
            oVar.m = (i4 * i7) + iNextInt2 + iNextInt;
        }
        float f2 = iO;
        if (oVar.m + f2 > this.nm) {
            oVar.m = (r3 - iO) - m();
        }
        if (oVar.m < 0.0f) {
            oVar.m = iO >> 1;
        }
        this.on.put(Integer.valueOf(i2), Float.valueOf(oVar.m + f2));
    }
}
