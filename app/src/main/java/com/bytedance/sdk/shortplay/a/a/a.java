package com.bytedance.sdk.shortplay.a.a;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a extends e {
    private b a;

    public a(@NonNull FrameLayout frameLayout) {
        super(frameLayout);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a() throws JSONException {
        b bVar = this.a;
        if (bVar == null || bVar.d) {
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("index", this.a.c);
        } catch (JSONException unused) {
        }
        final ShortPlay shortPlay = this.a.b;
        if (com.bytedance.sdk.shortplay.a.d.a != null && shortPlay != null) {
            com.bytedance.sdk.shortplay.a.d.a("native_ad_show", (i) null, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.d.3
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() throws JSONException {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    try {
                        jSONObject2.put("category_id", d.a(shortPlay.categories));
                        jSONObject2.put("shortplay_id", shortPlay.id);
                        jSONObject2.put("shortplay_language", shortPlay.language);
                    } catch (JSONException unused2) {
                    }
                    return jSONObject2;
                }
            });
        }
        this.a.d = true;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void b() {
        super.b();
        if (this.a != null) {
            this.a = null;
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(c cVar, Object obj) {
        if (cVar instanceof b) {
            View view = this.itemView;
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
                View view2 = ((b) cVar).a;
                ViewParent parent = view2.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view2);
                }
                ((ViewGroup) this.itemView).addView(view2, new ViewGroup.LayoutParams(-1, -1));
            }
            this.a = (b) cVar;
        }
    }
}
