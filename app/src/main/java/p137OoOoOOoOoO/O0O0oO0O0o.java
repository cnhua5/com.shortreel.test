package p137OoOoOOoOoO;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f3899oOooOoOooO;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$O000oŠO000o͗Š, reason: invalid class name */
    public static class O000oO000o extends C1280oOooOoOooO {

        /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements oOOoooOOoo {
            @Override // p137OoOoOOoOoO.O0O0oO0O0o.oOOoooOOoo
            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InputStream mo3269oOoOoOoO(File file) {
                return new FileInputStream(file);
            }

            @Override // p137OoOoOOoOoO.O0O0oO0O0o.oOOoooOOoo
            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo3271oOooooOooo(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p137OoOoOOoOoO.O0O0oO0O0o.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public Class mo3270oOooOoOooO() {
                return InputStream.class;
            }
        }

        public O000oO000o() {
            super(new oOooOoOooO());
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        /* renamed from: oOoOŞoOoO๓Ş */
        Object mo3269oOoOoOoO(File file);

        /* renamed from: oOooOęoOooOၑę */
        Class mo3270oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        void mo3271oOooooOooo(Object obj);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static class C1280oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOOoooOOoo f3903oOooOoOooO;

        public C1280oOooOoOooO(oOOoooOOoo oooooooooo) {
            this.f3903oOooOoOooO = oooooooooo;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public final InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new O0O0oO0O0o(this.f3903oOooOoOooO);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1281oOooooOooo extends C1280oOooOoOooO {

        /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements oOOoooOOoo {
            @Override // p137OoOoOOoOoO.O0O0oO0O0o.oOOoooOOoo
            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo3269oOoOoOoO(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // p137OoOoOOoOoO.O0O0oO0O0o.oOOoooOOoo
            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo3271oOooooOooo(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // p137OoOoOOoOoO.O0O0oO0O0o.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public Class mo3270oOooOoOooO() {
                return ParcelFileDescriptor.class;
            }
        }

        public C1281oOooooOooo() {
            super(new oOooOoOooO());
        }
    }

    public O0O0oO0O0o(oOOoooOOoo oooooooooo) {
        this.f3899oOooOoOooO = oooooooooo;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(File file) {
        return true;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(File file, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(file), new oOoOoOoO(file, this.f3899oOooOoOooO));
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0O0oŦO0O0oࢼŦ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements com.bumptech.glide.load.data.oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOOoooOOoo f3900O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Object f3901O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final File f3902oOOoooOOoo;

        public oOoOoOoO(File file, oOOoooOOoo oooooooooo) {
            this.f3902oOOoooOOoo = file;
            this.f3900O000oO000o = oooooooooo;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return EnumC1195oOooOoOooO.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(com.bumptech.glide.O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            try {
                Object objMo3269oOoOoOoO = this.f3900O000oO000o.mo3269oOoOoOoO(this.f3902oOOoooOOoo);
                this.f3901O00ooO00oo = objMo3269oOoOoOoO;
                oooooooooo.mo3041oOOoooOOoo(objMo3269oOoOoOoO);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                oooooooooo.mo3040O000oO000o(e);
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return this.f3900O000oO000o.mo3270oOooOoOooO();
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
            Object obj = this.f3901O00ooO00oo;
            if (obj != null) {
                try {
                    this.f3900O000oO000o.mo3271oOooooOooo(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
        }
    }
}
