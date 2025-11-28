package p146Ooo00Ooo00;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.ss.texturerender.TextureRenderKeys;
import p118Oo0oOOo0oO.EnumC1196oOooooOooo;
import p118Oo0oOOo0oO.O0O0oO0O0o;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p118Oo0oOOo0oO.O0Oo0O0Oo0;
import p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O;
import p147Ooo0OOoo0O.O0ooO0oo;
import p147Ooo0OOoo0O.Oo0o0Oo0o0;

/* renamed from: Ooo00ƕOoo00ชƕ.oOoooĚoOoooюĚ */
/* loaded from: classes3.dex */
public final class C1338oOooooOooo implements ImageDecoder$OnHeaderDecodedListener {

    /* renamed from: O000oŠO000o͗Š */
    public final AbstractC1340O0o0OO0o0O f4241O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f4242O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final O0Oo0O0Oo0 f4243O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public final EnumC1196oOooooOooo f4244oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final int f4245oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Oo0o0Oo0o0 f4246oOooOoOooO = Oo0o0Oo0o0.m3601oOooooOooo();

    /* renamed from: oOoooĚoOoooюĚ */
    public final int f4247oOooooOooo;

    /* renamed from: Ooo00ƕOoo00ชƕ.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public class oOooOoOooO implements ImageDecoder$OnPartialImageListener {
        public oOooOoOooO() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C1338oOooooOooo(int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        this.f4247oOooooOooo = i;
        this.f4245oOoOoOoO = i2;
        this.f4244oOOoooOOoo = (EnumC1196oOooooOooo) o0OOoO0OOo.m2631oOoOoOoO(O0ooO0oo.f4269O00ooO00oo);
        this.f4241O000oO000o = (AbstractC1340O0o0OO0o0O) o0OOoO0OOo.m2631oOoOoOoO(AbstractC1340O0o0OO0o0O.f4259O0OOoO0OOo);
        O0O0oO0O0o o0O0oO0O0o = O0ooO0oo.f4273O0OooO0Ooo;
        this.f4242O00ooO00oo = o0OOoO0OOo.m2631oOoOoOoO(o0O0oO0O0o) != null && ((Boolean) o0OOoO0OOo.m2631oOoOoOoO(o0O0oO0O0o)).booleanValue();
        this.f4243O0O0oO0O0o = (O0Oo0O0Oo0) o0OOoO0OOo.m2631oOoOoOoO(O0ooO0oo.f4270O0O0oO0O0o);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f4246oOooOoOooO.m3602O00ooO00oo(this.f4247oOooooOooo, this.f4245oOoOoOoO, this.f4242O00ooO00oo, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f4244oOOoooOOoo == EnumC1196oOooooOooo.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new oOooOoOooO());
        Size size = imageInfo.getSize();
        int width = this.f4247oOooooOooo;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f4245oOoOoOoO;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo3542oOooooOooo = this.f4241O000oO000o.mo3542oOooooOooo(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo3542oOooooOooo);
        int iRound2 = Math.round(size.getHeight() * fMo3542oOooooOooo);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + TextureRenderKeys.KEY_IS_X + size.getHeight() + "] to [" + iRound + TextureRenderKeys.KEY_IS_X + iRound2 + "] scaleFactor: " + fMo3542oOooooOooo);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f4243O0O0oO0O0o;
        if (o0Oo0O0Oo0 != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((o0Oo0O0Oo0 == O0Oo0O0Oo0.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
