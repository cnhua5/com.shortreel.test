package com.bytedance.sdk.openadsdk.je;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.kg.fxn.fxn.fxn.hie;
import com.bytedance.sdk.component.kg.fxn.fxn.fxn.rb;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.tw;
import com.bytedance.sdk.component.kg.fxn.zu;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.tw;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.component.sg.fxn;
import com.bytedance.sdk.openadsdk.core.bx;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.je.fxn.gff;
import com.bytedance.sdk.openadsdk.multipro.hm.hm;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile kg fxn;
    private gff gff;
    private final Map<String, JSONObject> hm = new HashMap();
    private final com.bytedance.sdk.component.sg.fxn kg;

    /* renamed from: com.bytedance.sdk.openadsdk.je.kg$1 */
    public class AnonymousClass1 implements hie {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.component.kg.fxn.fxn.fxn.hie
        public ExecutorService fxn() {
            if (rlu.jt().oot()) {
                return yws.dgx();
            }
            return null;
        }

        @Override // com.bytedance.sdk.component.kg.fxn.fxn.fxn.hie
        public boolean kg() {
            return rlu.jt().oot();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.je.kg$2 */
    public class AnonymousClass2 implements rb {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.component.kg.fxn.fxn.fxn.rb
        public boolean fxn() {
            return com.bytedance.sdk.openadsdk.ums.fxn.fxn("net_http_protocol", 0) == 1;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.je.kg$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ ImageView fxn;
        final /* synthetic */ jz kg;

        public AnonymousClass3(ImageView imageView, jz jzVar) {
            imageView = imageView;
            jzVar = jzVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (imageView.getDrawable() != null) {
                Intent intent = new Intent();
                String strJe = jzVar.je();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(strJe));
                try {
                    com.bytedance.sdk.component.utils.kg.fxn(rmu.fxn(), intent, null);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.je.kg$4 */
    public class AnonymousClass4 implements xdg {
        final /* synthetic */ WeakReference fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.je.kg$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ View fxn;
            final /* synthetic */ Object kg;

            public AnonymousClass1(View view, Object obj) {
                view = view;
                obj = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                View view = view;
                if (view instanceof ImageView) {
                    ((ImageView) view).setImageDrawable(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                } else {
                    view.setBackground(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                }
            }
        }

        public AnonymousClass4(WeakReference weakReference) {
            weakReference = weakReference;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(dgx dgxVar) {
            View view;
            if (dgxVar == null) {
                return;
            }
            Object objKg = dgxVar.kg();
            if (!(objKg instanceof Bitmap) || (view = (View) weakReference.get()) == null) {
                return;
            }
            if (!yws.bh()) {
                view.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.je.kg.4.1
                    final /* synthetic */ View fxn;
                    final /* synthetic */ Object kg;

                    public AnonymousClass1(View view2, Object objKg2) {
                        view = view2;
                        obj = objKg2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        View view2 = view;
                        if (view2 instanceof ImageView) {
                            ((ImageView) view2).setImageDrawable(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                        } else {
                            view2.setBackground(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                        }
                    }
                });
            } else if (view2 instanceof ImageView) {
                ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objKg2));
            } else {
                view2.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objKg2));
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.je.kg$5 */
    public class AnonymousClass5 implements tw {
        final /* synthetic */ WeakReference fxn;

        public AnonymousClass5(WeakReference weakReference) {
            weakReference = weakReference;
        }

        @Override // com.bytedance.sdk.component.rb.tw
        public Bitmap fxn(Bitmap bitmap) {
            View view = (View) weakReference.get();
            if (view == null) {
                return null;
            }
            return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(view.getContext(), bitmap, 10);
        }
    }

    public class fxn implements com.bytedance.sdk.component.kg.fxn.tw {
        public fxn() {
        }

        @Override // com.bytedance.sdk.component.kg.fxn.tw
        public zu fxn(tw.fxn fxnVar) throws IOException {
            JSONObject jSONObjectFxn;
            mvp mvpVarFxn = fxnVar.fxn();
            if (mvpVarFxn.kg() != null && !mvpVarFxn.kg().hm().isEmpty()) {
                List<String> listHm = mvpVarFxn.kg().hm();
                StringBuilder sb = new StringBuilder();
                for (String str : listHm) {
                    sb.append("/");
                    sb.append(str);
                }
                String string = sb.toString();
                if (!TextUtils.isEmpty(string) && string.equals("/monitor/collect/c/session")) {
                    return fxnVar.fxn(mvpVarFxn);
                }
            }
            mvp.fxn fxnVarJq = mvpVarFxn.jq();
            String strKg = hm.kg("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!TextUtils.isEmpty(strKg) && (jSONObjectFxn = kg.this.fxn(strKg)) != null) {
                fxnVarJq.kg("transfer-param", jSONObjectFxn.optString(PglCryptUtils.KEY_MESSAGE));
                if (jSONObjectFxn.optInt("cypher") == 4) {
                    fxnVarJq.kg("cypher", "4");
                } else {
                    fxnVarJq.kg("cypher", "3");
                }
            }
            try {
                fxnVarJq.kg("x-pangle-target-idc", rlu.jt().vkm());
            } catch (Throwable unused) {
            }
            return fxnVar.fxn(fxnVarJq.kg());
        }
    }

    private kg(Context context) {
        int iFxn = fxn();
        fxn.C0164fxn c0164fxn = new fxn.C0164fxn();
        long j = iFxn;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.sg.fxn fxnVarFxn = c0164fxn.fxn(j, timeUnit).kg(j, timeUnit).gff(j, timeUnit).fxn(new fxn()).fxn(true).fxn();
        this.kg = fxnVarFxn;
        com.bytedance.sdk.component.kg.fxn.fxn.fxn.fxn.fxn(new hie() { // from class: com.bytedance.sdk.openadsdk.je.kg.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.component.kg.fxn.fxn.fxn.hie
            public ExecutorService fxn() {
                if (rlu.jt().oot()) {
                    return yws.dgx();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.kg.fxn.fxn.fxn.hie
            public boolean kg() {
                return rlu.jt().oot();
            }
        });
        com.bytedance.sdk.component.sg.fxn.fxn(new rb() { // from class: com.bytedance.sdk.openadsdk.je.kg.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.component.kg.fxn.fxn.fxn.rb
            public boolean fxn() {
                return com.bytedance.sdk.openadsdk.ums.fxn.fxn("net_http_protocol", 0) == 1;
            }
        });
        com.bytedance.sdk.component.kg.fxn.hm hmVarFxn = fxnVarFxn.bh().fxn();
        if (hmVarFxn != null) {
            hmVarFxn.fxn(32);
        }
    }

    public static kg kg() {
        if (fxn == null) {
            synchronized (kg.class) {
                try {
                    if (fxn == null) {
                        fxn = new kg(rmu.fxn());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    private void rb() {
        if (this.gff == null) {
            this.gff = new gff();
        }
    }

    public com.bytedance.sdk.component.sg.fxn gff() {
        return this.kg;
    }

    public gff hm() {
        rb();
        return this.gff;
    }

    public int fxn() {
        try {
            return com.bytedance.sdk.openadsdk.ums.fxn.fxn("net_time_out", 10000);
        } catch (Throwable unused) {
            return 10000;
        }
    }

    public JSONObject fxn(String str) throws JSONException {
        JSONObject jSONObject = this.hm.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ipv6", str);
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject2, new bx(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        this.hm.put(str, jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    public void fxn(String str, int i, int i2, ImageView imageView, jz jzVar) {
        com.bytedance.sdk.openadsdk.jq.hm.fxn(str).fxn(i).kg(i2).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(jzVar, str, imageView));
    }

    public void fxn(int i, ImageView imageView, jz jzVar) {
        if (jzVar == null || !TextUtils.isEmpty(jzVar.rmu())) {
            com.bytedance.sdk.openadsdk.jq.hm.fxn(jzVar.rmu()).fxn(i).kg(i).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(jzVar, jzVar.rmu(), imageView));
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.je.kg.3
                    final /* synthetic */ ImageView fxn;
                    final /* synthetic */ jz kg;

                    public AnonymousClass3(ImageView imageView2, jz jzVar2) {
                        imageView = imageView2;
                        jzVar = jzVar2;
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (imageView.getDrawable() != null) {
                            Intent intent = new Intent();
                            String strJe = jzVar.je();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(strJe));
                            try {
                                com.bytedance.sdk.component.utils.kg.fxn(rmu.fxn(), intent, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    public void fxn(je jeVar, ImageView imageView, jz jzVar) {
        if (jeVar == null || TextUtils.isEmpty(jeVar.fxn()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVar).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(jzVar, jeVar.fxn(), imageView));
    }

    public void fxn(je jeVar, ImageView imageView, jz jzVar, xdg xdgVar) {
        if (jeVar == null || TextUtils.isEmpty(jeVar.fxn()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVar).gff(1).fxn(com.bytedance.sdk.openadsdk.jq.gff.fxn(jzVar, jeVar.fxn(), imageView, xdgVar));
    }

    public void fxn(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.jq.hm.fxn(str).gff(2).fxn(new com.bytedance.sdk.component.rb.tw() { // from class: com.bytedance.sdk.openadsdk.je.kg.5
            final /* synthetic */ WeakReference fxn;

            public AnonymousClass5(WeakReference weakReference2) {
                weakReference = weakReference2;
            }

            @Override // com.bytedance.sdk.component.rb.tw
            public Bitmap fxn(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(view2.getContext(), bitmap, 10);
            }
        }).fxn(new xdg() { // from class: com.bytedance.sdk.openadsdk.je.kg.4
            final /* synthetic */ WeakReference fxn;

            /* renamed from: com.bytedance.sdk.openadsdk.je.kg$4$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ View fxn;
                final /* synthetic */ Object kg;

                public AnonymousClass1(View view2, Object objKg2) {
                    view = view2;
                    obj = objKg2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    View view2 = view;
                    if (view2 instanceof ImageView) {
                        ((ImageView) view2).setImageDrawable(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                    } else {
                        view2.setBackground(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                    }
                }
            }

            public AnonymousClass4(WeakReference weakReference2) {
                weakReference = weakReference2;
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(int i, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(dgx dgxVar) {
                View view2;
                if (dgxVar == null) {
                    return;
                }
                Object objKg2 = dgxVar.kg();
                if (!(objKg2 instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (!yws.bh()) {
                    view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.je.kg.4.1
                        final /* synthetic */ View fxn;
                        final /* synthetic */ Object kg;

                        public AnonymousClass1(View view22, Object objKg22) {
                            view = view22;
                            obj = objKg22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            View view22 = view;
                            if (view22 instanceof ImageView) {
                                ((ImageView) view22).setImageDrawable(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                            } else {
                                view22.setBackground(new BitmapDrawable(view.getResources(), (Bitmap) obj));
                            }
                        }
                    });
                } else if (view22 instanceof ImageView) {
                    ((ImageView) view22).setImageDrawable(new BitmapDrawable(view22.getResources(), (Bitmap) objKg22));
                } else {
                    view22.setBackground(new BitmapDrawable(view22.getResources(), (Bitmap) objKg22));
                }
            }
        });
    }
}
