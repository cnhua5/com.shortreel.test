package p186o00o0o00o0;

import com.bytedance.applog.profile.UserProfileCallback;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oO0o0ǔoO0o0Цǔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6273oO0o0oO0o0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String[] f16749oOooOoOooO = {TTVideoEngineInterface.PLAY_API_KEY_APPID, "region", "os", "package", "app_version", "sdk_version", "os_version", "device_model", IVideoEventLogger.LOG_CALLBCK_RESOLUTION, "language", "timezone", "access", "display_name", "channel", "carrier", "app_language", "app_region", "tz_name", "tz_offset", "install_id", "openudid", "rom", "manifest_version_code", "device_manufacturer", "clientudid", "sig_hash", "display_density", "os_api", TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, "density_dpi", TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, "sim_serial_number", "release_build", "udid", "cpu_abi", "google_aid"};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String[] f16750oOooooOooo = {"setOnce", "synchronize"};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f16748oOoOoOoO = {-1, -1};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final long[] f16747oOOoooOOoo = {-1, -1};

    /* renamed from: o00o0Ʃo00o0శƩ.oO0o0ǔoO0o0Цǔ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements UserProfileCallback {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ UserProfileCallback f16751oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ int f16752oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ JSONObject f16753oOooooOooo;

        public oOooOoOooO(int i, JSONObject jSONObject, UserProfileCallback userProfileCallback) {
            this.f16752oOooOoOooO = i;
            this.f16753oOooooOooo = jSONObject;
            this.f16751oOoOoOoO = userProfileCallback;
        }

        @Override // com.bytedance.applog.profile.UserProfileCallback
        public void onFail(int i) {
            this.f16751oOoOoOoO.onFail(i);
        }

        @Override // com.bytedance.applog.profile.UserProfileCallback
        public void onSuccess() {
            AbstractC6273oO0o0oO0o0.f16748oOoOoOoO[this.f16752oOooOoOooO] = this.f16753oOooooOooo.toString().hashCode();
            AbstractC6273oO0o0oO0o0.f16747oOOoooOOoo[this.f16752oOooOoOooO] = System.currentTimeMillis();
            this.f16751oOoOoOoO.onSuccess();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0107 A[Catch: JSONException -> 0x00ec, TryCatch #0 {JSONException -> 0x00ec, blocks: (B:36:0x00f5, B:38:0x0100, B:40:0x0107, B:41:0x011c, B:31:0x00e1, B:35:0x00f0, B:28:0x00c2), top: B:57:0x00be, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0146  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m16575oOooOoOooO(com.bytedance.bdtracker.C2763oOooooOooo r25, int r26, org.json.JSONObject r27, com.bytedance.applog.profile.UserProfileCallback r28, android.os.Handler r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.AbstractC6273oO0o0oO0o0.m16575oOooOoOooO(com.bytedance.bdtracker.oOoooĚoOoooюĚ, int, org.json.JSONObject, com.bytedance.applog.profile.UserProfileCallback, android.os.Handler, boolean):void");
    }
}
