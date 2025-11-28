package p196o0O0o0O0;

import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.common.n0.o;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p153OooOOOooOO.C1397Oo0OoOo0Oo;
import p191o00o00.C6330oOooooOooo;
import p191o00o00.oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: o0O0ʆo0O0ೃʆ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOoOoOoO implements InterfaceC6336O0o0OO0o0O {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O00ooO00oo f17077oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17078oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6330oOooooOooo f17079oOooooOooo;

    public oOoOoOoO(String str, C6330oOooooOooo c6330oOooooOooo) {
        this(str, c6330oOooooOooo, O00ooO00oo.m18593O00ooO00oo());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final JSONObject m16853O000oO000o(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            this.f17077oOoOoOoO.m18600O0o0OO0o0O("Failed to parse settings JSON from " + this.f17078oOooOoOooO, e);
            this.f17077oOoOoOoO.m18599O0o00O0o00("Settings response " + str);
            return null;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Map m16854O00ooO00oo(O0o00O0o00 o0o00O0o00) {
        HashMap map = new HashMap();
        map.put("build_version", o0o00O0o00.f17058O0OOoO0OOo);
        map.put("display_version", o0o00O0o00.f17057O0O0oO0O0o);
        map.put("source", Integer.toString(o0o00O0o00.f17059O0Oo0O0Oo0));
        String str = o0o00O0o00.f17056O00ooO00oo;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public JSONObject m16855O0O0oO0O0o(p191o00o00.oOoOoOoO oooooooo) {
        int iM16809oOooooOooo = oooooooo.m16809oOooooOooo();
        this.f17077oOoOoOoO.m18597O0Oo0O0Oo0("Settings response code was: " + iM16809oOooooOooo);
        if (m16856O0OOoO0OOo(iM16809oOooooOooo)) {
            return m16853O000oO000o(oooooooo.m16808oOooOoOooO());
        }
        this.f17077oOoOoOoO.m18601oOOoooOOoo("Settings request failed; (status: " + iM16809oOooooOooo + ") from " + this.f17078oOooOoOooO);
        return null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m16856O0OOoO0OOo(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO m16857oOOoooOOoo(Map map) {
        return this.f17079oOooooOooo.m16815oOooOoOooO(this.f17078oOooOoOooO, map).m16811oOOoooOOoo(Command.HTTP_HEADER_USER_AGENT, "Crashlytics Android SDK/" + C1397Oo0OoOo0Oo.m3835O0o0oO0o0o()).m16811oOOoooOOoo("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m16858oOoOoOoO(oOooOoOooO oooooooooo, String str, String str2) {
        if (str2 != null) {
            oooooooooo.m16811oOOoooOOoo(str, str2);
        }
    }

    @Override // p196o0O0o0O0.InterfaceC6336O0o0OO0o0O
    /* renamed from: oOooOęoOooOၑę */
    public JSONObject mo16848oOooOoOooO(O0o00O0o00 o0o00O0o00, boolean z) {
        CrashlyticsWorkers.m11363oOOoooOOoo();
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapM16854O00ooO00oo = m16854O00ooO00oo(o0o00O0o00);
            oOooOoOooO ooooooooooM16859oOooooOooo = m16859oOooooOooo(m16857oOOoooOOoo(mapM16854O00ooO00oo), o0o00O0o00);
            this.f17077oOoOoOoO.m18604oOooooOooo("Requesting settings from " + this.f17078oOooOoOooO);
            this.f17077oOoOoOoO.m18597O0Oo0O0Oo0("Settings query params were: " + mapM16854O00ooO00oo);
            return m16855O0O0oO0O0o(ooooooooooM16859oOooooOooo.m16812oOoOoOoO());
        } catch (IOException e) {
            this.f17077oOoOoOoO.m18594O000oO000o("Settings request failed.", e);
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO m16859oOooooOooo(oOooOoOooO oooooooooo, O0o00O0o00 o0o00O0o00) {
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-GOOGLE-APP-ID", o0o00O0o00.f17062oOooOoOooO);
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-API-CLIENT-VERSION", C1397Oo0OoOo0Oo.m3835O0o0oO0o0o());
        m16858oOoOoOoO(oooooooooo, "Accept", o.o0o);
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-DEVICE-MODEL", o0o00O0o00.f17063oOooooOooo);
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-OS-BUILD-VERSION", o0o00O0o00.f17061oOoOoOoO);
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-OS-DISPLAY-VERSION", o0o00O0o00.f17060oOOoooOOoo);
        m16858oOoOoOoO(oooooooooo, "X-CRASHLYTICS-INSTALLATION-ID", o0o00O0o00.f17055O000oO000o.mo3921oOooOoOooO().mo3927oOoOoOoO());
        return oooooooooo;
    }

    public oOoOoOoO(String str, C6330oOooooOooo c6330oOooooOooo, O00ooO00oo o00ooO00oo) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f17077oOoOoOoO = o00ooO00oo;
        this.f17079oOooooOooo = c6330oOooooOooo;
        this.f17078oOooOoOooO = str;
    }
}
