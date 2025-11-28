package sg.bigo.ads.ad.banner;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.AdSize;

/* loaded from: classes8.dex */
public final class a {
    @NonNull
    public static JSONArray a(@NonNull List<AdSize> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (AdSize adSize : list) {
            if (adSize != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(SRStrategy.MEDIAINFO_KEY_WIDTH, adSize.getWidth());
                    jSONObject.put(CmcdData.STREAMING_FORMAT_HLS, adSize.getHeight());
                    jSONObject.put(IVideoEventLogger.LOG_CALLBACK_TIME, AdSize.ADAPTIVE.equals(adSize.a) ? 1 : 0);
                } catch (JSONException unused) {
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }
}
