package com.kwai.network.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.c6;
import com.kwai.network.a.d0;
import com.kwai.network.a.l;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class qr implements d0.a {

    @NonNull
    public final Context a;

    @Nullable
    public String b;

    @Nullable
    public String c;
    public boolean d;

    @Nullable
    public l f;

    @Nullable
    public d0.a.e g;

    @Nullable
    public d0.a.b h;

    @Nullable
    public d0.a.InterfaceC0335a i;

    @Nullable
    public d0.a.f j;

    @Nullable
    public d0.a.g k;

    @Nullable
    public d0.a.c l;

    @Nullable
    public d0.a.d m;

    @Nullable
    public d0.a.h n;
    public boolean e = false;
    public long o = 0;

    public qr(@NonNull Context context) {
        this.a = context;
    }

    public boolean a(int i, int i2) throws JSONException {
        sr.a(rr.c.a, "播放失败，what: " + i + ", extra: " + i2);
        String str = this.b;
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
            jSONObject.put("error_message", "播放失败");
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e) {
            nd.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e.getMessage());
        }
        ((ja) ia.f).a("alliance_media_player_error", jSONObject);
        d0.a.c cVar = this.l;
        return cVar != null && cVar.a(this, i, i2);
    }

    @Override // com.kwai.network.a.d0.a
    public void d() throws JSONException {
        if (this.f == null) {
            sr.a(rr.b.a, "MediaSource is null");
            int i = rr.b.a;
            a(i, i);
            throw new IllegalStateException("MediaSource is null");
        }
        this.o = SystemClock.elapsedRealtime();
        l lVar = this.f;
        l.b bVar = lVar.a;
        String str = bVar == l.b.URL ? lVar.b : lVar.c;
        if (bVar == l.b.MANIFEST) {
            ArrayList arrayList = (ArrayList) sr.a(str);
            str = !arrayList.isEmpty() ? (String) arrayList.get(0) : null;
        }
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e) {
            nd.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e.getMessage());
        }
        ((ja) ia.f).a("alliance_media_player_prepare", jSONObject);
        if (TextUtils.isEmpty(str)) {
            sr.a(rr.b.a, "MediaSource url is null");
            throw new IllegalStateException("MediaSource url is null");
        }
        this.b = str;
        this.c = str;
    }

    public void h() throws JSONException {
        pk pkVar;
        zk zkVar;
        nd.d("ks_ad_video_log", "notifyOnFirstFrame");
        long jElapsedRealtime = this.o > 0 ? SystemClock.elapsedRealtime() - this.o : 0L;
        String str = this.b;
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("duration_ms", jElapsedRealtime);
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e) {
            nd.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e.getMessage());
        }
        ((ja) ia.f).a("alliance_media_player_first_frame", jSONObject);
        d0.a.h hVar = this.n;
        if (hVar == null || (zkVar = (pkVar = (pk) ((c6.a) hVar).a).a) == null) {
            return;
        }
        zkVar.a(3);
        Iterator<al> it = pkVar.b.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public final void i() throws JSONException {
        nd.d("ks_ad_video_log", "notifyOnPrepared");
        long jElapsedRealtime = this.o > 0 ? SystemClock.elapsedRealtime() - this.o : 0L;
        String str = this.b;
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("duration_ms", jElapsedRealtime);
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e) {
            nd.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e.getMessage());
        }
        ((ja) ia.f).a("alliance_media_player_prepared", jSONObject);
        this.d = true;
        d0.a.e eVar = this.g;
        if (eVar != null) {
            eVar.a(this);
        }
        if (this.e) {
            start();
        }
    }

    public void j() {
        this.o = 0L;
        this.g = null;
        this.h = null;
        this.j = null;
        this.i = null;
        this.k = null;
        this.m = null;
        this.l = null;
    }
}
