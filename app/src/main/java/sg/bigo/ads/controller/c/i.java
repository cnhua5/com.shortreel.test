package sg.bigo.ads.controller.c;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import org.json.JSONObject;
import sg.bigo.ads.api.core.o;

/* loaded from: classes6.dex */
public final class i implements o.a {
    private final int a;
    private final int b;
    private final String c;
    private final String d;

    public i(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optInt(SRStrategy.MEDIAINFO_KEY_WIDTH);
        this.b = jSONObject.optInt(CmcdData.STREAMING_FORMAT_HLS);
        this.c = jSONObject.optString("url");
        this.d = jSONObject.optString("md5");
    }

    @Override // sg.bigo.ads.api.core.o.a
    public final int a() {
        return this.a;
    }

    @Override // sg.bigo.ads.api.core.o.a
    public final int b() {
        return this.b;
    }

    @Override // sg.bigo.ads.api.core.o.a
    public final String c() {
        return this.c;
    }
}
