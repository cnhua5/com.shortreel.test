package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.pandora.ttlicense2.LicenseManager;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.BareVideoInfo;
import com.ss.ttvideoengine.model.BareVideoModel;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.model.VideoAdaptiveInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.source.VideoModelSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import org.json.JSONArray;
import org.json.JSONObject;
import p270oOOooOOo.oOooOoOooO;

/* loaded from: classes4.dex */
public final class s {
    static a a;
    private static String b;

    /* renamed from: com.bytedance.sdk.shortplay.a.s$1 */
    public static class AnonymousClass1 implements LicenseManager.Callback {
        @Override // com.pandora.ttlicense2.LicenseManager.Callback
        public final void onLicenseLoadError(String str, Exception exc, boolean z) {
            e.a("license load error, " + str + ", " + z, exc);
        }

        @Override // com.pandora.ttlicense2.LicenseManager.Callback
        public final void onLicenseLoadRetry(String str) {
            e.a("license load retry, ", str);
        }

        @Override // com.pandora.ttlicense2.LicenseManager.Callback
        public final void onLicenseLoadSuccess(String str, String str2) {
            e.a("license load success, id is ", str2);
        }

        @Override // com.pandora.ttlicense2.LicenseManager.Callback
        public final void onLicenseUpdateError(String str, Exception exc, boolean z) {
            e.a("license update error, " + str + ", " + z, exc);
        }

        @Override // com.pandora.ttlicense2.LicenseManager.Callback
        public final void onLicenseUpdateRetry(String str) {
            e.a("license update retry, ", str);
        }

        @Override // com.pandora.ttlicense2.LicenseManager.Callback
        public final void onLicenseUpdateSuccess(String str, String str2) {
            e.a("license update success, ", str, ", ", str2);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.s$2 */
    public static class AnonymousClass2 implements Comparator<Resolution> {
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Resolution resolution, Resolution resolution2) {
            return resolution2.getIndex() - resolution.getIndex();
        }
    }

    public static class a {
        String a;
        int b;
        String c;
        long d;
        long e;

        public static a a(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            a aVar = new a();
            try {
                aVar.a = jSONObject.optString("Id");
                aVar.b = jSONObject.optInt("Type");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Modules");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() != 1 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                    return aVar;
                }
                aVar.c = jSONObjectOptJSONObject.optString("Edition");
                aVar.d = jSONObjectOptJSONObject.optLong("StartTime");
                aVar.e = jSONObjectOptJSONObject.optLong("ExpireTime");
                return aVar;
            } catch (Exception e) {
                e.a("parse lic exception", e);
                return aVar;
            }
        }

        public final String toString() {
            return "id='" + this.a + "', type=" + this.b + ", edition='" + this.c + "', startTime=" + this.d + ", expireTime=" + this.e;
        }
    }

