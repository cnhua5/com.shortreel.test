package p001O000O000;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import p256oOO0oOO0.O000oO000o;

/* renamed from: O000ʟO000ǖʟ.oOoOŞoOoO๓Ş */
/* loaded from: classes5.dex */
public class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę */
    public File f1oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O000oO000o f2oOooooOooo;

    /* renamed from: O000ʟO000ǖʟ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
    public enum oOooOoOooO {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public oOoOoOoO(O000oO000o o000oO000o) {
        this.f2oOooooOooo = o000oO000o;
    }

    /* renamed from: oOOooşoOOooವş */
    public oOOoooOOoo m29oOOoooOOoo() throws IOException {
        JSONObject jSONObjectM30oOoOoOoO = m30oOoOoOoO();
        String strOptString = jSONObjectM30oOoOoOoO.optString("Fid", null);
        int iOptInt = jSONObjectM30oOoOoOoO.optInt("Status", oOooOoOooO.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM30oOoOoOoO.optString("AuthToken", null);
        String strOptString3 = jSONObjectM30oOoOoOoO.optString("RefreshToken", null);
        long jOptLong = jSONObjectM30oOoOoOoO.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM30oOoOoOoO.optLong("ExpiresInSecs", 0L);
        return oOOoooOOoo.m1oOooOoOooO().mo25oOOoooOOoo(strOptString).mo23O0O0oO0O0o(oOooOoOooO.values()[iOptInt]).mo28oOooooOooo(strOptString2).mo22O00ooO00oo(strOptString3).mo24O0OOoO0OOo(jOptLong).mo26oOoOoOoO(jOptLong2).mo21O000oO000o(jSONObjectM30oOoOoOoO.optString("FisError", null)).mo27oOooOoOooO();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final JSONObject m30oOoOoOoO() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m31oOooOoOooO());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public final File m31oOooOoOooO() {
        if (this.f1oOooOoOooO == null) {
            synchronized (this) {
                try {
                    if (this.f1oOooOoOooO == null) {
                        this.f1oOooOoOooO = new File(this.f2oOooooOooo.m18028O0o0OO0o0O().getFilesDir(), "PersistedInstallation." + this.f2oOooooOooo.m18031O0oo0O0oo0() + ".json");
                    }
                } finally {
                }
            }
        }
        return this.f1oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public oOOoooOOoo m32oOooooOooo(oOOoooOOoo oooooooooo) throws JSONException, IOException {
        File fileCreateTempFile;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", oooooooooo.mo18oOOoooOOoo());
            jSONObject.put("Status", oooooooooo.mo4O0O0oO0O0o().ordinal());
            jSONObject.put("AuthToken", oooooooooo.mo20oOooooOooo());
            jSONObject.put("RefreshToken", oooooooooo.mo3O00ooO00oo());
            jSONObject.put("TokenCreationEpochInSecs", oooooooooo.mo5O0OOoO0OOo());
            jSONObject.put("ExpiresInSecs", oooooooooo.mo19oOoOoOoO());
            jSONObject.put("FisError", oooooooooo.mo2O000oO000o());
            fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f2oOooooOooo.m18028O0o0OO0o0O().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
        } catch (IOException | JSONException unused) {
        }
        if (fileCreateTempFile.renameTo(m31oOooOoOooO())) {
            return oooooooooo;
        }
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");
    }
}
