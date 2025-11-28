package p081OOo0OOo0;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.graphics.PaintCompat;

/* renamed from: OOo0ŻOOo0૭Ż.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes3.dex */
public class C1101O0o0OO0o0O {

    /* renamed from: OoO0ƊOoO0јƊ */
    public static final Matrix f2178OoO0OoO0 = new Matrix();

    /* renamed from: O000oŠO000o͗Š */
    public RectF f2179O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public Rect f2180O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public RectF f2181O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public RectF f2182O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Rect f2183O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public RectF f2184O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public Paint f2185O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Bitmap f2186O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public Canvas f2187O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public Rect f2188O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public p019O0Oo0O0Oo0.oOooOoOooO f2189O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public Matrix f2190O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public float[] f2191O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public Bitmap f2192O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public Bitmap f2193O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public Canvas f2194OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public Canvas f2195OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public p019O0Oo0O0Oo0.oOooOoOooO f2196OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public BlurMaskFilter f2197Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public float f2198Oo0OOOo0OO = 0.0f;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public RenderNode f2199Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public RenderNode f2200Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public C1107oOooooOooo f2201Oo0oOOo0oO;

    /* renamed from: oOOooşoOOooವş */
    public RectF f2202oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public EnumC1102oOooooOooo f2203oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public Canvas f2204oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public oOooOoOooO f2205oOooooOooo;

    /* renamed from: OOo0ŻOOo0૭Ż.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę */
    public static class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş */
        public C1107oOooooOooo f2206oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public ColorFilter f2207oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public int f2208oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public BlendModeCompat f2209oOooooOooo;

        public oOooOoOooO() {
            m1681O00ooO00oo();
        }

        /* renamed from: O000oŠO000o͗Š */
        public boolean m1680O000oO000o() {
            return this.f2208oOooOoOooO < 255;
        }

        /* renamed from: O00ooťO00ooӂť */
        public void m1681O00ooO00oo() {
            this.f2208oOooOoOooO = 255;
            this.f2209oOooooOooo = null;
            this.f2207oOoOoOoO = null;
            this.f2206oOOoooOOoo = null;
        }

