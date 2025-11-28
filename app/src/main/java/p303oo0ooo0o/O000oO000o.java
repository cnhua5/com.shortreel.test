package p303oo0ooo0o;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import p153OooOOOooOO.O0Oo0O0Oo0;

/* renamed from: oo0oɮoo0oႆɮ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f18580oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C6596oOooooOooo f18581oOooooOooo = null;

    /* renamed from: oo0oɮoo0oႆɮ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6596oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f18583oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f18584oOooooOooo;

        public C6596oOooooOooo() throws Resources.NotFoundException {
            int iM3743O0oOoO0oOo = O0Oo0O0Oo0.m3743O0oOoO0oOo(O000oO000o.this.f18580oOooOoOooO, "com.google.firebase.crashlytics.unity_version", "string");
            if (iM3743O0oOoO0oOo == 0) {
                if (!O000oO000o.this.m18590oOoOoOoO("flutter_assets/NOTICES.Z")) {
                    this.f18583oOooOoOooO = null;
                    this.f18584oOooooOooo = null;
                    return;
                } else {
                    this.f18583oOooOoOooO = "Flutter";
                    this.f18584oOooooOooo = null;
                    O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Development platform is: Flutter");
                    return;
                }
            }
            this.f18583oOooOoOooO = "Unity";
            String string = O000oO000o.this.f18580oOooOoOooO.getResources().getString(iM3743O0oOoO0oOo);
            this.f18584oOooooOooo = string;
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Unity Editor version is: " + string);
        }
    }

    public O000oO000o(Context context) {
        this.f18580oOooOoOooO = context;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m18587O000oO000o() {
        return m18588O00ooO00oo().f18584oOooooOooo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final C6596oOooooOooo m18588O00ooO00oo() {
        if (this.f18581oOooooOooo == null) {
            this.f18581oOooooOooo = new C6596oOooooOooo();
        }
        return this.f18581oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m18589oOOoooOOoo() {
        return m18588O00ooO00oo().f18583oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m18590oOoOoOoO(String str) throws IOException {
        if (this.f18580oOooOoOooO.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f18580oOooOoOooO.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
