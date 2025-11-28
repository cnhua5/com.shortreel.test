package p040O0oooO0ooo;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.O000oO000o;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.lang.ref.WeakReference;
import p074OOOoOOOo.oOoOoOoO;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oooŷO0oooـŷ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class OOOoOOOo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static SparseArrayCompat f1061oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Interpolator f1060oOooOoOooO = new LinearInterpolator();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOoOoOoO.oOooOoOooO f1059oOoOoOoO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO(IVideoEventLogger.LOG_CALLBACK_TIME, "s", "e", "o", "i", CmcdData.STREAMING_FORMAT_HLS, TypedValues.TransitionType.S_TO, "ti");

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOoOoOoO.oOooOoOooO f1058oOOoooOOoo = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO(TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y);

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p085OOoOOOoO.C1117oOooOoOooO m854O000oO000o(com.airbnb.lottie.C2427O0OooO0Ooo r21, p074OOOoOOOo.oOoOoOoO r22, float r23, p040O0oooO0ooo.InterfaceC0992OoooOooo r24) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040O0oooO0ooo.OOOoOOOo.m854O000oO000o(com.airbnb.lottie.O0OooūO0Oooېū, OOOoźOOOoօź.oOoOŞoOoO๓Ş, float, O0oooŷO0oooـŷ.OoooƝOoooैƝ):OOoOŽOOoOࣗŽ.oOooOęoOooOၑę");
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static C1117oOooOoOooO m855O00ooO00oo(oOoOoOoO oooooooo, float f, InterfaceC0992OoooOooo interfaceC0992OoooOooo) {
        return new C1117oOooOoOooO(interfaceC0992OoooOooo.mo825oOooOoOooO(oooooooo, f));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static SparseArrayCompat m856O0O0oO0O0o() {
        if (f1061oOooooOooo == null) {
            f1061oOooooOooo = new SparseArrayCompat();
        }
        return f1061oOooooOooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m857O0OOoO0OOo(int i, WeakReference weakReference) {
        synchronized (OOOoOOOo.class) {
            f1061oOooooOooo.put(i, weakReference);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C1117oOooOoOooO m858oOOoooOOoo(C2427O0OooO0Ooo c2427O0OooO0Ooo, oOoOoOoO oooooooo, float f, InterfaceC0992OoooOooo interfaceC0992OoooOooo) {
        Interpolator interpolatorM861oOooooOooo;
        Object obj;
        oooooooo.mo1535O0Oo0O0Oo0();
        PointF pointFM846O000oO000o = null;
        Object objMo825oOooOoOooO = null;
        Object objMo825oOooOoOooO2 = null;
        PointF pointFM846O000oO000o2 = null;
        PointF pointFM846O000oO000o3 = null;
        float fMo1540OOOoOOOo = 0.0f;
        boolean z = false;
        PointF pointFM846O000oO000o4 = null;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            switch (oooooooo.mo1545OoOooOoOoo(f1059oOoOoOoO)) {
                case 0:
                    fMo1540OOOoOOOo = (float) oooooooo.mo1540OOOoOOOo();
                    break;
                case 1:
                    objMo825oOooOoOooO2 = interfaceC0992OoooOooo.mo825oOooOoOooO(oooooooo, f);
                    break;
                case 2:
                    objMo825oOooOoOooO = interfaceC0992OoooOooo.mo825oOooOoOooO(oooooooo, f);
                    break;
                case 3:
                    pointFM846O000oO000o = AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, 1.0f);
                    break;
                case 4:
                    pointFM846O000oO000o4 = AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, 1.0f);
                    break;
                case 5:
                    if (oooooooo.mo1541Oo00oOo00o() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointFM846O000oO000o2 = AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, f);
                    break;
                case 7:
                    pointFM846O000oO000o3 = AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, f);
                    break;
                default:
                    oooooooo.mo1547Ooo0OOoo0O();
                    break;
            }
        }
        oooooooo.mo1537O0o00O0o00();
        if (z) {
            interpolatorM861oOooooOooo = f1060oOooOoOooO;
            obj = objMo825oOooOoOooO2;
        } else {
            interpolatorM861oOooooOooo = (pointFM846O000oO000o == null || pointFM846O000oO000o4 == null) ? f1060oOooOoOooO : m861oOooooOooo(pointFM846O000oO000o, pointFM846O000oO000o4);
            obj = objMo825oOooOoOooO;
        }
        C1117oOooOoOooO c1117oOooOoOooO = new C1117oOooOoOooO(c2427O0OooO0Ooo, objMo825oOooOoOooO2, obj, interpolatorM861oOooooOooo, fMo1540OOOoOOOo, null);
        c1117oOooOoOooO.f2358O0oOOO0oOO = pointFM846O000oO000o2;
        c1117oOooOoOooO.f2359O0oOoO0oOo = pointFM846O000oO000o3;
        return c1117oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C1117oOooOoOooO m859oOoOoOoO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo, float f, InterfaceC0992OoooOooo interfaceC0992OoooOooo, boolean z, boolean z2) {
        return (z && z2) ? m854O000oO000o(c2427O0OooO0Ooo, oooooooo, f, interfaceC0992OoooOooo) : z ? m858oOOoooOOoo(c2427O0OooO0Ooo, oooooooo, f, interfaceC0992OoooOooo) : m855O00ooO00oo(oooooooo, f, interfaceC0992OoooOooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static WeakReference m860oOooOoOooO(int i) {
        WeakReference weakReference;
        synchronized (OOOoOOOo.class) {
            weakReference = (WeakReference) m856O0O0oO0O0o().get(i);
        }
        return weakReference;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Interpolator m861oOooooOooo(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(pointF2.x, -1.0f, 1.0f);
        float fM1668oOooooOooo = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM1668oOooooOooo;
        int iM1691O0Oo0O0Oo0 = AbstractC1103O0o0oO0o0o.m1691O0Oo0O0Oo0(pointF.x, pointF.y, pointF2.x, fM1668oOooooOooo);
        WeakReference weakReferenceM860oOooOoOooO = O000oO000o.m5935O000oO000o() ? null : m860oOooOoOooO(iM1691O0Oo0O0Oo0);
        Interpolator interpolator = weakReferenceM860oOooOoOooO != null ? (Interpolator) weakReferenceM860oOooOoOooO.get() : null;
        if (weakReferenceM860oOooOoOooO != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!O000oO000o.m5935O000oO000o()) {
            try {
                m857O0OOoO0OOo(iM1691O0Oo0O0Oo0, new WeakReference(interpolatorCreate));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorCreate;
    }
}
