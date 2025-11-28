package com.shortreel.drama.work.dramaU;

import android.content.Context;
import android.text.TextUtils;
import androidx.camera.core.AbstractC1616O0o0OO0o0O;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p281oOoOoOoO.AbstractC6540oOooooOooo;

/* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş */
/* loaded from: classes6.dex */
public abstract class oOOoooOOoo {

    /* renamed from: O00ooťO00ooӂť */
    public static PSSDK.FeedListLoadResult f14561O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static ShortPlayFragment f14562O0O0oO0O0o;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static HashMap f14567O0o0OO0o0O;

    /* renamed from: oOooOęoOooOၑę */
    public static final Long f14570oOooOoOooO = -100L;

    /* renamed from: oOoooĚoOoooюĚ */
    public static final Long f14571oOooooOooo = -101L;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static String f14569oOoOoOoO = "key_drama_unlock_position";

    /* renamed from: oOOooşoOOooವş */
    public static String f14568oOOoooOOoo = "key_drama_unlock_position_2";

    /* renamed from: O000oŠO000o͗Š */
    public static AtomicInteger f14560O000oO000o = new AtomicInteger(-1);

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static HashMap f14563O0OOoO0OOo = null;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static List f14564O0Oo0O0Oo0 = null;

    /* renamed from: O0OooūO0Oooېū */
    public static HashMap f14565O0OooO0Ooo = null;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static List f14566O0o00O0o00 = null;

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O000oŠO000o͗Š */
    public class O000oO000o implements PSSDK.CategoryListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ CommonCallBack f14572oOooOoOooO;

