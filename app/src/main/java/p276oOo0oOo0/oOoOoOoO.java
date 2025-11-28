package p276oOo0oOo0;

import android.content.Context;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import java.io.File;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: oOo0ˤoOo0ȳˤ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f18228oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f18229oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f18230oOooooOooo;

    /* renamed from: oOo0ˤoOo0ȳˤ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6532oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f18233oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f18234oOooooOooo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f18232oOoOoOoO = AVMDLDataLoaderConfigure.DEFAULT_MAX_CACHE_SIZE;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f18231oOOoooOOoo = 0;

        public C6532oOooooOooo(Context context) {
            this.f18233oOooOoOooO = context;
            this.f18234oOooooOooo = new File(context.getCacheDir(), "video_cache").getAbsolutePath();
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public C6532oOooooOooo m18160O000oO000o(String str) {
            this.f18234oOooooOooo = str;
            return this;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public C6532oOooooOooo m18161O00ooO00oo(int i) {
            this.f18232oOoOoOoO = i;
            return this;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public oOoOoOoO m18162oOOoooOOoo() {
            if (TextUtils.isEmpty(this.f18234oOooooOooo)) {
                this.f18234oOooooOooo = new File(this.f18233oOooOoOooO.getCacheDir(), "video_cache").getAbsolutePath();
            }
            return new oOoOoOoO(this);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m18154oOoOoOoO() {
        return this.f18230oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String m18155oOooOoOooO() {
        return this.f18229oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m18156oOooooOooo() {
        return this.f18228oOoOoOoO;
    }

    public String toString() {
        return "VodConfig{cacheDirPath='" + this.f18229oOooOoOooO + "', maxCacheSize=" + this.f18230oOooooOooo + ", loaderType=" + this.f18228oOoOoOoO + AbstractJsonLexerKt.END_OBJ;
    }

    public oOoOoOoO(C6532oOooooOooo c6532oOooooOooo) {
        this.f18229oOooOoOooO = c6532oOooooOooo.f18234oOooooOooo;
        this.f18230oOooooOooo = c6532oOooooOooo.f18232oOoOoOoO;
        this.f18228oOoOoOoO = c6532oOooooOooo.f18231oOOoooOOoo;
    }
}
