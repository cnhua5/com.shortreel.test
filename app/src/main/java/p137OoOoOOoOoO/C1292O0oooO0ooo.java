package p137OoOoOOoOoO;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;

/* renamed from: OoOoOƓOoOoOಢƓ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1292O0oooO0ooo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 f3948oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Resources f3949oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0oooŷO0oooـŷ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Resources f3950oOooOoOooO;

        public oOoOoOoO(Resources resources) {
            this.f3950oOooOoOooO = resources;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1292O0oooO0ooo(this.f3950oOooOoOooO, Oo00oOo00o.m3327oOoOoOoO());
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0oooŷO0oooـŷ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Resources f3951oOooOoOooO;

        public oOooOoOooO(Resources resources) {
            this.f3951oOooOoOooO = resources;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1292O0oooO0ooo(this.f3951oOooOoOooO, o0ooO0oo.m3309oOOoooOOoo(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0oooŷO0oooـŷ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1293oOooooOooo implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Resources f3952oOooOoOooO;

        public C1293oOooooOooo(Resources resources) {
            this.f3952oOooOoOooO = resources;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1292O0oooO0ooo(this.f3952oOooOoOooO, o0ooO0oo.m3309oOOoooOOoo(Uri.class, InputStream.class));
        }
    }

    public C1292O0oooO0ooo(Resources resources, InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0) {
        this.f3949oOooooOooo = resources;
        this.f3948oOooOoOooO = interfaceC1288O0oO0O0oO0;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Integer num) {
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Uri m3304oOOoooOOoo(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f3949oOooooOooo.getResourcePackageName(num.intValue()) + '/' + num);
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Integer num, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        Uri uriM3304oOOoooOOoo = m3304oOOoooOOoo(num);
        if (uriM3304oOOoooOOoo == null) {
            return null;
        }
        return this.f3948oOooOoOooO.mo3243oOooOoOooO(uriM3304oOOoooOOoo, i, i2, o0OOoO0OOo);
    }
}
