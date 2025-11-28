package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.O0o00O0o00;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;

/* renamed from: Ooo0OƗOoo0OઘƗ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC1353Oo0oOOo0oO {

    /* renamed from: Ooo0OƗOoo0OઘƗ.Oo0oOƆOo0oOࡂƆ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1354oOooooOooo implements InterfaceC1353Oo0oOOo0oO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final List f4302oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O0o00O0o00 f4303oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC1233oOooooOooo f4304oOooooOooo;

        public C1354oOooooOooo(InputStream inputStream, List list, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f4304oOooooOooo = (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo);
            this.f4302oOoOoOoO = (List) AbstractC6160O0OooO0Ooo.m16100O000oO000o(list);
            this.f4303oOooOoOooO = new O0o00O0o00(inputStream, interfaceC1233oOooooOooo);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: O000oŠO000o͗Š */
        public ImageHeaderParser.ImageType mo3608O000oO000o() {
            return com.bumptech.glide.load.oOooOoOooO.m6811O00ooO00oo(this.f4302oOoOoOoO, this.f4303oOooOoOooO.mo3676oOooOoOooO(), this.f4304oOooooOooo);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOOooşoOOooವş */
        public Bitmap mo3609oOOoooOOoo(BitmapFactory.Options options) {
            return Oo0OOOo0OO.m3593oOooooOooo(this.f4303oOooOoOooO.mo3676oOooOoOooO(), options, this);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOoOŞoOoO๓Ş */
        public int mo3610oOoOoOoO() {
            return com.bumptech.glide.load.oOooOoOooO.m6821oOooooOooo(this.f4302oOoOoOoO, this.f4303oOooOoOooO.mo3676oOooOoOooO(), this.f4304oOooooOooo);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo3611oOooOoOooO() {
            return com.bumptech.glide.load.oOooOoOooO.m6815O0OooO0Ooo(this.f4302oOoOoOoO, this.f4303oOooOoOooO.mo3676oOooOoOooO(), this.f4304oOooooOooo);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3612oOooooOooo() {
            this.f4303oOooOoOooO.m6781oOoOoOoO();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    ImageHeaderParser.ImageType mo3608O000oO000o();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    Bitmap mo3609oOOoooOOoo(BitmapFactory.Options options);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    int mo3610oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    boolean mo3611oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void mo3612oOooooOooo();

    /* renamed from: Ooo0OƗOoo0OઘƗ.Oo0oOƆOo0oOࡂƆ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC1353Oo0oOOo0oO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final ParcelFileDescriptorRewinder f4296oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC1233oOooooOooo f4297oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final List f4298oOooooOooo;

        public oOoOoOoO(ParcelFileDescriptor parcelFileDescriptor, List list, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f4297oOooOoOooO = (InterfaceC1233oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1233oOooooOooo);
            this.f4298oOooooOooo = (List) AbstractC6160O0OooO0Ooo.m16100O000oO000o(list);
            this.f4296oOoOoOoO = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: O000oŠO000o͗Š */
        public ImageHeaderParser.ImageType mo3608O000oO000o() {
            return com.bumptech.glide.load.oOooOoOooO.m6810O000oO000o(this.f4298oOooooOooo, this.f4296oOoOoOoO, this.f4297oOooOoOooO);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOOooşoOOooವş */
        public Bitmap mo3609oOOoooOOoo(BitmapFactory.Options options) {
            return Oo0OOOo0OO.m3592oOooOoOooO(this.f4296oOoOoOoO.mo3676oOooOoOooO().getFileDescriptor(), options, this);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOoOŞoOoO๓Ş */
        public int mo3610oOoOoOoO() {
            return com.bumptech.glide.load.oOooOoOooO.m6820oOooOoOooO(this.f4298oOooooOooo, this.f4296oOoOoOoO, this.f4297oOooOoOooO);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo3611oOooOoOooO() {
            return com.bumptech.glide.load.oOooOoOooO.m6814O0Oo0O0Oo0(this.f4298oOooooOooo, this.f4296oOoOoOoO, this.f4297oOooOoOooO);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3612oOooooOooo() {
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Oo0oOƆOo0oOࡂƆ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC1353Oo0oOOo0oO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final InterfaceC1233oOooooOooo f4299oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ByteBuffer f4300oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final List f4301oOooooOooo;

        public oOooOoOooO(ByteBuffer byteBuffer, List list, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f4300oOooOoOooO = byteBuffer;
            this.f4301oOooooOooo = list;
            this.f4299oOoOoOoO = interfaceC1233oOooooOooo;
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: O000oŠO000o͗Š */
        public ImageHeaderParser.ImageType mo3608O000oO000o() {
            return com.bumptech.glide.load.oOooOoOooO.m6812O0O0oO0O0o(this.f4301oOooooOooo, AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f4300oOooOoOooO));
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final InputStream m3613O00ooO00oo() {
            return AbstractC6162oOooOoOooO.m16138O0O0oO0O0o(AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f4300oOooOoOooO));
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOOooşoOOooವş */
        public Bitmap mo3609oOOoooOOoo(BitmapFactory.Options options) {
            return Oo0OOOo0OO.m3593oOooooOooo(m3613O00ooO00oo(), options, this);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOoOŞoOoO๓Ş */
        public int mo3610oOoOoOoO() {
            return com.bumptech.glide.load.oOooOoOooO.m6819oOoOoOoO(this.f4301oOooooOooo, AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f4300oOooOoOooO), this.f4299oOoOoOoO);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo3611oOooOoOooO() {
            return com.bumptech.glide.load.oOooOoOooO.m6816O0o00O0o00(this.f4301oOooooOooo, AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f4300oOooOoOooO), this.f4299oOoOoOoO);
        }

        @Override // p147Ooo0OOoo0O.InterfaceC1353Oo0oOOo0oO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3612oOooooOooo() {
        }
    }
}
