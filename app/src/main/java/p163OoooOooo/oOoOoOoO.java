package p163OoooOooo;

import android.util.Log;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p118Oo0oOOo0oO.O0o00O0o00;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;

/* renamed from: OoooƝOoooैƝ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO implements O0o00O0o00 {
    @Override // p118Oo0oOOo0oO.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2636oOooOoOooO(OOo0OOo0 oOo0OOo0, File file, O0OOoO0OOo o0OOoO0OOo) throws Throwable {
        try {
            AbstractC6162oOooOoOooO.m16137O00ooO00oo(((GifDrawable) oOo0OOo0.get()).m6856oOoOoOoO(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    @Override // p118Oo0oOOo0oO.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public p118Oo0oOOo0oO.oOoOoOoO mo2635oOooooOooo(O0OOoO0OOo o0OOoO0OOo) {
        return p118Oo0oOOo0oO.oOoOoOoO.SOURCE;
    }
}
