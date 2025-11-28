package com.facebook.drawee.view;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import p238oO00ooO00o.C6474oOooOoOooO;
import p238oO00ooO00o.C6475oOooooOooo;
import p238oO00ooO00o.oOoOoOoO;

@Deprecated
/* loaded from: classes4.dex */
public class GenericDraweeView extends DraweeView<C6474oOooOoOooO> {
    public GenericDraweeView(Context context) throws Throwable {
        super(context);
        m7255O0O0oO0O0o(context, null);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m7255O0O0oO0O0o(Context context, AttributeSet attributeSet) throws Throwable {
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("GenericDraweeView#inflateHierarchy");
        }
        C6475oOooooOooo c6475oOooooOoooM17744oOOoooOOoo = oOoOoOoO.m17744oOOoooOOoo(context, attributeSet);
        setAspectRatio(c6475oOooooOoooM17744oOOoooOOoo.m17756O00ooO00oo());
        setHierarchy(c6475oOooooOoooM17744oOOoooOOoo.m17789oOooOoOooO());
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
    }

    public GenericDraweeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        m7255O0O0oO0O0o(context, attributeSet);
    }

    public GenericDraweeView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        m7255O0O0oO0O0o(context, attributeSet);
    }
}
