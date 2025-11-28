package com.bytedance.sdk.openadsdk.core.mvp;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh {
    final Set<Pair<View, FriendlyObstructionPurpose>> fxn = new HashSet();
    private sg kg;

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ WebView fxn;

        public AnonymousClass1(WebView webView) {
            webView = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.kg(webView);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$10 */
    public class AnonymousClass10 implements Runnable {
        final /* synthetic */ boolean fxn;

        public AnonymousClass10(boolean z) {
            z = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.kg(z);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ int fxn;

        public AnonymousClass2(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.kg(i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ View fxn;
        final /* synthetic */ jz gff;
        final /* synthetic */ Set kg;

        public AnonymousClass3(View view, Set set, jz jzVar) {
            view = view;
            set = set;
            jzVar = jzVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.fxn(view, (Set<hie>) set, jzVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.bh();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ float kg;

        public AnonymousClass5(boolean z, float f) {
            z = z;
            f = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.kg(z, f);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.sg();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$7 */
    public class AnonymousClass7 implements Runnable {
        public AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.tw();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ View fxn;
        final /* synthetic */ FriendlyObstructionPurpose kg;

        public AnonymousClass8(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
            view = view;
            friendlyObstructionPurpose = friendlyObstructionPurpose;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.kg(view, friendlyObstructionPurpose);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.bh$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ long fxn;
        final /* synthetic */ boolean kg;

        public AnonymousClass9(long j, boolean z) {
            j = j;
            z = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh.this.kg(j, z);
        }
    }

    private bh() {
        rb.fxn(rmu.fxn());
    }

    public void bh() {
        if (this.kg != null) {
            try {
                fxn((View) null, (FriendlyObstructionPurpose) null);
                this.kg.kg();
            } catch (Throwable unused) {
            }
        }
    }

    private Handler rb() {
        return com.bytedance.sdk.component.utils.jq.kg();
    }

    public void sg() {
        sg sgVar = this.kg;
        if (sgVar != null) {
            try {
                sgVar.hm();
            } catch (Throwable unused) {
            }
        }
    }

    public void tw() {
        sg sgVar = this.kg;
        if (sgVar != null) {
            try {
                sgVar.gff();
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void hm() {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            tw();
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.7
                public AnonymousClass7() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.tw();
                }
            });
        }
    }

    public void kg(WebView webView) {
        try {
            if (this.kg == null) {
                this.kg = tw.fxn(webView);
            }
        } catch (Throwable th) {
            dx.gff("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put(PglCryptUtils.KEY_MESSAGE, th.getMessage());
            rb.fxn(map);
        }
    }

    @UiThread
    public void gff() {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            sg();
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.6
                public AnonymousClass6() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.sg();
                }
            });
        }
    }

    public static bh fxn() {
        return new bh();
    }

    @UiThread
    public void fxn(WebView webView) {
        if (webView == null || this.kg != null) {
            return;
        }
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            kg(webView);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.1
                final /* synthetic */ WebView fxn;

                public AnonymousClass1(WebView webView2) {
                    webView = webView2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.kg(webView);
                }
            });
        }
    }

    @UiThread
    public void kg() {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            bh();
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.bh();
                }
            });
        }
    }

    public void kg(boolean z, float f) {
        if (this.kg != null) {
            try {
                fxn((View) null, (FriendlyObstructionPurpose) null);
                this.kg.fxn(z, f);
            } catch (Throwable unused) {
            }
        }
    }

    public void fxn(View view, jz jzVar) {
        if (this.kg != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = jzVar.tz();
        Set<hie> setKg = hmVarTz != null ? hmVarTz.kg() : null;
        if (view == null || setKg == null) {
            return;
        }
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            fxn(view, setKg, jzVar);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.3
                final /* synthetic */ View fxn;
                final /* synthetic */ jz gff;
                final /* synthetic */ Set kg;

                public AnonymousClass3(View view2, Set setKg2, jz jzVar2) {
                    view = view2;
                    set = setKg2;
                    jzVar = jzVar2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.fxn(view, (Set<hie>) set, jzVar);
                }
            });
        }
    }

    public void kg(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        sg sgVar = this.kg;
        try {
            if (sgVar == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.fxn.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                sgVar.fxn(view, friendlyObstructionPurpose);
            }
            if (this.fxn.size() > 0) {
                sgVar.fxn(this.fxn);
                this.fxn.clear();
            }
        } catch (Throwable unused) {
        }
    }

    public void fxn(View view, Set<hie> set, jz jzVar) {
        try {
            if (this.kg == null) {
                this.kg = tw.fxn(view, set);
                if (jzVar.ew()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, jzVar.rb(), "track_create", (JSONObject) null);
            }
        } catch (Throwable th) {
            dx.gff("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put(PglCryptUtils.KEY_MESSAGE, th.getMessage());
            rb.fxn(map);
        }
    }

    public void kg(long j, boolean z) {
        sg sgVar = this.kg;
        if (sgVar != null) {
            try {
                sgVar.fxn(j / 1000.0f, z);
            } catch (Throwable unused) {
            }
        }
    }

    public void kg(boolean z) {
        sg sgVar = this.kg;
        if (sgVar != null) {
            try {
                sgVar.fxn(z);
            } catch (Throwable unused) {
            }
        }
    }

    public void kg(int i) {
        sg sgVar = this.kg;
        if (sgVar != null) {
            try {
                sgVar.kg(i);
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void fxn(boolean z, float f) {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            kg(z, f);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.5
                final /* synthetic */ boolean fxn;
                final /* synthetic */ float kg;

                public AnonymousClass5(boolean z2, float f2) {
                    z = z2;
                    f = f2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.kg(z, f);
                }
            });
        }
    }

    @UiThread
    public void fxn(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            kg(view, friendlyObstructionPurpose);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.8
                final /* synthetic */ View fxn;
                final /* synthetic */ FriendlyObstructionPurpose kg;

                public AnonymousClass8(View view2, FriendlyObstructionPurpose friendlyObstructionPurpose2) {
                    view = view2;
                    friendlyObstructionPurpose = friendlyObstructionPurpose2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.kg(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    @UiThread
    public void fxn(long j, boolean z) {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            kg(j, z);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.9
                final /* synthetic */ long fxn;
                final /* synthetic */ boolean kg;

                public AnonymousClass9(long j2, boolean z2) {
                    j = j2;
                    z = z2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.kg(j, z);
                }
            });
        }
    }

    @UiThread
    public void fxn(boolean z) {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            kg(z);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.10
                final /* synthetic */ boolean fxn;

                public AnonymousClass10(boolean z2) {
                    z = z2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.kg(z);
                }
            });
        }
    }

    @UiThread
    public void fxn(int i) {
        if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
            kg(i);
        } else {
            rb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.bh.2
                final /* synthetic */ int fxn;

                public AnonymousClass2(int i2) {
                    i = i2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    bh.this.kg(i);
                }
            });
        }
    }
}
