package p137OoOoOOoOoO;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.IOException;
import java.io.InputStream;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p154OooOoOooOo.O0O0oO0O0o;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O00ooO00oo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f3889oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O000oO000o f3890oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.O00ooťO00ooӂť$O000oŠO000o͗Š, reason: invalid class name */
    public interface O000oO000o {
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        Object mo3256oOOoooOOoo(Resources.Theme theme, Resources resources, int i);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        Class mo3257oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void mo3258oOooooOooo(Object obj);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O00ooťO00ooӂť$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC1289O0oOOO0oOO, O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3896oOooOoOooO;

        public oOoOoOoO(Context context) {
            this.f3896oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3258oOooooOooo(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InputStream mo3256oOOoooOOoo(Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResource(i);
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new O00ooO00oo(this.f3896oOooOoOooO, this);
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3257oOooOoOooO() {
            return InputStream.class;
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class C1278oOooOoOooO implements InterfaceC1289O0oOOO0oOO, O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3897oOooOoOooO;

        public C1278oOooOoOooO(Context context) {
            this.f3897oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3258oOooooOooo(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AssetFileDescriptor mo3256oOOoooOOoo(Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResourceFd(i);
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new O00ooO00oo(this.f3897oOooOoOooO, this);
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3257oOooOoOooO() {
            return AssetFileDescriptor.class;
        }
    }

    public O00ooO00oo(Context context, O000oO000o o000oO000o) {
        this.f3889oOooOoOooO = context.getApplicationContext();
        this.f3890oOooooOooo = o000oO000o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static InterfaceC1289O0oOOO0oOO m3251O000oO000o(Context context) {
        return new C1279oOooooOooo(context);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static InterfaceC1289O0oOOO0oOO m3252O0O0oO0O0o(Context context) {
        return new oOoOoOoO(context);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC1289O0oOOO0oOO m3253oOoOoOoO(Context context) {
        return new C1278oOooOoOooO(context);
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Integer num) {
        return true;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Integer num, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        Resources.Theme theme = (Resources.Theme) o0OOoO0OOo.m2631oOoOoOoO(O0O0oO0O0o.f4606oOooooOooo);
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(num), new oOOoooOOoo(theme, theme != null ? theme.getResources() : this.f3889oOooOoOooO.getResources(), this.f3890oOooooOooo, num.intValue()));
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O00ooťO00ooӂť$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements com.bumptech.glide.load.data.oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Resources f3891O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final O000oO000o f3892O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f3893O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public Object f3894O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Resources.Theme f3895oOOoooOOoo;

        public oOOoooOOoo(Resources.Theme theme, Resources resources, O000oO000o o000oO000o, int i) {
            this.f3895oOOoooOOoo = theme;
            this.f3891O000oO000o = resources;
            this.f3892O00ooO00oo = o000oO000o;
            this.f3893O0O0oO0O0o = i;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return EnumC1195oOooOoOooO.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(com.bumptech.glide.O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            try {
                Object objMo3256oOOoooOOoo = this.f3892O00ooO00oo.mo3256oOOoooOOoo(this.f3895oOOoooOOoo, this.f3891O000oO000o, this.f3893O0O0oO0O0o);
                this.f3894O0OOoO0OOo = objMo3256oOOoooOOoo;
                oooooooooo.mo3041oOOoooOOoo(objMo3256oOOoooOOoo);
            } catch (Resources.NotFoundException e) {
                oooooooooo.mo3040O000oO000o(e);
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return this.f3892O00ooO00oo.mo3257oOooOoOooO();
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
            Object obj = this.f3894O0OOoO0OOo;
            if (obj != null) {
                try {
                    this.f3892O00ooO00oo.mo3258oOooooOooo(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1279oOooooOooo implements InterfaceC1289O0oOOO0oOO, O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3898oOooOoOooO;

        public C1279oOooooOooo(Context context) {
            this.f3898oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Drawable mo3256oOOoooOOoo(Resources.Theme theme, Resources resources, int i) {
            return p154OooOoOooOo.oOOoooOOoo.m3979oOooOoOooO(this.f3898oOooOoOooO, i, theme);
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new O00ooO00oo(this.f3898oOooOoOooO, this);
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3257oOooOoOooO() {
            return Drawable.class;
        }

        @Override // p137OoOoOOoOoO.O00ooO00oo.O000oO000o
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3258oOooooOooo(Drawable drawable) {
        }
    }
}
