package p276oOo0oOo0;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* renamed from: oOo0ˤoOo0ȳˤ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6533oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f18263O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f18264O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f18265O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f18266O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f18267O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f18268oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f18269oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f18270oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f18271oOooooOooo;

    /* renamed from: oOo0ˤoOo0ȳˤ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static class C0707oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public String f18280oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f18281oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f18282oOooooOooo = "";

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f18279oOOoooOOoo = 100;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f18272O000oO000o = 2;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f18273O00ooO00oo = 604800;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f18274O0O0oO0O0o = true;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public boolean f18275O0OOoO0OOo = true;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f18276O0Oo0O0Oo0 = 2;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final String f18277O0OooO0Ooo = "Log";

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public boolean f18278O0o00O0o00 = false;

        public C0707oOooooOooo(Context context) {
            this.f18281oOooOoOooO = context;
            this.f18280oOoOoOoO = context.getFilesDir().getAbsolutePath() + File.separator + "Log";
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public C6533oOooooOooo m18206O0Oo0O0Oo0() {
            if (TextUtils.isEmpty(this.f18280oOoOoOoO)) {
                this.f18280oOoOoOoO = new File(this.f18281oOooOoOooO.getCacheDir(), "Log").getAbsolutePath();
            }
            return new C6533oOooooOooo(this);
        }
    }

    public C6533oOooooOooo(C0707oOooooOooo c0707oOooooOooo) {
        this.f18270oOooOoOooO = "";
        this.f18269oOoOoOoO = 100;
        this.f18268oOOoooOOoo = 2;
        this.f18263O000oO000o = 604800;
        this.f18264O00ooO00oo = true;
        this.f18265O0O0oO0O0o = true;
        this.f18266O0OOoO0OOo = 2;
        this.f18267O0Oo0O0Oo0 = false;
        this.f18270oOooOoOooO = c0707oOooooOooo.f18282oOooooOooo;
        this.f18271oOooooOooo = c0707oOooooOooo.f18280oOoOoOoO;
        this.f18269oOoOoOoO = c0707oOooooOooo.f18279oOOoooOOoo;
        this.f18268oOOoooOOoo = c0707oOooooOooo.f18272O000oO000o;
        this.f18263O000oO000o = c0707oOooooOooo.f18273O00ooO00oo;
        this.f18264O00ooO00oo = c0707oOooooOooo.f18274O0O0oO0O0o;
        this.f18265O0O0oO0O0o = c0707oOooooOooo.f18275O0OOoO0OOo;
        this.f18266O0OOoO0OOo = c0707oOooooOooo.f18276O0Oo0O0Oo0;
        this.f18267O0Oo0O0Oo0 = c0707oOooooOooo.f18278O0o00O0o00;
    }
}
