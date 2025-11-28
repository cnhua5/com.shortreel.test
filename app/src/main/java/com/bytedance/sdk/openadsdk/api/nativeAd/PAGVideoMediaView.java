package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.gff.fxn;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.utils.hm;

/* loaded from: classes4.dex */
public class PAGVideoMediaView extends PAGMediaView implements fxn.InterfaceC0189fxn {
    private final com.bytedance.sdk.openadsdk.fxn.kg.fxn gff;
    private jz hm;
    private bh kg;

    /* renamed from: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView$1 */
    public class AnonymousClass1 implements PAGVideoAdListener {
        final /* synthetic */ PAGVideoAdListener fxn;

        public AnonymousClass1(PAGVideoAdListener pAGVideoAdListener) {
            pAGVideoAdListener = pAGVideoAdListener;
        }

        @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
        public void onVideoAdComplete() {
            PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
            if (pAGVideoAdListener != null) {
                pAGVideoAdListener.onVideoAdComplete();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
        public void onVideoAdPaused() {
            PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
            if (pAGVideoAdListener != null) {
                pAGVideoAdListener.onVideoAdPaused();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
        public void onVideoAdPlay() {
            PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
            if (pAGVideoAdListener != null) {
                pAGVideoAdListener.onVideoAdPlay();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
        public void onVideoError() {
            PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
            if (pAGVideoAdListener != null) {
                pAGVideoAdListener.onVideoError();
            }
        }
    }

    public PAGVideoMediaView(Context context, @Nullable View view, @Nullable com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar) {
        super(context);
        fxn(view);
        this.gff = fxnVar;
    }

    private void fxn(View view) {
        if (view instanceof bh) {
            bh bhVar = (bh) view;
            this.kg = bhVar;
            addView(bhVar, -1, -1);
        }
    }

    private boolean kg() {
        bh bhVar = this.kg;
        if (bhVar != null) {
            return bhVar.rlu();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        bh bhVar = this.kg;
        if (bhVar != null) {
            bhVar.xdg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.gff.fxn.InterfaceC0189fxn
    public long getVideoProgress() {
        bh bhVar = this.kg;
        if (bhVar == null || bhVar.getNativeVideoController() == null) {
            return 0L;
        }
        return this.kg.getNativeVideoController().bh();
    }

    public void handleInterruptVideo() {
        if (kg()) {
            return;
        }
        fxn();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hm.fxn(this, this.hm);
    }

    public void setMaterialMeta(jz jzVar) {
        this.hm = jzVar;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof fxn) {
            ((fxn) onClickListener).fxn((fxn.InterfaceC0189fxn) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.fxn.kg.fxn fxnVar = this.gff;
        if (fxnVar == null) {
            return;
        }
        fxnVar.fxn(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            final /* synthetic */ PAGVideoAdListener fxn;

            public AnonymousClass1(PAGVideoAdListener pAGVideoAdListener2) {
                pAGVideoAdListener = pAGVideoAdListener2;
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    private void fxn() {
        bh bhVar = this.kg;
        if (bhVar != null) {
            bhVar.ckl();
        }
    }
}
