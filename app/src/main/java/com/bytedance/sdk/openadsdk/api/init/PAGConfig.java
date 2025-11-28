package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bytedance.sdk.component.sg.gff.gff;
import com.bytedance.sdk.component.utils.ckl;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.ci;
import com.bytedance.sdk.openadsdk.utils.qhf;

/* loaded from: classes4.dex */
public final class PAGConfig implements InitConfig {
    private static String hie;
    private String dgx;
    private String fxn;
    private int gff;
    private String jq;
    private boolean kg;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20059sg;
    private String tw;
    private int hm = -1;
    private int rb = -1;
    private int bh = 0;

    public static class Builder {
        private String fxn;
        private int gff;
        private String hie;
        private String jq;
        private boolean kg;
        private String[] tw;
        private int hm = -1;
        private int rb = -1;
        private int bh = 0;

        /* renamed from: sg, reason: collision with root package name */
        private boolean f20060sg = false;
        private String dgx = "";

        public Builder appIcon(int i) {
            this.gff = i;
            return this;
        }

        public Builder appId(String str) {
            this.fxn = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.kg(this.fxn);
            pAGConfig.fxn(this.gff);
            pAGConfig.hm(this.bh);
            pAGConfig.kg(this.f20060sg);
            pAGConfig.kg(this.hm);
            pAGConfig.gff(this.rb);
            pAGConfig.fxn(this.kg);
            pAGConfig.gff(this.jq);
            pAGConfig.fxn(this.hie);
            pAGConfig.hm(this.dgx);
            return pAGConfig;
        }

        public Builder debugLog(boolean z) {
            this.kg = z;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.tw = strArr;
            return this;
        }

        public Builder setAdxId(String str) {
            this.dgx = str;
            return this;
        }

        public Builder setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
            this.hm = i;
            return this;
        }

        public Builder setPAConsent(@PAGConstant.PAGPAConsentType int i) {
            if (i == 0 || i == 1) {
                this.rb = i;
                return this;
            }
            this.rb = -2;
            return this;
        }

        public Builder setPackageName(String str) {
            this.jq = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.hie = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.f20060sg = z;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.bh = i;
            return this;
        }

        public Builder useTextureView(boolean z) {
            return this;
        }
    }

    public static void debugLog(boolean z) {
        if (ci.fxn() != null) {
            if (z) {
                ci.fxn().gff(1);
                ci.fxn().fxn();
                return;
            }
            ci.fxn().gff(0);
            gff.fxn(gff.fxn.OFF);
            ckl.gff();
            com.bykv.vk.openvk.fxn.fxn.fxn.sg.gff.kg();
            dx.kg();
        }
    }

    public static int getGDPRConsent() {
        if (!qhf.jq("getGdpr")) {
            return -1;
        }
        int iKg = ci.fxn().kg();
        if (iKg == 1) {
            return 0;
        }
        if (iKg == 0) {
            return 1;
        }
        return iKg;
    }

    public static int getPAConsent() {
        if (qhf.jq("getPAConsent")) {
            return ci.fxn().rb();
        }
        return -1;
    }

    public static void setAppIconId(int i) {
        if (ci.fxn() != null) {
            ci.fxn().hm(i);
        }
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
        qhf.jq("setGdpr");
        if (i < -1 || i > 1) {
            i = -1;
        }
        ci.fxn().kg(i);
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i) {
        if (qhf.jq("setPAConsent")) {
            if (i == 1 || i == 0) {
                ci.fxn().rb(i);
            } else {
                ci.fxn().rb(-2);
            }
        }
    }

    public static void setPackageName(String str) {
        hie = str;
    }

    public static void setUserData(String str) {
        if (ci.fxn() != null) {
            ci.fxn().kg(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAdxId() {
        return this.dgx;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.gff;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.jq;
    }

    public boolean getDebugLog() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getPA() {
        return this.rb;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        return TextUtils.isEmpty(this.tw) ? hie : this.tw;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.bh;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.f20059sg;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(int i) {
        this.rb = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm(int i) {
        this.bh = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(String str) {
        this.jq = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(String str) {
        this.tw = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm(String str) {
        this.dgx = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(String str) {
        this.fxn = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(boolean z) {
        this.kg = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.hm = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(int i) {
        this.gff = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(boolean z) {
        this.f20059sg = z;
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn(z);
    }
}
