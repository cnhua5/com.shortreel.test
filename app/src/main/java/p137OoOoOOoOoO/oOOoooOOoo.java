package p137OoOoOOoOoO;

import android.util.Log;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: OoOoOƓOoOoOಢƓ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1302oOooooOooo implements InterfaceC1289O0oOOO0oOO {
        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new oOOoooOOoo();
        }
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(File file) {
        return true;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(File file, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(file), new oOooOoOooO(file));
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements com.bumptech.glide.load.data.oOOoooOOoo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final File f3981oOOoooOOoo;

        public oOooOoOooO(File file) {
            this.f3981oOOoooOOoo = file;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return EnumC1195oOooOoOooO.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            try {
                oooooooooo.mo3041oOOoooOOoo(AbstractC6162oOooOoOooO.m16141oOooOoOooO(this.f3981oOOoooOOoo));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                oooooooooo.mo3040O000oO000o(e);
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
        }
    }
}