        public O000oO000o(CommonCallBack commonCallBack) {
            this.f14572oOooOoOooO = commonCallBack;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.CategoryListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
            BaseLog.m12271oOooooOooo("onFail: = " + errorInfo.toString());
            oOOoooOOoo.m12748OoO0OoO0("onError", "preloadClassify", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("code", "" + errorInfo.code, "error", "" + errorInfo.msg));
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.CategoryListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay.ShortPlayCategory> feedListLoadResult) {
            ArrayList arrayList = new ArrayList();
            for (ShortPlay.ShortPlayCategory shortPlayCategory : feedListLoadResult.dataList) {
                arrayList.add(new ReelsType(shortPlayCategory.name, shortPlayCategory.id));
            }
            oOOoooOOoo.m12748OoO0OoO0("suc", "preloadClassify", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00(MetricsSQLiteCacheKt.METRICS_COUNT, "" + arrayList.size()));
            CommonCallBack commonCallBack = this.f14572oOooOoOooO;
            if (commonCallBack != null) {
                commonCallBack.onResult(arrayList);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O00ooťO00ooӂť */
    public class O00ooO00oo implements PSSDK.FeedListResultListener {
        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            oOOoooOOoo.f14561O00ooO00oo = feedListLoadResult;
            oOOoooOOoo.m12740OOoOOOoO(feedListLoadResult.dataList.get(0));
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0O0oŦO0O0oࢼŦ */
    public class O0O0oO0O0o implements PSSDK.ActionResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ ShortPlay f14573oOooOoOooO;

        public O0O0oO0O0o(ShortPlay shortPlay) {
            this.f14573oOooOoOooO = shortPlay;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
        public void onFail(PSSDK.ErrorInfo errorInfo) {
            BaseLog.m12271oOooooOooo("preloadNextVideoData onFail = " + this.f14573oOooOoOooO.id + " errorInfo = " + errorInfo.toString());
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
        public void onSuccess() {
            BaseLog.m12271oOooooOooo("preloadNextVideoData onSuccess  =  " + this.f14573oOooOoOooO.id);
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0OOoŨO0OOoચŨ */
    public class O0OOoO0OOo implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ PSSDK.FeedListResultListener f14574oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ long f14575oOooooOooo;

        public O0OOoO0OOo(PSSDK.FeedListResultListener feedListResultListener, long j) {
            this.f14574oOooOoOooO = feedListResultListener;
            this.f14575oOooooOooo = j;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(final PSSDK.ErrorInfo errorInfo) {
            BaseLog.m12271oOooooOooo("requestVideoList: " + errorInfo.toString());
            if (this.f14574oOooOoOooO != null) {
                p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
                final PSSDK.FeedListResultListener feedListResultListener = this.f14574oOooOoOooO;
                ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0OooūO0Oooېū
                    @Override // java.lang.Runnable
                    public final void run() {
                        feedListResultListener.onFail(errorInfo);
                    }
                });
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(final PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if ((this.f14575oOooooOooo == oOOoooOOoo.f14570oOooOoOooO.longValue() || this.f14575oOooooOooo == oOOoooOOoo.f14571oOooooOooo.longValue()) && feedListLoadResult != null && (list = feedListLoadResult.dataList) != null && !list.isEmpty()) {
                Collections.shuffle(feedListLoadResult.dataList);
            }
            if (this.f14574oOooOoOooO != null) {
                p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
                final PSSDK.FeedListResultListener feedListResultListener = this.f14574oOooOoOooO;
                ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0Oo0ũO0Oo0ಒũ
                    @Override // java.lang.Runnable
                    public final void run() {
                        feedListResultListener.onSuccess(feedListLoadResult);
                    }
                });
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0Oo0ũO0Oo0ಒũ */
    public class O0Oo0O0Oo0 extends TypeToken<List<ReelsModel>> {
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0OooūO0Oooېū */
    public class C5502O0OooO0Ooo implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ CommonCallBack f14576oOooOoOooO;

        public C5502O0OooO0Ooo(CommonCallBack commonCallBack) {
            this.f14576oOooOoOooO = commonCallBack;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m12758oOooOoOooO(CommonCallBack commonCallBack, List list) {
            if (commonCallBack != null) {
                commonCallBack.onResult(list);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public static /* synthetic */ void m12759oOooooOooo(CommonCallBack commonCallBack, List list) {
            if (commonCallBack != null) {
                commonCallBack.onResult(list);
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
            if (oOOoooOOoo.f14564O0Oo0O0Oo0 == null || oOOoooOOoo.f14564O0Oo0O0Oo0.isEmpty() || this.f14576oOooOoOooO == null) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            for (ReelsModel reelsModel : oOOoooOOoo.f14564O0Oo0O0Oo0) {
                if (reelsModel.shortPlay != null) {
                    arrayList.add(reelsModel);
                }
            }
            p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
            final CommonCallBack commonCallBack = this.f14576oOooOoOooO;
            ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0o0OŮO0o0OࢎŮ
                @Override // java.lang.Runnable
                public final void run() {
                    oOOoooOOoo.C5502O0OooO0Ooo.m12759oOooooOooo(commonCallBack, arrayList);
                }
            });
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            for (ShortPlay shortPlay : feedListLoadResult.dataList) {
                ReelsModel reelsModel = (ReelsModel) oOOoooOOoo.f14563O0OOoO0OOo.get(Long.valueOf(shortPlay.id));
                if (reelsModel != null) {
                    reelsModel.shortPlay = shortPlay;
                }
            }
            if (oOOoooOOoo.f14564O0Oo0O0Oo0 == null || oOOoooOOoo.f14564O0Oo0O0Oo0.isEmpty()) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            for (ReelsModel reelsModel2 : oOOoooOOoo.f14564O0Oo0O0Oo0) {
                if (reelsModel2.shortPlay != null) {
                    arrayList.add(reelsModel2);
                }
            }
            if (this.f14576oOooOoOooO != null) {
                p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
                final CommonCallBack commonCallBack = this.f14576oOooOoOooO;
                ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0o00ŬO0o00̹Ŭ
                    @Override // java.lang.Runnable
                    public final void run() {
                        oOOoooOOoo.C5502O0OooO0Ooo.m12758oOooOoOooO(commonCallBack, arrayList);
                    }
                });
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0o00ŬO0o00̹Ŭ */
    public class O0o00O0o00 extends TypeToken<List<ReelsModel>> {
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0o0OŮO0o0OࢎŮ */
    public class C5503O0o0OO0o0O implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ CommonCallBack f14577oOooOoOooO;

        public C5503O0o0OO0o0O(CommonCallBack commonCallBack) {
            this.f14577oOooOoOooO = commonCallBack;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m12760oOooOoOooO(CommonCallBack commonCallBack) {
            if (commonCallBack != null) {
                commonCallBack.onResult(oOOoooOOoo.f14566O0o00O0o00);
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            for (ShortPlay shortPlay : feedListLoadResult.dataList) {
                ReelsModel reelsModel = (ReelsModel) oOOoooOOoo.f14565O0OooO0Ooo.get(Long.valueOf(shortPlay.id));
                if (reelsModel != null) {
                    reelsModel.shortPlay = shortPlay;
                }
            }
            if (this.f14577oOooOoOooO != null) {
                p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
                final CommonCallBack commonCallBack = this.f14577oOooOoOooO;
                ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0o0oůO0o0oͻů
                    @Override // java.lang.Runnable
                    public final void run() {
                        oOOoooOOoo.C5503O0o0OO0o0O.m12760oOooOoOooO(commonCallBack);
                    }
                });
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$O0o0oůO0o0oͻů */
    public class C5504O0o0oO0o0o extends TypeToken<HashMap<Long, HashSet<String>>> {
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$oOOooşoOOooವş */
    public class C0454oOOoooOOoo implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ CommonCallBack f14578oOooOoOooO;

        public C0454oOOoooOOoo(CommonCallBack commonCallBack) {
            this.f14578oOooOoOooO = commonCallBack;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static /* synthetic */ void m12761oOoOoOoO(CommonCallBack commonCallBack, PSSDK.FeedListLoadResult feedListLoadResult) {
            BaseLog.m12271oOooooOooo("searchDramaByKey success: ");
            if (commonCallBack != null) {
                commonCallBack.onResult(feedListLoadResult.dataList);
            }
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m12762oOooOoOooO(CommonCallBack commonCallBack) {
            BaseLog.m12271oOooooOooo("searchDramaByKey success: ");
            if (commonCallBack != null) {
                commonCallBack.onResult(null);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public static /* synthetic */ void m12763oOooooOooo(CommonCallBack commonCallBack) {
            if (commonCallBack != null) {
                commonCallBack.onResult(null);
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
            BaseLog.m12271oOooooOooo("searchDramaByKey fail: " + errorInfo.toString());
            p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
            final CommonCallBack commonCallBack = this.f14578oOooOoOooO;
            ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O00ooťO00ooӂť
                @Override // java.lang.Runnable
                public final void run() {
                    oOOoooOOoo.C0454oOOoooOOoo.m12762oOooOoOooO(commonCallBack);
                }
            });
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(final PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
                final CommonCallBack commonCallBack = this.f14578oOooOoOooO;
                ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0OOoŨO0OOoચŨ
                    @Override // java.lang.Runnable
                    public final void run() {
                        oOOoooOOoo.C0454oOOoooOOoo.m12763oOooooOooo(commonCallBack);
                    }
                });
            } else {
                p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo2 = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
                final CommonCallBack commonCallBack2 = this.f14578oOooOoOooO;
                ooooooooooM2535oOooooOooo2.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O0O0oŦO0O0oࢼŦ
                    @Override // java.lang.Runnable
                    public final void run() {
                        oOOoooOOoo.C0454oOOoooOOoo.m12761oOoOoOoO(commonCallBack2, feedListLoadResult);
                    }
                });
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ CommonCallBack f14579oOooOoOooO;

        public oOoOoOoO(CommonCallBack commonCallBack) {
            this.f14579oOooOoOooO = commonCallBack;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m12764oOooOoOooO(CommonCallBack commonCallBack, PSSDK.FeedListLoadResult feedListLoadResult) {
            if (commonCallBack != null) {
                commonCallBack.onResult(feedListLoadResult.dataList);
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(final PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            p113Oo0OOo0O.oOooOoOooO ooooooooooM2535oOooooOooo = p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo();
            final CommonCallBack commonCallBack = this.f14579oOooOoOooO;
            ooooooooooM2535oOooooOooo.m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.O000oŠO000o͗Š
                @Override // java.lang.Runnable
                public final void run() {
                    oOOoooOOoo.oOoOoOoO.m12764oOooOoOooO(commonCallBack, feedListLoadResult);
                }
            });
        }
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$oOooOęoOooOၑę */
    public class oOooOoOooO extends TypeToken<HashMap<Long, Integer>> {
    }

    /* renamed from: com.shortreel.drama.work.dramaU.oOOooşoOOooವş$oOoooĚoOoooюĚ */
    public class C5505oOooooOooo implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ ShortPlay f14580oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ CommonCallBack f14581oOooooOooo;

        public C5505oOooooOooo(ShortPlay shortPlay, CommonCallBack commonCallBack) {
            this.f14580oOooOoOooO = shortPlay;
            this.f14581oOooooOooo = commonCallBack;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            Collections.shuffle(feedListLoadResult.dataList);
            ArrayList arrayList = new ArrayList();
            for (ShortPlay shortPlay : feedListLoadResult.dataList) {
                if (shortPlay.id != this.f14580oOooOoOooO.id) {
                    arrayList.add(shortPlay);
                }
                if (arrayList.size() == 3) {
                    break;
                }
            }
            CommonCallBack commonCallBack = this.f14581oOooooOooo;
            if (commonCallBack != null) {
                commonCallBack.onResult(arrayList);
            }
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static void m12727O0Oo0O0Oo0(int i, CommonCallBack commonCallBack) {
        PSSDK.requestDramaByTag(4L, 1, i, new oOoOoOoO(commonCallBack));
    }

    /* renamed from: O0OooūO0Oooېū */
    public static void m12728O0OooO0Ooo(CommonCallBack commonCallBack) {
        List list;
        m12737O0ooO0oo();
        if (commonCallBack == null || (list = f14566O0o00O0o00) == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ReelsModel reelsModel : f14566O0o00O0o00) {
            long j = reelsModel.id;
            reelsModel.playPosition = m12730O0o0OO0o0O(j);
            if (reelsModel.shortPlay == null) {
                arrayList.add(Long.valueOf(j));
            }
        }
        if (arrayList.isEmpty()) {
            commonCallBack.onResult(f14566O0o00O0o00);
        } else {
            m12749OoOO0OoOO0(arrayList, new C5503O0o0OO0o0O(commonCallBack));
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static void m12729O0o00O0o00(CommonCallBack commonCallBack) {
        List list;
        m12736O0oooO0ooo();
        if (commonCallBack == null || (list = f14564O0Oo0O0Oo0) == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ReelsModel reelsModel : f14564O0Oo0O0Oo0) {
            if (reelsModel.shortPlay == null) {
                arrayList.add(Long.valueOf(reelsModel.id));
            }
        }
        if (arrayList.isEmpty()) {
            commonCallBack.onResult(f14564O0Oo0O0Oo0);
        } else {
            m12749OoOO0OoOO0(arrayList, new C5502O0OooO0Ooo(commonCallBack));
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int m12730O0o0OO0o0O(long j) {
        m12736O0oooO0ooo();
        if (f14563O0OOoO0OOo.containsKey(Long.valueOf(j))) {
            return ((ReelsModel) f14563O0OOoO0OOo.get(Long.valueOf(j))).playPosition;
        }
        return 1;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static void m12731O0o0oO0o0o(ShortPlay shortPlay, CommonCallBack commonCallBack) {
        PSSDK.requestPopularDrama(1, 50, new C5505oOooooOooo(shortPlay, commonCallBack));
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m12732O0oO0O0oO0(CommonCallBack commonCallBack) {
        PSSDK.requestCategoryList(PSSDK.getContentLanguages().get(0), new O000oO000o(commonCallBack));
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static boolean m12733O0oOOO0oOO() {
        return PSSDK.hasInitialized();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static boolean m12734O0oOoO0oOo(long j, int i) {
        HashSet hashSet;
        m12738OOOoOOOo();
        if (!f14567O0o0OO0o0O.containsKey(Long.valueOf(j)) || (hashSet = (HashSet) f14567O0o0OO0o0O.get(Long.valueOf(j))) == null) {
            return false;
        }
        return hashSet.contains(i + "");
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static void m12735O0oo0O0oo0(Context context) {
        if (f14560O000oO000o.get() == 0 || f14560O000oO000o.get() == 1) {
            BaseLog.m12271oOooooOooo("ReelsUtil hasInit");
            return;
        }
        f14560O000oO000o.set(0);
        PSSDK.Config.Builder builder = new PSSDK.Config.Builder();
        builder.appId("215000004").vodAppId("777605").securityKey("746f801ae7eeb32510b95182c69b0dab").debug(false).licenseAssertPath("vodlicense.lic");
        PSSDK.init(context, builder.build(), new PSSDK.PSSDKInitListener() { // from class: com.shortreel.drama.work.dramaU.oOoOŞoOoO๓Ş
            @Override // com.bytedance.sdk.shortplay.api.PSSDK.PSSDKInitListener
            public final void onInitFinished(boolean z, PSSDK.ErrorInfo errorInfo) {
                oOOoooOOoo.m12755oOooooOooo(z, errorInfo);
            }
        });
        PSSDK.setEligibleAudience(true);
        m12750OoOoOOoOoO(context);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static void m12736O0oooO0ooo() {
        if (f14564O0Oo0O0Oo0 == null) {
            String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_look_history");
            if (!TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
                List list = (List) new Gson().fromJson(strM12190O0Oo0O0Oo0, new O0Oo0O0Oo0());
                f14564O0Oo0O0Oo0 = list;
                if (list != null && !list.isEmpty()) {
                    for (ReelsModel reelsModel : f14564O0Oo0O0Oo0) {
                        if (f14563O0OOoO0OOo == null) {
                            f14563O0OOoO0OOo = new HashMap();
                        }
                        f14563O0OOoO0OOo.put(Long.valueOf(reelsModel.id), reelsModel);
                    }
                }
            }
        }
        if (f14564O0Oo0O0Oo0 == null) {
            f14564O0Oo0O0Oo0 = new ArrayList();
        }
        if (f14563O0OOoO0OOo == null) {
            f14563O0OOoO0OOo = new HashMap();
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static void m12737O0ooO0oo() {
        if (f14566O0o00O0o00 == null) {
            String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_look_favorites");
            if (!TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
                List list = (List) new Gson().fromJson(strM12190O0Oo0O0Oo0, new O0o00O0o00());
                f14566O0o00O0o00 = list;
                if (list != null && !list.isEmpty()) {
                    for (ReelsModel reelsModel : f14566O0o00O0o00) {
                        if (f14565O0OooO0Ooo == null) {
                            f14565O0OooO0Ooo = new HashMap();
                        }
                        f14565O0OooO0Ooo.put(Long.valueOf(reelsModel.id), reelsModel);
                    }
                }
            }
        }
        if (f14566O0o00O0o00 == null) {
            f14566O0o00O0o00 = new ArrayList();
        }
        if (f14565O0OooO0Ooo == null) {
            f14565O0OooO0Ooo = new HashMap();
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public static void m12738OOOoOOOo() {
        HashMap map;
        if (f14567O0o0OO0o0O == null) {
            String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0(f14568oOOoooOOoo);
            if (!TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
                f14567O0o0OO0o0O = (HashMap) new Gson().fromJson(strM12190O0Oo0O0Oo0, new C5504O0o0oO0o0o().getType());
                BaseLog.m12271oOooooOooo("get look history from new cache");
            } else if (TextUtils.isEmpty(strM12190O0Oo0O0Oo0) && MmKvManager.m12200oOooOoOooO(f14569oOoOoOoO)) {
                String strM12190O0Oo0O0Oo02 = MmKvManager.m12190O0Oo0O0Oo0(f14569oOoOoOoO);
                MmKvManager.m12197O0oOoO0oOo(f14569oOoOoOoO);
                if (!TextUtils.isEmpty(strM12190O0Oo0O0Oo02) && (map = (HashMap) new Gson().fromJson(strM12190O0Oo0O0Oo02, new oOooOoOooO().getType())) != null && !map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        Long l = (Long) entry.getKey();
                        l.longValue();
                        int iIntValue = ((Integer) entry.getValue()).intValue();
                        HashSet hashSet = new HashSet();
                        for (int i = 1; i <= iIntValue; i++) {
                            hashSet.add(i + "");
                        }
                        if (f14567O0o0OO0o0O == null) {
                            f14567O0o0OO0o0O = new HashMap();
                        }
                        f14567O0o0OO0o0O.put(l, hashSet);
                    }
                    if (!f14567O0o0OO0o0O.isEmpty()) {
                        MmKvManager.m12196O0oOOO0oOO(f14568oOOoooOOoo, new Gson().toJson(f14567O0o0OO0o0O));
                    }
                    BaseLog.m12271oOooooOooo("old position move to new");
                }
            }
        }
        if (f14567O0o0OO0o0O == null) {
            f14567O0o0OO0o0O = new HashMap();
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static boolean m12739OOo0OOo0(long j) {
        if (j < 0) {
            return false;
        }
        m12737O0ooO0oo();
        return f14565O0OooO0Ooo.containsKey(Long.valueOf(j));
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static void m12740OOoOOOoO(ShortPlay shortPlay) {
        if (shortPlay == null) {
            return;
        }
        if (f14562O0O0oO0O0o != null) {
            f14562O0O0oO0O0o = null;
        }
        BaseLog.m12271oOooooOooo("start preloadNextVideoData = " + shortPlay.id);
        PSSDK.DetailPageConfig.Builder builder = new PSSDK.DetailPageConfig.Builder();
        builder.startPlayIndex(1);
        ShortPlayFragment shortPlayFragmentCreateDetailFragment = PSSDK.createDetailFragment(shortPlay, builder.build(), null);
        f14562O0O0oO0O0o = shortPlayFragmentCreateDetailFragment;
        if (shortPlayFragmentCreateDetailFragment == null) {
            return;
        }
        shortPlayFragmentCreateDetailFragment.preLoadVideo(new O0O0oO0O0o(shortPlay));
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static void m12741Oo00oOo00o(ShortPlay shortPlay) {
        if (shortPlay == null) {
            return;
        }
        m12737O0ooO0oo();
        ReelsModel reelsModel = f14565O0OooO0Ooo.containsKey(Long.valueOf(shortPlay.id)) ? (ReelsModel) f14565O0OooO0Ooo.get(Long.valueOf(shortPlay.id)) : null;
        if (reelsModel == null) {
            reelsModel = new ReelsModel();
            f14566O0o00O0o00.add(0, reelsModel);
            f14565O0OooO0Ooo.put(Long.valueOf(shortPlay.id), reelsModel);
        }
        reelsModel.id = shortPlay.id;
        List list = f14566O0o00O0o00;
        if (list == null || list.isEmpty()) {
            return;
        }
        MmKvManager.m12196O0oOOO0oOO("key_look_favorites", new Gson().toJson(f14566O0o00O0o00));
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static void m12742Oo0OOOo0OO(ShortPlay shortPlay, int i) {
        ReelsModel reelsModel;
        if (shortPlay == null) {
            return;
        }
        m12736O0oooO0ooo();
        if (f14563O0OOoO0OOo.containsKey(Long.valueOf(shortPlay.id))) {
            reelsModel = (ReelsModel) f14563O0OOoO0OOo.get(Long.valueOf(shortPlay.id));
            f14564O0Oo0O0Oo0.remove(reelsModel);
            f14564O0Oo0O0Oo0.add(0, reelsModel);
        } else {
            reelsModel = null;
        }
        if (reelsModel == null) {
            reelsModel = new ReelsModel();
            f14564O0Oo0O0Oo0.add(0, reelsModel);
            f14563O0OOoO0OOo.put(Long.valueOf(shortPlay.id), reelsModel);
        }
        reelsModel.id = shortPlay.id;
        reelsModel.playPosition = i;
        List list = f14564O0Oo0O0Oo0;
        if (list == null || list.isEmpty()) {
            return;
        }
        MmKvManager.m12196O0oOOO0oOO("key_look_history", new Gson().toJson(f14564O0Oo0O0Oo0));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static void m12743Oo0OoOo0Oo(long j, int i) {
        m12738OOOoOOOo();
        if (f14567O0o0OO0o0O.containsKey(Long.valueOf(j))) {
            HashSet hashSet = (HashSet) f14567O0o0OO0o0O.get(Long.valueOf(j));
            if (hashSet != null) {
                hashSet.add(i + "");
            }
        } else {
            HashSet hashSet2 = new HashSet();
            hashSet2.add(i + "");
            f14567O0o0OO0o0O.put(Long.valueOf(j), hashSet2);
        }
        MmKvManager.m12196O0oOOO0oOO(f14568oOOoooOOoo, new Gson().toJson(f14567O0o0OO0o0O));
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static void m12744Oo0o0Oo0o0(long j) {
        ReelsModel reelsModel;
        if (j < 0) {
            return;
        }
        m12737O0ooO0oo();
        if (f14565O0OooO0Ooo.containsKey(Long.valueOf(j)) && (reelsModel = (ReelsModel) f14565O0OooO0Ooo.remove(Long.valueOf(j))) != null) {
            f14566O0o00O0o00.remove(reelsModel);
        }
        List list = f14566O0o00O0o00;
        if (list == null || list.isEmpty()) {
            return;
        }
        MmKvManager.m12196O0oOOO0oOO("key_look_favorites", new Gson().toJson(f14566O0o00O0o00));
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static void m12745Oo0oOOo0oO(long j) {
        if (j < 0) {
            return;
        }
        m12736O0oooO0ooo();
        if (f14563O0OOoO0OOo.containsKey(Long.valueOf(j))) {
            f14564O0Oo0O0Oo0.remove((ReelsModel) f14563O0OOoO0OOo.remove(Long.valueOf(j)));
        }
        List list = f14564O0Oo0O0Oo0;
        if (list == null || list.isEmpty()) {
            return;
        }
        MmKvManager.m12196O0oOOO0oOO("key_look_history", new Gson().toJson(f14564O0Oo0O0Oo0));
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static void m12746OoO0OOoO0O(long j, int i, int i2, PSSDK.FeedListResultListener feedListResultListener) {
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo(feedListResultListener, j);
        if (j == f14570oOooOoOooO.longValue()) {
            PSSDK.requestPopularDrama(i, i2, o0OOoO0OOo);
        } else if (j == f14571oOooooOooo.longValue()) {
            PSSDK.requestNewDrama(i, i2, o0OOoO0OOo);
        } else {
            PSSDK.requestFeedListByCategoryIds(AbstractC1616O0o0OO0o0O.m4473oOooOoOooO(new Object[]{Long.valueOf(j)}), null, i, i2, o0OOoO0OOo);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static void m12747OoO0oOoO0o(String str, long j, int i, int i2, final PSSDK.FeedListResultListener feedListResultListener) {
        if (TextUtils.equals(str, "init")) {
            m12746OoO0OOoO0O(j, i, i2, new O00ooO00oo());
            return;
        }
        if (f14561O00ooO00oo == null || i != 1) {
            m12746OoO0OOoO0O(j, i, i2, feedListResultListener);
        } else if (feedListResultListener != null) {
            p113Oo0OOo0O.oOooOoOooO.m2535oOooooOooo().m2536oOOoooOOoo(new Runnable() { // from class: com.shortreel.drama.work.dramaU.oOoooĚoOoooюĚ
                @Override // java.lang.Runnable
                public final void run() {
                    oOOoooOOoo.m12754oOooOoOooO(feedListResultListener);
                }
            });
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static void m12748OoO0OoO0(String str, String str2, Map map) {
        p112Oo0OOo0O.O000oO000o.m2522O0Oo0O0Oo0("ReelsUtil", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), str, str2, map);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public static void m12749OoOO0OoOO0(List list, PSSDK.FeedListResultListener feedListResultListener) {
        PSSDK.requestFeedListByCategoryIds(null, list, 1, Integer.MAX_VALUE, feedListResultListener);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public static void m12750OoOoOOoOoO(Context context) {
        PSSDK.setContentLanguage(AbstractC6540oOooooOooo.m18217oOooOoOooO(context));
        List list = f14564O0Oo0O0Oo0;
        if (list != null && !list.isEmpty()) {
            Iterator it = f14564O0Oo0O0Oo0.iterator();
            while (it.hasNext()) {
                ((ReelsModel) it.next()).shortPlay = null;
            }
        }
        List list2 = f14566O0o00O0o00;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it2 = f14566O0o00O0o00.iterator();
        while (it2.hasNext()) {
            ((ReelsModel) it2.next()).shortPlay = null;
        }
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public static void m12751OoOoOoOo(String str, CommonCallBack commonCallBack) {
        BaseLog.m12271oOooooOooo("start search " + str);
        PSSDK.searchDrama(str, false, 1, 50, new C0454oOOoooOOoo(commonCallBack));
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m12754oOooOoOooO(PSSDK.FeedListResultListener feedListResultListener) {
        feedListResultListener.onSuccess(f14561O00ooO00oo);
        f14561O00ooO00oo = null;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ void m12755oOooooOooo(boolean z, PSSDK.ErrorInfo errorInfo) {
        f14560O000oO000o.set(z ? 1 : 2);
        p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new C5506oOooOoOooO(Boolean.valueOf(z)));
        if (!z) {
            p112Oo0OOo0O.O000oO000o.m2522O0Oo0O0Oo0("application", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), "fail", "PSSDK", null);
        } else {
            p112Oo0OOo0O.O000oO000o.m2522O0Oo0O0Oo0("application", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), "success", "PSSDK", null);
            m12747OoO0oOoO0o("init", f14570oOooOoOooO.longValue(), 1, 20, null);
        }
    }
}
