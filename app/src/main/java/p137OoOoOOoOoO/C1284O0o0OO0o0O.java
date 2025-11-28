package p137OoOoOOoOoO;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.File;
import java.io.FileNotFoundException;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p128OoO0OoO0.AbstractC1257oOooooOooo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1284O0o0OO0o0O implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f3921oOooOoOooO;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3922oOooOoOooO;

        public oOooOoOooO(Context context) {
            this.f3922oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1284O0o0OO0o0O(this.f3922oOooOoOooO);
        }
    }

    public C1284O0o0OO0o0O(Context context) {
        this.f3921oOooOoOooO = context;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return AbstractC1257oOooooOooo.m3077oOOoooOOoo(uri);
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(uri), new C1285oOooooOooo(this.f3921oOooOoOooO, uri));
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1285oOooooOooo implements oOOoooOOoo {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final String[] f3923O00ooO00oo = {"_data"};

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Uri f3924O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Context f3925oOOoooOOoo;

        public C1285oOooooOooo(Context context, Uri uri) {
            this.f3925oOOoooOOoo = context;
            this.f3924O000oO000o = uri;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public EnumC1195oOooOoOooO getDataSource() {
            return EnumC1195oOooOoOooO.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
            Cursor cursorQuery = this.f3925oOOoooOOoo.getContentResolver().query(this.f3924O000oO000o, f3923O00ooO00oo, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                oooooooooo.mo3041oOOoooOOoo(new File(string));
                return;
            }
            oooooooooo.mo3040O000oO000o(new FileNotFoundException("Failed to find file path for: " + this.f3924O000oO000o));
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3068oOooOoOooO() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3069oOooooOooo() {
        }
    }
}
