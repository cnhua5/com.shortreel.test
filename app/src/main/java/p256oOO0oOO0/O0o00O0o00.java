package p256oOO0oOO0;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* renamed from: oOO0ɥoOO0గɥ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f18108O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f18109O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f18110O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f18111oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f18112oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f18113oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f18114oOooooOooo;

    public O0o00O0o00(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f18114oOooooOooo = str;
        this.f18113oOooOoOooO = str2;
        this.f18112oOoOoOoO = str3;
        this.f18111oOOoooOOoo = str4;
        this.f18108O000oO000o = str5;
        this.f18109O00ooO00oo = str6;
        this.f18110O0O0oO0O0o = str7;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0o00O0o00 m18041oOooOoOooO(Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new O0o00O0o00(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m18042O000oO000o() {
        return this.f18110O0O0oO0O0o;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof O0o00O0o00)) {
            return false;
        }
        O0o00O0o00 o0o00O0o00 = (O0o00O0o00) obj;
        return Objects.equal(this.f18114oOooooOooo, o0o00O0o00.f18114oOooooOooo) && Objects.equal(this.f18113oOooOoOooO, o0o00O0o00.f18113oOooOoOooO) && Objects.equal(this.f18112oOoOoOoO, o0o00O0o00.f18112oOoOoOoO) && Objects.equal(this.f18111oOOoooOOoo, o0o00O0o00.f18111oOOoooOOoo) && Objects.equal(this.f18108O000oO000o, o0o00O0o00.f18108O000oO000o) && Objects.equal(this.f18109O00ooO00oo, o0o00O0o00.f18109O00ooO00oo) && Objects.equal(this.f18110O0O0oO0O0o, o0o00O0o00.f18110O0O0oO0O0o);
    }

    public int hashCode() {
        return Objects.hashCode(this.f18114oOooooOooo, this.f18113oOooOoOooO, this.f18112oOoOoOoO, this.f18111oOOoooOOoo, this.f18108O000oO000o, this.f18109O00ooO00oo, this.f18110O0O0oO0O0o);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m18043oOOoooOOoo() {
        return this.f18108O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String m18044oOoOoOoO() {
        return this.f18114oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m18045oOooooOooo() {
        return this.f18113oOooOoOooO;
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f18114oOooooOooo).add("apiKey", this.f18113oOooOoOooO).add("databaseUrl", this.f18112oOoOoOoO).add("gcmSenderId", this.f18108O000oO000o).add("storageBucket", this.f18109O00ooO00oo).add("projectId", this.f18110O0O0oO0O0o).toString();
    }
}
