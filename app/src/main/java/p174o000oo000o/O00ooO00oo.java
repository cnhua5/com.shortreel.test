package p174o000oo000o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: o000oƣo000o০ƣ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O0Oo0O0Oo0 m15982oOooOoOooO(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new C6144oOooooOooo(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new oOOoooOOoo(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
