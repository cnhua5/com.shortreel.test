package com.bytedance.bdtracker;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.exposure.ViewExposureData;
import com.bytedance.applog.exposure.ViewExposureParam;
import com.bytedance.applog.exposure.scroll.ScrollObserveConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6307ooO0OooO0O;
import p186o00o0o00o0.C6206OO0oOO0o;
import p186o00o0o00o0.C6210OOo0OOo0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000e2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\u000fJ=\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/bytedance/applog/exposure/scroll/ScrollExposureHelper;", "", "Lcom/bytedance/applog/AppLogInstance;", "appLog", "<init>", "(Lcom/bytedance/applog/AppLogInstance;)V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Lcom/bytedance/applog/exposure/ViewExposureData;", "Lcom/bytedance/applog/exposure/scroll/ScrollObserveConfig;", "data", "", "observeViewScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/bytedance/applog/exposure/ViewExposureData;)V", "Landroidx/viewpager/widget/ViewPager;", "(Landroidx/viewpager/widget/ViewPager;Lcom/bytedance/applog/exposure/ViewExposureData;)V", "Landroid/view/View;", "", "dx", "dy", "", "direction", "sendScrollExposure", "(Landroid/view/View;Lcom/bytedance/applog/exposure/ViewExposureData;FFI)V", "Lcom/bytedance/applog/AppLogInstance;", "defaultData", "Lcom/bytedance/applog/exposure/ViewExposureData;", "getDefaultData", "()Lcom/bytedance/applog/exposure/ViewExposureData;", "globalConfig", "Lcom/bytedance/applog/exposure/scroll/ScrollObserveConfig;", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6210OOo0OOo0 f8348oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final ScrollObserveConfig f8349oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final ViewExposureData f8350oOooooOooo;

    /* renamed from: com.bytedance.bdtracker.x0$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends Lambda implements Function3 {
        public final /* synthetic */ ViewExposureData b;
        public final /* synthetic */ RecyclerView c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(ViewExposureData viewExposureData, RecyclerView recyclerView) {
            super(3);
            this.b = viewExposureData;
            this.c = recyclerView;
        }

        @Override // kotlin.jvm.functions.Function3
        public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
            x0.this.m6988oOooOoOooO(this.c, this.b, ((Number) obj).floatValue(), ((Number) obj2).floatValue(), ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.bdtracker.x0$oOoooĚoOoooюĚ */
    public static final class C2767oOooooOooo extends Lambda implements Function3 {
        public final /* synthetic */ ViewExposureData b;
        public final /* synthetic */ ViewPager c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2767oOooooOooo(ViewExposureData viewExposureData, ViewPager viewPager) {
            super(3);
            this.b = viewExposureData;
            this.c = viewPager;
        }

        @Override // kotlin.jvm.functions.Function3
        public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
            x0.this.m6988oOooOoOooO(this.c, this.b, ((Number) obj).floatValue(), ((Number) obj2).floatValue(), ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public x0(C6210OOo0OOo0 c6210OOo0OOo0) {
        this.f8348oOoOoOoO = c6210OOo0OOo0;
        ScrollObserveConfig scrollObserveConfig = new ScrollObserveConfig(0, null, 3, null);
        this.f8349oOooOoOooO = scrollObserveConfig;
        this.f8350oOooooOooo = new ViewExposureData(null, null, scrollObserveConfig, 3, null);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m6987oOoOoOoO(ViewPager viewPager, ViewExposureData viewExposureData) {
        C6210OOo0OOo0 c6210OOo0OOo0 = this.f8348oOoOoOoO;
        try {
            InitConfig initConfig = c6210OOo0OOo0.getInitConfig();
            if (initConfig == null || !initConfig.isScrollObserveEnabled()) {
                this.f8348oOoOoOoO.f16562OoO0OOoO0O.warn("[ScrollExposure] observeScrollExposure failed isScrollExposureEnabled false.", new Object[0]);
            } else {
                ScrollObserveConfig scrollObserveConfig = (ScrollObserveConfig) viewExposureData.getConfig();
                viewPager.addOnPageChangeListener(new y0(scrollObserveConfig != null ? scrollObserveConfig.getMinOffset() : 30, new C2767oOooooOooo(viewExposureData, viewPager)));
            }
        } catch (Throwable th) {
            c6210OOo0OOo0.f16562OoO0OOoO0O.error(7, "Run task failed", th, new Object[0]);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m6988oOooOoOooO(View view, ViewExposureData viewExposureData, float f, float f2, int i) throws JSONException {
        Function1<ViewExposureParam, Boolean> scrollCallback;
        String eventName = viewExposureData.getEventName();
        if (eventName == null) {
            eventName = "$bav2b_slide";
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
            jSONObject.put("$offsetX", Float.valueOf(f));
            jSONObject.put("$offsetY", Float.valueOf(f2));
            jSONObject.put("$direction", i);
            JSONObject properties = viewExposureData.getProperties();
            if (properties != null) {
                AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(properties, jSONObject);
            }
        } catch (Exception e) {
            this.f8348oOoOoOoO.f16562OoO0OOoO0O.error(7, "[ScrollExposure] JSON handle failed", e, new Object[0]);
        }
        ScrollObserveConfig scrollObserveConfig = (ScrollObserveConfig) viewExposureData.getConfig();
        if (scrollObserveConfig == null || (scrollCallback = scrollObserveConfig.getScrollCallback()) == null) {
            scrollCallback = this.f8349oOooOoOooO.getScrollCallback();
        }
        if (scrollCallback.invoke(new ViewExposureParam(jSONObject)).booleanValue()) {
            this.f8348oOoOoOoO.onEventV3(eventName, jSONObject, 0);
            return;
        }
        this.f8348oOoOoOoO.f16562OoO0OOoO0O.warn("[ScrollExposure] filter sendScrollExposure event " + eventName + ", " + jSONObject, new Object[0]);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m6989oOooooOooo(RecyclerView recyclerView, ViewExposureData viewExposureData) {
        C6210OOo0OOo0 c6210OOo0OOo0 = this.f8348oOoOoOoO;
        try {
            InitConfig initConfig = c6210OOo0OOo0.getInitConfig();
            if (initConfig == null || !initConfig.isScrollObserveEnabled()) {
                this.f8348oOoOoOoO.f16562OoO0OOoO0O.warn("[ScrollExposure] observeScrollExposure failed isScrollExposureEnabled false.", new Object[0]);
            } else {
                ScrollObserveConfig scrollObserveConfig = (ScrollObserveConfig) viewExposureData.getConfig();
                recyclerView.addOnScrollListener(new w0(scrollObserveConfig != null ? scrollObserveConfig.getMinOffset() : 30, new oOooOoOooO(viewExposureData, recyclerView)));
            }
        } catch (Throwable th) {
            c6210OOo0OOo0.f16562OoO0OOoO0O.error(7, "Run task failed", th, new Object[0]);
        }
    }
}
