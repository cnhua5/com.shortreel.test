package sg.bigo.ads.controller.c;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import org.json.JSONObject;
import sg.bigo.ads.api.core.o;

/* loaded from: classes6.dex */
public final class r implements o.c {
    private final int a;
    private final int b;
    private final String c;

    public r(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optInt(SRStrategy.MEDIAINFO_KEY_WIDTH);
        this.b = jSONObject.optInt(CmcdData.STREAMING_FORMAT_HLS);
        this.c = jSONObject.optString("data");
    }

    @Override // sg.bigo.ads.api.core.o.c
    public final int a() {
        return this.a;
    }

    @Override // sg.bigo.ads.api.core.o.c
    public final int b() {
        return this.b;
    }

    @Override // sg.bigo.ads.api.core.o.c
    public final String c() {
        return this.c;
    }
}
