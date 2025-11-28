package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.bytedance.sdk.shortplay.api.view.PSFrameLayout;
import com.pssdk.publish_module.R$id;
import com.pssdk.publish_module.R$layout;
import com.pssdk.publish_module.R$string;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class m extends ShortPlayFragment implements Handler.Callback, com.bytedance.sdk.shortplay.a.a.h {
    public static Resolution a;
    private static WeakReference<m> d;
    private boolean A;
    private boolean C;
    private int D;
    final String b;

    @Nullable
    com.bytedance.sdk.shortplay.a.a.f c;
    private ShortPlay l;

    @Nullable
    private PSSDK.DetailPageConfig m;
    private PSSDK.ShortPlayDetailPageListener n;
    private boolean o;
    private boolean p;
    private boolean q;
    private ViewPager2 r;
    private View s;
    private TextView t;
    private boolean v;
    private boolean w;

    @Nullable
    private PSSDK.DrawAdProvider x;
    private FrameLayout y;
    private boolean z;
    private final Handler e = new Handler(Looper.getMainLooper(), this);
    private final Set<Integer> f = new HashSet();
    private final HashSet<Integer> g = new HashSet<>();
    private final HashSet<Integer> h = new HashSet<>();
    private final HashMap<Integer, com.bytedance.sdk.shortplay.a.a.b> i = new HashMap<>();
    private final Set<Integer> j = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<Integer, Long> k = new ConcurrentHashMap<>();
    private int u = -1;
    private float B = 1.0f;

    public static final class a implements f.b<i> {
        private final int a;
        private final int b;
        private final Set<Integer> c;
        private final WeakReference<m> d;
        private final long e = SystemClock.elapsedRealtime();

        public a(int i, int i2, Set<Integer> set, m mVar) {
            this.a = i;
            this.b = i2;
            this.c = set;
            this.d = new WeakReference<>(mVar);
        }

        @Override // com.bytedance.sdk.shortplay.a.f.b
        public final void onFail(PSSDK.ErrorInfo errorInfo) {
            for (int i = this.a; i < this.a + this.b; i++) {
                this.c.remove(Integer.valueOf(i));
            }
            m mVar = this.d.get();
            if (mVar == null) {
                return;
            }
            m.a(mVar, errorInfo, this.a, this.b);
        }

        @Override // com.bytedance.sdk.shortplay.a.f.b
        public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
            m mVar = this.d.get();
            if (mVar == null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (i iVar : feedListLoadResult.dataList) {
                iVar.f = this.e;
                iVar.g = jElapsedRealtime;
            }
            m.a(mVar, feedListLoadResult);
        }
    }

    public m() {
        PSSDK.Config configB = l.b();
        if (configB != null && configB.debug) {
            e.a("fragment <init>, ", this, ", vod_did=", TTVideoEngine.getDeviceID());
        }
        this.b = UUID.randomUUID().toString();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final int b(i iVar) {
        PSSDK.DetailPageConfig detailPageConfig;
        if (this.A || iVar == null || (detailPageConfig = this.m) == null || iVar.b.index != this.D) {
            return 0;
        }
        return detailPageConfig.startPlayAtTimeSeconds;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final long c(i iVar) {
        Long l;
        if (iVar == null || (l = this.k.get(Integer.valueOf(iVar.b.index))) == null) {
            return 0L;
        }
        return l.longValue();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final boolean e() {
        return this.q;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final ShortPlayFragment f() {
        return this;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        if (message.what != 1) {
            return false;
        }
        h();
        return false;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean isNeedBlock(ShortPlay shortPlay, int i) {
        if (this.n == null || this.f.contains(Integer.valueOf(i))) {
            return false;
        }
        boolean zIsNeedBlock = this.n.isNeedBlock(shortPlay, i);
        if (!zIsNeedBlock) {
            this.f.add(Integer.valueOf(i));
        }
        return zIsNeedBlock;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        e.a("fragment <onAttach>, ", this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        e.a("fragment <onCreateView>, ", this);
        View viewInflate = layoutInflater.inflate(R$layout.pssdk_detail_fragment, viewGroup, false);
        if (this.m == null) {
            return viewInflate;
        }
        this.r = (ViewPager2) viewInflate.findViewById(R$id.pssdk_vp2);
        com.bytedance.sdk.shortplay.a.a.f fVar = new com.bytedance.sdk.shortplay.a.a.f(this.l, this.m, this);
        this.c = fVar;
        this.r.setAdapter(fVar);
        this.r.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.bytedance.sdk.shortplay.a.m.1
            private int b = -1;
            private int c = 0;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                int currentItem;
                int i2;
                super.onPageScrollStateChanged(i);
                this.c = i;
                if (i != 0 || (i2 = this.b) == (currentItem = m.this.r.getCurrentItem())) {
                    return;
                }
                m.a(m.this, currentItem, i2);
                this.b = currentItem;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                int i2;
                super.onPageSelected(i);
                if (this.c == 0 && (i2 = this.b) != i) {
                    m.a(m.this, i, i2);
                    this.b = i;
                }
            }
        });
        ((PSFrameLayout) viewInflate.findViewById(R$id.vp_container)).attach(this, this.r);
        this.t = (TextView) viewInflate.findViewById(R$id.pssdk_detail_page_title);
        this.s = viewInflate.findViewById(R$id.pssdk_detail_close);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.pssdk_detail_bottom_container);
        this.y = frameLayout;
        PSSDK.DetailPageConfig detailPageConfig = this.m;
        if (detailPageConfig != null) {
            frameLayout.setVisibility(detailPageConfig.displayBottomView ? 0 : 8);
            PSSDK.DetailPageConfig detailPageConfig2 = this.m;
            if (!detailPageConfig2.hideLeftTopCloseAndTitle && detailPageConfig2.textVisibility.get(1, true)) {
                int i = this.m.textSizes.get(1, -1);
                if (i > 0) {
                    this.t.setTextSize(i);
                }
                int i2 = this.m.textColors.get(1, 0);
                if (i2 != 0) {
                    this.t.setTextColor(i2);
                }
                Typeface typeface = this.m.textTypeFaces.get(1, null);
                if (typeface != null) {
                    this.t.setTypeface(typeface);
                }
                this.s.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.shortplay.a.m.7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FragmentActivity activity;
                        if ((m.this.m == null || m.this.m.closeListener == null || !m.this.m.closeListener.onCloseClicked()) && (activity = m.this.getActivity()) != null) {
                            activity.finish();
                        }
                    }
                });
                return viewInflate;
            }
            this.s.setVisibility(8);
            this.t.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        e.a("fragment <onDestroy>, ", this);
        if (this.l == null) {
            return;
        }
        com.bytedance.sdk.shortplay.a.a.f fVar = this.c;
        if (fVar != null) {
            Iterator<com.bytedance.sdk.shortplay.a.a.e> it = fVar.b.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            fVar.b.clear();
            fVar.d = null;
            fVar.e = -1;
        }
        WeakReference<m> weakReference = d;
        if (weakReference != null && this == weakReference.get()) {
            d = null;
        }
        this.i.values();
        this.g.clear();
        PSSDK.DrawAdProvider drawAdProvider = this.x;
        if (drawAdProvider != null) {
            drawAdProvider.onDestroy();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onEnterImmersiveMode() {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onEnterImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onExitImmersiveMode() {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onExitImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onItemSelected(int i, PSSDK.ShortPlayDetailPageListener.ItemType itemType, int i2) {
        e.a("onItemSelected", Integer.valueOf(i), itemType);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onItemSelected(i, itemType, i2);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final List<View> onObtainPlayerControlViews() {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener == null) {
            return null;
        }
        final List<View> listOnObtainPlayerControlViews = shortPlayDetailPageListener.onObtainPlayerControlViews();
        if (listOnObtainPlayerControlViews != null && !listOnObtainPlayerControlViews.isEmpty() && !this.z) {
            this.z = true;
            d.a("controlview_add", (i) null, this.l, new d.a() { // from class: com.bytedance.sdk.shortplay.a.m.2
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() throws JSONException {
                    PSSDK.ControlViewType controlViewType;
                    try {
                        StringBuilder sb = new StringBuilder();
                        HashSet hashSet = new HashSet();
                        for (KeyEvent.Callback callback : listOnObtainPlayerControlViews) {
                            if ((callback instanceof PSSDK.IControlView) && (controlViewType = ((PSSDK.IControlView) callback).getControlViewType()) != null) {
                                hashSet.add(Integer.valueOf(controlViewType.type));
                            }
                        }
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            Integer num = (Integer) it.next();
                            if (sb.length() > 0) {
                                sb.append(AbstractJsonLexerKt.COMMA);
                            }
                            sb.append(num);
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("list", sb.toString());
                        return jSONObject;
                    } catch (JSONException unused) {
                        return null;
                    }
                }
            });
        }
        return listOnObtainPlayerControlViews;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onOverScroll(int i) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onOverScroll(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        super.onPause();
        e.a("fragment <onPause>", this);
        this.q = false;
        if (this.l == null || this.c == null) {
            return;
        }
        this.e.removeMessages(1);
        com.bytedance.sdk.shortplay.a.a.f fVar = this.c;
        if (fVar == null || (eVar = fVar.d) == null) {
            return;
        }
        eVar.f();
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean onPlayFailed(PSSDK.ErrorInfo errorInfo) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            return shortPlayDetailPageListener.onPlayFailed(errorInfo);
        }
        return false;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onProgressChange(ShortPlay shortPlay, int i, int i2, int i3) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onProgressChange(shortPlay, i, i2, i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        e.a("fragment <onResume>, ", this);
        this.q = true;
        if (this.l == null || this.c == null) {
            return;
        }
        if (!this.o) {
            this.o = true;
            this.r.setCurrentItem(this.m.startPlayIndex - 1, false);
        }
        i iVarA = this.c.a();
        if (iVarA != null) {
            this.k.put(Integer.valueOf(iVarA.b.index), Long.valueOf(SystemClock.elapsedRealtime()));
        }
        com.bytedance.sdk.shortplay.a.a.e eVar = this.c.d;
        if (eVar != null) {
            eVar.a();
        }
        d = new WeakReference<>(this);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onShortPlayPlayed(ShortPlay shortPlay, int i) {
        com.bytedance.sdk.shortplay.a.a.f fVar;
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onShortPlayPlayed(shortPlay, i);
        }
        float f = this.B;
        if (f == 1.0f || (fVar = this.c) == null) {
            return;
        }
        fVar.a(f);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoInfoFetched(ShortPlay shortPlay, int i, PSSDK.VideoPlayInfo videoPlayInfo) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoInfoFetched(shortPlay, i, videoPlayInfo);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayCompleted(ShortPlay shortPlay, int i) {
        PSSDK.DetailPageConfig detailPageConfig;
        int currentItem;
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoPlayCompleted(shortPlay, i);
        }
        if (b() || (detailPageConfig = this.m) == null || !detailPageConfig.autoPlayNextEnable || detailPageConfig.playSingleItem || this.c == null || (currentItem = this.r.getCurrentItem()) >= this.c.getItemCount() - 1) {
            return;
        }
        a(currentItem + 1, true);
        a(false);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayStateChanged(ShortPlay shortPlay, int i, int i2) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoPlayStateChanged(shortPlay, i, i2);
        }
        if (b()) {
            return;
        }
        if (i2 != 1) {
            this.e.removeMessages(1);
            a(false);
            return;
        }
        if (!this.p && this.m.idleTimeMs > 0 && !this.v && !this.w) {
            this.e.removeMessages(1);
            this.e.sendEmptyMessageDelayed(1, this.m.idleTimeMs);
        }
        if (this.m == null || this.A || this.D != i) {
            return;
        }
        this.A = true;
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void pausePlay() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.pausePlay, ", this);
        if (this.l == null || this.c == null || b() || (eVar = this.c.d) == null) {
            return;
        }
        eVar.k();
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void preLoadVideo(final PSSDK.ActionResultListener actionResultListener) {
        ShortPlay shortPlay = this.l;
        if (shortPlay == null || this.m == null) {
            return;
        }
        e.a("preLoadVideo: ", shortPlay, this);
        if (this.l.episodes != null) {
            for (int i = 0; i < this.l.episodes.size(); i++) {
                EpisodeData episodeData = this.l.episodes.get(i);
                if (episodeData.index == this.m.startPlayIndex) {
                    e.a("preLoadVideo: direct preload " + episodeData.index, this.l, this);
                    q.a(new i(this.l, episodeData), actionResultListener);
                    return;
                }
            }
        }
        e.a("preLoadVideo: request data for " + this.m.startPlayIndex, this.l, this);
        f.a(this.l, this.m.startPlayIndex, 1, new f.b<i>() { // from class: com.bytedance.sdk.shortplay.a.m.14
            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                if (actionResultListener2 != null) {
                    actionResultListener2.onFail(errorInfo);
                }
            }

            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
                List<i> list = feedListLoadResult.dataList;
                if (!list.isEmpty()) {
                    q.a(list.get(0), actionResultListener);
                    return;
                }
                PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                if (actionResultListener2 != null) {
                    actionResultListener2.onFail(new PSSDK.ErrorInfo(-1, "data is empty"));
                }
            }
        }, true);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStartImmersiveMode() {
        e.a("fragment.requestStartImmersiveMode, ", this);
        if (b()) {
            return;
        }
        n.b(new n.a("requestStartImmersiveMode") { // from class: com.bytedance.sdk.shortplay.a.m.11
            @Override // java.lang.Runnable
            public final void run() {
                m.e(m.this);
                m.this.h();
            }
        });
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStopImmersiveMode() {
        e.a("fragment.requestStopImmersiveMode, ", this);
        if (b()) {
            return;
        }
        n.b(new n.a("requestStopImmersiveMode") { // from class: com.bytedance.sdk.shortplay.a.m.12
            @Override // java.lang.Runnable
            public final void run() {
                m.e(m.this);
                m.this.a(true);
            }
        });
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setBottomExtraViewContent(View view, ShortPlayFragment.BottomViewType bottomViewType) {
        e.a("fragment.setBottomExtraViewContent, ", view, bottomViewType, this);
        PSSDK.DetailPageConfig detailPageConfig = this.m;
        if (detailPageConfig == null || !detailPageConfig.displayBottomView || this.y == null || bottomViewType == null) {
            return;
        }
        if (view == null || view.getParent() != this.y) {
            if (this.y.getChildCount() > 0) {
                this.y.removeAllViews();
            }
            if (view == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
                layoutParams2.gravity = 17;
                view.setLayoutParams(layoutParams2);
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            this.y.addView(view);
            if (bottomViewType == ShortPlayFragment.BottomViewType.AD) {
                com.bytedance.sdk.shortplay.a.a.f fVar = this.c;
                i iVarA = fVar != null ? fVar.a() : null;
                final int i = iVarA != null ? iVarA.b.index : 0;
                d.a("banner_ad_show", iVarA, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.m.13
                    @Override // com.bytedance.sdk.shortplay.a.d.a
                    public final JSONObject a() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("index", i);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setCurrentPlayTimeSeconds(int i) {
        com.bytedance.sdk.shortplay.a.a.f fVar;
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.setCurrentPlayTimeSeconds, ", Integer.valueOf(i), this);
        if (b() || i < 0 || (fVar = this.c) == null || (eVar = fVar.d) == null) {
            return;
        }
        eVar.c(i);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setMuted(boolean z) {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("setMuted is ", Boolean.valueOf(z), ", ", this);
        if (b()) {
            return;
        }
        this.C = z;
        com.bytedance.sdk.shortplay.a.a.f fVar = this.c;
        if (fVar == null || (eVar = fVar.d) == null) {
            return;
        }
        eVar.a(z);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setResolution(final Resolution resolution) {
        e.a("setResolution: ", resolution, ", ", this);
        if (this.l == null || this.c == null || b() || resolution == null) {
            return;
        }
        n.a(new n.a("setResolution") { // from class: com.bytedance.sdk.shortplay.a.m.10
            @Override // java.lang.Runnable
            public final void run() {
                m.a = resolution;
                com.bytedance.sdk.shortplay.a.a.f fVar = m.this.c;
                Resolution resolution2 = resolution;
                com.bytedance.sdk.shortplay.a.a.e eVar = fVar.d;
                if (eVar != null) {
                    eVar.a(resolution2);
                }
            }
        }, true);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setVideoSpeed(float f) {
        e.a("setVideoSpeed: ", Float.valueOf(f), this);
        if (!b() && f >= 0.0f) {
            this.B = f;
            com.bytedance.sdk.shortplay.a.a.f fVar = this.c;
            if (fVar != null) {
                fVar.a(f);
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void showAdIfNeed(ShortPlay shortPlay, int i, PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlay() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.startPlay, ", this);
        if (this.l == null || this.c == null || b() || (eVar = this.c.d) == null) {
            return;
        }
        eVar.j();
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndex(int i) {
        e.a("startPlayIndex: ", Integer.valueOf(i), this);
        if (b()) {
            return;
        }
        a(i, 0);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndexAndTimeSeconds(int i, int i2) {
        e.a("startPlayIndexAndTime: ", Integer.valueOf(i), Integer.valueOf(i2), this);
        if (b()) {
            return;
        }
        a(i, i2);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void stopPlay() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.stopPlay, ", this);
        if (this.l == null || this.c == null || b() || (eVar = this.c.d) == null) {
            return;
        }
        eVar.i();
    }

    public static m a() {
        WeakReference<m> weakReference = d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static /* synthetic */ boolean e(m mVar) {
        mVar.w = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.p || !this.q || this.c == null) {
            return;
        }
        this.p = true;
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        this.c.a(false);
        onEnterImmersiveMode();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final String d() {
        return this.b;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final boolean g() {
        return this.C;
    }

    private void a(int i, int i2) {
        com.bytedance.sdk.shortplay.a.a.f fVar;
        ShortPlay shortPlay = this.l;
        if (shortPlay == null || (fVar = this.c) == null || this.m == null) {
            return;
        }
        if (i <= 0 || i > shortPlay.total) {
            e.a("startPlayIndex: invalid index ", Integer.valueOf(i), ",", this);
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        i iVarA = fVar.a();
        if (iVarA != null && iVarA.b.index == i) {
            setCurrentPlayTimeSeconds(i2);
            return;
        }
        PSSDK.DetailPageConfig detailPageConfig = this.m;
        if (detailPageConfig.playSingleItem) {
            this.D = i;
            detailPageConfig.startPlayAtTimeSeconds = i2;
            this.A = false;
            this.c.a(this.l);
            this.c.notifyItemChanged(0);
            return;
        }
        int iA = this.c.a(i);
        if (iA < 0) {
            e.a("requestStartPlayIndex: invalid position, ", Integer.valueOf(i), ",", this);
            return;
        }
        this.D = i;
        this.m.startPlayAtTimeSeconds = i2;
        this.A = false;
        a(iA, false);
        a(false);
    }

    public final boolean b() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            return false;
        }
        e.a("activity is not safe, ".concat(String.valueOf(this)));
        return true;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void c() {
        a(false);
    }

    private void a(int i, boolean z) {
        this.u = i;
        this.r.setCurrentItem(i, z);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void a(i iVar) {
        int i;
        int i2;
        int i3;
        if (this.j.contains(Integer.valueOf(iVar.b.index))) {
            return;
        }
        int i4 = iVar.b.index;
        if (!this.m.playSingleItem) {
            int i5 = 5;
            int iA = com.bytedance.sdk.shortplay.a.d.a.a("detail_req_page_size_expand_radius", 5);
            if (iA >= 0 && iA <= 10) {
                i5 = iA;
            }
            boolean z = true;
            i = 1;
            boolean z2 = true;
            for (int i6 = 1; i6 <= i5; i6++) {
                if (!z || i4 - 1 <= 0 || this.j.contains(Integer.valueOf(i3))) {
                    z = false;
                } else {
                    i4--;
                    i++;
                }
                if (!z2 || (i2 = i4 + i) > this.l.total || this.j.contains(Integer.valueOf(i2))) {
                    z2 = false;
                } else {
                    i++;
                }
                if (!z2 && !z) {
                    break;
                }
            }
        } else {
            i = 1;
        }
        for (int i7 = i4; i7 < i4 + i; i7++) {
            this.j.add(Integer.valueOf(i7));
        }
        f.a(this.l, i4, i, (f.b<i>) new a(i4, i, this.j, this), true);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void a(final i iVar, final PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.showAdIfNeed(this.l, iVar.b.index, new PSSDK.ShortPlayBlockResultListener() { // from class: com.bytedance.sdk.shortplay.a.m.3
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayBlockResultListener
                public final void onShortPlayUnlocked() {
                    e.a("onShortPlayUnlocked: ", iVar.b.index + ", ", this);
                    m.this.f.add(Integer.valueOf(iVar.b.index));
                    iVar.i = SystemClock.elapsedRealtime();
                    if (m.this.q) {
                        shortPlayBlockResultListener.onShortPlayUnlocked();
                    }
                }
            });
        }
    }

    public static /* synthetic */ void a(m mVar, final int i, int i2) {
        View viewOnObtainAdView;
        com.bytedance.sdk.shortplay.a.a.e next;
        if (mVar.c == null || mVar.b()) {
            return;
        }
        i iVarA = mVar.c.a();
        int i3 = -1;
        if (i2 >= 0 && iVarA != null && mVar.u == -1) {
            if (i > i2) {
                d.a(2, mVar.b, iVarA);
            } else if (i < i2) {
                d.a(1, mVar.b, iVarA);
            }
        }
        mVar.u = -1;
        com.bytedance.sdk.shortplay.a.a.f fVar = mVar.c;
        final i iVar = null;
        if (fVar.e != i) {
            fVar.e = i;
            Iterator<com.bytedance.sdk.shortplay.a.a.e> it = fVar.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getAdapterPosition() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            com.bytedance.sdk.shortplay.a.a.e eVar = fVar.d;
            if (eVar != null && eVar != next) {
                eVar.i();
            }
            if (next != null && next != fVar.d) {
                next.a();
            }
            fVar.d = next;
        }
        com.bytedance.sdk.shortplay.a.a.f fVar2 = mVar.c;
        if (i >= 0 && i < fVar2.a.size()) {
            com.bytedance.sdk.shortplay.a.a.c cVar = fVar2.a.get(i);
            if (cVar instanceof com.bytedance.sdk.shortplay.a.a.d) {
                iVar = ((com.bytedance.sdk.shortplay.a.a.d) cVar).a;
            }
        }
        if (iVar != null) {
            mVar.k.put(Integer.valueOf(iVar.b.index), Long.valueOf(SystemClock.elapsedRealtime()));
            if (i == 0 && mVar.t.isInLayout()) {
                mVar.t.post(new Runnable() { // from class: com.bytedance.sdk.shortplay.a.m.8
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (m.this.b()) {
                            return;
                        }
                        m.this.t.setText(m.this.getString(R$string.psssdk_detail_title, Integer.valueOf(iVar.b.index)));
                    }
                });
            } else {
                mVar.t.setText(mVar.getString(R$string.psssdk_detail_title, Integer.valueOf(iVar.b.index)));
            }
            if (mVar.x != null && !mVar.g.isEmpty()) {
                boolean z = false;
                boolean z2 = i - i2 >= 0;
                int i4 = iVar.b.index;
                int i5 = 5;
                while (true) {
                    if (i5 <= 0) {
                        break;
                    }
                    if (mVar.g.contains(Integer.valueOf(i4)) && !mVar.h.contains(Integer.valueOf(i4))) {
                        mVar.x.onPrepareAd();
                        mVar.h.add(Integer.valueOf(i4));
                        break;
                    } else {
                        i4 += z2 ? 1 : -1;
                        i5--;
                    }
                }
                for (int i6 = iVar.b.index - 1; i6 <= iVar.b.index + 1 && i6 <= mVar.l.total; i6++) {
                    int iA = mVar.c.a(i6) + 1;
                    if (iA >= 0 && mVar.g.contains(Integer.valueOf(i6)) && iA >= 0 && (viewOnObtainAdView = mVar.x.onObtainAdView(iA, i6)) != null) {
                        mVar.g.remove(Integer.valueOf(i6));
                        com.bytedance.sdk.shortplay.a.a.b bVar = mVar.i.get(Integer.valueOf(i6));
                        if (bVar == null) {
                            bVar = new com.bytedance.sdk.shortplay.a.a.b(mVar.l, i6, viewOnObtainAdView);
                            mVar.i.put(Integer.valueOf(i6), bVar);
                        }
                        com.bytedance.sdk.shortplay.a.a.f fVar3 = mVar.c;
                        fVar3.a.add(iA, bVar);
                        fVar3.notifyItemInserted(iA);
                        if (iA == i) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    mVar.r.post(new Runnable() { // from class: com.bytedance.sdk.shortplay.a.m.9
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (m.this.b()) {
                                return;
                            }
                            m.this.r.setCurrentItem(i + 1, false);
                        }
                    });
                }
            }
        } else {
            mVar.t.setText("");
        }
        int itemViewType = mVar.c.getItemViewType(i);
        PSSDK.ShortPlayDetailPageListener.ItemType itemType = itemViewType == 1 ? PSSDK.ShortPlayDetailPageListener.ItemType.VIDEO : PSSDK.ShortPlayDetailPageListener.ItemType.AD;
        if (itemViewType == 1 && iVar != null) {
            i3 = iVar.b.index;
        }
        mVar.onItemSelected(i, itemType, i3);
    }

    public static /* synthetic */ void a(m mVar, final PSSDK.ErrorInfo errorInfo, final int i, final int i2) {
        n.b(new n.a("onFail") { // from class: com.bytedance.sdk.shortplay.a.m.6
            @Override // java.lang.Runnable
            public final void run() {
                Context context;
                String str;
                int i3;
                int i4;
                if (m.this.b()) {
                    return;
                }
                i iVarA = m.this.c.a();
                if (iVarA != null && (i3 = iVarA.b.index) >= (i4 = i) && i3 < i4 + i2) {
                    com.bytedance.sdk.shortplay.a.a.e eVar = m.this.c.d;
                    if (eVar instanceof com.bytedance.sdk.shortplay.a.a.g) {
                        ((com.bytedance.sdk.shortplay.a.a.g) eVar).l();
                    }
                }
                boolean zOnPlayFailed = m.this.onPlayFailed(errorInfo);
                e.a("cancelToast is ", Boolean.valueOf(zOnPlayFailed), ", ", this);
                if (zOnPlayFailed) {
                    return;
                }
                PSSDK.ErrorInfo errorInfo2 = errorInfo;
                if (errorInfo2.code != 10011 || TextUtils.isEmpty(errorInfo2.msg)) {
                    context = m.this.getContext();
                    str = m.this.getString(R$string.pssdk_load_fail) + " " + errorInfo.code;
                } else {
                    context = m.this.getContext();
                    str = errorInfo.msg;
                }
                Toast.makeText(context, str, 0).show();
            }
        });
    }

    public static /* synthetic */ void a(m mVar, final PSSDK.FeedListLoadResult feedListLoadResult) {
        n.b(new n.a("appendData") { // from class: com.bytedance.sdk.shortplay.a.m.4
            @Override // java.lang.Runnable
            public final void run() {
                if (m.this.b() || feedListLoadResult.dataList.isEmpty()) {
                    return;
                }
                com.bytedance.sdk.shortplay.a.a.f fVar = m.this.c;
                List<T> list = feedListLoadResult.dataList;
                if (list != 0 && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    int i = 0;
                    int i2 = -1;
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = i2;
                            break;
                        }
                        i iVar = (i) it.next();
                        int i4 = iVar.b.index;
                        PSSDK.DetailPageConfig detailPageConfig = fVar.c;
                        if (detailPageConfig.playSingleItem) {
                            if (i4 == detailPageConfig.startPlayIndex && !fVar.a.isEmpty()) {
                                com.bytedance.sdk.shortplay.a.a.c cVar = fVar.a.get(0);
                                if (cVar instanceof com.bytedance.sdk.shortplay.a.a.d) {
                                    com.bytedance.sdk.shortplay.a.a.d dVar = (com.bytedance.sdk.shortplay.a.a.d) cVar;
                                    if (dVar.a.b.index == i4) {
                                        dVar.a = iVar;
                                        i3 = 0;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (i4 > 0 && i4 <= fVar.a.size()) {
                            int i5 = i4 - 1;
                            while (true) {
                                if (i5 < fVar.a.size()) {
                                    com.bytedance.sdk.shortplay.a.a.c cVar2 = fVar.a.get(i5);
                                    if (cVar2 instanceof com.bytedance.sdk.shortplay.a.a.d) {
                                        com.bytedance.sdk.shortplay.a.a.d dVar2 = (com.bytedance.sdk.shortplay.a.a.d) cVar2;
                                        if (dVar2.a.b.index == i4) {
                                            dVar2.a = iVar;
                                            if (i2 == -1) {
                                                i2 = i5;
                                            }
                                            i3 = i5;
                                        }
                                    }
                                    i5++;
                                }
                            }
                        }
                    }
                    if (i >= 0 && i3 >= i) {
                        fVar.notifyItemRangeChanged(i, (i3 - i) + 1);
                    }
                }
                List<com.bytedance.sdk.shortplay.a.a.c> list2 = m.this.c.a;
                ArrayList arrayList = new ArrayList();
                for (com.bytedance.sdk.shortplay.a.a.c cVar3 : list2) {
                    if (cVar3 instanceof com.bytedance.sdk.shortplay.a.a.d) {
                        arrayList.add(((com.bytedance.sdk.shortplay.a.a.d) cVar3).a);
                    }
                }
                q.a(arrayList);
            }
        });
        if (feedListLoadResult.fromCache) {
            ArrayList arrayList = new ArrayList();
            Iterator it = feedListLoadResult.dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(((i) it.next()).b.vid);
            }
            f.a(arrayList, new f.c<HashMap<String, f.a>>() { // from class: com.bytedance.sdk.shortplay.a.m.5
                @Override // com.bytedance.sdk.shortplay.a.f.c
                public final void a() {
                    m.this.b();
                }

                @Override // com.bytedance.sdk.shortplay.a.f.c
                public final /* synthetic */ void a(HashMap<String, f.a> map) {
                    final HashMap<String, f.a> map2 = map;
                    if (m.this.b()) {
                        return;
                    }
                    n.b(new n.a("update-behavior-data") { // from class: com.bytedance.sdk.shortplay.a.m.5.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            i iVar;
                            if (m.this.b() || m.this.c == null) {
                                return;
                            }
                            com.bytedance.sdk.shortplay.a.a.f fVar = m.this.c;
                            HashMap map3 = map2;
                            for (int i = 0; i < fVar.a.size(); i++) {
                                com.bytedance.sdk.shortplay.a.a.c cVar = fVar.a.get(i);
                                if ((cVar instanceof com.bytedance.sdk.shortplay.a.a.d) && (iVar = ((com.bytedance.sdk.shortplay.a.a.d) cVar).a) != null) {
                                    f.a aVar = (f.a) map3.get(iVar.b.vid + iVar.b.id);
                                    if (aVar != null) {
                                        EpisodeData episodeData = iVar.b;
                                        episodeData.totalLikeCount = aVar.c;
                                        episodeData.isLiked = aVar.e;
                                        ShortPlay shortPlay = iVar.a;
                                        shortPlay.totalCollectCount = aVar.d;
                                        shortPlay.isCollected = aVar.f;
                                        fVar.notifyItemChanged(i, aVar);
                                    }
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    public final void a(@NonNull ShortPlay shortPlay, PSSDK.DetailPageConfig detailPageConfig, PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener) {
        this.l = shortPlay;
        if (shortPlay.episodes == null) {
            shortPlay.episodes = new ArrayList<>();
        }
        if (detailPageConfig == null) {
            detailPageConfig = new PSSDK.DetailPageConfig.Builder().build();
        }
        int i = detailPageConfig.startPlayIndex;
        if (i <= 0 || i > shortPlay.total) {
            detailPageConfig.startPlayIndex = 1;
        }
        this.D = detailPageConfig.startPlayIndex;
        if (shortPlayDetailPageListener == null) {
            shortPlayDetailPageListener = new com.bytedance.sdk.shortplay.a();
        }
        this.m = detailPageConfig;
        this.n = shortPlayDetailPageListener;
        if (detailPageConfig.displayBottomView && com.bytedance.sdk.shortplay.a.d.a.a("bottom_ad_control", -1) == 0) {
            detailPageConfig.displayBottomView = false;
        }
        this.v = (detailPageConfig.textVisibility.get(1, true) || detailPageConfig.textVisibility.get(2, true) || detailPageConfig.textVisibility.get(3, true)) ? false : true;
        e.a("setData: shortplay id is,", Long.valueOf(shortPlay.id), ", playSingleItem is ", Boolean.valueOf(detailPageConfig.playSingleItem), ", ", this);
        PSSDK.AdCustomProvider adCustomProvider = detailPageConfig.adCustomProvider;
        if (adCustomProvider != null) {
            List<Integer> detailDrawAdPositions = adCustomProvider.getDetailDrawAdPositions();
            if (detailDrawAdPositions != null && !detailDrawAdPositions.isEmpty()) {
                Iterator<Integer> it = detailDrawAdPositions.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        it.remove();
                    }
                }
                if (!detailDrawAdPositions.isEmpty()) {
                    Collections.sort(detailDrawAdPositions);
                    Integer num = null;
                    for (Integer num2 : detailDrawAdPositions) {
                        if (num2.intValue() > 0 && num2.intValue() < shortPlay.total && (num == null || !num.equals(num2))) {
                            this.g.add(num2);
                            num = num2;
                        }
                    }
                }
            }
            this.x = detailPageConfig.adCustomProvider.getDrawAdProvider();
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void a(JSONObject jSONObject) throws JSONException {
        PSSDK.DetailPageConfig detailPageConfig = this.m;
        if (detailPageConfig == null) {
            return;
        }
        try {
            jSONObject.put("play_single_item", detailPageConfig.playSingleItem);
            jSONObject.put("start_play_index", this.m.startPlayIndex);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        PSSDK.DetailPageConfig detailPageConfig;
        if (!this.p || this.v || this.c == null || (detailPageConfig = this.m) == null) {
            return;
        }
        if (!this.w || z) {
            this.p = false;
            if (!detailPageConfig.hideLeftTopCloseAndTitle && detailPageConfig.textVisibility.get(1, true)) {
                this.s.setVisibility(0);
                this.t.setVisibility(0);
            }
            this.c.a(true);
            this.e.removeMessages(1);
            onExitImmersiveMode();
        }
    }
}
