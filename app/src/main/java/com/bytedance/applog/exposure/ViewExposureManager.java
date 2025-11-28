package com.bytedance.applog.exposure;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.exposure.scroll.ScrollObserveConfig;
import com.bytedance.bdtracker.d1;
import com.bytedance.bdtracker.v0;
import com.bytedance.bdtracker.x0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6247o0O0Oo0O0O;
import p186o00o0o00o0.AbstractC6301oo0Ooo0O;
import p186o00o0o00o0.AbstractC6307ooO0OooO0O;
import p186o00o0o00o0.C6206OO0oOO0o;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.C6275oO0oooO0oo;
import p186o00o0o00o0.C6289oOoOOoOoOO;
import p186o00o0o00o0.C6308ooO0oooO0o;
import p186o00o0o00o0.C6317ooo0ooo0;
import p186o00o0o00o0.EnumC6320oooooooooo;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\bJ\b\u0010!\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\bJ\u001e\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\b2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010$J\u001e\u0010%\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020&2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u001e\u0010%\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020(2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020'0$J\u0018\u0010)\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\b2\u0006\u0010*\u001a\u00020\tH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002J\u0018\u0010,\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\b2\u0006\u0010*\u001a\u00020\tH\u0002J\u0010\u0010-\u001a\u00020\u001c2\b\u0010.\u001a\u0004\u0018\u00010/J\u000e\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u000bR&\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/applog/exposure/ViewExposureManager;", "", "appLog", "Lcom/bytedance/applog/AppLogInstance;", "(Lcom/bytedance/applog/AppLogInstance;)V", "activitiesMap", "Ljava/util/WeakHashMap;", "Landroid/app/Activity;", "Landroid/view/View;", "Lcom/bytedance/applog/exposure/ViewExposureHolder;", "globalConfig", "Lcom/bytedance/applog/exposure/ViewExposureConfig;", "scrollExposureHelper", "Lcom/bytedance/applog/exposure/scroll/ScrollExposureHelper;", "getScrollExposureHelper", "()Lcom/bytedance/applog/exposure/scroll/ScrollExposureHelper;", "scrollExposureHelper$delegate", "Lkotlin/Lazy;", "started", "", "task", "Lcom/bytedance/applog/exposure/task/ViewExposureTask;", "getTask", "()Lcom/bytedance/applog/exposure/task/ViewExposureTask;", "task$delegate", "viewTreeChangeObserver", "Lcom/bytedance/applog/exposure/ViewTreeChangeObserver;", "checkViewExposureFromActivity", "", "activity", "checkViewExposureFromActivity$agent_liteGlobalRelease", "disposeViewExposure", "view", "getCurrActivity", "observeViewExposure", "data", "Lcom/bytedance/applog/exposure/ViewExposureData;", "observeViewScroll", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/bytedance/applog/exposure/scroll/ScrollObserveConfig;", "Landroidx/viewpager/widget/ViewPager;", "sendViewExposureEvent", "holder", "start", "triggeredExposure", "updateExposureCheckStrategy", "exposureCheckType", "Lcom/bytedance/applog/exposure/ExposureCheckType;", "updateViewExposureConfig", "viewExposureConfig", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class ViewExposureManager {
    public final WeakHashMap<Activity, WeakHashMap<View, C6289oOoOOoOoOO>> a = new WeakHashMap<>();
    public boolean b;
    public v0 c;
    public ViewExposureConfig d;
    public final Lazy e;
    public final Lazy f;
    public final C6210OOo0OOo0 g;
    public static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ViewExposureManager.class), "task", "getTask()Lcom/bytedance/applog/exposure/task/ViewExposureTask;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ViewExposureManager.class), "scrollExposureHelper", "getScrollExposureHelper()Lcom/bytedance/applog/exposure/scroll/ScrollExposureHelper;"))};
    public static final ViewExposureConfig i = new ViewExposureConfig(Float.valueOf(1.0f), null, 0, null, 14, null);

    public static final class b extends Lambda implements Function0<x0> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public x0 invoke() {
            return new x0(ViewExposureManager.this.g);
        }
    }

    public static final class c extends Lambda implements Function0<d1> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public d1 invoke() {
            return new d1(ViewExposureManager.this);
        }
    }

    public ViewExposureManager(@NotNull C6210OOo0OOo0 c6210OOo0OOo0) {
        this.g = c6210OOo0OOo0;
        Application application = c6210OOo0OOo0.f16548O0oO0O0oO0;
        if (application == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
        }
        this.c = new v0(application);
        this.d = i;
        this.e = LazyKt.lazy(new c());
        this.f = LazyKt.lazy(new b());
        InitConfig initConfig = c6210OOo0OOo0.getInitConfig();
        if (initConfig == null || !initConfig.isExposureEnabled()) {
            c6210OOo0OOo0.f16562OoO0OOoO0O.warn("[ViewExposure] init failed isExposureEnabled false.", new Object[0]);
        } else {
            if (this.b) {
                return;
            }
            this.c.m6983oOOoooOOoo(new C6308ooO0oooO0o(this));
            this.c.m6981O000oO000o(new C6317ooo0ooo0(this));
            this.b = true;
        }
    }

    public static final /* synthetic */ d1 access$getTask$p(ViewExposureManager viewExposureManager) {
        Lazy lazy = viewExposureManager.e;
        KProperty kProperty = h[0];
        return (d1) lazy.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void observeViewScroll$default(ViewExposureManager viewExposureManager, RecyclerView recyclerView, ViewExposureData viewExposureData, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            viewExposureData = viewExposureManager.a().f8350oOooooOooo;
        }
        viewExposureManager.observeViewScroll(recyclerView, (ViewExposureData<ScrollObserveConfig>) viewExposureData);
    }

    public final x0 a() {
        Lazy lazy = this.f;
        KProperty kProperty = h[1];
        return (x0) lazy.getValue();
    }

    public final void b(View view, C6289oOoOOoOoOO c6289oOoOOoOoOO) {
        EnumC6320oooooooooo enumC6320oooooooooo;
        int i2 = AbstractC6301oo0Ooo0O.f16840oOooOoOooO[c6289oOoOOoOoOO.f16800oOoOoOoO.ordinal()];
        if (i2 == 1) {
            enumC6320oooooooooo = EnumC6320oooooooooo.EXPOSURE_ONCE;
        } else {
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4) {
                    a(view, c6289oOoOOoOoOO);
                    c6289oOoOOoOoOO.m16605oOooOoOooO(EnumC6320oooooooooo.EXPOSURE_MORE_THAN_ONCE);
                } else {
                    a(view, c6289oOoOOoOoOO);
                }
                c6289oOoOOoOoOO.f16802oOooooOooo = true;
                c6289oOoOOoOoOO.f16799oOOoooOOoo = 0L;
            }
            enumC6320oooooooooo = EnumC6320oooooooooo.EXPOSURE_MORE_THAN_ONCE;
        }
        c6289oOoOOoOoOO.m16605oOooOoOooO(enumC6320oooooooooo);
        a(view, c6289oOoOOoOoOO);
        c6289oOoOOoOoOO.f16802oOooooOooo = true;
        c6289oOoOOoOoOO.f16799oOOoooOOoo = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void checkViewExposureFromActivity$agent_liteGlobalRelease(@org.jetbrains.annotations.NotNull android.app.Activity r15) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.exposure.ViewExposureManager.checkViewExposureFromActivity$agent_liteGlobalRelease(android.app.Activity):void");
    }

    public final void disposeViewExposure(@NotNull View view) {
        Activity activityM16676oOooOoOooO;
        C6289oOoOOoOoOO c6289oOoOOoOoOORemove;
        C6210OOo0OOo0 c6210OOo0OOo0 = this.g;
        if (view == null) {
            activityM16676oOooOoOooO = null;
        } else {
            try {
                activityM16676oOooOoOooO = AbstractC6307ooO0OooO0O.m16676oOooOoOooO(view.getContext());
            } catch (Throwable th) {
                c6210OOo0OOo0.f16562OoO0OOoO0O.error(7, "Run task failed", th, new Object[0]);
                return;
            }
        }
        if (activityM16676oOooOoOooO != null) {
            Intrinsics.checkExpressionValueIsNotNull(activityM16676oOooOoOooO, "ActivityUtil.findActivit…view) ?: return@runSafely");
            WeakHashMap<View, C6289oOoOOoOoOO> weakHashMap = this.a.get(activityM16676oOooOoOooO);
            if (weakHashMap == null || (c6289oOoOOoOoOORemove = weakHashMap.remove(view)) == null) {
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(c6289oOoOOoOoOORemove, "activitiesMap[activity]?…view) ?: return@runSafely");
            ViewExposureConfig viewExposureConfig = (ViewExposureConfig) c6289oOoOOoOoOORemove.f16801oOooOoOooO.getConfig();
            if (Intrinsics.areEqual(viewExposureConfig != null ? viewExposureConfig.getVisualDiagnosis() : null, Boolean.TRUE)) {
                AbstractC6307ooO0OooO0O.m16646O0OooO0Ooo(view);
            }
        }
    }

    @Nullable
    public final Activity getCurrActivity() {
        return (Activity) this.c.f8338oOOoooOOoo.get();
    }

    public final void observeViewExposure(@NotNull View view) {
        observeViewExposure(view, null);
    }

    public final void observeViewScroll(@NotNull RecyclerView view, @NotNull ViewExposureData<ScrollObserveConfig> data) {
        a().m6989oOooooOooo(view, data);
    }

    public final void updateExposureCheckStrategy(@Nullable ExposureCheckType exposureCheckType) {
        Lazy lazy = this.e;
        KProperty kProperty = h[0];
        ((d1) lazy.getValue()).m6923oOooOoOooO(exposureCheckType);
    }

    public final void updateViewExposureConfig(@NotNull ViewExposureConfig viewExposureConfig) {
        this.d = viewExposureConfig;
    }

    public final void a(View view, C6289oOoOOoOoOO c6289oOoOOoOoOO) {
        Function1<ViewExposureParam, Boolean> exposureCallback;
        C6210OOo0OOo0 c6210OOo0OOo0 = this.g;
        try {
            ViewExposureData viewExposureData = c6289oOoOOoOoOO.f16801oOooOoOooO;
            String eventName = viewExposureData.getEventName();
            if (eventName == null) {
                eventName = "$bav2b_exposure";
            }
            C6206OO0oOO0o c6206OO0oOO0oM16641O000oO000o = AbstractC6307ooO0OooO0O.m16641O000oO000o(view, true);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("page_key", c6206OO0oOO0oM16641O000oO000o.f16518Oo0OoOo0Oo);
                jSONObject.put("page_title", c6206OO0oOO0oM16641O000oO000o.f16519Oo0o0Oo0o0);
                jSONObject.put("element_path", c6206OO0oOO0oM16641O000oO000o.f16520Oo0oOOo0oO);
                jSONObject.put("element_width", c6206OO0oOO0oM16641O000oO000o.f16527OoOoOoOo);
                jSONObject.put("element_height", c6206OO0oOO0oM16641O000oO000o.f16525OoOoOOoOoO);
                jSONObject.put("element_id", c6206OO0oOO0oM16641O000oO000o.f16523OoO0OoO0);
                jSONObject.put("element_type", c6206OO0oOO0oM16641O000oO000o.f16522OoO0oOoO0o);
                ArrayList arrayList = c6206OO0oOO0oM16641O000oO000o.f16524OoOO0OoOO0;
                if (arrayList != null && !arrayList.isEmpty()) {
                    jSONObject.put("positions", new JSONArray((Collection) c6206OO0oOO0oM16641O000oO000o.f16524OoOO0OoOO0));
                }
                ArrayList arrayList2 = c6206OO0oOO0oM16641O000oO000o.f16521OoO0OOoO0O;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    jSONObject.put("texts", new JSONArray((Collection) c6206OO0oOO0oM16641O000oO000o.f16521OoO0OOoO0O));
                }
                jSONObject.put("$exposure_type", c6289oOoOOoOoOO.f16800oOoOoOoO.a);
                JSONObject properties = viewExposureData.getProperties();
                if (properties != null) {
                    AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(properties, jSONObject);
                }
            } catch (Exception e) {
                this.g.f16562OoO0OOoO0O.error(7, "[ViewExposure] JSON handle failed", e, new Object[0]);
            }
            ViewExposureConfig viewExposureConfig = (ViewExposureConfig) viewExposureData.getConfig();
            if (viewExposureConfig == null || (exposureCallback = viewExposureConfig.getExposureCallback()) == null) {
                exposureCallback = this.d.getExposureCallback();
            }
            if (exposureCallback.invoke(new ViewExposureParam(jSONObject)).booleanValue()) {
                this.g.onEventV3(eventName, jSONObject, 0);
                return;
            }
            this.g.f16562OoO0OOoO0O.warn("[ViewExposure] filter sendViewExposureEvent event " + eventName + ", " + jSONObject, new Object[0]);
        } catch (Throwable th) {
            c6210OOo0OOo0.f16562OoO0OOoO0O.error(7, "Run task failed", th, new Object[0]);
        }
    }

    public final void observeViewExposure(@NotNull View view, @Nullable ViewExposureData<ViewExposureConfig> data) {
        Float areaRatio;
        Boolean visualDiagnosis;
        Function1<ViewExposureParam, Boolean> exposureCallback;
        C6210OOo0OOo0 c6210OOo0OOo0 = this.g;
        try {
            InitConfig initConfig = c6210OOo0OOo0.getInitConfig();
            if (initConfig != null && initConfig.isExposureEnabled()) {
                Activity activityM16676oOooOoOooO = view == null ? null : AbstractC6307ooO0OooO0O.m16676oOooOoOooO(view.getContext());
                if (activityM16676oOooOoOooO == null) {
                    this.g.f16562OoO0OOoO0O.warn(7, "[ViewExposure] observe failed: The view context is not Activity.", new Object[0]);
                    return;
                }
                if (AbstractC6247o0O0Oo0O0O.m16533O0OOoO0OOo(view)) {
                    this.g.f16562OoO0OOoO0O.warn(7, "[ViewExposure] observe failed: The view is ignored.", new Object[0]);
                    return;
                }
                WeakHashMap<View, C6289oOoOOoOoOO> weakHashMap = this.a.get(activityM16676oOooOoOooO);
                if (weakHashMap == null) {
                    weakHashMap = new WeakHashMap<>();
                    this.a.put(activityM16676oOooOoOooO, weakHashMap);
                }
                ViewExposureConfig viewExposureConfig = this.d;
                ViewExposureConfig viewExposureConfig2 = data != null ? (ViewExposureConfig) data.getConfig() : null;
                if (viewExposureConfig2 == null || (areaRatio = viewExposureConfig2.getAreaRatio()) == null) {
                    areaRatio = viewExposureConfig.getAreaRatio();
                }
                if (viewExposureConfig2 == null || (visualDiagnosis = viewExposureConfig2.getVisualDiagnosis()) == null) {
                    visualDiagnosis = viewExposureConfig.getVisualDiagnosis();
                }
                long stayTriggerTime = viewExposureConfig2 != null ? viewExposureConfig2.getStayTriggerTime() : viewExposureConfig.getStayTriggerTime();
                if (viewExposureConfig2 == null || (exposureCallback = viewExposureConfig2.getExposureCallback()) == null) {
                    exposureCallback = viewExposureConfig.getExposureCallback();
                }
                ViewExposureConfig viewExposureConfig3 = new ViewExposureConfig(areaRatio, visualDiagnosis, stayTriggerTime, exposureCallback);
                weakHashMap.put(view, new C6289oOoOOoOoOO(new ViewExposureData(data != null ? data.getEventName() : null, data != null ? data.getProperties() : null, viewExposureConfig3), false, null, 0L, 14));
                if (Intrinsics.areEqual(viewExposureConfig3.getVisualDiagnosis(), Boolean.TRUE)) {
                    if (view instanceof ImageView) {
                        ImageView imageView = (ImageView) view;
                        imageView.setImageDrawable(new C6275oO0oooO0oo(imageView.getDrawable()));
                    }
                    view.setBackground(new C6275oO0oooO0oo(view.getBackground()));
                }
                checkViewExposureFromActivity$agent_liteGlobalRelease(activityM16676oOooOoOooO);
                this.c.m6985oOooooOooo(view);
                this.g.f16562OoO0OOoO0O.debug(7, "[ViewExposure] observe successful, data=" + data + ", view=" + view, new Object[0]);
                return;
            }
            this.g.f16562OoO0OOoO0O.warn(7, "[ViewExposure] observe failed: InitConfig.exposureEnabled is not true.", new Object[0]);
        } catch (Throwable th) {
            c6210OOo0OOo0.f16562OoO0OOoO0O.error(7, "Run task failed", th, new Object[0]);
        }
    }

    public final void observeViewScroll(@NotNull ViewPager view, @NotNull ViewExposureData<ScrollObserveConfig> data) {
        a().m6987oOoOoOoO(view, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void observeViewScroll$default(ViewExposureManager viewExposureManager, ViewPager viewPager, ViewExposureData viewExposureData, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            viewExposureData = viewExposureManager.a().f8350oOooooOooo;
        }
        viewExposureManager.observeViewScroll(viewPager, (ViewExposureData<ScrollObserveConfig>) viewExposureData);
    }
}
