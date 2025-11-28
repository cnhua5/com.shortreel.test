package p196o0O0o0O0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;
import p153OooOOOooOO.O0Oo0O0Oo0;
import p185o00Oo00O.O0O0oO0O0o;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: o0O0ʆo0O0ೃʆ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6339oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final File f17080oOooOoOooO;

    public C6339oOooOoOooO(O0O0oO0O0o o0O0oO0O0o) {
        this.f17080oOooOoOooO = o0O0oO0O0o.m16327O0O0oO0O0o("com.crashlytics.settings.json");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16860oOoOoOoO(long j, JSONObject jSONObject) throws Throwable {
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j);
                FileWriter fileWriter2 = new FileWriter(m16861oOooOoOooO());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    O0Oo0O0Oo0.m3733O00ooO00oo(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e) {
                    e = e;
                    fileWriter = fileWriter2;
                    O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Failed to cache settings", e);
                    O0Oo0O0Oo0.m3733O00ooO00oo(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    O0Oo0O0Oo0.m3733O00ooO00oo(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final File m16861oOooOoOooO() {
        return this.f17080oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public JSONObject m16862oOooooOooo() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileM16861oOooOoOooO = m16861oOooOoOooO();
                if (fileM16861oOooOoOooO.exists()) {
                    fileInputStream = new FileInputStream(fileM16861oOooOoOooO);
                    try {
                        jSONObject = new JSONObject(O0Oo0O0Oo0.m3755OoO0OoO0(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Failed to fetch cached settings", e);
                        O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Settings file does not exist.");
                    jSONObject = null;
                }
                O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                O0Oo0O0Oo0.m3733O00ooO00oo(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            O0Oo0O0Oo0.m3733O00ooO00oo(null, "Error while closing settings cache file.");
            throw th;
        }
    }
}
