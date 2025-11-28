package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class sg extends PAGBannerAd {
    private rb bh;
    private List<com.bytedance.sdk.openadsdk.core.hm.fxn> dgx;
    protected Context fxn;
    protected AdSlot gff;
    private final AtomicBoolean hie = new AtomicBoolean(false);
    private boolean hm;
    private int jq;
    protected jz kg;
    private boolean rb;

    /* renamed from: sg */
    private boolean f20117sg;
    private int tw;

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.sg$1 */
    public class AnonymousClass1 extends PAGBannerAdInteractionCallback {
        final /* synthetic */ PAGBannerAdInteractionCallback fxn;

        public AnonymousClass1(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
            pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
            if (pAGBannerAdInteractionCallback != null) {
                pAGBannerAdInteractionCallback.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
            if (pAGBannerAdInteractionCallback != null) {
                pAGBannerAdInteractionCallback.onAdDismissed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
        public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
            PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
            if (pAGBannerAdInteractionCallback != null) {
                pAGBannerAdInteractionCallback.onAdShowFailed(pAGErrorModel);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback;
            if (!sg.this.hie.compareAndSet(false, true) || (pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback) == null) {
                return;
            }
            pAGBannerAdInteractionCallback.onAdShowed();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.hm.sg$2 */
    public class AnonymousClass2 implements PAGBannerAdInteractionListener {
        final /* synthetic */ PAGBannerAdInteractionListener fxn;

        public AnonymousClass2(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
            pAGBannerAdInteractionListener = pAGBannerAdInteractionListener;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            PAGBannerAdInteractionListener pAGBannerAdInteractionListener = pAGBannerAdInteractionListener;
            if (pAGBannerAdInteractionListener != null) {
                pAGBannerAdInteractionListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            PAGBannerAdInteractionListener pAGBannerAdInteractionListener = pAGBannerAdInteractionListener;
            if (pAGBannerAdInteractionListener != null) {
                pAGBannerAdInteractionListener.onAdDismissed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            PAGBannerAdInteractionListener pAGBannerAdInteractionListener;
            if (!sg.this.hie.compareAndSet(false, true) || (pAGBannerAdInteractionListener = pAGBannerAdInteractionListener) == null) {
                return;
            }
            pAGBannerAdInteractionListener.onAdShowed();
        }
    }

    public interface fxn {
        void fxn();
    }

    public sg(Context context, jz jzVar, AdSlot adSlot) {
        this.tw = 0;
        this.jq = 0;
        this.fxn = context;
        this.kg = jzVar;
        this.gff = adSlot;
        this.tw = (int) adSlot.getExpressViewAcceptedWidth();
        this.jq = (int) this.gff.getExpressViewAcceptedHeight();
        fxn(this.kg);
        kg(jzVar);
    }

    private void kg(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm;
        if (jzVar == null || (fxnVarHm = jzVar.hm()) == null) {
            return;
        }
        this.dgx = new ArrayList();
        int size = fxnVarHm.hm().size();
        if (!this.f20117sg) {
            this.dgx.add(new com.bytedance.sdk.openadsdk.core.hm.fxn(this.fxn, jzVar, this.gff, this, false));
            return;
        }
        this.bh = new rb(fxnVarHm.sg(), this.fxn, this.tw, this.jq);
        for (int i = 0; i < size; i++) {
            this.gff.setExpressViewAccepted(((this.tw - wc.gff(this.fxn, fxnVarHm.sg().rb())) - wc.gff(this.fxn, fxnVarHm.sg().bh())) - (wc.gff(this.fxn, fxnVarHm.sg().sg()) * 2), this.jq);
            jz jzVar2 = fxnVarHm.hm().get(i);
            if (i != 0) {
                fxn(i, jzVar2);
            }
            com.bytedance.sdk.openadsdk.core.hm.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.hm.fxn(this.fxn, jzVar2, this.gff, this, true);
            fxnVar.fxn(i);
            this.dgx.add(fxnVar);
        }
        this.bh.fxn(this.dgx);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        try {
            List<com.bytedance.sdk.openadsdk.core.hm.fxn> list = this.dgx;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (this.f20117sg) {
                this.bh.fxn();
            } else {
                this.dgx.get(0).sg();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public PAGBannerSize getBannerSize() {
        return this.gff != null ? new PAGBannerSize(this.tw, this.jq) : new PAGBannerSize(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        try {
            List<com.bytedance.sdk.openadsdk.core.hm.fxn> list = this.dgx;
            if (list != null && !list.isEmpty()) {
                return this.f20117sg ? this.bh.kg() : this.dgx.get(0).fxn();
            }
        } catch (Throwable unused) {
        }
        return new View(this.fxn);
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
            dx.gff("PAGBannerAdImpl", th.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.rb) {
            return;
        }
        ax.fxn(this.kg, d, str, str2);
        this.rb = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        List<com.bytedance.sdk.openadsdk.core.hm.fxn> list = this.dgx;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.dgx.size(); i++) {
            this.dgx.get(i).fxn((PAGBannerAdInteractionCallback) new PAGBannerAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.core.hm.sg.1
                final /* synthetic */ PAGBannerAdInteractionCallback fxn;

                public AnonymousClass1(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2) {
                    pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback2;
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
                public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdShowFailed(pAGErrorModel);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2;
                    if (!sg.this.hie.compareAndSet(false, true) || (pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback) == null) {
                        return;
                    }
                    pAGBannerAdInteractionCallback2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        List<com.bytedance.sdk.openadsdk.core.hm.fxn> list = this.dgx;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.dgx.size(); i++) {
            this.dgx.get(i).fxn(new PAGBannerAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.sg.2
                final /* synthetic */ PAGBannerAdInteractionListener fxn;

                public AnonymousClass2(PAGBannerAdInteractionListener pAGBannerAdInteractionListener2) {
                    pAGBannerAdInteractionListener = pAGBannerAdInteractionListener2;
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2;
                    if (!sg.this.hie.compareAndSet(false, true) || (pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener) == null) {
                        return;
                    }
                    pAGBannerAdInteractionListener2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.hm) {
            return;
        }
        ax.fxn(this.kg, d);
        this.hm = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L1d
            com.bytedance.sdk.openadsdk.core.model.fxn r2 = r2.hm()
            if (r2 == 0) goto L1d
            boolean r0 = r2.hie()
            if (r0 == 0) goto L1a
            java.util.List r2 = r2.hm()
            int r2 = r2.size()
            r0 = 1
            if (r2 <= r0) goto L1a
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r1.f20117sg = r0
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.hm.sg.fxn(com.bytedance.sdk.openadsdk.core.model.jz):void");
    }

    public boolean fxn() {
        return this.f20117sg;
    }

    private void fxn(int i, jz jzVar) {
        if (i != 0) {
            if (!TextUtils.isEmpty(jzVar.ig())) {
                jzVar.zu("0");
            }
            Map<String, Object> mapOf = jzVar.of();
            if (mapOf == null || !mapOf.containsKey("price")) {
                return;
            }
            mapOf.put("price", "0");
        }
    }
}