        /* renamed from: oOOooşoOOooವş */
        public boolean m1682oOOoooOOoo() {
            return (m1680O000oO000o() || m1684oOooOoOooO() || m1683oOoOoOoO() || m1685oOooooOooo()) ? false : true;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean m1683oOoOoOoO() {
            return this.f2206oOOoooOOoo != null;
        }

        /* renamed from: oOooOęoOooOၑę */
        public boolean m1684oOooOoOooO() {
            BlendModeCompat blendModeCompat = this.f2209oOooooOooo;
            return (blendModeCompat == null || blendModeCompat == BlendModeCompat.SRC_OVER) ? false : true;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public boolean m1685oOooooOooo() {
            return this.f2207oOoOoOoO != null;
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ */
    public enum EnumC1102oOooooOooo {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    /* renamed from: O000oŠO000o͗Š */
    public void m1670O000oO000o() {
        if (this.f2204oOooOoOooO == null || this.f2205oOooooOooo == null || this.f2191O0oo0O0oo0 == null || this.f2202oOOoooOOoo == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int iOrdinal = this.f2203oOoOoOoO.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            this.f2204oOooOoOooO.restore();
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (this.f2199Oo0OoOo0Oo == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f2204oOooOoOooO.save();
                Canvas canvas = this.f2204oOooOoOooO;
                float[] fArr = this.f2191O0oo0O0oo0;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f2199Oo0OoOo0Oo.endRecording();
                if (this.f2205oOooooOooo.m1683oOoOoOoO()) {
                    m1674O0Oo0O0Oo0(this.f2204oOooOoOooO, this.f2205oOooooOooo.f2206oOOoooOOoo);
                }
                this.f2204oOooOoOooO.drawRenderNode(this.f2199Oo0OoOo0Oo);
                this.f2204oOooOoOooO.restore();
            }
        } else {
            if (this.f2186O0o0OO0o0O == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f2205oOooooOooo.m1683oOoOoOoO()) {
                m1673O0OOoO0OOo(this.f2204oOooOoOooO, this.f2205oOooooOooo.f2206oOOoooOOoo);
            }
            if (this.f2188O0oO0O0oO0 == null) {
                this.f2188O0oO0O0oO0 = new Rect();
            }
            this.f2188O0oO0O0oO0.set(0, 0, (int) (this.f2202oOOoooOOoo.width() * this.f2191O0oo0O0oo0[0]), (int) (this.f2202oOOoooOOoo.height() * this.f2191O0oo0O0oo0[4]));
            this.f2204oOooOoOooO.drawBitmap(this.f2186O0o0OO0o0O, this.f2188O0oO0O0oO0, this.f2202oOOoooOOoo, this.f2185O0o00O0o00);
        }
        this.f2204oOooOoOooO = null;
    }

    /* renamed from: O00ooťO00ooӂť */
    public boolean m1671O00ooO00oo() {
        return this.f2203oOoOoOoO == EnumC1102oOooooOooo.RENDER_NODE;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean m1672O0O0oO0O0o(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m1673O0OOoO0OOo(Canvas canvas, C1107oOooooOooo c1107oOooooOooo) {
        p019O0Oo0O0Oo0.oOooOoOooO oooooooooo;
        RectF rectF = this.f2202oOOoooOOoo;
        if (rectF == null || this.f2186O0o0OO0o0O == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFM1679oOooooOooo = m1679oOooooOooo(rectF, c1107oOooooOooo);
        if (this.f2180O00ooO00oo == null) {
            this.f2180O00ooO00oo = new Rect();
        }
        this.f2180O00ooO00oo.set((int) Math.floor(rectFM1679oOooooOooo.left), (int) Math.floor(rectFM1679oOooooOooo.top), (int) Math.ceil(rectFM1679oOooooOooo.right), (int) Math.ceil(rectFM1679oOooooOooo.bottom));
        float[] fArr = this.f2191O0oo0O0oo0;
        float f = fArr != null ? fArr[0] : 1.0f;
        float f2 = fArr != null ? fArr[4] : 1.0f;
        if (this.f2182O0OOoO0OOo == null) {
            this.f2182O0OOoO0OOo = new RectF();
        }
        this.f2182O0OOoO0OOo.set(rectFM1679oOooooOooo.left * f, rectFM1679oOooooOooo.top * f2, rectFM1679oOooooOooo.right * f, rectFM1679oOooooOooo.bottom * f2);
        if (this.f2183O0Oo0O0Oo0 == null) {
            this.f2183O0Oo0O0Oo0 = new Rect();
        }
        this.f2183O0Oo0O0Oo0.set(0, 0, Math.round(this.f2182O0OOoO0OOo.width()), Math.round(this.f2182O0OOoO0OOo.height()));
        if (m1672O0O0oO0O0o(this.f2193O0ooO0oo, this.f2182O0OOoO0OOo)) {
            Bitmap bitmap = this.f2193O0ooO0oo;
            if (bitmap != null) {
                m1676oOOoooOOoo(bitmap);
            }
            Bitmap bitmap2 = this.f2192O0oooO0ooo;
            if (bitmap2 != null) {
                m1676oOOoooOOoo(bitmap2);
            }
            this.f2193O0ooO0oo = m1678oOooOoOooO(this.f2182O0OOoO0OOo, Bitmap.Config.ARGB_8888);
            this.f2192O0oooO0ooo = m1678oOooOoOooO(this.f2182O0OOoO0OOo, Bitmap.Config.ALPHA_8);
            this.f2194OOOoOOOo = new Canvas(this.f2193O0ooO0oo);
            this.f2195OOo0OOo0 = new Canvas(this.f2192O0oooO0ooo);
        } else {
            Canvas canvas2 = this.f2194OOOoOOOo;
            if (canvas2 == null || this.f2195OOo0OOo0 == null || (oooooooooo = this.f2189O0oOOO0oOO) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f2183O0Oo0O0Oo0, oooooooooo);
            this.f2195OOo0OOo0.drawRect(this.f2183O0Oo0O0Oo0, this.f2189O0oOOO0oOO);
        }
        if (this.f2192O0oooO0ooo == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f2196OOoOOOoO == null) {
            this.f2196OOoOOOoO = new p019O0Oo0O0Oo0.oOooOoOooO(1);
        }
        RectF rectF2 = this.f2202oOOoooOOoo;
        this.f2195OOo0OOo0.drawBitmap(this.f2186O0o0OO0o0O, Math.round((rectF2.left - rectFM1679oOooooOooo.left) * f), Math.round((rectF2.top - rectFM1679oOooooOooo.top) * f2), (Paint) null);
        if (this.f2197Oo00oOo00o == null || this.f2198Oo0OOOo0OO != c1107oOooooOooo.m1723O0OOoO0OOo()) {
            float fM1723O0OOoO0OOo = (c1107oOooooOooo.m1723O0OOoO0OOo() * (f + f2)) / 2.0f;
            if (fM1723O0OOoO0OOo > 0.0f) {
                this.f2197Oo00oOo00o = new BlurMaskFilter(fM1723O0OOoO0OOo, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f2197Oo00oOo00o = null;
            }
            this.f2198Oo0OOOo0OO = c1107oOooooOooo.m1723O0OOoO0OOo();
        }
        this.f2196OOoOOOoO.setColor(c1107oOooooOooo.m1720O000oO000o());
        if (c1107oOooooOooo.m1723O0OOoO0OOo() > 0.0f) {
            this.f2196OOoOOOoO.setMaskFilter(this.f2197Oo00oOo00o);
        } else {
            this.f2196OOoOOOoO.setMaskFilter(null);
        }
        this.f2196OOoOOOoO.setFilterBitmap(true);
        this.f2194OOOoOOOo.drawBitmap(this.f2192O0oooO0ooo, Math.round(c1107oOooooOooo.m1721O00ooO00oo() * f), Math.round(c1107oOooooOooo.m1722O0O0oO0O0o() * f2), this.f2196OOoOOOoO);
        canvas.drawBitmap(this.f2193O0ooO0oo, this.f2183O0Oo0O0Oo0, this.f2180O00ooO00oo, this.f2185O0o00O0o00);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final void m1674O0Oo0O0Oo0(Canvas canvas, C1107oOooooOooo c1107oOooooOooo) {
        if (this.f2199Oo0OoOo0Oo == null || this.f2200Oo0o0Oo0o0 == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f2191O0oo0O0oo0;
        float f = fArr != null ? fArr[0] : 1.0f;
        float f2 = fArr != null ? fArr[4] : 1.0f;
        C1107oOooooOooo c1107oOooooOooo2 = this.f2201Oo0oOOo0oO;
        if (c1107oOooooOooo2 == null || !c1107oOooooOooo.m1725O0OooO0Ooo(c1107oOooooOooo2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c1107oOooooOooo.m1720O000oO000o(), PorterDuff.Mode.SRC_IN));
            if (c1107oOooooOooo.m1723O0OOoO0OOo() > 0.0f) {
                float fM1723O0OOoO0OOo = (c1107oOooooOooo.m1723O0OOoO0OOo() * (f + f2)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fM1723O0OOoO0OOo, fM1723O0OOoO0OOo, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f2200Oo0o0Oo0o0.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.f2201Oo0oOOo0oO = c1107oOooooOooo;
        }
        RectF rectFM1679oOooooOooo = m1679oOooooOooo(this.f2202oOOoooOOoo, c1107oOooooOooo);
        RectF rectF = new RectF(rectFM1679oOooooOooo.left * f, rectFM1679oOooooOooo.top * f2, rectFM1679oOooooOooo.right * f, rectFM1679oOooooOooo.bottom * f2);
        this.f2200Oo0o0Oo0o0.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f2200Oo0o0Oo0o0.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (c1107oOooooOooo.m1721O00ooO00oo() * f), (-rectF.top) + (c1107oOooooOooo.m1722O0O0oO0O0o() * f2));
        recordingCanvasBeginRecording.drawRenderNode(this.f2199Oo0OoOo0Oo);
        this.f2200Oo0o0Oo0o0.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f2200Oo0o0Oo0o0);
        canvas.restore();
    }

    /* renamed from: O0OooūO0Oooېū */
    public Canvas m1675O0OooO0Ooo(Canvas canvas, RectF rectF, oOooOoOooO oooooooooo) {
        if (this.f2204oOooOoOooO != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f2191O0oo0O0oo0 == null) {
            this.f2191O0oo0O0oo0 = new float[9];
        }
        if (this.f2190O0oOoO0oOo == null) {
            this.f2190O0oOoO0oOo = new Matrix();
        }
        canvas.getMatrix(this.f2190O0oOoO0oOo);
        this.f2190O0oOoO0oOo.getValues(this.f2191O0oo0O0oo0);
        float[] fArr = this.f2191O0oo0O0oo0;
        float f = fArr[0];
        float f2 = fArr[4];
        if (this.f2184O0OooO0Ooo == null) {
            this.f2184O0OooO0Ooo = new RectF();
        }
        this.f2184O0OooO0Ooo.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
        this.f2204oOooOoOooO = canvas;
        this.f2205oOooooOooo = oooooooooo;
        this.f2203oOoOoOoO = m1677oOoOoOoO(canvas, oooooooooo);
        if (this.f2202oOOoooOOoo == null) {
            this.f2202oOOoooOOoo = new RectF();
        }
        this.f2202oOOoooOOoo.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f2185O0o00O0o00 == null) {
            this.f2185O0o00O0o00 = new p019O0Oo0O0Oo0.oOooOoOooO();
        }
        this.f2185O0o00O0o00.reset();
        int iOrdinal = this.f2203oOoOoOoO.ordinal();
        if (iOrdinal == 0) {
            canvas.save();
            return canvas;
        }
        if (iOrdinal == 1) {
            this.f2185O0o00O0o00.setAlpha(oooooooooo.f2208oOooOoOooO);
            this.f2185O0o00O0o00.setColorFilter(oooooooooo.f2207oOoOoOoO);
            if (oooooooooo.m1684oOooOoOooO()) {
                PaintCompat.setBlendMode(this.f2185O0o00O0o00, oooooooooo.f2209oOooooOooo);
            }
            AbstractC1103O0o0oO0o0o.m1696O0oO0O0oO0(canvas, rectF, this.f2185O0o00O0o00);
            return canvas;
        }
        if (iOrdinal == 2) {
            if (this.f2189O0oOOO0oOO == null) {
                p019O0Oo0O0Oo0.oOooOoOooO oooooooooo2 = new p019O0Oo0O0Oo0.oOooOoOooO();
                this.f2189O0oOOO0oOO = oooooooooo2;
                oooooooooo2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m1672O0O0oO0O0o(this.f2186O0o0OO0o0O, this.f2184O0OooO0Ooo)) {
                Bitmap bitmap = this.f2186O0o0OO0o0O;
                if (bitmap != null) {
                    m1676oOOoooOOoo(bitmap);
                }
                this.f2186O0o0OO0o0O = m1678oOooOoOooO(this.f2184O0OooO0Ooo, Bitmap.Config.ARGB_8888);
                this.f2187O0o0oO0o0o = new Canvas(this.f2186O0o0OO0o0O);
            } else {
                Canvas canvas2 = this.f2187O0o0oO0o0o;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(f2178OoO0OoO0);
                this.f2187O0o0oO0o0o.drawRect(-1.0f, -1.0f, this.f2184O0OooO0Ooo.width() + 1.0f, this.f2184O0OooO0Ooo.height() + 1.0f, this.f2189O0oOOO0oOO);
            }
            PaintCompat.setBlendMode(this.f2185O0o00O0o00, oooooooooo.f2209oOooooOooo);
            this.f2185O0o00O0o00.setColorFilter(oooooooooo.f2207oOoOoOoO);
            this.f2185O0o00O0o00.setAlpha(oooooooooo.f2208oOooOoOooO);
            Canvas canvas3 = this.f2187O0o0oO0o0o;
            canvas3.scale(f, f2);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iOrdinal != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f2199Oo0OoOo0Oo == null) {
            this.f2199Oo0OoOo0Oo = O0o00O0o00.m1669oOooOoOooO("OffscreenLayer.main");
        }
        if (oooooooooo.m1683oOoOoOoO() && this.f2200Oo0o0Oo0o0 == null) {
            this.f2200Oo0o0Oo0o0 = O0o00O0o00.m1669oOooOoOooO("OffscreenLayer.shadow");
            this.f2201Oo0oOOo0oO = null;
        }
        if (oooooooooo.m1684oOooOoOooO() || oooooooooo.m1685oOooooOooo()) {
            if (this.f2185O0o00O0o00 == null) {
                this.f2185O0o00O0o00 = new p019O0Oo0O0Oo0.oOooOoOooO();
            }
            this.f2185O0o00O0o00.reset();
            PaintCompat.setBlendMode(this.f2185O0o00O0o00, oooooooooo.f2209oOooooOooo);
            this.f2185O0o00O0o00.setColorFilter(oooooooooo.f2207oOoOoOoO);
            this.f2199Oo0OoOo0Oo.setUseCompositingLayer(true, this.f2185O0o00O0o00);
            if (oooooooooo.m1683oOoOoOoO()) {
                RenderNode renderNode = this.f2200Oo0o0Oo0o0;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f2185O0o00O0o00);
            }
        }
        this.f2199Oo0OoOo0Oo.setAlpha(oooooooooo.f2208oOooOoOooO / 255.0f);
        if (oooooooooo.m1683oOoOoOoO()) {
            RenderNode renderNode2 = this.f2200Oo0o0Oo0o0;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(oooooooooo.f2208oOooOoOooO / 255.0f);
        }
        this.f2199Oo0OoOo0Oo.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f2199Oo0OoOo0Oo;
        RectF rectF2 = this.f2184O0OooO0Ooo;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f2199Oo0OoOo0Oo.beginRecording((int) this.f2184O0OooO0Ooo.width(), (int) this.f2184O0OooO0Ooo.height());
        recordingCanvasBeginRecording.setMatrix(f2178OoO0OoO0);
        recordingCanvasBeginRecording.scale(f, f2);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }

    /* renamed from: oOOooşoOOooವş */
    public final void m1676oOOoooOOoo(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final EnumC1102oOooooOooo m1677oOoOoOoO(Canvas canvas, oOooOoOooO oooooooooo) {
        if (oooooooooo.m1682oOOoooOOoo()) {
            return EnumC1102oOooooOooo.DIRECT;
        }
        if (!oooooooooo.m1683oOoOoOoO()) {
            return EnumC1102oOooooOooo.SAVE_LAYER;
        }
        int i = Build.VERSION.SDK_INT;
        return (i < 29 || !canvas.isHardwareAccelerated()) ? EnumC1102oOooooOooo.BITMAP : i <= 31 ? EnumC1102oOooooOooo.BITMAP : EnumC1102oOooooOooo.RENDER_NODE;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final Bitmap m1678oOooOoOooO(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(rectF.width() * 1.05d), 1), Math.max((int) Math.ceil(rectF.height() * 1.05d), 1), config);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final RectF m1679oOooooOooo(RectF rectF, C1107oOooooOooo c1107oOooooOooo) {
        if (this.f2179O000oO000o == null) {
            this.f2179O000oO000o = new RectF();
        }
        if (this.f2181O0O0oO0O0o == null) {
            this.f2181O0O0oO0O0o = new RectF();
        }
        this.f2179O000oO000o.set(rectF);
        this.f2179O000oO000o.offsetTo(rectF.left + c1107oOooooOooo.m1721O00ooO00oo(), rectF.top + c1107oOooooOooo.m1722O0O0oO0O0o());
        this.f2179O000oO000o.inset(-c1107oOooooOooo.m1723O0OOoO0OOo(), -c1107oOooooOooo.m1723O0OOoO0OOo());
        this.f2181O0O0oO0O0o.set(rectF);
        this.f2179O000oO000o.union(this.f2181O0O0oO0O0o);
        return this.f2179O000oO000o;
    }
}
