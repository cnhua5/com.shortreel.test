package com.bytedance.sdk.openadsdk.fxn.kg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.hm.sg;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.xdg;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.uhw;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class tw extends PAGNativeAd {
    protected int bh;
    protected xdg fxn;
    protected final Context gff;
    protected fxn hm;
    private boolean jq;
    protected final jz kg;
    protected int rb;

    /* renamed from: sg, reason: collision with root package name */
    protected String f20187sg;
    private boolean tw;

    public tw(@NonNull Context context, @NonNull jz jzVar, int i, boolean z) {
        this.kg = jzVar;
        this.gff = context;
        this.rb = i;
        this.bh = jzVar.xs();
        String strGff = qhf.gff(i);
        this.f20187sg = strGff;
        if (z) {
            this.hm = new fxn(context, jzVar, strGff);
            this.fxn = new xdg(context, this, jzVar, fxn(i), this.hm);
        }
    }

    private List<View> fxn(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        jz jzVar = this.kg;
        if (jzVar == null || jzVar.of() == null) {
            return null;
        }
        try {
            return this.kg.of().get(str);
        } catch (Throwable th) {
            dx.gff("TTNativeAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        jz jzVar = this.kg;
        if (jzVar != null) {
            return jzVar.of();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new hm(tw());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.jq) {
            return;
        }
        ax.fxn(this.kg, d, str, str2);
        this.jq = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null || list == null || list.size() <= 0) {
            return;
        }
        fxn(viewGroup, null, list, list2, view, new sg(pAGNativeAdInteractionListener));
    }

    public boolean sg() {
        jz jzVar = this.kg;
        return (jzVar == null || jzVar.lu() == 5 || rmu.hm().gff(this.bh) != 1) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    public fxn tw() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.tw) {
            return;
        }
        ax.fxn(this.kg, d);
        this.tw = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    private String fxn(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i != 2) {
            return "embeded_ad";
        }
        return "interaction";
    }

    public void fxn(String str) {
        this.f20187sg = str;
    }

    public void fxn(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final bh bhVar) {
        if (viewGroup == null || list2 == null || list2.size() <= 0) {
            return;
        }
        if (sg()) {
            list3 = fxn(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && bhVar != null && bhVar.kg()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.tw.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String strFxn = uhw.fxn();
                    TTDelegateActivity.fxn(tw.this.kg, strFxn, new sg.fxn() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.tw.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.hm.sg.fxn
                        public void fxn() {
                            bhVar.fxn();
                            jq.kg().bh(strFxn);
                            PAGMediaView pAGMediaViewFxn = tw.this.tw().fxn();
                            if (pAGMediaViewFxn != null) {
                                pAGMediaViewFxn.close();
                            }
                        }
                    });
                }
            });
        }
        this.fxn.fxn(viewGroup, list, list2, list4, bhVar);
        jz jzVar = this.kg;
        com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(viewGroup, this.kg, (jzVar == null || jzVar.qn() != 2) ? null : new rb.fxn(this.kg.bfa()));
    }
}
