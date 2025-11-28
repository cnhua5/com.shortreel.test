package com.pandora.ttlicense2;

import android.text.TextUtils;
import android.util.Base64;
import com.pandora.ttlicense2.utils.IOUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class LicenseFile {
    private final String backupUrl;
    private final String content;
    private final long fileVersion;
    private final String id;
    private final String mainUrl;
    private final String signature;

    private LicenseFile(String str, long j, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.fileVersion = j;
        this.signature = str2;
        this.content = str3;
        this.mainUrl = str4;
        this.backupUrl = str5;
    }

    public static LicenseFile parse(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("Id");
        String string = jSONObject.getString("Signature");
        String string2 = jSONObject.getString("Content");
        return new LicenseFile(strOptString, parseFileVersion(string2), string, string2, jSONObject.getString("MainURL"), jSONObject.getString("BackupURL"));
    }

    private static long parseFileVersion(String str) {
        byte[] bArrDecode;
        if (!TextUtils.isEmpty(str) && (bArrDecode = Base64.decode(str, 0)) != null) {
            try {
                String strOptString = new JSONObject(new String(bArrDecode)).optString("FileVersion");
                if (!TextUtils.isEmpty(strOptString)) {
                    return IOUtils.parseLong(strOptString);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return -1L;
    }

    public String cacheKey() {
        return !TextUtils.isEmpty(this.mainUrl) ? this.mainUrl : !TextUtils.isEmpty(this.backupUrl) ? this.backupUrl : !TextUtils.isEmpty(this.id) ? this.id : "";
    }

    public String getBackupUrl() {
        return this.backupUrl;
    }

    public String getContent() {
        return this.content;
    }

    public long getFileVersion() {
        return this.fileVersion;
    }

    public String getId() {
        return this.id;
    }

    public String getMainUrl() {
        return this.mainUrl;
    }

    public String getSignature() {
        return this.signature;
    }

    public boolean isUpdateAble() {
        return (TextUtils.isEmpty(getMainUrl()) && TextUtils.isEmpty(getBackupUrl())) ? false : true;
    }

    public String toString() {
        return "LicenseFile{id='" + this.id + "', fileVersion=" + this.fileVersion + ", mainUrl='" + this.mainUrl + "', backupUrl='" + this.backupUrl + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
