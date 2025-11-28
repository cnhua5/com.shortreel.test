package sg.bigo.ads.controller.c;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import org.json.JSONObject;
import sg.bigo.ads.api.core.i;

/* loaded from: classes6.dex */
public final class h implements i.b {
    private final int a;
    private final int b;
    private final String c;

    public h(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optInt(SRStrategy.MEDIAINFO_KEY_WIDTH);
        this.b = jSONObject.optInt(CmcdData.STREAMING_FORMAT_HLS);
        this.c = jSONObject.optString("data");
    }

    @Override // sg.bigo.ads.api.core.i.b
    public final int a() {
        return this.a;
    }

    @Override // sg.bigo.ads.api.core.i.b
    public final int b() {
        return this.b;
    }

    @Override // sg.bigo.ads.api.core.i.b
    public final String c() {
        return this.c;
    }
}
