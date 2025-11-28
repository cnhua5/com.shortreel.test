package p137OoOoOOoOoO;

import android.util.Base64;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O000oO000o implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f3883oOooOoOooO;

    /* renamed from: OoOoOƓOoOoOಢƓ.O000oŠO000o͗Š$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOooOoOooO f3884oOooOoOooO = new oOooOoOooO();

        /* renamed from: OoOoOƓOoOoOಢƓ.O000oŠO000o͗Š$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements oOooOoOooO {
            public oOooOoOooO() {
            }

            @Override // p137OoOoOOoOoO.O000oO000o.oOooOoOooO
            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public InputStream mo3248oOoOoOoO(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // p137OoOoOOoOoO.O000oO000o.oOooOoOooO
            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo3250oOooooOooo(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p137OoOoOOoOoO.O000oO000o.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public Class mo3249oOooOoOooO() {
                return InputStream.class;
            }
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new O000oO000o(this.f3884oOooOoOooO);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOoOŞoOoO๓Ş */
        Object mo3248oOoOoOoO(String str);

        /* renamed from: oOooOęoOooOၑę */
        Class mo3249oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        void mo3250oOooooOooo(Object obj);
    }

    public O000oO000o(oOooOoOooO oooooooooo) {
        this.f3883oOooOoOooO = oooooooooo;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Object obj, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(obj), new C1277oOooooOooo(obj.toString(), this.f3883oOooOoOooO));
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean mo3244oOooooOooo(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1277oOooooOooo implements oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOooOoOooO f3886O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Object f3887O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final String f3888oOOoooOOoo;

        public C1277oOooooOooo(String str, oOooOoOooO oooooooooo) {
            this.f3888oOOoooOOoo = str;
            this.f3886O000oO000o = oooooooooo;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return EnumC1195oOooOoOooO.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            try {
                Object objMo3248oOoOoOoO = this.f3886O000oO000o.mo3248oOoOoOoO(this.f3888oOOoooOOoo);
                this.f3887O00ooO00oo = objMo3248oOoOoOoO;
                oooooooooo.mo3041oOOoooOOoo(objMo3248oOoOoOoO);
            } catch (IllegalArgumentException e) {
                oooooooooo.mo3040O000oO000o(e);
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return this.f3886O000oO000o.mo3249oOooOoOooO();
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
            try {
                this.f3886O000oO000o.mo3250oOooooOooo(this.f3887O00ooO00oo);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
        }
    }
}
