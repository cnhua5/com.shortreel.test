package p128OoO0OoO0;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.load.data.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;

/* renamed from: OoO0ƊOoO0јƊ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O000oO000o f3691O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InputStream f3692O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Uri f3693oOOoooOOoo;

    /* renamed from: OoO0ƊOoO0јƊ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements oOOoooOOoo {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final String[] f3694oOooooOooo = {"_data"};

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ContentResolver f3695oOooOoOooO;

        public oOooOoOooO(ContentResolver contentResolver) {
            this.f3695oOooOoOooO = contentResolver;
        }

        @Override // p128OoO0OoO0.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Cursor mo3062oOooOoOooO(Uri uri) {
            return this.f3695oOooOoOooO.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f3694oOooooOooo, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1255oOooooOooo implements oOOoooOOoo {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final String[] f3696oOooooOooo = {"_data"};

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ContentResolver f3697oOooOoOooO;

        public C1255oOooooOooo(ContentResolver contentResolver) {
            this.f3697oOooOoOooO = contentResolver;
        }

        @Override // p128OoO0OoO0.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Cursor mo3062oOooOoOooO(Uri uri) {
            return this.f3697oOooOoOooO.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3696oOooooOooo, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public oOoOoOoO(Uri uri, O000oO000o o000oO000o) {
        this.f3693oOOoooOOoo = uri;
        this.f3691O000oO000o = o000oO000o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static oOoOoOoO m3063O000oO000o(Context context, Uri uri) {
        return m3065oOOoooOOoo(context, uri, new oOooOoOooO(context.getContentResolver()));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static oOoOoOoO m3064O00ooO00oo(Context context, Uri uri) {
        return m3065oOOoooOOoo(context, uri, new C1255oOooooOooo(context.getContentResolver()));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOoOoOoO m3065oOOoooOOoo(Context context, Uri uri, oOOoooOOoo oooooooooo) {
        return new oOoOoOoO(uri, new O000oO000o(ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context).m6908O0OooO0Ooo().m6746O0O0oO0O0o(), oooooooooo, ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context).m6903O000oO000o(), context.getContentResolver()));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final InputStream m3066O0O0oO0O0o() throws Throwable {
        InputStream inputStreamM3058oOOoooOOoo = this.f3691O000oO000o.m3058oOOoooOOoo(this.f3693oOOoooOOoo);
        int iM3060oOooOoOooO = inputStreamM3058oOOoooOOoo != null ? this.f3691O000oO000o.m3060oOooOoOooO(this.f3693oOOoooOOoo) : -1;
        return iM3060oOooOoOooO != -1 ? new O0O0oO0O0o(inputStreamM3058oOOoooOOoo, iM3060oOooOoOooO) : inputStreamM3058oOOoooOOoo;
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public EnumC1195oOooOoOooO getDataSource() {
        return EnumC1195oOooOoOooO.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo3067oOoOoOoO(com.bumptech.glide.O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) throws Throwable {
        try {
            InputStream inputStreamM3066O0O0oO0O0o = m3066O0O0oO0O0o();
            this.f3692O00ooO00oo = inputStreamM3066O0O0oO0O0o;
            oooooooooo.mo3041oOOoooOOoo(inputStreamM3066O0O0oO0O0o);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            oooooooooo.mo3040O000oO000o(e);
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Class mo3068oOooOoOooO() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo3069oOooooOooo() throws IOException {
        InputStream inputStream = this.f3692O00ooO00oo;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public void cancel() {
    }
}
