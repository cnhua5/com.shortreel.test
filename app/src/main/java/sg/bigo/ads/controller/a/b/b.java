package sg.bigo.ads.controller.a.b;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.g;
import sg.bigo.ads.controller.b.h;
import sg.bigo.ads.controller.g.l;

/* loaded from: classes6.dex */
public final class b extends c {

    /* renamed from: sg.bigo.ads.controller.a.b.b$1 */
    public class AnonymousClass1 extends sg.bigo.ads.controller.b {
        final /* synthetic */ Pair a;

        public AnonymousClass1(Pair pair) {
            pair = pair;
        }

        @Override // sg.bigo.ads.controller.e
        public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
            b.this.h.set(false);
            b.this.a(pair, c.a(i3));
        }

        @Override // sg.bigo.ads.controller.b
        public final void a(int i, @NonNull String str) {
            b.this.h.set(false);
            b.this.a(pair, false);
        }
    }

    public b(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar) {
        super(bVar, gVar, dVar, hVar);
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.common.n.e a() {
        return sg.bigo.ads.common.u.a.e.c();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.controller.a.a.b b() {
        return this.b.a.h;
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final void a(Pair<String, Integer> pair) throws JSONException {
        if (this.b == null || this.c == null || pair == null) {
            return;
        }
        this.h.set(true);
        HashMap map = new HashMap();
        try {
            HashMap map2 = new HashMap();
            map2.put("type", "1");
            map2.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, pair.first);
            map2.put("retry_times", String.valueOf(i.a.y()));
            map2.put("retry_interval", String.valueOf(i.a.z()));
            map2.put("next_retry_interval", String.valueOf(i.a.A()));
            map2.put("cur_retry_time", String.valueOf(pair.second));
            map2.put("uuid", this.c.X());
            map2.put("action", "2");
            sg.bigo.ads.common.g.b.b bVarA = sg.bigo.ads.core.d.b.b.b("06002067", map2).a(this.c, 0L);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_id", bVarA.b);
            jSONObject.put("event_info", bVarA.c);
            jSONArray.put(jSONObject);
            map.put("sdk_events", jSONArray);
        } catch (Exception unused) {
        }
        l lVar = new l(map, this.c, this.b, new sg.bigo.ads.controller.b() { // from class: sg.bigo.ads.controller.a.b.b.1
            final /* synthetic */ Pair a;

            public AnonymousClass1(Pair pair2) {
                pair = pair2;
            }

            @Override // sg.bigo.ads.controller.e
            public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
                b.this.h.set(false);
                b.this.a(pair, c.a(i3));
            }

            @Override // sg.bigo.ads.controller.b
            public final void a(int i, @NonNull String str) {
                b.this.h.set(false);
                b.this.a(pair, false);
            }
        });
        lVar.i = (String) pair2.first;
        lVar.b();
    }
}
