package p186o00o0o00o0;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.AsyncTask;
import android.widget.Toast;
import com.bytedance.applog.IPicker;
import com.bytedance.applog.simulate.SimulateLaunchActivity;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O00oȗO00oǁȗ */
/* loaded from: classes3.dex */
public class O00oO00o extends AsyncTask {

    /* renamed from: O000oŠO000o͗Š */
    public String f16405O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public String f16406O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C6210OOo0OOo0 f16407O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public String f16408oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public String f16409oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public int f16410oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public int f16411oOooooOooo;

    public O00oO00o(C6210OOo0OOo0 c6210OOo0OOo0) {
        this.f16407O0O0oO0O0o = c6210OOo0OOo0;
        c6210OOo0OOo0.f16545O0o00O0o00.f16843oOooOoOooO = SimulateLaunchActivity.entryUrlPrefix;
        this.f16406O00ooO00oo = SimulateLaunchActivity.entryType;
        this.f16409oOoOoOoO = SimulateLaunchActivity.entryQrParam;
        this.f16405O000oO000o = c6210OOo0OOo0.getDid();
        String str = (String) c6210OOo0OOo0.getHeaderValue(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, null, String.class);
        if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(str)) {
            String[] strArrSplit = str.split(TextureRenderKeys.KEY_IS_X);
            this.f16411oOooooOooo = Integer.parseInt(strArrSplit[0]);
            this.f16410oOooOoOooO = Integer.parseInt(strArrSplit[1]);
        }
        PackageInfo packageInfoM16485oOooooOooo = AbstractC6218OOoOOOoO.m16485oOooooOooo(c6210OOo0OOo0.f16548O0oO0O0oO0, c6210OOo0OOo0.f16548O0oO0O0oO0.getApplicationInfo().packageName, 0);
        this.f16408oOOoooOOoo = packageInfoM16485oOooooOooo != null ? packageInfoM16485oOooooOooo.versionName : "1.0.0";
        c6210OOo0OOo0.f16562OoO0OOoO0O.debug(Collections.singletonList("SimulateLoginTask"), "Simulate task init success", new Object[0]);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m16346oOooOoOooO(C6210OOo0OOo0 c6210OOo0OOo0) {
        new O00oO00o(c6210OOo0OOo0).execute(new Void[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r28) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.O00oO00o.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = (JSONObject) obj;
        this.f16407O0O0oO0O0o.f16562OoO0OOoO0O.debug(Collections.singletonList("SimulateLoginTask"), "Simulate login with response: {}", jSONObject);
        if (jSONObject == null) {
            Toast.makeText(this.f16407O0O0oO0O0o.f16548O0oO0O0oO0, "Launch event verification failed for server no response", 1).show();
            return;
        }
        String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
        String strOptString2 = jSONObject.optString("Set-Cookie");
        int iOptInt = jSONObject.optInt("status");
        if (SimulateLaunchActivity.entryMode == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            this.f16406O00ooO00oo = jSONObjectOptJSONObject.optString("mode", "").equals("log") ? SimulateLaunchActivity.DEBUG_LOG : SimulateLaunchActivity.BIND_QUERY;
        }
        if (iOptInt == 0 && "OK".equals(strOptString)) {
            if (SimulateLaunchActivity.DEBUG_LOG.equals(this.f16406O00ooO00oo)) {
                this.f16407O0O0oO0O0o.setRangersEventVerifyEnable(true, strOptString2);
                return;
            }
            IPicker picker = (this.f16407O0O0oO0O0o.getInitConfig() == null || this.f16407O0O0oO0O0o.getInitConfig().getPicker() == null) ? null : this.f16407O0O0oO0O0o.getInitConfig().getPicker();
            if (picker != null) {
                picker.setMarqueeCookie(strOptString2);
            }
            this.f16407O0O0oO0O0o.startSimulator(strOptString2);
            return;
        }
        if (iOptInt == 0 || !AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(jSONObject.optString(PglCryptUtils.KEY_MESSAGE))) {
            this.f16407O0O0oO0O0o.f16562OoO0OOoO0O.warn(Collections.singletonList("SimulateLoginTask"), "Start simulator failed, please check server response: {}", jSONObject);
            return;
        }
        Application application = this.f16407O0O0oO0O0o.f16548O0oO0O0oO0;
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("Launch event verify failed: ");
        sbM16348oOooooOooo.append(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
        Toast.makeText(application, sbM16348oOooooOooo.toString(), 1).show();
    }
}
