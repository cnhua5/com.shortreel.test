package p238oO00ooO00o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import p242oO0OOoO0OO.InterfaceC6486O0OooO0Ooo;

/* renamed from: oO00oǏoO00oӊǏ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c6 A[PHI: r1 r2 r3
  0x01c6: PHI (r1v18 boolean) = (r1v14 boolean), (r1v20 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
  0x01c6: PHI (r2v13 boolean) = (r2v10 boolean), (r2v15 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
  0x01c6: PHI (r3v9 boolean) = (r3v6 boolean), (r3v11 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p238oO00ooO00o.C6475oOooooOooo m17743O000oO000o(p238oO00ooO00o.C6475oOooooOooo r17, android.content.Context r18, android.util.AttributeSet r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p238oO00ooO00o.oOoOoOoO.m17743O000oO000o(oO00oǏoO00oӊǏ.oOoooĚoOoooюĚ, android.content.Context, android.util.AttributeSet):oO00oǏoO00oӊǏ.oOoooĚoOoooюĚ");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C6475oOooooOooo m17744oOOoooOOoo(Context context, AttributeSet attributeSet) throws Throwable {
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        C6475oOooooOooo c6475oOooooOoooM17743O000oO000o = m17743O000oO000o(new C6475oOooooOooo(context.getResources()), context, attributeSet);
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
        return c6475oOooooOoooM17743O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC6486O0OooO0Ooo m17745oOoOoOoO(TypedArray typedArray, int i) {
        switch (typedArray.getInt(i, -2)) {
            case -1:
                return null;
            case 0:
                return InterfaceC6486O0OooO0Ooo.f17968oOooOoOooO;
            case 1:
                return InterfaceC6486O0OooO0Ooo.f17966oOOoooOOoo;
            case 2:
                return InterfaceC6486O0OooO0Ooo.f17959O000oO000o;
            case 3:
                return InterfaceC6486O0OooO0Ooo.f17960O00ooO00oo;
            case 4:
                return InterfaceC6486O0OooO0Ooo.f17961O0O0oO0O0o;
            case 5:
                return InterfaceC6486O0OooO0Ooo.f17962O0OOoO0OOo;
            case 6:
                return InterfaceC6486O0OooO0Ooo.f17963O0Oo0O0Oo0;
            case 7:
                return InterfaceC6486O0OooO0Ooo.f17964O0OooO0Ooo;
            case 8:
                return InterfaceC6486O0OooO0Ooo.f17965O0o00O0o00;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Drawable m17746oOooOoOooO(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O000oO000o m17747oOooooOooo(C6475oOooooOooo c6475oOooooOooo) {
        if (c6475oOooooOooo.m17768O0oooO0ooo() == null) {
            c6475oOooooOooo.m17785Ooo00Ooo00(new O000oO000o());
        }
        return c6475oOooooOooo.m17768O0oooO0ooo();
    }
}
