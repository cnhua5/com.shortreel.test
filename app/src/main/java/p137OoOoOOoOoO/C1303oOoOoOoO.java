package p137OoOoOOoOoO;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p118Oo0oOOo0oO.oOOoooOOoo;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;

/* renamed from: OoOoOƓOoOoOಢƓ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1303oOoOoOoO implements oOOoooOOoo {
    @Override // p118Oo0oOOo0oO.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2636oOooOoOooO(ByteBuffer byteBuffer, File file, O0OOoO0OOo o0OOoO0OOo) throws Throwable {
        try {
            AbstractC6162oOooOoOooO.m16137O00ooO00oo(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e);
            return false;
        }
    }
}
