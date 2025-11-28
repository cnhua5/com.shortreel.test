package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import com.airbnb.lottie.O0ooO0oo;
import com.facebook.drawee.R$styleable;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.InterfaceC6390O0o0OO0o0O;
import p230o0ooOo0ooO.oOoOoOoO;
import p237oO00OoO00O.oOooOoOooO;

@Deprecated
/* loaded from: classes4.dex */
public class SimpleDraweeView extends GenericDraweeView {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static InterfaceC6390O0o0OO0o0O f8587O0o00O0o00;

    public SimpleDraweeView(Context context) {
        super(context);
        m7256O0OOoO0OOo(context, null);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m7256O0OOoO0OOo(Context context, AttributeSet attributeSet) {
        int resourceId;
        try {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("SimpleDraweeView#init");
            }
            if (isInEditMode()) {
                getTopLevelDrawable().setVisible(true, false);
                getTopLevelDrawable().invalidateSelf();
            } else {
                AbstractC6389O0OooO0Ooo.m17025O000oO000o(f8587O0o00O0o00, "SimpleDraweeView was not initialized!");
                O0ooO0oo.m6003oOooOoOooO(f8587O0o00O0o00.get());
            }
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SimpleDraweeView);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SimpleDraweeView_actualImageUri)) {
                        m7258O0OooO0Ooo(Uri.parse(typedArrayObtainStyledAttributes.getString(R$styleable.SimpleDraweeView_actualImageUri)), null);
                    } else if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SimpleDraweeView_actualImageResource) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SimpleDraweeView_actualImageResource, -1)) != -1) {
                        if (isInEditMode()) {
                            setImageResource(resourceId);
                        } else {
                            setActualImageResource(resourceId);
                        }
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
        } catch (Throwable th2) {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
            throw th2;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m7257O0Oo0O0Oo0(int i, Object obj) {
        m7258O0OooO0Ooo(oOoOoOoO.m17358oOooooOooo(i), obj);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m7258O0OooO0Ooo(Uri uri, Object obj) {
        throw null;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m7259O0o00O0o00(String str, Object obj) {
        m7258O0OooO0Ooo(str != null ? Uri.parse(str) : null, obj);
    }

    public oOooOoOooO getControllerBuilder() {
        return null;
    }

    public void setActualImageResource(@DrawableRes int i) {
        m7257O0Oo0O0Oo0(i, null);
    }

    public void setImageRequest(com.facebook.imagepipeline.request.oOooOoOooO oooooooooo) {
        throw null;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        m7258O0OooO0Ooo(uri, null);
    }

    public void setImageURI(String str) {
        m7259O0o00O0o00(str, null);
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7256O0OOoO0OOo(context, attributeSet);
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m7256O0OOoO0OOo(context, attributeSet);
    }
}
