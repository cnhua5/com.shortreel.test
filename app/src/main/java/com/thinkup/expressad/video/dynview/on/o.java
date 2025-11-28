package com.thinkup.expressad.video.dynview.on;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* loaded from: classes7.dex */
public final class o extends ShapeDrawable {
    private float m;
    private boolean m0;
    private Paint mo;
    private float n;
    private int o;
    private int o0;
    private Bitmap om;
    private Bitmap on;
    private int oo;

    public interface m {
        m m(float f);

        m m(int i);

        m m(Bitmap bitmap);

        o m();

        m n(int i);

        m o();

        m o(float f);

        m o(int i);

        m o(Bitmap bitmap);
    }

    /* renamed from: com.thinkup.expressad.video.dynview.on.o$o, reason: collision with other inner class name */
    public static class C0595o implements m {
        private Bitmap m;
        private float m0;
        private float mo;
        private Bitmap n;
        private RectShape o;
        private boolean o0;
        private int om;
        private int on;
        private int oo;

        public /* synthetic */ C0595o(byte b) {
            this();
        }

        private C0595o() {
            this.om = 100;
            this.on = 10;
            this.o = new RectShape();
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m m(Bitmap bitmap) {
            this.n = bitmap;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m n(int i) {
            this.on = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m o(Bitmap bitmap) {
            this.m = bitmap;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m m(float f) {
            this.mo = f;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m o() {
            this.o0 = true;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m m(int i) {
            this.om = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m o(int i) {
            this.oo = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final o m() {
            return new o(this, (byte) 0);
        }

        @Override // com.thinkup.expressad.video.dynview.on.o.m
        public final m o(float f) {
            this.m0 = f;
            return this;
        }
    }

    public /* synthetic */ o(C0595o c0595o, byte b) {
        this(c0595o);
    }

    private void m(Canvas canvas) {
        float f = this.m / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, this.n);
        path.lineTo((f - this.o0) - this.oo, this.n);
        path.lineTo((this.o0 + f) - this.oo, 0.0f);
        if (this.m0) {
            try {
                o(canvas, path);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.om;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    o(canvas, path, this.om);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(this.o0 + f + this.oo, 0.0f);
        path2.lineTo(this.m, 0.0f);
        path2.lineTo(this.m, this.n);
        path2.lineTo((f - this.o0) + this.oo, this.n);
        if (this.m0) {
            try {
                o(canvas, path2);
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        Bitmap bitmap2 = this.on;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        try {
            o(canvas, path2, this.on);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private void o(Canvas canvas) {
        float f = this.n / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, (this.o0 + f) - this.oo);
        path.lineTo(this.m, (f - this.o0) - this.oo);
        path.lineTo(this.m, 0.0f);
        if (this.m0) {
            try {
                o(canvas, path);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.om;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    o(canvas, path, this.om);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(0.0f, this.o0 + f + this.oo);
        path2.lineTo(0.0f, this.n);
        path2.lineTo(this.m, this.n);
        path2.lineTo(this.m, (f - this.o0) + this.oo);
        if (this.m0) {
            try {
                o(canvas, path2);
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        Bitmap bitmap2 = this.on;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        try {
            o(canvas, path2, this.on);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.o == 1) {
            float f = this.n / 2.0f;
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, (this.o0 + f) - this.oo);
            path.lineTo(this.m, (f - this.o0) - this.oo);
            path.lineTo(this.m, 0.0f);
            if (this.m0) {
                try {
                    o(canvas, path);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                Bitmap bitmap = this.om;
                if (bitmap != null && !bitmap.isRecycled()) {
                    try {
                        o(canvas, path, this.om);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
            Path path2 = new Path();
            path2.moveTo(0.0f, this.o0 + f + this.oo);
            path2.lineTo(0.0f, this.n);
            path2.lineTo(this.m, this.n);
            path2.lineTo(this.m, (f - this.o0) + this.oo);
            if (this.m0) {
                try {
                    o(canvas, path2);
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            Bitmap bitmap2 = this.on;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            try {
                o(canvas, path2, this.on);
                return;
            } catch (Exception e4) {
                e4.printStackTrace();
                return;
            }
        }
        float f2 = this.m / 2.0f;
        Path path3 = new Path();
        path3.moveTo(0.0f, 0.0f);
        path3.lineTo(0.0f, this.n);
        path3.lineTo((f2 - this.o0) - this.oo, this.n);
        path3.lineTo((this.o0 + f2) - this.oo, 0.0f);
        if (this.m0) {
            try {
                o(canvas, path3);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        } else {
            Bitmap bitmap3 = this.om;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                try {
                    o(canvas, path3, this.om);
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }
        }
        Path path4 = new Path();
        path4.moveTo(this.o0 + f2 + this.oo, 0.0f);
        path4.lineTo(this.m, 0.0f);
        path4.lineTo(this.m, this.n);
        path4.lineTo((f2 - this.o0) + this.oo, this.n);
        if (this.m0) {
            try {
                o(canvas, path4);
                return;
            } catch (Exception e7) {
                e7.printStackTrace();
                return;
            }
        }
        Bitmap bitmap4 = this.on;
        if (bitmap4 == null || bitmap4.isRecycled()) {
            return;
        }
        try {
            o(canvas, path4, this.on);
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    private o(C0595o c0595o) {
        super(c0595o.o);
        this.m0 = false;
        this.om = c0595o.m;
        this.on = c0595o.n;
        this.m0 = c0595o.o0;
        this.o = c0595o.oo;
        this.o0 = c0595o.om;
        this.oo = c0595o.on;
        this.m = c0595o.m0;
        this.n = c0595o.mo;
        Paint paint = new Paint();
        this.mo = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mo.setAntiAlias(true);
    }

    private void o(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.mo.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        canvas.drawPath(path, this.mo);
    }

    private void o(Canvas canvas, Path path) {
        this.mo.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.mo);
    }

    public static C0595o o() {
        return new C0595o((byte) 0);
    }
}
