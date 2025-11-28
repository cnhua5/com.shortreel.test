package com.bytedance.sdk.openadsdk.core.gff;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.jq;
import com.ss.ttvideoengine.log.VideoEventOnePlay;

/* loaded from: classes4.dex */
public abstract class gff implements View.OnClickListener, View.OnTouchListener {
    private static float fxn = 0.0f;
    private static float gff = 0.0f;
    protected static int ggo = 8;
    private static float hm;
    private static float kg;
    private static long rb;
    protected View ci;
    protected float dx = -1.0f;
    protected float ums = -1.0f;
    protected float iwp = -1.0f;
    protected float jz = -1.0f;
    protected long bx = -1;
    protected long uhw = -1;
    protected int ke = -1;
    protected int mve = VideoEventOnePlay.EXIT_CODE_BEFORE_FIRST_FRAME_MSG_NOT_REPORT;
    protected int zn = -1;
    protected boolean ax = true;
    public SparseArray<fxn> rz = new SparseArray<>();
    private int bh = 0;

    /* renamed from: sg */
    private int f20109sg = 0;

    public static class fxn {
        public int fxn;
        public double gff;
        public long hm;
        public double kg;

        public fxn(int i, double d, double d2, long j) {
            this.fxn = i;
            this.kg = d;
            this.gff = d2;
            this.hm = j;
        }
    }

    static {
        if (rmu.fxn() != null) {
            ggo = rmu.kg();
        }
        fxn = 0.0f;
        kg = 0.0f;
        gff = 0.0f;
        hm = 0.0f;
        rb = 0L;
    }

    private boolean fxn(View view, Point point) {
        int i;
        int i2;
        int i3;
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (kg.kg(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i = point.x) >= (i2 = iArr[0]) && i <= i2 + childAt.getWidth() && (i3 = point.y) >= (i4 = iArr[1]) && i3 <= i4 + childAt.getHeight();
                }
                if (fxn(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean bh() {
        return this.ax;
    }

    public abstract void fxn(View view, float f, float f2, float f3, float f4, SparseArray<fxn> sparseArray, boolean z);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (jq.fxn()) {
            fxn(view, this.dx, this.ums, this.iwp, this.jz, this.rz, this.ax);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0072  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gff.gff.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
