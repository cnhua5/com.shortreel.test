package p276oOo0oOo0;

import android.content.Context;
import android.text.TextUtils;
import com.pandora.ttlicense2.LicenseManager;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p276oOo0oOo0.C6533oOooooOooo;
import p276oOo0oOo0.oOoOoOoO;

/* renamed from: oOo0ˤoOo0ȳˤ.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public final String f18235O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final String f18236O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final String f18237O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public LicenseManager.Callback f18238O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final boolean f18239O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final boolean f18240O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final oOoOoOoO f18241O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public C6533oOooooOooo f18242O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final boolean f18243O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean f18244O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş */
    public final String f18245oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String f18246oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Context f18247oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f18248oOooooOooo;

    /* renamed from: oOo0ˤoOo0ȳˤ.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public static class oOooooOooo {

        /* renamed from: O000oŠO000o͗Š */
        public String f18249O000oO000o;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public String f18251O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public LicenseManager.Callback f18252O0OOoO0OOo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public oOoOoOoO f18255O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public C6533oOooooOooo f18256O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş */
        public String f18259oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public String f18260oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public Context f18261oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public String f18262oOooooOooo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public boolean f18253O0Oo0O0Oo0 = true;

        /* renamed from: O0OooūO0Oooېū */
        public boolean f18254O0OooO0Ooo = true;

        /* renamed from: O0o0oůO0o0oͻů */
        public boolean f18257O0o0oO0o0o = false;

        /* renamed from: O0oO0űO0oO0ƙű */
        public boolean f18258O0oO0O0oO0 = false;

        /* renamed from: O00ooťO00ooӂť */
        public String f18250O00ooO00oo = p012O00oO00o.oOooOoOooO.m99oOooOoOooO();

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public oOooOoOooO m18190O0oOOO0oOO() {
            if (this.f18261oOooOoOooO == null) {
                throw new NullPointerException("applicationContext is null");
            }
            if (TextUtils.isEmpty(this.f18262oOooooOooo)) {
                throw new NullPointerException("appID is null");
            }
            if (TextUtils.isEmpty(this.f18249O000oO000o)) {
                throw new NullPointerException("appChannel is null");
            }
            if (TextUtils.isEmpty(this.f18250O00ooO00oo)) {
                throw new NullPointerException("appRegion is null");
            }
            if (this.f18255O0o00O0o00 == null) {
                this.f18255O0o00O0o00 = new oOoOoOoO.C6532oOooooOooo(this.f18261oOooOoOooO).m18162oOOoooOOoo();
            }
            if (this.f18256O0o0OO0o0O == null) {
                this.f18256O0o0OO0o0O = new C6533oOooooOooo.C0707oOooooOooo(this.f18261oOooOoOooO).m18206O0Oo0O0Oo0();
            }
            return new oOooOoOooO(this);
        }

        /* renamed from: O0oOoųO0oOoৈų */
        public oOooooOooo m18191O0oOoO0oOo(String str) {
            this.f18249O000oO000o = str;
            return this;
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public oOooooOooo m18192O0oo0O0oo0(String str) {
            this.f18262oOooooOooo = str;
            return this;
        }

        /* renamed from: O0oooŷO0oooـŷ */
        public oOooooOooo m18193O0oooO0ooo(Context context) {
            this.f18261oOooOoOooO = context;
            return this;
        }

        /* renamed from: O0ooŵO0ooॷŵ */
        public oOooooOooo m18194O0ooO0oo(String str) {
            this.f18260oOoOoOoO = str;
            return this;
        }

        /* renamed from: OOOoźOOOoօź */
        public oOooooOooo m18195OOOoOOOo(LicenseManager.Callback callback) {
            this.f18252O0OOoO0OOo = callback;
            return this;
        }

        /* renamed from: OOo0ŻOOo0૭Ż */
        public oOooooOooo m18196OOo0OOo0(String str) {
            this.f18251O0O0oO0O0o = str;
            return this;
        }

        /* renamed from: OOoOŽOOoOࣗŽ */
        public oOooooOooo m18197OOoOOOoO(oOoOoOoO oooooooo) {
            this.f18255O0o00O0o00 = oooooooo;
            return this;
        }
    }

    public /* synthetic */ oOooOoOooO(oOooooOooo oooooooooo, C0706oOooOoOooO c0706oOooOoOooO) {
        this(oooooooooo);
    }

    /* renamed from: O000oŠO000o͗Š */
    public String m18163O000oO000o() {
        return this.f18245oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public Context m18164O00ooO00oo() {
        return this.f18247oOooOoOooO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public LicenseManager.Callback m18165O0O0oO0O0o() {
        return this.f18238O0OOoO0OOo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public String m18166O0OOoO0OOo() {
        return this.f18237O0O0oO0O0o;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public C6533oOooooOooo m18167O0Oo0O0Oo0() {
        return this.f18242O0o0OO0o0O;
    }

    /* renamed from: O0OooūO0Oooېū */
    public oOoOoOoO m18168O0OooO0Ooo() {
        return this.f18241O0o00O0o00;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean m18169O0o00O0o00() {
        return this.f18240O0OooO0Ooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean m18170O0o0OO0o0O() {
        return this.f18243O0o0oO0o0o;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public boolean m18171O0o0oO0o0o() {
        return this.f18239O0Oo0O0Oo0;
    }

    /* renamed from: oOOooşoOOooವş */
    public String m18172oOOoooOOoo() {
        return this.f18236O00ooO00oo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public String m18173oOoOoOoO() {
        return this.f18246oOoOoOoO;
    }

    /* renamed from: oOooOęoOooOၑę */
    public String m18174oOooOoOooO() {
        return this.f18235O000oO000o;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public String m18175oOooooOooo() {
        return this.f18248oOooooOooo;
    }

    public String toString() {
        return "Config{applicationContext=" + this.f18247oOooOoOooO + ", appID='" + this.f18248oOooooOooo + "', appName='" + this.f18246oOoOoOoO + "', appVersion='" + this.f18245oOOoooOOoo + "', appChannel='" + this.f18235O000oO000o + "', appRegion='" + this.f18236O00ooO00oo + "', licenseUri='" + this.f18237O0O0oO0O0o + "', licenseCallback='" + this.f18238O0OOoO0OOo + "', securityDeviceId=" + this.f18239O0Oo0O0Oo0 + ", vodConfig=" + this.f18241O0o00O0o00 + ", openUploadCloudControl=" + this.f18243O0o0oO0o0o + ", enableImageXUploadClodControlBoe=" + this.f18244O0oO0O0oO0 + AbstractJsonLexerKt.END_OBJ;
    }

    public oOooOoOooO(oOooooOooo oooooooooo) {
        this.f18244O0oO0O0oO0 = false;
        this.f18247oOooOoOooO = oooooooooo.f18261oOooOoOooO;
        this.f18248oOooooOooo = oooooooooo.f18262oOooooOooo;
        this.f18246oOoOoOoO = oooooooooo.f18260oOoOoOoO;
        this.f18245oOOoooOOoo = oooooooooo.f18259oOOoooOOoo;
        this.f18235O000oO000o = oooooooooo.f18249O000oO000o;
        this.f18236O00ooO00oo = oooooooooo.f18250O00ooO00oo;
        this.f18237O0O0oO0O0o = oooooooooo.f18251O0O0oO0O0o;
        this.f18238O0OOoO0OOo = oooooooooo.f18252O0OOoO0OOo;
        this.f18239O0Oo0O0Oo0 = oooooooooo.f18253O0Oo0O0Oo0;
        this.f18240O0OooO0Ooo = oooooooooo.f18254O0OooO0Ooo;
        this.f18241O0o00O0o00 = oooooooooo.f18255O0o00O0o00;
        this.f18242O0o0OO0o0O = oooooooooo.f18256O0o0OO0o0O;
        this.f18243O0o0oO0o0o = oooooooooo.f18257O0o0oO0o0o;
        this.f18244O0oO0O0oO0 = oooooooooo.f18258O0oO0O0oO0;
    }
}
