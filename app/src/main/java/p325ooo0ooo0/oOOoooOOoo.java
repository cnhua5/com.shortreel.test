package p325ooo0ooo0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p153OooOOOooOO.O0Oo0O0Oo0;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: ooo0ɴooo0นɴ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOOoooOOoo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f19201oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f19202oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f19203oOooooOooo;

    public oOOoooOOoo(int i, int i2) {
        this.f19203oOooooOooo = i;
        this.f19201oOoOoOoO = i2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m19165oOoOoOoO(String str, int i) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i ? strTrim.substring(0, i) : strTrim;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized void m19166O000oO000o(Map map) {
        try {
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strM19169oOooooOooo = m19169oOooooOooo((String) entry.getKey());
                if (this.f19202oOooOoOooO.size() < this.f19203oOooooOooo || this.f19202oOooOoOooO.containsKey(strM19169oOooooOooo)) {
                    String str = (String) entry.getValue();
                    this.f19202oOooOoOooO.put(strM19169oOooooOooo, str == null ? "" : m19165oOoOoOoO(str, this.f19201oOoOoOoO));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.f19203oOooooOooo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized boolean m19167oOOoooOOoo(String str, String str2) {
        String strM19169oOooooOooo = m19169oOooooOooo(str);
        if (this.f19202oOooOoOooO.size() >= this.f19203oOooooOooo && !this.f19202oOooOoOooO.containsKey(strM19169oOooooOooo)) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f19203oOooooOooo);
            return false;
        }
        String strM19165oOoOoOoO = m19165oOoOoOoO(str2, this.f19201oOoOoOoO);
        if (O0Oo0O0Oo0.m3753Oo0o0Oo0o0((String) this.f19202oOooOoOooO.get(strM19169oOooooOooo), strM19165oOoOoOoO)) {
            return false;
        }
        Map map = this.f19202oOooOoOooO;
        if (str2 == null) {
            strM19165oOoOoOoO = "";
        }
        map.put(strM19169oOooooOooo, strM19165oOoOoOoO);
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized Map m19168oOooOoOooO() {
        return Collections.unmodifiableMap(new HashMap(this.f19202oOooOoOooO));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m19169oOooooOooo(String str) {
        if (str != null) {
            return m19165oOoOoOoO(str, this.f19201oOoOoOoO);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }
}
