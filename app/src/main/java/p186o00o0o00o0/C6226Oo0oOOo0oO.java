package p186o00o0o00o0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.Oo0oOƆOo0oOࡂƆ */
/* loaded from: classes3.dex */
public class C6226Oo0oOOo0oO extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16612O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6210OOo0OOo0 f16613O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C6322oooooooo f16614O0O0oO0O0o;

    public C6226Oo0oOOo0oO(C6210OOo0OOo0 c6210OOo0OOo0, Context context, C6322oooooooo c6322oooooooo) {
        super(false, false);
        this.f16613O00ooO00oo = c6210OOo0OOo0;
        this.f16612O000oO000o = context;
        this.f16614O0O0oO0O0o = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Package";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        ApplicationInfo applicationInfo;
        String packageName = this.f16612O000oO000o.getPackageName();
        if (TextUtils.isEmpty(this.f16614O0O0oO0O0o.f16918oOoOoOoO.getZiJieCloudPkg())) {
            jSONObject.put("package", packageName);
        } else {
            this.f16613O00ooO00oo.f16562OoO0OOoO0O.debug("has zijie pkg", new Object[0]);
            jSONObject.put("package", this.f16614O0O0oO0O0o.f16918oOoOoOoO.getZiJieCloudPkg());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            int iM16484oOooOoOooO = AbstractC6218OOoOOOoO.m16484oOooOoOooO(this.f16612O000oO000o);
            jSONObject.put("app_version", !TextUtils.isEmpty(this.f16614O0O0oO0O0o.f16918oOoOoOoO.getVersion()) ? this.f16614O0O0oO0O0o.f16918oOoOoOoO.getVersion() : AbstractC6218OOoOOOoO.m16482oOOoooOOoo(this.f16612O000oO000o));
            jSONObject.put("app_version_minor", !TextUtils.isEmpty(this.f16614O0O0oO0O0o.f16918oOoOoOoO.getVersionMinor()) ? this.f16614O0O0oO0O0o.f16918oOoOoOoO.getVersionMinor() : "");
            if (this.f16614O0O0oO0O0o.f16918oOoOoOoO.getVersionCode() != 0) {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, this.f16614O0O0oO0O0o.f16918oOoOoOoO.getVersionCode());
            } else {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, iM16484oOooOoOooO);
            }
            if (this.f16614O0O0oO0O0o.f16918oOoOoOoO.getUpdateVersionCode() != 0) {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, this.f16614O0O0oO0O0o.f16918oOoOoOoO.getUpdateVersionCode());
            } else {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, iM16484oOooOoOooO);
            }
            if (this.f16614O0O0oO0O0o.f16918oOoOoOoO.getManifestVersionCode() != 0) {
                jSONObject.put("manifest_version_code", this.f16614O0O0oO0O0o.f16918oOoOoOoO.getManifestVersionCode());
            } else {
                jSONObject.put("manifest_version_code", iM16484oOooOoOooO);
            }
            if (!TextUtils.isEmpty(this.f16614O0O0oO0O0o.f16918oOoOoOoO.getAppName())) {
                jSONObject.put("app_name", this.f16614O0O0oO0O0o.f16918oOoOoOoO.getAppName());
            }
            if (!TextUtils.isEmpty(this.f16614O0O0oO0O0o.f16918oOoOoOoO.getTweakedChannel())) {
                jSONObject.put("tweaked_channel", this.f16614O0O0oO0O0o.f16918oOoOoOoO.getTweakedChannel());
            }
            PackageInfo packageInfoM16485oOooooOooo = AbstractC6218OOoOOOoO.m16485oOooooOooo(this.f16612O000oO000o, packageName, 0);
            if (packageInfoM16485oOooooOooo == null || (applicationInfo = packageInfoM16485oOooooOooo.applicationInfo) == null) {
                return true;
            }
            int i = applicationInfo.labelRes;
            if (i <= 0) {
                return true;
            }
            try {
                jSONObject.put("display_name", this.f16612O000oO000o.getString(i));
                return true;
            } catch (Throwable unused) {
                return true;
            }
        } catch (Throwable th) {
            this.f16613O00ooO00oo.f16562OoO0OOoO0O.error("Load package info failed.", th, new Object[0]);
            return false;
        }
    }
}
