package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r implements VideoEngineCallback, VideoEngineInfoListener, VideoInfoListener {

    @Nullable
    public TTVideoEngine a;
    public i b;

    @Nullable
    public a c;
    public boolean d;
    public Surface e;
    public IVideoModel f;
    private final Context g;
    private final View h;
    private final PSSDK.DetailPageConfig i;
    private final com.bytedance.sdk.shortplay.a.a.h j;
    private int k;
    private int l;
    private long m;
    private long n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private long t;
    private boolean u;
    private int v;

    /* renamed from: com.bytedance.sdk.shortplay.a.r$1 */
    public class AnonymousClass1 implements d.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;

        public AnonymousClass1(boolean z, String str) {
            z = z;
            str = str;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("reason", z ? 2 : 1);
                jSONObject.put("action_id", str);
                if (!z) {
                    r.this.j.a(jSONObject);
                }
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$10 */
    public class AnonymousClass10 extends n.a {
        final /* synthetic */ TTVideoEngine a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(String str, TTVideoEngine tTVideoEngine) {
            super(str);
            tTVideoEngine = tTVideoEngine;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.a(r.this, tTVideoEngine);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$11 */
    public class AnonymousClass11 extends n.a {
        final /* synthetic */ TTVideoEngine a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(String str, TTVideoEngine tTVideoEngine) {
            super(str);
            tTVideoEngine = tTVideoEngine;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.d(r.this);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$12 */
    public class AnonymousClass12 implements d.a {
        final /* synthetic */ String a;

        public AnonymousClass12(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("action_id", str);
                jSONObject.put("start_play_cost_time", r.this.n);
                jSONObject.put("is_pre_render", r.this.p);
                jSONObject.put("is_hit_cache", r.this.q);
                r.this.j.a(jSONObject);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$13 */
    public class AnonymousClass13 implements d.a {
        final /* synthetic */ long a;

        public AnonymousClass13(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_pre_render", r.this.p);
                jSONObject.put("is_hit_cache", r.this.q);
                long jC = r.this.j.c(r.this.b);
                jSONObject.put("duration", j - jC);
                int i = 1;
                jSONObject.put("scene", r.this.i.playSingleItem ? 1 : 2);
                if (r.this.b.i > r.this.b.h) {
                    jSONObject.put("unlock_duration", r.this.b.i - r.this.b.h);
                }
                r.this.b.h = 0L;
                r.this.b.i = 0L;
                if (r.this.b.f >= jC) {
                    jSONObject.put("net_duration", r.this.b.g - r.this.b.f);
                } else if (r.this.b.g > jC) {
                    jSONObject.put("net_duration", r.this.b.g - jC);
                }
                r.this.b.f = 0L;
                r.this.b.g = 0L;
                if (r.this.b.b.index != r.this.i.startPlayIndex) {
                    i = 0;
                }
                jSONObject.put("is_start_index", i);
                r.this.j.a(jSONObject);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$14 */
    public class AnonymousClass14 extends n.a {
        final /* synthetic */ TTVideoEngine a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(String str, TTVideoEngine tTVideoEngine) {
            super(str);
            tTVideoEngine = tTVideoEngine;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.j(r.this);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$2 */
    public class AnonymousClass2 implements PSSDK.ActionResultListener {
        final /* synthetic */ Error a;

        /* renamed from: com.bytedance.sdk.shortplay.a.r$2$1 */
        public class AnonymousClass1 extends n.a {
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                r.a(r.this, error);
            }
        }

        public AnonymousClass2(Error error) {
            error = error;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
        public final void onFail(PSSDK.ErrorInfo errorInfo) {
            n.b(new n.a("onError") { // from class: com.bytedance.sdk.shortplay.a.r.2.1
                public AnonymousClass1(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    r.a(r.this, error);
                }
            });
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
        public final void onSuccess() {
            r.this.a = null;
            r.this.a(true);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$3 */
    public class AnonymousClass3 extends n.a {
        final /* synthetic */ Error a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, Error error) {
            super(str);
            error = error;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.a(r.this, error);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$4 */
    public class AnonymousClass4 extends n.a {
        final /* synthetic */ PSSDK.VideoPlayInfo a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, PSSDK.VideoPlayInfo videoPlayInfo) {
            super(str);
            videoPlayInfo = videoPlayInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.this.c.a(videoPlayInfo);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$5 */
    public class AnonymousClass5 implements SeekCompletionListener {
        public AnonymousClass5() {
        }

        @Override // com.ss.ttvideoengine.SeekCompletionListener
        public final void onCompletion(boolean z) {
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$6 */
    public class AnonymousClass6 implements d.a {
        final /* synthetic */ Resolution a;
        final /* synthetic */ Resolution b;

        public AnonymousClass6(Resolution resolution, Resolution resolution2) {
            currentResolution = resolution;
            resolution = resolution2;
        }

        @Override // com.bytedance.sdk.shortplay.a.d.a
        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                Resolution resolution = currentResolution;
                jSONObject.put("current_resolution", resolution != null ? resolution.toString(VideoRef.TYPE_VIDEO) : "");
                jSONObject.put("target_resolution", resolution.toString(VideoRef.TYPE_VIDEO));
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$7 */
    public class AnonymousClass7 extends n.a {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, int i) {
            super(str);
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.this.c.b(i);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$8 */
    public class AnonymousClass8 extends n.a {
        final /* synthetic */ TTVideoEngine a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, TTVideoEngine tTVideoEngine, int i) {
            super(str);
            tTVideoEngine = tTVideoEngine;
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.a(r.this, i);
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.r$9 */
    public class AnonymousClass9 extends n.a {
        final /* synthetic */ TTVideoEngine a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(String str, TTVideoEngine tTVideoEngine) {
            super(str);
            tTVideoEngine = tTVideoEngine;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r.c(r.this);
        }
    }

    public interface a {
        void a(int i);

        void a(long j);

        void a(PSSDK.VideoPlayInfo videoPlayInfo);

        void a(Error error);

        void a_();

        void b(int i);

        void b_();

        void c();

        void d();

        void e();
    }

    public r(Context context, View view, PSSDK.DetailPageConfig detailPageConfig, com.bytedance.sdk.shortplay.a.a.h hVar) {
        this.g = context;
        this.h = view;
        this.i = detailPageConfig;
        this.j = hVar;
    }

    public static /* synthetic */ void c(r rVar) {
        a aVar = rVar.c;
        if (aVar != null) {
            aVar.e();
        }
    }

    public static /* synthetic */ void d(r rVar) {
        a aVar = rVar.c;
        if (aVar != null) {
            aVar.a_();
        }
    }

    private void g() {
        int playbackState;
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            playbackState = tTVideoEngine.getPlaybackState();
            if (playbackState == 1) {
                return;
            }
        } else {
            playbackState = 0;
        }
        d.a("player_play", this.b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.1
            final /* synthetic */ boolean a;
            final /* synthetic */ String b;

            public AnonymousClass1(boolean z, String str) {
                z = z;
                str = str;
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", z ? 2 : 1);
                    jSONObject.put("action_id", str);
                    if (!z) {
                        r.this.j.a(jSONObject);
                    }
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }

    public static /* synthetic */ void j(r rVar) {
        a aVar = rVar.c;
        if (aVar != null) {
            aVar.d();
        }
    }

    public final long f() {
        if (this.t <= 0) {
            return 0L;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.t;
        this.t = 0L;
        return jElapsedRealtime;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        n.b(new n.a("onCompletion") { // from class: com.bytedance.sdk.shortplay.a.r.14
            final /* synthetic */ TTVideoEngine a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass14(String str, TTVideoEngine tTVideoEngine2) {
                super(str);
                tTVideoEngine = tTVideoEngine2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r.j(r.this);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        i iVar;
        int i2 = i / 1000;
        if (i2 == this.k) {
            return;
        }
        this.k = i2;
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(i2);
        }
        boolean z = this.i.playSingleItem;
        if (!z && !this.r && this.k >= 10.0f && !z) {
            this.r = true;
            q.b(this.b);
        }
        com.bytedance.sdk.shortplay.a.a.h hVar = this.j;
        if (hVar == null || (iVar = this.b) == null) {
            return;
        }
        hVar.onProgressChange(iVar.a, iVar.b.index, this.k, tTVideoEngine.getDuration() / 1000);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(Error error) {
        i iVar;
        int i = error.code;
        if ((i != -499897 && i != -499898) || (iVar = this.b) == null || iVar.d || iVar.e) {
            n.b(new n.a("onError") { // from class: com.bytedance.sdk.shortplay.a.r.3
                final /* synthetic */ Error a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(String str, Error error2) {
                    super(str);
                    error = error2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    r.a(r.this, error);
                }
            });
        } else {
            iVar.d = true;
            f.a(iVar, new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.r.2
                final /* synthetic */ Error a;

                /* renamed from: com.bytedance.sdk.shortplay.a.r$2$1 */
                public class AnonymousClass1 extends n.a {
                    public AnonymousClass1(String str) {
                        super(str);
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        r.a(r.this, error);
                    }
                }

                public AnonymousClass2(Error error2) {
                    error = error2;
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    n.b(new n.a("onError") { // from class: com.bytedance.sdk.shortplay.a.r.2.1
                        public AnonymousClass1(String str) {
                            super(str);
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            r.a(r.this, error);
                        }
                    });
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    r.this.a = null;
                    r.this.a(true);
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel videoModel) {
        a(videoModel);
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameDraw(int i, Map map) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        n.b(new n.a("onLoadStateChanged") { // from class: com.bytedance.sdk.shortplay.a.r.8
            final /* synthetic */ TTVideoEngine a;
            final /* synthetic */ int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(String str, TTVideoEngine tTVideoEngine2, int i2) {
                super(str);
                tTVideoEngine = tTVideoEngine2;
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r.a(r.this, i);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        i iVar;
        com.bytedance.sdk.shortplay.a.c.a aVar;
        if (i == 1) {
            this.o = true;
            this.t = SystemClock.elapsedRealtime();
            if (!this.d) {
                onPrepared(tTVideoEngine);
            }
            if (this.f == null && (iVar = this.b) != null && (aVar = iVar.c) != null) {
                a(aVar.a);
            }
        }
        this.l = i;
        if (this.c != null) {
            n.b(new n.a("onPlayerStateChanged") { // from class: com.bytedance.sdk.shortplay.a.r.7
                final /* synthetic */ int a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(String str, int i2) {
                    super(str);
                    i = i2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    r.this.c.b(i);
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        this.p = false;
        this.q = false;
        this.m = SystemClock.elapsedRealtime();
        n.b(new n.a("onPrepare") { // from class: com.bytedance.sdk.shortplay.a.r.9
            final /* synthetic */ TTVideoEngine a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(String str, TTVideoEngine tTVideoEngine2) {
                super(str);
                tTVideoEngine = tTVideoEngine2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r.c(r.this);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        n.b(new n.a("onPrepared") { // from class: com.bytedance.sdk.shortplay.a.r.10
            final /* synthetic */ TTVideoEngine a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(String str, TTVideoEngine tTVideoEngine2) {
                super(str);
                tTVideoEngine = tTVideoEngine2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r.a(r.this, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(TTVideoEngine tTVideoEngine) {
        this.u = true;
        n.b(new n.a("onRenderStart") { // from class: com.bytedance.sdk.shortplay.a.r.11
            final /* synthetic */ TTVideoEngine a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(String str, TTVideoEngine tTVideoEngine2) {
                super(str);
                tTVideoEngine = tTVideoEngine2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r.d(r.this);
            }
        });
        if (this.a != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.m;
            if (j > 0) {
                this.n = jElapsedRealtime - j;
            } else {
                this.n = 0L;
            }
            d.a("player_render_start", this.b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.12
                final /* synthetic */ String a;

                public AnonymousClass12(String str) {
                    str = str;
                }

                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("action_id", str);
                        jSONObject.put("start_play_cost_time", r.this.n);
                        jSONObject.put("is_pre_render", r.this.p);
                        jSONObject.put("is_hit_cache", r.this.q);
                        r.this.j.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
            d.a("player_user_exp_time", this.b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.13
                final /* synthetic */ long a;

                public AnonymousClass13(long jElapsedRealtime2) {
                    j = jElapsedRealtime2;
                }

                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("is_pre_render", r.this.p);
                        jSONObject.put("is_hit_cache", r.this.q);
                        long jC = r.this.j.c(r.this.b);
                        jSONObject.put("duration", j - jC);
                        int i = 1;
                        jSONObject.put("scene", r.this.i.playSingleItem ? 1 : 2);
                        if (r.this.b.i > r.this.b.h) {
                            jSONObject.put("unlock_duration", r.this.b.i - r.this.b.h);
                        }
                        r.this.b.h = 0L;
                        r.this.b.i = 0L;
                        if (r.this.b.f >= jC) {
                            jSONObject.put("net_duration", r.this.b.g - r.this.b.f);
                        } else if (r.this.b.g > jC) {
                            jSONObject.put("net_duration", r.this.b.g - jC);
                        }
                        r.this.b.f = 0L;
                        r.this.b.g = 0L;
                        if (r.this.b.b.index != r.this.i.startPlayIndex) {
                            i = 0;
                        }
                        jSONObject.put("is_start_index", i);
                        r.this.j.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        if (videoEngineInfos != null && videoEngineInfos.getKey().equals(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE)) {
            videoEngineInfos.getUsingMDLPlayTaskKey();
            this.q = videoEngineInfos.getUsingMDLHitCacheSize() > 0;
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoURLRouteFailed(Error error, String str) {
    }

    public final void a() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() == 2) {
            return;
        }
        this.a.pause();
    }

    public final boolean c() {
        return this.a != null && this.l == 2;
    }

    public final boolean d() {
        return this.o && this.u;
    }

    public final void e() {
        this.o = false;
        this.u = false;
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null && !tTVideoEngine.isReleased()) {
            this.a.releaseAsync();
        }
        this.v = 0;
    }

    public final void a(int i) {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine == null) {
            this.v = i;
        } else {
            tTVideoEngine.seekTo(i * 1000, new SeekCompletionListener() { // from class: com.bytedance.sdk.shortplay.a.r.5
                public AnonymousClass5() {
                }

                @Override // com.ss.ttvideoengine.SeekCompletionListener
                public final void onCompletion(boolean z) {
                }
            });
        }
    }

    public final void b(boolean z) {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIsMute(z);
        }
    }

    public final void a(i iVar) {
        this.b = iVar;
        this.o = false;
        this.u = false;
        this.d = false;
        this.s = false;
        this.r = false;
        this.p = false;
        this.q = false;
    }

    public final boolean b() {
        TTVideoEngine tTVideoEngine;
        return (this.l != 1 || (tTVideoEngine = this.a) == null || tTVideoEngine.isReleased()) ? false : true;
    }

    public static /* synthetic */ void a(r rVar, int i) {
        a aVar;
        if (i == 0) {
            a aVar2 = rVar.c;
            if (aVar2 != null) {
                aVar2.c();
                return;
            }
            return;
        }
        if (i == 1) {
            a aVar3 = rVar.c;
            if (aVar3 != null) {
                aVar3.c();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (aVar = rVar.c) != null) {
                aVar.c();
                return;
            }
            return;
        }
        a aVar4 = rVar.c;
        if (aVar4 != null) {
            aVar4.b_();
        }
    }

    public static /* synthetic */ void a(r rVar, TTVideoEngine tTVideoEngine) {
        IVideoModel iVideoModel;
        rVar.d = true;
        if (!rVar.s && (iVideoModel = tTVideoEngine.getIVideoModel()) != null) {
            rVar.a(iVideoModel);
        }
        a aVar = rVar.c;
        if (aVar != null) {
            aVar.a(tTVideoEngine.getDuration());
        }
    }

    public static /* synthetic */ void a(r rVar, Error error) {
        a aVar = rVar.c;
        if (aVar != null) {
            aVar.a(error);
        }
        d.a("player_error", rVar.b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.d.7
            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", error.code);
                    jSONObject.put("internal_code", error.internalCode);
                    jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, error.description);
                    jSONObject.put("domain", error.domain);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
        e.a("play error ".concat(String.valueOf(error)));
    }

    public final void a(Resolution resolution) {
        IVideoModel iVideoModel;
        if (this.c == null || (iVideoModel = this.f) == null) {
            return;
        }
        this.s = true;
        n.b(new n.a("onFetchedVideoInfo") { // from class: com.bytedance.sdk.shortplay.a.r.4
            final /* synthetic */ PSSDK.VideoPlayInfo a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(String str, PSSDK.VideoPlayInfo videoPlayInfo) {
                super(str);
                videoPlayInfo = videoPlayInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r.this.c.a(videoPlayInfo);
            }
        });
    }

    private void a(IVideoModel iVideoModel) {
        this.f = iVideoModel;
        Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
        TTVideoEngine tTVideoEngine = this.a;
        Resolution currentResolution = tTVideoEngine != null ? tTVideoEngine.getCurrentResolution() : null;
        Resolution resolution = m.a;
        int i = 0;
        if (resolution != null && resolution != currentResolution && this.a != null) {
            for (Resolution resolution2 : supportResolutions) {
                Resolution resolution3 = m.a;
                if (resolution2 == resolution3) {
                    this.a.configResolution(resolution3);
                    currentResolution = m.a;
                }
            }
        }
        Resolution resolution4 = m.a;
        if (resolution4 != null && resolution4 != currentResolution && this.a != null) {
            int length = supportResolutions.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                Resolution resolution5 = supportResolutions[i];
                Resolution resolution6 = m.a;
                if (resolution5 == resolution6) {
                    this.a.configResolution(resolution6);
                    currentResolution = m.a;
                    break;
                }
                i++;
            }
        }
        a(currentResolution);
    }

    public final void a(boolean z) {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine == null || tTVideoEngine.isReleased()) {
            a(this.b);
            TTVideoEngine tTVideoEngineA = s.a(this.g, this.b, false);
            this.a = tTVideoEngineA;
            if (tTVideoEngineA == null) {
                if (!z) {
                    g();
                }
                onError(new Error("engineObtainFail", -1000));
                return;
            }
            this.p = tTVideoEngineA.isPrepared();
            this.a.setLooping(!this.i.autoPlayNextEnable);
            this.a.setDisplayMode(this.h, this.i.displayMode);
            this.a.setVideoEngineCallback(this);
            this.a.setVideoInfoListener(this);
            this.a.setVideoEngineInfoListener(this);
            Surface surface = this.e;
            if (surface != null) {
                this.a.setSurface(surface);
            }
            int iB = this.j.b(this.b);
            if (iB > 0) {
                com.bytedance.sdk.shortplay.a.c.a aVar = this.b.c;
                int i = (aVar == null || ((long) iB) <= aVar.b) ? iB : 0;
                if (i > 0) {
                    this.a.setStartTime(i * 1000);
                }
            }
        }
        if (this.a != null) {
            if (!z) {
                g();
            }
            this.m = SystemClock.elapsedRealtime();
            this.a.play();
        }
    }
}
