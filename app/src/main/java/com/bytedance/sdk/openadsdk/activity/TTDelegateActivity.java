package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ckl;
import com.bytedance.sdk.openadsdk.core.ggo;
import com.bytedance.sdk.openadsdk.core.hm.sg;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.core.zu;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class TTDelegateActivity extends TTBaseActivity {
    private static final Map<String, sg.fxn> hm = Collections.synchronizedMap(new HashMap());
    jz fxn = null;
    private ggo gff;
    private Intent kg;

    private void hm() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void rb() {
        String strYup;
        String strFxn;
        String stringExtra;
        int intExtra = this.kg.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                strYup = this.kg.getStringExtra("ext_info");
                strFxn = this.kg.getStringExtra("filter_words");
                stringExtra = this.kg.getStringExtra("creative_info");
            } else {
                if (this.fxn == null) {
                    this.fxn = zn.fxn().fxn(zn.fxn(this.kg));
                }
                jz jzVar = this.fxn;
                if (jzVar == null) {
                    finish();
                    return;
                } else {
                    strYup = jzVar.yup();
                    strFxn = com.bytedance.sdk.openadsdk.tool.fxn.fxn(this.fxn.au());
                    stringExtra = "";
                }
            }
            fxn(strYup, strFxn, this.kg.getStringExtra("closed_listener_key"), stringExtra, this.fxn);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!zu.rb()) {
            finish();
            return;
        }
        hm();
        this.kg = getIntent();
        if (rmu.fxn() == null) {
            rmu.kg(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ggo ggoVar = this.gff;
        if (ggoVar != null) {
            ggoVar.kg();
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (rmu.fxn() == null) {
            rmu.kg(this);
        }
        setIntent(intent);
        this.kg = intent;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        ggo ggoVar = this.gff;
        if ((ggoVar == null || ((com.bytedance.sdk.openadsdk.gff.gff) ggoVar).fxn == null || !((com.bytedance.sdk.openadsdk.gff.gff) ggoVar).fxn.isShowing()) && this.kg != null) {
            rb();
        }
    }

    public static void fxn(jz jzVar, String str, sg.fxn fxnVar) {
        if (jzVar == null) {
            return;
        }
        Intent intent = new Intent(rmu.fxn(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("closed_listener_key", str);
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            intent.putExtra("ext_info", jzVar.yup());
            intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.fxn.fxn(jzVar.au()));
            intent.putExtra("creative_info", jzVar.jf().toString());
        } else {
            intent.putExtra("meta_index", zn.fxn().fxn(jzVar));
        }
        if (fxnVar != null) {
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                com.bytedance.sdk.openadsdk.core.jq.kg().fxn(str, fxnVar);
            } else {
                hm.put(str, fxnVar);
            }
        }
        com.bytedance.sdk.component.utils.kg.fxn(rmu.fxn(), intent, null);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity$1 */
    public class AnonymousClass1 implements ggo.fxn {
        final /* synthetic */ String fxn;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.ggo.fxn
        public void fxn(int i, String str) {
            sg.fxn fxnVarRb;
            if (TTDelegateActivity.hm != null && TTDelegateActivity.hm.size() > 0 && !TextUtils.isEmpty(str) && !com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                sg.fxn fxnVar = (sg.fxn) TTDelegateActivity.hm.get(str);
                if (fxnVar != null) {
                    fxnVar.fxn();
                }
            } else if (!TextUtils.isEmpty(str) && (fxnVarRb = com.bytedance.sdk.openadsdk.core.jq.kg().rb(str)) != null) {
                fxnVarRb.fxn();
                com.bytedance.sdk.openadsdk.core.jq.kg().bh(str);
            }
            TTDelegateActivity.this.fxn(str);
            TTDelegateActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.core.ggo.fxn
        public void fxn() {
            if (!((com.bytedance.sdk.openadsdk.gff.gff) TTDelegateActivity.this.gff).gff()) {
                TTDelegateActivity.this.fxn(str);
                TTDelegateActivity.this.finish();
            }
            ((com.bytedance.sdk.openadsdk.gff.gff) TTDelegateActivity.this.gff).fxn(false);
        }
    }

    public static void fxn(jz jzVar, String str) {
        fxn(jzVar, str, null);
    }

    private void fxn(String str, String str2, String str3, String str4, jz jzVar) {
        TTDelegateActivity tTDelegateActivity;
        if (str2 == null || str == null || this.gff != null) {
            tTDelegateActivity = this;
        } else {
            tTDelegateActivity = this;
            com.bytedance.sdk.openadsdk.gff.gff gffVar = new com.bytedance.sdk.openadsdk.gff.gff(tTDelegateActivity, str, com.bytedance.sdk.openadsdk.tool.fxn.fxn(str2), str4, jzVar);
            tTDelegateActivity.gff = gffVar;
            gffVar.fxn(str3);
            tTDelegateActivity.gff.fxn(new ggo.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                final /* synthetic */ String fxn;

                public AnonymousClass1(String str32) {
                    str = str32;
                }

                @Override // com.bytedance.sdk.openadsdk.core.ggo.fxn
                public void fxn(int i, String str5) {
                    sg.fxn fxnVarRb;
                    if (TTDelegateActivity.hm != null && TTDelegateActivity.hm.size() > 0 && !TextUtils.isEmpty(str) && !com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                        sg.fxn fxnVar = (sg.fxn) TTDelegateActivity.hm.get(str);
                        if (fxnVar != null) {
                            fxnVar.fxn();
                        }
                    } else if (!TextUtils.isEmpty(str) && (fxnVarRb = com.bytedance.sdk.openadsdk.core.jq.kg().rb(str)) != null) {
                        fxnVarRb.fxn();
                        com.bytedance.sdk.openadsdk.core.jq.kg().bh(str);
                    }
                    TTDelegateActivity.this.fxn(str);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.ggo.fxn
                public void fxn() {
                    if (!((com.bytedance.sdk.openadsdk.gff.gff) TTDelegateActivity.this.gff).gff()) {
                        TTDelegateActivity.this.fxn(str);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.gff.gff) TTDelegateActivity.this.gff).fxn(false);
                }
            });
        }
        ggo ggoVar = tTDelegateActivity.gff;
        if (ggoVar != null) {
            ggoVar.fxn();
        }
    }

    public void fxn(String str) {
        Map<String, sg.fxn> map = hm;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (ckl.hm()) {
            map.size();
        }
    }
}
