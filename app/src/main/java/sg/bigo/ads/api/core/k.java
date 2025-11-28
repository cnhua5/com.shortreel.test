package sg.bigo.ads.api.core;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k implements sg.bigo.ads.api.a.f {
    private final int a;
    private final int b;
    private final String c;
    private final String d;

    public k(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optInt(SRStrategy.MEDIAINFO_KEY_WIDTH);
        this.b = jSONObject.optInt(CmcdData.STREAMING_FORMAT_HLS);
        this.c = jSONObject.optString("url");
        this.d = jSONObject.optString("md5");
    }

    @Override // sg.bigo.ads.api.a.f
    public final int a() {
        return this.a;
    }

    @Override // sg.bigo.ads.api.a.f
    public final int b() {
        return this.b;
    }

    @Override // sg.bigo.ads.api.a.f
    public final String c() {
        return this.c;
    }
}
