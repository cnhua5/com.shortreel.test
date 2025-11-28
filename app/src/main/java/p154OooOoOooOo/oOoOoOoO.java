package p154OooOoOooOo;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p127OoO0oOoO0o.OOo0OOo0;
import p146Ooo00Ooo00.C1338oOooooOooo;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OooOoƛOooOo߰ƛ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f4609oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4610oOooooOooo;

    /* renamed from: OooOoƛOooOo߰ƛ.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
    public static final class C0063oOoOoOoO implements InterfaceC1193O0OooO0Ooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOoOoOoO f4611oOooOoOooO;

        public C0063oOoOoOoO(oOoOoOoO oooooooo) {
            this.f4611oOooOoOooO = oooooooo;
        }

        @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo2634oOooooOooo(InputStream inputStream, O0OOoO0OOo o0OOoO0OOo) {
            return this.f4611oOooOoOooO.m3985oOoOoOoO(inputStream);
        }

        @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public OOo0OOo0 mo2633oOooOoOooO(InputStream inputStream, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
            return this.f4611oOooOoOooO.m3986oOooooOooo(ImageDecoder.createSource(AbstractC6162oOooOoOooO.m16142oOooooOooo(inputStream)), i, i2, o0OOoO0OOo);
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements OOo0OOo0 {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final AnimatedImageDrawable f4612oOOoooOOoo;

        public oOooOoOooO(AnimatedImageDrawable animatedImageDrawable) {
            this.f4612oOOoooOOoo = animatedImageDrawable;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        public int getSize() {
            return this.f4612oOOoooOOoo.getIntrinsicWidth() * this.f4612oOOoooOOoo.getIntrinsicHeight() * O0o00O0o00.m16110O0Oo0O0Oo0(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3026oOooOoOooO() {
            return Drawable.class;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f4612oOOoooOOoo;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        public void recycle() {
            this.f4612oOOoooOOoo.stop();
            this.f4612oOOoooOOoo.clearAnimationCallbacks();
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1417oOooooOooo implements InterfaceC1193O0OooO0Ooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOoOoOoO f4613oOooOoOooO;

        public C1417oOooooOooo(oOoOoOoO oooooooo) {
            this.f4613oOooOoOooO = oooooooo;
        }

        @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean mo2634oOooooOooo(ByteBuffer byteBuffer, O0OOoO0OOo o0OOoO0OOo) {
            return this.f4613oOooOoOooO.m3984oOOoooOOoo(byteBuffer);
        }

        @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public OOo0OOo0 mo2633oOooOoOooO(ByteBuffer byteBuffer, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
            return this.f4613oOooOoOooO.m3986oOooooOooo(ImageDecoder.createSource(byteBuffer), i, i2, o0OOoO0OOo);
        }
    }

    public oOoOoOoO(List list, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f4609oOooOoOooO = list;
        this.f4610oOooooOooo = interfaceC1233oOooooOooo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static InterfaceC1193O0OooO0Ooo m3981O00ooO00oo(List list, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return new C0063oOoOoOoO(new oOoOoOoO(list, interfaceC1233oOooooOooo));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static InterfaceC1193O0OooO0Ooo m3982oOooOoOooO(List list, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return new C1417oOooooOooo(new oOoOoOoO(list, interfaceC1233oOooooOooo));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m3983O000oO000o(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m3984oOOoooOOoo(ByteBuffer byteBuffer) {
        return m3983O000oO000o(com.bumptech.glide.load.oOooOoOooO.m6812O0O0oO0O0o(this.f4609oOooOoOooO, byteBuffer));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m3985oOoOoOoO(InputStream inputStream) {
        return m3983O000oO000o(com.bumptech.glide.load.oOooOoOooO.m6811O00ooO00oo(this.f4609oOooOoOooO, inputStream, this.f4610oOooooOooo));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public OOo0OOo0 m3986oOooooOooo(ImageDecoder.Source source, int i, int i2, O0OOoO0OOo o0OOoO0OOo) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C1338oOooooOooo(i, i2, o0OOoO0OOo));
        if (C1418oOooOoOooO.m3992oOooOoOooO(drawableDecodeDrawable)) {
            return new oOooOoOooO(C1419oOooooOooo.m3993oOooOoOooO(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }
}
