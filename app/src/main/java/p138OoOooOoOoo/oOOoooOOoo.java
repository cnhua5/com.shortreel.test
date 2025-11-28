package p138OoOooOoOoo;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p128OoO0OoO0.AbstractC1257oOooooOooo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO;
import p137OoOoOOoOoO.O0ooO0oo;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOooƔOoOooғƔ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOOoooOOoo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Class f3993oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 f3994oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f3995oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 f3996oOooooOooo;

    /* renamed from: OoOooƔOoOooғƔ.oOOooşoOOooವş$oOOooşoOOooವş, reason: invalid class name and collision with other inner class name */
    public static final class C0052oOOoooOOoo implements com.bumptech.glide.load.data.oOOoooOOoo {

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public static final String[] f3997O0oO0O0oO0 = {"_data"};

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final InterfaceC1288O0oO0O0oO0 f3998O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final InterfaceC1288O0oO0O0oO0 f3999O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final Uri f4000O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final int f4001O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final int f4002O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final O0OOoO0OOo f4003O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final Class f4004O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public volatile boolean f4005O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public volatile com.bumptech.glide.load.data.oOOoooOOoo f4006O0o0oO0o0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Context f4007oOOoooOOoo;

        public C0052oOOoooOOoo(Context context, InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0, InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO02, Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo, Class cls) {
            this.f4007oOOoooOOoo = context.getApplicationContext();
            this.f3998O000oO000o = interfaceC1288O0oO0O0oO0;
            this.f3999O00ooO00oo = interfaceC1288O0oO0O0oO02;
            this.f4000O0O0oO0O0o = uri;
            this.f4001O0OOoO0OOo = i;
            this.f4002O0Oo0O0Oo0 = i2;
            this.f4003O0OooO0Ooo = o0OOoO0OOo;
            this.f4004O0o00O0o00 = cls;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final com.bumptech.glide.load.data.oOOoooOOoo m3350O000oO000o() {
            InterfaceC1288O0oO0O0oO0.oOooOoOooO ooooooooooM3353oOOoooOOoo = m3353oOOoooOOoo();
            if (ooooooooooM3353oOOoooOOoo != null) {
                return ooooooooooM3353oOOoooOOoo.f3932oOoOoOoO;
            }
            return null;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final boolean m3351O00ooO00oo() {
            return this.f4007oOOoooOOoo.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final File m3352O0O0oO0O0o(Uri uri) {
            try {
                Cursor cursorQuery = this.f4007oOOoooOOoo.getContentResolver().query(uri, f3997O0oO0O0oO0, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
            this.f4005O0o0OO0o0O = true;
            com.bumptech.glide.load.data.oOOoooOOoo oooooooooo = this.f4006O0o0oO0o0o;
            if (oooooooooo != null) {
                oooooooooo.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return EnumC1195oOooOoOooO.LOCAL;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final InterfaceC1288O0oO0O0oO0.oOooOoOooO m3353oOOoooOOoo() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f3998O000oO000o.mo3243oOooOoOooO(m3352O0O0oO0O0o(this.f4000O0O0oO0O0o), this.f4001O0OOoO0OOo, this.f4002O0Oo0O0Oo0, this.f4003O0OooO0Ooo);
            }
            if (AbstractC1257oOooooOooo.m3079oOooOoOooO(this.f4000O0O0oO0O0o)) {
                return this.f3999O00ooO00oo.mo3243oOooOoOooO(this.f4000O0O0oO0O0o, this.f4001O0OOoO0OOo, this.f4002O0Oo0O0Oo0, this.f4003O0OooO0Ooo);
            }
            return this.f3999O00ooO00oo.mo3243oOooOoOooO(m3351O00ooO00oo() ? MediaStore.setRequireOriginal(this.f4000O0O0oO0O0o) : this.f4000O0O0oO0O0o, this.f4001O0OOoO0OOo, this.f4002O0Oo0O0Oo0, this.f4003O0OooO0Ooo);
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            try {
                com.bumptech.glide.load.data.oOOoooOOoo ooooooooooM3350O000oO000o = m3350O000oO000o();
                if (ooooooooooM3350O000oO000o == null) {
                    oooooooooo.mo3040O000oO000o(new IllegalArgumentException("Failed to build fetcher for: " + this.f4000O0O0oO0O0o));
                    return;
                }
                this.f4006O0o0oO0o0o = ooooooooooM3350O000oO000o;
                if (this.f4005O0o0OO0o0O) {
                    cancel();
                } else {
                    ooooooooooM3350O000oO000o.mo3067oOoOoOoO(o0O0oO0O0o, oooooooooo);
                }
            } catch (FileNotFoundException e) {
                oooooooooo.mo3040O000oO000o(e);
            }
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return this.f4004O0o00O0o00;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
            com.bumptech.glide.load.data.oOOoooOOoo oooooooooo = this.f4006O0o0oO0o0o;
            if (oooooooooo != null) {
                oooooooooo.mo3069oOooooOooo();
            }
        }
    }

    /* renamed from: OoOooƔOoOooғƔ.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends oOooOoOooO {
        public oOoOoOoO(Context context) {
            super(context, InputStream.class);
        }
    }

    /* renamed from: OoOooƔOoOooғƔ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static abstract class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f4008oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Class f4009oOooooOooo;

        public oOooOoOooO(Context context, Class cls) {
            this.f4008oOooOoOooO = context;
            this.f4009oOooooOooo = cls;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public final InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new oOOoooOOoo(this.f4008oOooOoOooO, o0ooO0oo.m3309oOOoooOOoo(File.class, this.f4009oOooooOooo), o0ooO0oo.m3309oOOoooOOoo(Uri.class, this.f4009oOooooOooo), this.f4009oOooooOooo);
        }
    }

    /* renamed from: OoOooƔOoOooғƔ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1307oOooooOooo extends oOooOoOooO {
        public C1307oOooooOooo(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public oOOoooOOoo(Context context, InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0, InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO02, Class cls) {
        this.f3995oOooOoOooO = context.getApplicationContext();
        this.f3996oOooooOooo = interfaceC1288O0oO0O0oO0;
        this.f3994oOoOoOoO = interfaceC1288O0oO0O0oO02;
        this.f3993oOOoooOOoo = cls;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && AbstractC1257oOooooOooo.m3077oOOoooOOoo(uri);
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(uri), new C0052oOOoooOOoo(this.f3995oOooOoOooO, this.f3996oOooooOooo, this.f3994oOoOoOoO, uri, i, i2, o0OOoO0OOo, this.f3993oOOoooOOoo));
    }
}
