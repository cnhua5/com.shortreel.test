package p026O0o0oO0o0o;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.AbstractC2457oOooooOooo;
import java.util.HashMap;
import java.util.Map;
import p031O0oO0O0oO0.O0Oo0O0Oo0;
import p031O0oO0O0oO0.oOoOoOoO;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0o0oůO0o0oͻů.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AssetManager f392oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f394oOooOoOooO = new O0Oo0O0Oo0();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f395oOooooOooo = new HashMap();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f393oOoOoOoO = new HashMap();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f391O000oO000o = ".ttf";

    public oOooOoOooO(Drawable.Callback callback, AbstractC2457oOooooOooo abstractC2457oOooooOooo) {
        if (callback instanceof View) {
            this.f392oOOoooOOoo = ((View) callback).getContext().getAssets();
        } else {
            O000oO000o.m1626oOoOoOoO("LottieDrawable must be inside of a view for images to work.");
            this.f392oOOoooOOoo = null;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Typeface m280O000oO000o(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m282oOoOoOoO(String str) {
        this.f391O000oO000o = str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Typeface m283oOooOoOooO(oOoOoOoO oooooooo) {
        String strM546oOooOoOooO = oooooooo.m546oOooOoOooO();
        Typeface typeface = (Typeface) this.f393oOoOoOoO.get(strM546oOooOoOooO);
        if (typeface != null) {
            return typeface;
        }
        oooooooo.m545oOoOoOoO();
        oooooooo.m547oOooooOooo();
        if (oooooooo.m544oOOoooOOoo() != null) {
            return oooooooo.m544oOOoooOOoo();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f392oOOoooOOoo, "fonts/" + strM546oOooOoOooO + this.f391O000oO000o);
        this.f393oOoOoOoO.put(strM546oOooOoOooO, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Typeface m284oOooooOooo(oOoOoOoO oooooooo) {
        this.f394oOooOoOooO.m539oOooooOooo(oooooooo.m546oOooOoOooO(), oooooooo.m545oOoOoOoO());
        Typeface typeface = (Typeface) this.f395oOooooOooo.get(this.f394oOooOoOooO);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM280O000oO000o = m280O000oO000o(m283oOooOoOooO(oooooooo), oooooooo.m545oOoOoOoO());
        this.f395oOooooOooo.put(this.f394oOooOoOooO, typefaceM280O000oO000o);
        return typefaceM280O000oO000o;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m281oOOoooOOoo(AbstractC2457oOooooOooo abstractC2457oOooooOooo) {
    }
}
