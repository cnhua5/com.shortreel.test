package p238oO00ooO00o;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.drawee.drawable.DrawableParent;
import com.facebook.drawee.drawable.Rounded;
import com.facebook.drawee.drawable.RoundedNinePatchDrawable;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import p222o0oO0o0oO0.oOooOoOooO;
import p238oO00ooO00o.O000oO000o;
import p242oO0OOoO0OO.InterfaceC6486O0OooO0Ooo;
import p242oO0OOoO0OO.O0O0oO0O0o;
import p242oO0OOoO0OO.oOOoooOOoo;

/* renamed from: oO00oǏoO00oӊǏ.O00ooťO00ooӂť */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę */
    public static final Drawable f17762oOooOoOooO = new ColorDrawable(0);

    /* renamed from: O000oŠO000o͗Š */
    public static Drawable m17736O000oO000o(Drawable drawable, O000oO000o o000oO000o) {
        try {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && o000oO000o != null && o000oO000o.m17724O0OooO0Ooo() == O000oO000o.oOooOoOooO.OVERLAY_COLOR) {
                O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(drawable);
                m17742oOooooOooo(o0O0oO0O0o, o000oO000o);
                o0O0oO0O0o.m17888O0oooO0ooo(o000oO000o.m17719O000oO000o());
                return o0O0oO0O0o;
            }
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
            return drawable;
        } finally {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Drawable m17737O00ooO00oo(Drawable drawable, InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo) {
        return m17738O0O0oO0O0o(drawable, interfaceC6486O0OooO0Ooo, null);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static Drawable m17738O0O0oO0O0o(Drawable drawable, InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo, PointF pointF) {
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || interfaceC6486O0OooO0Ooo == null) {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
            return drawable;
        }
        ScaleTypeDrawable scaleTypeDrawable = new ScaleTypeDrawable(drawable, interfaceC6486O0OooO0Ooo);
        if (pointF != null) {
            scaleTypeDrawable.m7244OOOoOOOo(pointF);
        }
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
        return scaleTypeDrawable;
    }

    /* renamed from: oOOooşoOOooವş */
    public static Drawable m17739oOOoooOOoo(Drawable drawable, O000oO000o o000oO000o, Resources resources) {
        try {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && o000oO000o != null && o000oO000o.m17724O0OooO0Ooo() == O000oO000o.oOooOoOooO.BITMAP_ONLY) {
                if (drawable instanceof oOOoooOOoo) {
                    DrawableParent drawableParentM17740oOoOoOoO = m17740oOoOoOoO((oOOoooOOoo) drawable);
                    drawableParentM17740oOoOoOoO.mo7218O0OooO0Ooo(m17741oOooOoOooO(drawableParentM17740oOoOoOoO.mo7218O0OooO0Ooo(f17762oOooOoOooO), o000oO000o, resources));
                    return drawable;
                }
                Drawable drawableM17741oOooOoOooO = m17741oOooOoOooO(drawable, o000oO000o, resources);
                if (FrescoSystrace.m7845oOOoooOOoo()) {
                    FrescoSystrace.m7847oOooooOooo();
                }
                return drawableM17741oOooOoOooO;
            }
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
            return drawable;
        } finally {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static DrawableParent m17740oOoOoOoO(DrawableParent drawableParent) {
        while (true) {
            Object objMo7217O0OOoO0OOo = drawableParent.mo7217O0OOoO0OOo();
            if (objMo7217O0OOoO0OOo == drawableParent || !(objMo7217O0OOoO0OOo instanceof DrawableParent)) {
                break;
            }
            drawableParent = (DrawableParent) objMo7217O0OOoO0OOo;
        }
        return drawableParent;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static Drawable m17741oOooOoOooO(Drawable drawable, O000oO000o o000oO000o, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            p242oO0OOoO0OO.O000oO000o o000oO000o2 = new p242oO0OOoO0OO.O000oO000o(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), o000oO000o.m17722O0OOoO0OOo());
            m17742oOooooOooo(o000oO000o2, o000oO000o);
            return o000oO000o2;
        }
        if (drawable instanceof NinePatchDrawable) {
            RoundedNinePatchDrawable roundedNinePatchDrawable = new RoundedNinePatchDrawable((NinePatchDrawable) drawable);
            m17742oOooooOooo(roundedNinePatchDrawable, o000oO000o);
            return roundedNinePatchDrawable;
        }
        if (!(drawable instanceof ColorDrawable)) {
            oOooOoOooO.m17241O0oooO0ooo("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        p242oO0OOoO0OO.O00ooO00oo o00ooO00ooM17883O000oO000o = p242oO0OOoO0OO.O00ooO00oo.m17883O000oO000o((ColorDrawable) drawable);
        m17742oOooooOooo(o00ooO00ooM17883O000oO000o, o000oO000o);
        return o00ooO00ooM17883O000oO000o;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m17742oOooooOooo(Rounded rounded, O000oO000o o000oO000o) {
        rounded.mo7240oOooooOooo(o000oO000o.m17723O0Oo0O0Oo0());
        rounded.mo7236O0o0oO0o0o(o000oO000o.m17733oOoOoOoO());
        rounded.mo7239oOooOoOooO(o000oO000o.m17734oOooOoOooO(), o000oO000o.m17735oOooooOooo());
        rounded.mo7238oOoOoOoO(o000oO000o.m17720O00ooO00oo());
        rounded.mo7235O0o00O0o00(o000oO000o.m17725O0o00O0o00());
        rounded.mo7234O00ooO00oo(o000oO000o.m17721O0O0oO0O0o());
        rounded.mo7237oOOoooOOoo(o000oO000o.m17722O0OOoO0OOo());
    }
}
