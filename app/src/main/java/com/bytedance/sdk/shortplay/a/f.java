package com.bytedance.sdk.shortplay.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.thinkup.basead.webtemplet.o.m;
import com.thinkup.core.common.mn;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class f {
    private static final Comparator<EpisodeData> a = new Comparator<EpisodeData>() { // from class: com.bytedance.sdk.shortplay.a.f.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(EpisodeData episodeData, EpisodeData episodeData2) {
            return episodeData.index - episodeData2.index;
        }
    };
    private static final Comparator<i> b = new Comparator<i>() { // from class: com.bytedance.sdk.shortplay.a.f.6
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(i iVar, i iVar2) {
            return iVar.b.index - iVar2.b.index;
        }
    };

    /* renamed from: com.bytedance.sdk.shortplay.a.f$10, reason: invalid class name */
    public static class AnonymousClass10 extends n.a {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        /* renamed from: com.bytedance.sdk.shortplay.a.f$10$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass10.this.c.onFail(errorInfo);
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() throws JSONException {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("display_languages", f.a(l.a));
                    jSONObjectA.put("page", AnonymousClass10.this.a);
                    jSONObjectA.put("page_size", AnonymousClass10.this.b);
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/new_list", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.10.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("new_list req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(Response response, JSONObject jSONObject) throws JSONException {
                        try {
                            int i = jSONObject.getInt("code");
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("new_list.reqId = ", jSONObject.optString("req_id"));
                            if (i != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i, string));
                                d.a(response, i, string);
                                return false;
                            }
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.hasMore = jSONObject.getBoolean("has_more");
                            String strOptString = jSONObject.optString("country");
                            jSONObject.optLong("play_url_expire_time");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    ShortPlay shortPlayCreateFromJSON = ShortPlay.createFromJSON(strOptString, jSONArrayOptJSONArray.getJSONObject(i2));
                                    Collections.sort(shortPlayCreateFromJSON.episodes, f.a);
                                    feedListLoadResult.dataList.add(shortPlayCreateFromJSON);
                                }
                            }
                            AnonymousClass10.this.c.onSuccess(feedListLoadResult);
                            return true;
                        } catch (Exception e) {
                            e.a("parse response exception", e);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e.getMessage()));
                            return false;
                        }
                    }
                }, k.d.LIST);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(String str, int i, int i2, b bVar) {
            super(str);
            this.a = i;
            this.b = i2;
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$11, reason: invalid class name */
    public static class AnonymousClass11 extends n.a {
        final /* synthetic */ List a;
        final /* synthetic */ c b;

        /* renamed from: com.bytedance.sdk.shortplay.a.f$11$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass11.this.b.a();
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() throws JSONException {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("vids", f.b(AnonymousClass11.this.a));
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/behavior", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.11.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("behavior req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(Response response, JSONObject jSONObject) throws JSONException {
                        HashMap map = new HashMap();
                        try {
                            int i = jSONObject.getInt("code");
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("behavior.reqId = ", jSONObject.optString("req_id"));
                            if (i != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i, string));
                                d.a(response, i, string);
                                return false;
                            }
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                    JSONArray jSONArray = jSONObject2.getJSONArray("episodes");
                                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("total_collect_info");
                                    int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) : 0;
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("user_collect_info");
                                    boolean z = jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) == 1;
                                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                        JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                        a aVar = new a(jSONObject3.getString("vid"), jSONObject3.getString("episode_id"), iOptInt, z);
                                        map.put(aVar.b + aVar.a, aVar);
                                        JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("total_like_info");
                                        if (jSONObjectOptJSONObject3 != null) {
                                            aVar.c = jSONObjectOptJSONObject3.optInt(MetricsSQLiteCacheKt.METRICS_COUNT);
                                        }
                                        JSONObject jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("user_like_info");
                                        if (jSONObjectOptJSONObject4 != null) {
                                            aVar.e = jSONObjectOptJSONObject4.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) == 1;
                                        }
                                    }
                                }
                            }
                            AnonymousClass11.this.b.a(map);
                            return true;
                        } catch (Exception e) {
                            e.a("parse response exception", e);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e.getMessage()));
                            return false;
                        }
                    }
                }, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(String str, List list, c cVar) {
            super(str);
            this.a = list;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$12, reason: invalid class name */
    public static class AnonymousClass12 extends n.a {
        final /* synthetic */ ShortPlay a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ b d;
        final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(String str, ShortPlay shortPlay, int i, int i2, b bVar, boolean z) {
            super(str);
            this.a = shortPlay;
            this.b = i;
            this.c = i2;
            this.d = bVar;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.12.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    AnonymousClass12.this.d.onFail(errorInfo);
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("shortplay_id", AnonymousClass12.this.a.id);
                        jSONObjectA.put("index", AnonymousClass12.this.b);
                        jSONObjectA.put(MetricsSQLiteCacheKt.METRICS_COUNT, AnonymousClass12.this.c);
                        jSONObjectA.put("display_languages", f.a(AnonymousClass12.this.a.language));
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/detail", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.12.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            AnonymousClass12.this.d.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(Response response, JSONObject jSONObject) throws JSONException {
                            int iOptInt;
                            int iOptInt2;
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.fromCache = "1".equals(response.header("X-From-Cache"));
                            try {
                                int i = jSONObject.getInt("code");
                                String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                                e.a("detail.reqId = ", jSONObject.optString("req_id"));
                                if (i != 0) {
                                    AnonymousClass12.this.d.onFail(new PSSDK.ErrorInfo(i, string));
                                    d.a(response, i, string);
                                    return false;
                                }
                                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                                String strOptString = jSONObject2.optString("country");
                                AnonymousClass12.this.a.totalCollectCount = 0;
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("total_collect_info");
                                if (jSONObjectOptJSONObject != null && (iOptInt2 = jSONObjectOptJSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT, -1)) >= 0) {
                                    AnonymousClass12.this.a.totalCollectCount = iOptInt2;
                                }
                                AnonymousClass12.this.a.isCollected = false;
                                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("user_collect_info");
                                if (jSONObjectOptJSONObject2 != null && (iOptInt = jSONObjectOptJSONObject2.optInt(MetricsSQLiteCacheKt.METRICS_COUNT, -1)) >= 0) {
                                    AnonymousClass12.this.a.isCollected = iOptInt == 1;
                                }
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("episodes");
                                if (jSONArrayOptJSONArray != null) {
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                        feedListLoadResult.dataList.add(new i(AnonymousClass12.this.a, new EpisodeData(jSONArrayOptJSONArray.getJSONObject(i2), strOptString)));
                                    }
                                }
                                Collections.sort(feedListLoadResult.dataList, f.b);
                                AnonymousClass12.this.d.onSuccess(feedListLoadResult);
                                return true;
                            } catch (Exception e) {
                                e.a("parse response exception", e);
                                AnonymousClass12.this.d.onFail(new PSSDK.ErrorInfo(-1, e.getMessage()));
                                return false;
                            }
                        }
                    }, AnonymousClass12.this.e ? k.d.DETAIL : null);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$13, reason: invalid class name */
    public static class AnonymousClass13 extends n.a {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ PSSDK.ActionResultListener c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(String str, long j, boolean z, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            this.a = j;
            this.b = z;
            this.c = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.13.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    PSSDK.ActionResultListener actionResultListener = AnonymousClass13.this.c;
                    if (actionResultListener != null) {
                        actionResultListener.onFail(errorInfo);
                    }
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("shortplay_id", AnonymousClass13.this.a);
                        jSONObjectA.put("operate", AnonymousClass13.this.b ? 1 : 2);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/collect", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.13.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            PSSDK.ActionResultListener actionResultListener = AnonymousClass13.this.c;
                            if (actionResultListener != null) {
                                actionResultListener.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(Response response, JSONObject jSONObject) {
                            try {
                                int iOptInt = jSONObject.optInt("code");
                                String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                                e.a("collect.logId=", jSONObject.optString("req_id"));
                                if (iOptInt == 0) {
                                    PSSDK.ActionResultListener actionResultListener = AnonymousClass13.this.c;
                                    if (actionResultListener == null) {
                                        return true;
                                    }
                                    actionResultListener.onSuccess();
                                    return true;
                                }
                                d.a(response, iOptInt, strOptString);
                                PSSDK.ActionResultListener actionResultListener2 = AnonymousClass13.this.c;
                                if (actionResultListener2 == null) {
                                    return true;
                                }
                                actionResultListener2.onFail(new PSSDK.ErrorInfo(iOptInt, strOptString));
                                return true;
                            } catch (Exception e) {
                                e.a("parse response exception", e);
                                return false;
                            }
                        }
                    }, null);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$2, reason: invalid class name */
    public static class AnonymousClass2 extends n.a {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;
        final /* synthetic */ PSSDK.ActionResultListener d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, long j, long j2, boolean z, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            this.a = j;
            this.b = j2;
            this.c = z;
            this.d = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.2.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    PSSDK.ActionResultListener actionResultListener = AnonymousClass2.this.d;
                    if (actionResultListener != null) {
                        actionResultListener.onFail(errorInfo);
                    }
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("shortplay_id", AnonymousClass2.this.a);
                        jSONObjectA.put("episode_id", AnonymousClass2.this.b);
                        jSONObjectA.put("operate", AnonymousClass2.this.c ? 1 : 2);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/like", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.2.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            PSSDK.ActionResultListener actionResultListener = AnonymousClass2.this.d;
                            if (actionResultListener != null) {
                                actionResultListener.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(Response response, JSONObject jSONObject) {
                            try {
                                int iOptInt = jSONObject.optInt("code");
                                String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                                e.a("like.logId=", jSONObject.optString("req_id"));
                                if (iOptInt == 0) {
                                    PSSDK.ActionResultListener actionResultListener = AnonymousClass2.this.d;
                                    if (actionResultListener == null) {
                                        return true;
                                    }
                                    actionResultListener.onSuccess();
                                    return true;
                                }
                                d.a(response, iOptInt, strOptString);
                                PSSDK.ActionResultListener actionResultListener2 = AnonymousClass2.this.d;
                                if (actionResultListener2 == null) {
                                    return true;
                                }
                                actionResultListener2.onFail(new PSSDK.ErrorInfo(iOptInt, strOptString));
                                return true;
                            } catch (Exception e) {
                                e.a("parse response exception", e);
                                return false;
                            }
                        }
                    }, null);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$3, reason: invalid class name */
    public static class AnonymousClass3 extends n.a {
        final /* synthetic */ i a;
        final /* synthetic */ PSSDK.ActionResultListener b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, i iVar, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            this.a = iVar;
            this.b = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.3.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    anonymousClass3.a.d = false;
                    PSSDK.ActionResultListener actionResultListener = anonymousClass3.b;
                    if (actionResultListener != null) {
                        actionResultListener.onFail(errorInfo);
                    }
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("vid", AnonymousClass3.this.a.b.vid);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/play_auth_token/get", jSONObject, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.3.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            anonymousClass3.a.d = false;
                            PSSDK.ActionResultListener actionResultListener = anonymousClass3.b;
                            if (actionResultListener != null) {
                                actionResultListener.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public boolean a(okhttp3.Response r9, org.json.JSONObject r10) {
                            /*
                                r8 = this;
                                java.lang.String r0 = "refresh fail"
                                r1 = -1
                                r2 = 1
                                r3 = 0
                                java.lang.String r4 = "code"
                                int r4 = r10.optInt(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r5 = "message"
                                java.lang.String r5 = r10.optString(r5)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r6 = "req_id"
                                java.lang.String r6 = r10.optString(r6)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r7 = "get.logId="
                                java.lang.Object[] r6 = new java.lang.Object[]{r7, r6}     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.e.a(r6)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                if (r4 == 0) goto L2a
                                com.bytedance.sdk.shortplay.a.d.a(r9, r4, r5)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                goto L4c
                            L26:
                                r9 = move-exception
                                goto L8a
                            L28:
                                r9 = move-exception
                                goto L6e
                            L2a:
                                java.lang.String r9 = "play_info_list"
                                org.json.JSONArray r9 = r10.optJSONArray(r9)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                if (r9 == 0) goto L4c
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.i r10 = r10.a     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.api.EpisodeData r10 = r10.b     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r10 = r10.vid     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.c.a r9 = com.bytedance.sdk.shortplay.a.s.a(r10, r9)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                if (r9 == 0) goto L4c
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.i r10 = r10.a     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                r10.c = r9     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                r9 = r2
                                goto L4d
                            L4c:
                                r9 = r3
                            L4d:
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this
                                com.bytedance.sdk.shortplay.a.i r4 = r10.a
                                r4.e = r2
                                r4.d = r3
                                if (r9 == 0) goto L61
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r9 = r10.b
                                if (r9 == 0) goto L6d
                                r9.onSuccess()
                                goto L6d
                            L61:
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r9 = r10.b
                                if (r9 == 0) goto L6d
                                com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo r10 = new com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo
                                r10.<init>(r1, r0)
                                r9.onFail(r10)
                            L6d:
                                return r2
                            L6e:
                                java.lang.String r10 = "parse response exception"
                                com.bytedance.sdk.shortplay.a.e.a(r10, r9)     // Catch: java.lang.Throwable -> L26
                                com.bytedance.sdk.shortplay.a.f$3$1 r9 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this
                                com.bytedance.sdk.shortplay.a.f$3 r9 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this
                                com.bytedance.sdk.shortplay.a.i r10 = r9.a
                                r10.e = r2
                                r10.d = r3
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r9 = r9.b
                                if (r9 == 0) goto L89
                                com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo r10 = new com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo
                                r10.<init>(r1, r0)
                                r9.onFail(r10)
                            L89:
                                return r3
                            L8a:
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this
                                com.bytedance.sdk.shortplay.a.i r4 = r10.a
                                r4.e = r2
                                r4.d = r3
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r10 = r10.b
                                if (r10 == 0) goto La0
                                com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo r2 = new com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo
                                r2.<init>(r1, r0)
                                r10.onFail(r2)
                            La0:
                                throw r9
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.C02391.a(okhttp3.Response, org.json.JSONObject):boolean");
                        }
                    }, null);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$5, reason: invalid class name */
    public static class AnonymousClass5 extends n.a {
        final /* synthetic */ String a;
        final /* synthetic */ PSSDK.CategoryListResultListener b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, String str2, PSSDK.CategoryListResultListener categoryListResultListener) {
            super(str);
            this.a = str2;
            this.b = categoryListResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.5.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    AnonymousClass5.this.b.onFail(errorInfo);
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() throws JSONException {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put(m.n.mm, TextUtils.isEmpty(AnonymousClass5.this.a) ? g.b() : AnonymousClass5.this.a);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/category", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.5.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            AnonymousClass5.this.b.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(Response response, JSONObject jSONObject) throws JSONException {
                            PSSDK.FeedListLoadResult<ShortPlay.ShortPlayCategory> feedListLoadResult = new PSSDK.FeedListLoadResult<>();
                            feedListLoadResult.fromCache = "1".equals(response.header("X-From-Cache"));
                            try {
                                int i = jSONObject.getInt("code");
                                String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                                e.a("category.reqId = ", jSONObject.optString("req_id"));
                                if (i != 0) {
                                    AnonymousClass5.this.b.onFail(new PSSDK.ErrorInfo(i, string));
                                    d.a(response, i, string);
                                    return false;
                                }
                                JSONArray jSONArray = jSONObject.getJSONArray("category_list");
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    feedListLoadResult.dataList.add(new ShortPlay.ShortPlayCategory(jSONArray.getJSONObject(i2)));
                                }
                                AnonymousClass5.this.b.onSuccess(feedListLoadResult);
                                return true;
                            } catch (Exception e) {
                                e.a("parse response exception", e);
                                AnonymousClass5.this.b.onFail(new PSSDK.ErrorInfo(-1, e.getMessage()));
                                return false;
                            }
                        }
                    }, k.d.CATEGORY);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$8, reason: invalid class name */
    public static class AnonymousClass8 extends n.a {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ b e;

        /* renamed from: com.bytedance.sdk.shortplay.a.f$8$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass8.this.e.onFail(errorInfo);
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() throws JSONException {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("query", AnonymousClass8.this.a);
                    jSONObjectA.put("is_fuzzy", AnonymousClass8.this.b ? 1 : 2);
                    jSONObjectA.put("display_languages", f.a(l.a));
                    jSONObjectA.put("page", AnonymousClass8.this.c);
                    jSONObjectA.put("page_size", AnonymousClass8.this.d);
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/search", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.8.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("search req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(Response response, JSONObject jSONObject) throws JSONException {
                        try {
                            int i = jSONObject.getInt("code");
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("search.reqId = ", jSONObject.optString("req_id"));
                            if (i != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i, string));
                                d.a(response, i, string);
                                return false;
                            }
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.hasMore = jSONObject.getBoolean("has_more");
                            String strOptString = jSONObject.optString("country");
                            jSONObject.optLong("play_url_expire_time");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    ShortPlay shortPlayCreateFromJSON = ShortPlay.createFromJSON(strOptString, jSONArrayOptJSONArray.getJSONObject(i2));
                                    Collections.sort(shortPlayCreateFromJSON.episodes, f.a);
                                    feedListLoadResult.dataList.add(shortPlayCreateFromJSON);
                                }
                            }
                            AnonymousClass8.this.e.onSuccess(feedListLoadResult);
                            return true;
                        } catch (Exception e) {
                            e.a("parse response exception", e);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e.getMessage()));
                            return false;
                        }
                    }
                }, k.d.SEARCH);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, String str2, boolean z, int i, int i2, b bVar) {
            super(str);
            this.a = str2;
            this.b = z;
            this.c = i;
            this.d = i2;
            this.e = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    /* renamed from: com.bytedance.sdk.shortplay.a.f$9, reason: invalid class name */
    public static class AnonymousClass9 extends n.a {
        final /* synthetic */ List a;
        final /* synthetic */ List b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ List f;
        final /* synthetic */ b g;

        /* renamed from: com.bytedance.sdk.shortplay.a.f$9$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass9.this.g.onFail(errorInfo);
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() throws JSONException {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("category_ids", f.b(AnonymousClass9.this.a));
                    jSONObjectA.put("shortplay_ids", f.b(AnonymousClass9.this.b));
                    jSONObjectA.put("display_languages", f.a(l.a));
                    jSONObjectA.put("page", AnonymousClass9.this.c);
                    jSONObjectA.put("page_size", AnonymousClass9.this.d);
                    jSONObjectA.put(mn.o00o, AnonymousClass9.this.e);
                    jSONObjectA.put("tag_list", f.b(AnonymousClass9.this.f));
                    jSONObjectA.put("session_id", d.b);
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/list", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.9.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("list req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(Response response, JSONObject jSONObject) throws JSONException {
                        try {
                            int i = jSONObject.getInt("code");
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("list.reqId = ", jSONObject.optString("req_id"));
                            if (i != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i, string));
                                d.a(response, i, string);
                                return false;
                            }
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.hasMore = jSONObject.getBoolean("has_more");
                            String strOptString = jSONObject.optString("country");
                            jSONObject.optLong("play_url_expire_time");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                    ShortPlay shortPlayCreateFromJSON = ShortPlay.createFromJSON(strOptString, jSONArrayOptJSONArray.getJSONObject(i2));
                                    Collections.sort(shortPlayCreateFromJSON.episodes, f.a);
                                    feedListLoadResult.dataList.add(shortPlayCreateFromJSON);
                                }
                            }
                            AnonymousClass9.this.g.onSuccess(feedListLoadResult);
                            return true;
                        } catch (Exception e) {
                            e.a("parse response exception", e);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e.getMessage()));
                            return false;
                        }
                    }
                }, k.d.LIST);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(String str, List list, List list2, int i, int i2, int i3, List list3, b bVar) {
            super(str);
            this.a = list;
            this.b = list2;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = list3;
            this.g = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    public static class a {
        public final String a;
        public String b;
        public int c;
        public int d;
        public boolean e;
        public boolean f;

        public a(String str, String str2, int i, boolean z) {
            this.b = str;
            this.a = str2;
            this.d = i;
            this.f = z;
        }
    }

    public interface b<T> {
        void onFail(PSSDK.ErrorInfo errorInfo);

        void onSuccess(PSSDK.FeedListLoadResult<T> feedListLoadResult);
    }

    public interface c<T> {
        void a();

        void a(T t);
    }

    public static /* synthetic */ JSONArray a(String str) {
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(str)) {
            jSONArray.put(str);
        }
        if (jSONArray.length() == 0) {
            jSONArray.put(g.b());
        }
        return jSONArray;
    }

    public static /* synthetic */ JSONArray a(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
        }
        if (jSONArray.length() == 0) {
            jSONArray.put(g.b());
        }
        return jSONArray;
    }

    public static /* synthetic */ JSONArray b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package_name", l.a().getPackageName());
            jSONObject.put("apk_sign", g.e());
            jSONObject.put("user_id", g.k());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void a(int i, int i2, b<ShortPlay> bVar) {
        if (i <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "index should be great than 0"));
            }
        } else if (i2 <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "count should be great than 0"));
            }
        } else if (bVar == null) {
            e.a("request feed list cancelled by listener is null");
        } else {
            n.a(new AnonymousClass10("req_feed_list", i, i2, bVar));
        }
    }

    public static void a(long j, long j2, boolean z, PSSDK.ActionResultListener actionResultListener) {
        n.a(new AnonymousClass2("reportLike", j, j2, z, actionResultListener));
    }

    public static void a(long j, boolean z, PSSDK.ActionResultListener actionResultListener) {
        n.a(new AnonymousClass13("reportCollect", j, z, actionResultListener));
    }

    public static void a(i iVar, PSSDK.ActionResultListener actionResultListener) {
        n.a(new AnonymousClass3("ref_pla_tok", iVar, actionResultListener));
    }

    public static /* synthetic */ void a(final PSSDK.ActionResultListener actionResultListener) {
        if (l.d() == 0) {
            actionResultListener.onFail(PSSDK.ErrorInfo.SDK_NOT_INITIALIZED);
        } else {
            l.a(new PSSDK.PSSDKInitListener() { // from class: com.bytedance.sdk.shortplay.a.f.7
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.PSSDKInitListener
                public final void onInitFinished(boolean z, PSSDK.ErrorInfo errorInfo) {
                    if (!z) {
                        PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                        if (actionResultListener2 != null) {
                            actionResultListener2.onFail(errorInfo);
                            return;
                        }
                        return;
                    }
                    if (l.b) {
                        o.a(actionResultListener);
                        return;
                    }
                    PSSDK.ActionResultListener actionResultListener3 = actionResultListener;
                    if (actionResultListener3 != null) {
                        actionResultListener3.onFail(PSSDK.ErrorInfo.SDK_NOT_AVAILABLE_BY_AGE_LOWER_THAN_18);
                    }
                }
            });
        }
    }

    public static void a(ShortPlay shortPlay, int i, int i2, b<i> bVar, boolean z) {
        n.a(new AnonymousClass12("req_epi_list", shortPlay, i, i2, bVar, z));
    }

    public static void a(String str, PSSDK.CategoryListResultListener categoryListResultListener) {
        n.a(new AnonymousClass5("req_cate_list", str, categoryListResultListener));
    }

    public static void a(String str, boolean z, int i, int i2, b<ShortPlay> bVar) {
        if (bVar == null) {
            e.a("search cancelled by listener is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            bVar.onFail(new PSSDK.ErrorInfo(-1, "keyword is invalid"));
            return;
        }
        if (i <= 0) {
            bVar.onFail(new PSSDK.ErrorInfo(-1, "pageIndex should be great than 0"));
        } else if (i2 <= 0) {
            bVar.onFail(new PSSDK.ErrorInfo(-1, "pageSize should be great than 0"));
        } else {
            n.a(new AnonymousClass8(AppLovinEventTypes.USER_EXECUTED_SEARCH, str, z, i, i2, bVar));
        }
    }

    public static void a(List<String> list, c<HashMap<String, a>> cVar) {
        if (!TextUtils.isEmpty(g.k())) {
            n.a(new AnonymousClass11("req_behavior", list, cVar));
        } else {
            new PSSDK.ErrorInfo(-1, "user id is empty");
            cVar.a();
        }
    }

    public static void a(List<Long> list, List<Long> list2, List<Long> list3, int i, int i2, int i3, b<ShortPlay> bVar) {
        if (i <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "index should be great than 0"));
            }
        } else if (i2 <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "count should be great than 0"));
            }
        } else if (bVar == null) {
            e.a("request feed list cancelled by listener is null");
        } else {
            n.a(new AnonymousClass9("req_feed_list", list, list2, i, i2, i3, list3, bVar));
        }
    }

    public static void a(JSONObject jSONObject, String str) {
        final k kVarA = k.a();
        String string = jSONObject.toString();
        final k.c cVar = new k.c() { // from class: com.bytedance.sdk.shortplay.a.f.4
            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final void a(IOException iOException) {
            }

            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final /* bridge */ /* synthetic */ boolean a(Response response, String str2) {
                return false;
            }
        };
        kVarA.b.newCall(new Request.Builder().url(str).post(RequestBody.create(string, k.a)).build()).enqueue(new Callback() { // from class: com.bytedance.sdk.shortplay.a.k.3
            @Override // okhttp3.Callback
            public final void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                cVar.a(iOException);
            }

            @Override // okhttp3.Callback
            public final void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (cVar != null) {
                    int iCode = response.code();
                    if (iCode != 200) {
                        cVar.a(new IOException("response code is ".concat(String.valueOf(iCode))));
                        return;
                    }
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null) {
                        cVar.a(new IOException("response body is null"));
                    } else {
                        cVar.a(response, responseBodyBody.string());
                    }
                }
            }
        });
    }
}
