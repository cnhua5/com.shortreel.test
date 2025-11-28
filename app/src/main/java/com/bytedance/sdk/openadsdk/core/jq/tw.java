package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public class tw extends com.bytedance.sdk.openadsdk.core.gff.fxn {
    public tw(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.jz jzVar, @NonNull String str, int i) {
        super(context, jzVar, str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003b  */
    @Override // com.bytedance.sdk.openadsdk.core.gff.kg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.openadsdk.core.model.mvp fxn(float r12, float r13, float r14, float r15, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.gff.gff.fxn> r16, long r17, long r19, android.view.View r21, java.lang.String r22, float r23, int r24, float r25, int r26, org.json.JSONObject r27, org.json.JSONObject r28) {
        /*
            r11 = this;
            int[] r0 = com.bytedance.sdk.openadsdk.utils.wc.fxn(r21)
            r1 = 1
            r2 = 0
            r3 = 2
            if (r0 == 0) goto L3b
            int r4 = r0.length
            if (r4 != r3) goto L3b
            r4 = r0[r2]
            r5 = r0[r1]
            int r6 = r11.ud
            if (r6 != 0) goto L3b
            android.content.Context r6 = r11.hm
            int r12 = com.bytedance.sdk.openadsdk.utils.wc.kg(r6, r12)
            int r12 = r12 + r4
            float r12 = (float) r12
            r6 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 - r6
            android.content.Context r7 = r11.hm
            int r13 = com.bytedance.sdk.openadsdk.utils.wc.kg(r7, r13)
            int r13 = r13 + r5
            float r13 = (float) r13
            float r13 = r13 - r6
            android.content.Context r7 = r11.hm
            int r7 = com.bytedance.sdk.openadsdk.utils.wc.kg(r7, r14)
            int r7 = r7 + r4
            float r4 = (float) r7
            float r4 = r4 - r6
            android.content.Context r7 = r11.hm
            int r7 = com.bytedance.sdk.openadsdk.utils.wc.kg(r7, r15)
            int r7 = r7 + r5
            float r5 = (float) r7
            float r5 = r5 - r6
            goto L3d
        L3b:
            r4 = r14
            r5 = r15
        L3d:
            com.bytedance.sdk.openadsdk.core.model.xdg r6 = r11.rb
            if (r6 == 0) goto L46
            long r7 = r6.rb
            long r9 = r6.bh
            goto L4a
        L46:
            r7 = r17
            r9 = r19
        L4a:
            r11.ud = r2
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r2 = new com.bytedance.sdk.openadsdk.core.model.mvp$fxn
            r2.<init>()
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r2.bh(r12)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.rb(r13)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.hm(r4)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.gff(r5)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.kg(r7)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r9)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r0)
            int[] r13 = com.bytedance.sdk.openadsdk.utils.wc.gff(r21)
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.kg(r13)
            int r13 = r11.ke
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.hm(r13)
            int r13 = r11.mve
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.rb(r13)
            int r13 = r11.zn
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.bh(r13)
            com.bytedance.sdk.openadsdk.core.jq r13 = com.bytedance.sdk.openadsdk.core.jq.kg()
            boolean r13 = r13.fxn()
            if (r13 == 0) goto L92
            goto L93
        L92:
            r1 = r3
        L93:
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.kg(r1)
            r13 = r16
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r13)
            r13 = r22
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r13)
            r13 = r23
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r13)
            r13 = r24
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.gff(r13)
            r13 = r25
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.kg(r13)
            r13 = r26
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r13)
            r13 = r27
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.fxn(r13)
            r13 = r28
            com.bytedance.sdk.openadsdk.core.model.mvp$fxn r12 = r12.kg(r13)
            com.bytedance.sdk.openadsdk.core.model.mvp r12 = r12.fxn()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jq.tw.fxn(float, float, float, float, android.util.SparseArray, long, long, android.view.View, java.lang.String, float, int, float, int, org.json.JSONObject, org.json.JSONObject):com.bytedance.sdk.openadsdk.core.model.mvp");
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.xdg xdgVar) {
        this.rb = xdgVar;
    }
}
