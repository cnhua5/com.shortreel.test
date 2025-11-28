package com.kwai.network.feature.reward.model;

import androidx.annotation.Keep;
import com.kwai.network.a.f;
import com.kwai.network.a.n5;
import com.kwai.network.a.nd;
import com.kwai.network.a.o5;
import com.kwai.network.a.p5;
import com.kwai.network.a.p8;
import com.kwai.network.a.pj;
import com.kwai.network.a.q5;
import com.kwai.network.a.r5;
import com.kwai.network.a.s5;
import com.kwai.network.a.t5;
import com.kwai.network.a.u5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0007J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0007J\u001c\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0018H\u0007J\u001c\u0010\u0019\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0018H\u0007J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/kwai/network/feature/reward/model/UserAdDataCenter;", "", "()V", "MAX_CACHE_SIZE", "", "TAG", "", "clickInfoLruMap", "Lcom/kwai/network/library/base/utils/LruHashMap;", "", "Lcom/kwai/network/feature/reward/model/UserAdDataCenter$ClickInfo;", "indexID", "lastAdFirstFrameTime", "rootViewSize", "", "addAdViewClickRatio", "", "clickRatio", "getClickInfos", "", "getFilterClickInfos", "getRootViewSize", "onFirstFrameStarted", "parameters", "", "updateLastClickInfo", "updateViewInfo", "width", "height", "ClickInfo", "reward_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class UserAdDataCenter {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int f13230oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long f13231oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static p8 f13232oOooOoOooO = new p8(12);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int[] f13233oOooooOooo;

    @Keep
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001c\u0010!\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017¨\u0006%"}, d2 = {"Lcom/kwai/network/feature/reward/model/UserAdDataCenter$ClickInfo;", "", "()V", "clickDurationMS", "", "getClickDurationMS", "()J", "setClickDurationMS", "(J)V", "clickPositionRatio", "", "getClickPositionRatio", "()[D", "setClickPositionRatio", "([D)V", "clickTime", "getClickTime", "setClickTime", "extInfo", "", "getExtInfo", "()Ljava/lang/String;", "setExtInfo", "(Ljava/lang/String;)V", "pressure", "", "getPressure", "()F", "setPressure", "(F)V", "size", "getSize", "setSize", "viewName", "getViewName", "setViewName", "toString", "reward_release"}, k = 1, mv = {1, 4, 1})
    public static final class ClickInfo {
        public long clickDurationMS;

        @Nullable
        public double[] clickPositionRatio;
        public long clickTime;

        @Nullable
        public String extInfo;
        public float pressure;
        public float size;

        @Nullable
        public String viewName;

        public final long getClickDurationMS() {
            return this.clickDurationMS;
        }

        @Nullable
        public final double[] getClickPositionRatio() {
            return this.clickPositionRatio;
        }

        public final long getClickTime() {
            return this.clickTime;
        }

        @Nullable
        public final String getExtInfo() {
            return this.extInfo;
        }

        public final float getPressure() {
            return this.pressure;
        }

        public final float getSize() {
            return this.size;
        }

        @Nullable
        public final String getViewName() {
            return this.viewName;
        }

        public final void setClickDurationMS(long j) {
            this.clickDurationMS = j;
        }

        public final void setClickPositionRatio(@Nullable double[] dArr) {
            this.clickPositionRatio = dArr;
        }

        public final void setClickTime(long j) {
            this.clickTime = j;
        }

        public final void setExtInfo(@Nullable String str) {
            this.extInfo = str;
        }

        public final void setPressure(float f) {
            this.pressure = f;
        }

        public final void setSize(float f) {
            this.size = f;
        }

        public final void setViewName(@Nullable String str) {
            this.viewName = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x004c  */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                Method dump skipped, instructions count: 292
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.feature.reward.model.UserAdDataCenter.ClickInfo.toString():java.lang.String");
        }
    }

    static {
        if (u5.a) {
            return;
        }
        u5.a = true;
        pj.a(ClickInfo.class, "clickTime", n5.a);
        pj.a(ClickInfo.class, "viewName", o5.a);
        pj.a(ClickInfo.class, "clickPositionRatio", p5.a);
        pj.a(ClickInfo.class, "clickDurationMS", q5.a);
        pj.a(ClickInfo.class, "pressure", r5.a);
        pj.a(ClickInfo.class, "size", s5.a);
        pj.a(ClickInfo.class, "extInfo", t5.a);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final List m11879O000oO000o() {
        ArrayList arrayList = new ArrayList();
        for (ClickInfo clickInfo : m11883oOooOoOooO()) {
            if (clickInfo.getViewName() != null) {
                arrayList.add(clickInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final void m11880O00ooO00oo(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        String str = (String) parameters.get("element");
        nd.a("UserAdDataCenter", "updateLastClickInfo: " + str + '+' + parameters);
        ClickInfo clickInfo = (ClickInfo) f13232oOooOoOooO.get(Integer.valueOf(f13230oOOoooOOoo));
        if (clickInfo != null) {
            clickInfo.setViewName(str);
        }
        if (clickInfo != null) {
            clickInfo.setExtInfo(f.a(parameters).toString());
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final void m11881oOOoooOOoo(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        nd.a("UserAdDataCenter", "onFirstFrameStarted: " + parameters);
        f13231oOoOoOoO = System.currentTimeMillis();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final void m11882oOoOoOoO(ClickInfo clickRatio) {
        Intrinsics.checkNotNullParameter(clickRatio, "clickRatio");
        f13230oOOoooOOoo++;
        clickRatio.setClickTime(System.currentTimeMillis() - f13231oOoOoOoO);
        f13232oOooOoOooO.put(Integer.valueOf(f13230oOOoooOOoo), clickRatio);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final List m11883oOooOoOooO() {
        Iterable iterableValues = f13232oOooOoOooO.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "clickInfoLruMap.values");
        return CollectionsKt.toList(iterableValues);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final void m11884oOooooOooo(int i, int i2) {
        f13233oOooooOooo = new int[]{i, i2};
    }
}