    @Nullable
    public static com.bytedance.sdk.shortplay.a.c.a a(String str, JSONArray jSONArray) {
        if (TextUtils.isEmpty(str) || jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long jOptLong = 0;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                jOptLong = jSONObjectOptJSONObject.optLong("Duration");
                String strOptString = jSONObjectOptJSONObject.optString(VideoAdaptiveInfo.KEY_MAIN_PLAY_URL);
                String strOptString2 = jSONObjectOptJSONObject.optString(VideoAdaptiveInfo.KEY_BACKUP_PLAY_URL);
                arrayList.add(new BareVideoInfo.Builder().spadea(jSONObjectOptJSONObject.optString("PlayAuth")).duration(jOptLong).mediaType(VideoRef.TYPE_VIDEO).urls(Arrays.asList(strOptString, strOptString2)).fileHash(g.c(strOptString + strOptString2)).bitrate(jSONObjectOptJSONObject.optLong(BarrageMaskInfo.KEY_VER4_MASK_BITRATE)).resolution(a(jSONObjectOptJSONObject.optString("Definition"))).vWidth(jSONObjectOptJSONObject.optInt("Width")).vHeight(jSONObjectOptJSONObject.optInt("Height")).format(jSONObjectOptJSONObject.optString(SubInfo.KEY_FORMAT)).codecType(jSONObjectOptJSONObject.optString("Codec")).build());
            }
        }
        BareVideoModel bareVideoModelBuild = !arrayList.isEmpty() ? new BareVideoModel.Builder().vid(str).duration(jOptLong).setVideoInfos(arrayList).adaptive(true).build() : null;
        if (bareVideoModelBuild == null) {
            return null;
        }
        return new com.bytedance.sdk.shortplay.a.c.a(bareVideoModelBuild, jOptLong);
    }

    private static Resolution b(i iVar) {
        BareVideoModel bareVideoModel;
        Resolution[] supportResolutions;
        com.bytedance.sdk.shortplay.a.c.a aVar = iVar.c;
        if (aVar == null || (bareVideoModel = aVar.a) == null || (supportResolutions = bareVideoModel.getSupportResolutions()) == null || supportResolutions.length <= 0) {
            return null;
        }
        Resolution resolution = m.a;
        if (resolution != null) {
            for (Resolution resolution2 : supportResolutions) {
                if (resolution == resolution2) {
                    return resolution;
                }
            }
        }
        if (supportResolutions.length > 1) {
            Arrays.sort(supportResolutions, new Comparator<Resolution>() { // from class: com.bytedance.sdk.shortplay.a.s.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Resolution resolution3, Resolution resolution22) {
                    return resolution22.getIndex() - resolution3.getIndex();
                }
            });
            int iB = com.bytedance.sdk.shortplay.a.e.a.b();
            if (iB == 0) {
                int iA = com.bytedance.sdk.shortplay.a.e.a.a();
                if (iA == 5) {
                    return supportResolutions[1];
                }
                if (iA == 4 && supportResolutions.length > 2) {
                    return supportResolutions[2];
                }
            } else if (iB == 1) {
                return supportResolutions[0];
            }
        }
        return supportResolutions[supportResolutions.length - 1];
    }

    private static Resolution a(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (Resolution resolution : Resolution.getAllResolutions()) {
                if (resolution.toString(VideoRef.TYPE_VIDEO).equalsIgnoreCase(str)) {
                    return resolution;
                }
            }
        }
        return Resolution.Undefine;
    }

    private static boolean b() {
        boolean z = oOooOoOooO.m18097O0O0oO0O0o() == null;
        if (z) {
            e.a("vod sdk not init");
        }
        return z;
    }

    @Nullable
    public static TTVideoEngine a(Context context, i iVar, boolean z) {
        VideoModelSource videoModelSourceA;
        TTVideoEngine tTVideoEngineA;
        if (b() || (videoModelSourceA = a(iVar)) == null) {
            return null;
        }
        if (!z && (tTVideoEngineA = q.a(iVar)) != null) {
            return tTVideoEngineA;
        }
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context, 0);
        tTVideoEngine.setIntOption(21, 1);
        tTVideoEngine.setIntOption(602, 200);
        tTVideoEngine.setIntOption(5000, 1);
        tTVideoEngine.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SEG_ERROR, 1);
        tTVideoEngine.setLooping(true);
        tTVideoEngine.setStrategySource(videoModelSourceA);
        return tTVideoEngine;
    }

    @Nullable
    private static VideoModelSource a(i iVar) {
        com.bytedance.sdk.shortplay.a.c.a aVar;
        if (iVar == null || TextUtils.isEmpty(iVar.b.vid) || (aVar = iVar.c) == null || aVar.a == null) {
            return null;
        }
        return new VideoModelSource.Builder().setVid(iVar.b.vid).setVideoModel(iVar.c.a).setResolution(b(iVar)).build();
    }

    public static String a() {
        if (b == null) {
            b = oOooOoOooO.m18099O0Oo0O0Oo0();
        }
        return b;
    }
}
