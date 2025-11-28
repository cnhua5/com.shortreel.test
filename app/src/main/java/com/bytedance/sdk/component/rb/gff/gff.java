package com.bytedance.sdk.component.rb.gff;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.hie;
import com.bytedance.sdk.component.rb.jq;
import com.bytedance.sdk.component.rb.tw;
import com.bytedance.sdk.component.rb.ud;
import com.bytedance.sdk.component.rb.ums;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.component.rb.zu;
import com.thinkup.expressad.foundation.o0.on;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes3.dex */
public class gff implements jq {
    private boolean ax;
    private ImageView.ScaleType bh;
    private com.bytedance.sdk.component.rb.gff.fxn bx;
    private zu ci;
    private boolean ckl;
    private int dgx;
    private boolean dx;
    Future<?> fxn;
    private String gff;
    private ExecutorService ggo;
    private tw hie;
    private String hm;
    private int iwp;
    private Queue<com.bytedance.sdk.component.rb.rb.jq> je;
    private int jq;
    private bh jz;
    private int ke;
    private String kg;
    private int mve;
    private WeakReference<ImageView> mvp;
    private xdg rb;
    private volatile boolean rlu;
    private int rmu;

    /* renamed from: sg */
    private Bitmap.Config f20021sg;
    private int tw;
    private final Handler ud;
    private com.bytedance.sdk.component.rb.kg uhw;
    private com.bytedance.sdk.component.rb.sg ums;
    private ud xdg;
    private boolean zn;
    private boolean zu;

    /* renamed from: com.bytedance.sdk.component.rb.gff.gff$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.rb.rb.jq jqVar;
            while (!gff.this.rlu && (jqVar = (com.bytedance.sdk.component.rb.rb.jq) gff.this.je.poll()) != null) {
                try {
                    if (gff.this.xdg != null) {
                        gff.this.xdg.fxn(jqVar.fxn(), gff.this);
                    }
                    jqVar.fxn(gff.this);
                    if (gff.this.xdg != null) {
                        gff.this.xdg.kg(jqVar.fxn(), gff.this);
                    }
                } catch (Throwable th) {
                    gff.this.fxn(2000, th.getMessage(), th);
                    if (gff.this.xdg != null) {
                        gff.this.xdg.kg(on.mo, gff.this);
                        return;
                    }
                    return;
                }
            }
            if (gff.this.rlu) {
                gff.this.fxn(1003, "canceled", null);
            }
        }
    }

    public class fxn implements xdg {
        private xdg kg;

        /* renamed from: com.bytedance.sdk.component.rb.gff.gff$fxn$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ ImageView fxn;
            final /* synthetic */ Bitmap kg;

            public AnonymousClass1(ImageView imageView, Bitmap bitmap) {
                imageView = imageView;
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                imageView.setImageBitmap(bitmap);
            }
        }

        /* renamed from: com.bytedance.sdk.component.rb.gff.gff$fxn$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ dgx fxn;

            public AnonymousClass2(dgx dgxVar) {
                dgxVar = dgxVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (fxn.this.kg != null) {
                    fxn.this.kg.fxn(dgxVar);
                }
            }
        }

        /* renamed from: com.bytedance.sdk.component.rb.gff.gff$fxn$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ int fxn;
            final /* synthetic */ Throwable gff;
            final /* synthetic */ String kg;

            public AnonymousClass3(int i, String str, Throwable th) {
                i = i;
                str = str;
                th = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (fxn.this.kg != null) {
                    fxn.this.kg.fxn(i, str, th);
                }
            }
        }

        public fxn(xdg xdgVar) {
            this.kg = xdgVar;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(dgx dgxVar) {
            Bitmap bitmapFxn;
            ImageView imageView = (ImageView) gff.this.mvp.get();
            if (imageView != null && gff.this.dgx != 3 && fxn(imageView) && (dgxVar.kg() instanceof Bitmap)) {
                gff.this.ud.post(new Runnable() { // from class: com.bytedance.sdk.component.rb.gff.gff.fxn.1
                    final /* synthetic */ ImageView fxn;
                    final /* synthetic */ Bitmap kg;

                    public AnonymousClass1(ImageView imageView2, Bitmap bitmap) {
                        imageView = imageView2;
                        bitmap = bitmap;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (gff.this.hie != null && (dgxVar.kg() instanceof Bitmap) && (bitmapFxn = gff.this.hie.fxn((Bitmap) dgxVar.kg())) != null) {
                    dgxVar.fxn(bitmapFxn);
                }
            } catch (Throwable unused) {
            }
            if (gff.this.rmu == 5) {
                gff.this.ud.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.rb.gff.gff.fxn.2
                    final /* synthetic */ dgx fxn;

                    public AnonymousClass2(dgx dgxVar2) {
                        dgxVar = dgxVar2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (fxn.this.kg != null) {
                            fxn.this.kg.fxn(dgxVar);
                        }
                    }
                });
                return;
            }
            xdg xdgVar = this.kg;
            if (xdgVar != null) {
                xdgVar.fxn(dgxVar2);
            }
        }

        private boolean fxn(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(gff.this.gff)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, Throwable th) {
            if (gff.this.rmu == 5) {
                gff.this.ud.post(new Runnable() { // from class: com.bytedance.sdk.component.rb.gff.gff.fxn.3
                    final /* synthetic */ int fxn;
                    final /* synthetic */ Throwable gff;
                    final /* synthetic */ String kg;

                    public AnonymousClass3(int i2, String str2, Throwable th2) {
                        i = i2;
                        str = str2;
                        th = th2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (fxn.this.kg != null) {
                            fxn.this.kg.fxn(i, str, th);
                        }
                    }
                });
                return;
            }
            xdg xdgVar = this.kg;
            if (xdgVar != null) {
                xdgVar.fxn(i2, str2, th2);
            }
        }
    }

    public static class kg implements hie {
        private Bitmap.Config bh;
        private com.bytedance.sdk.component.rb.kg ckl;
        private ud dgx;
        private boolean dx;
        private xdg fxn;
        private String gff;
        private String hm;
        private boolean iwp;
        private int je;
        private zu jz;
        private ImageView kg;
        private boolean mvp;
        private ImageView.ScaleType rb;
        private boolean rlu;
        private tw rmu;

        /* renamed from: sg */
        private int f20022sg;
        private int tw;
        private int ud;
        private ExecutorService ums;
        private bh xdg;
        private String zu;
        private int jq = 1;
        private int hie = 5;

        public kg(bh bhVar) {
            this.xdg = bhVar;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(String str) {
            this.gff = str;
            return this;
        }

        public hie gff(String str) {
            this.hm = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie hm(int i) {
            this.je = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie kg(int i) {
            this.tw = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie rb(int i) {
            this.ud = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(ImageView.ScaleType scaleType) {
            this.rb = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie gff(int i) {
            this.jq = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie kg(String str) {
            this.zu = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(Bitmap.Config config) {
            this.bh = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(int i) {
            this.f20022sg = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(ud udVar) {
            this.dgx = udVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(boolean z) {
            this.rlu = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public jq fxn(xdg xdgVar, int i) {
            this.hie = i;
            return fxn(xdgVar);
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public jq fxn(xdg xdgVar) {
            this.fxn = xdgVar;
            return new gff(this).jz();
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public jq fxn(ImageView imageView) {
            this.kg = imageView;
            return new gff(this).jz();
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public hie fxn(tw twVar) {
            this.rmu = twVar;
            return this;
        }
    }

    public /* synthetic */ gff(kg kgVar, AnonymousClass1 anonymousClass1) {
        this(kgVar);
    }

    public jq jz() {
        try {
            if (this.jz == null) {
                xdg xdgVar = this.rb;
                if (xdgVar != null) {
                    xdgVar.fxn(1005, "not init !", null);
                    return this;
                }
            } else {
                String strFxn = fxn();
                if (TextUtils.isEmpty(strFxn)) {
                    xdg xdgVar2 = this.rb;
                    if (xdgVar2 != null) {
                        xdgVar2.fxn(2000, "url is empty", null);
                        return this;
                    }
                } else {
                    ums umsVarRb = this.jz.rb();
                    if (!strFxn.startsWith("http://") && !strFxn.startsWith("https://") && umsVarRb != null) {
                        umsVarRb.fxn(1006, "url is not validate ".concat(strFxn));
                    }
                    ExecutorService executorServiceSg = this.ggo == null ? this.jz.sg() : null;
                    AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.bytedance.sdk.component.rb.gff.gff.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.rb.rb.jq jqVar;
                            while (!gff.this.rlu && (jqVar = (com.bytedance.sdk.component.rb.rb.jq) gff.this.je.poll()) != null) {
                                try {
                                    if (gff.this.xdg != null) {
                                        gff.this.xdg.fxn(jqVar.fxn(), gff.this);
                                    }
                                    jqVar.fxn(gff.this);
                                    if (gff.this.xdg != null) {
                                        gff.this.xdg.kg(jqVar.fxn(), gff.this);
                                    }
                                } catch (Throwable th) {
                                    gff.this.fxn(2000, th.getMessage(), th);
                                    if (gff.this.xdg != null) {
                                        gff.this.xdg.kg(on.mo, gff.this);
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (gff.this.rlu) {
                                gff.this.fxn(1003, "canceled", null);
                            }
                        }
                    };
                    if (this.ax) {
                        anonymousClass1.run();
                        return this;
                    }
                    ExecutorService executorService = this.ggo;
                    if (executorService != null) {
                        this.fxn = executorService.submit(anonymousClass1);
                        return this;
                    }
                    if (executorServiceSg != null) {
                        this.fxn = executorServiceSg.submit(anonymousClass1);
                    }
                }
            }
            return this;
        } catch (Exception e) {
            Log.e("ImageRequest", e.getMessage());
            return this;
        }
    }

    public boolean ckl() {
        return this.dx;
    }

    public Bitmap.Config dgx() {
        return this.f20021sg;
    }

    public boolean dx() {
        return this.zn;
    }

    public String iwp() {
        return hie() + mvp();
    }

    public bh je() {
        return this.jz;
    }

    public int mvp() {
        return this.dgx;
    }

    public boolean rlu() {
        return this.zu;
    }

    public int rmu() {
        return this.iwp;
    }

    public com.bytedance.sdk.component.rb.kg ud() {
        return this.uhw;
    }

    public zu ums() {
        return this.ci;
    }

    public com.bytedance.sdk.component.rb.sg xdg() {
        return this.ums;
    }

    public boolean zu() {
        return this.ckl;
    }

    private gff(kg kgVar) {
        this.je = new LinkedBlockingQueue();
        this.ud = new Handler(Looper.getMainLooper());
        this.dx = true;
        this.kg = kgVar.hm;
        this.rb = new fxn(kgVar.fxn);
        this.mvp = new WeakReference<>(kgVar.kg);
        this.bh = kgVar.rb;
        this.f20021sg = kgVar.bh;
        this.tw = kgVar.f20022sg;
        this.jq = kgVar.tw;
        this.dgx = kgVar.jq;
        this.rmu = kgVar.hie;
        this.xdg = kgVar.dgx;
        this.uhw = fxn(kgVar);
        if (!TextUtils.isEmpty(kgVar.gff)) {
            kg(kgVar.gff);
            fxn(kgVar.gff);
        }
        this.zu = kgVar.mvp;
        this.ckl = kgVar.rlu;
        this.jz = kgVar.xdg;
        this.hie = kgVar.rmu;
        this.mve = kgVar.ud;
        this.ke = kgVar.je;
        this.ggo = kgVar.ums;
        this.zn = kgVar.dx;
        this.ax = kgVar.iwp;
        this.ci = kgVar.jz;
        this.je.add(new com.bytedance.sdk.component.rb.rb.gff());
    }

    public int bh() {
        return this.ke;
    }

    @Override // com.bytedance.sdk.component.rb.jq
    public int gff() {
        return this.jq;
    }

    public String hie() {
        return this.gff;
    }

    @Override // com.bytedance.sdk.component.rb.jq
    public ImageView.ScaleType hm() {
        return this.bh;
    }

    public String jq() {
        return this.hm;
    }

    public void kg(String str) {
        WeakReference<ImageView> weakReference = this.mvp;
        if (weakReference != null && weakReference.get() != null) {
            this.mvp.get().setTag(1094453505, str);
        }
        this.gff = str;
    }

    @Override // com.bytedance.sdk.component.rb.jq
    public Bitmap.Config rb() {
        return this.f20021sg;
    }

    public int sg() {
        return this.mve;
    }

    public xdg tw() {
        return this.rb;
    }

    private com.bytedance.sdk.component.rb.kg fxn(kg kgVar) {
        if (kgVar.ckl != null) {
            return kgVar.ckl;
        }
        if (!TextUtils.isEmpty(kgVar.zu)) {
            return com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn(new File(kgVar.zu));
        }
        return com.bytedance.sdk.component.rb.gff.fxn.fxn.hie();
    }

    @Override // com.bytedance.sdk.component.rb.jq
    public int kg() {
        return this.tw;
    }

    @Override // com.bytedance.sdk.component.rb.jq
    public String fxn() {
        return this.kg;
    }

    public void fxn(String str) {
        this.hm = str;
    }

    public void fxn(boolean z) {
        this.dx = z;
    }

    public void fxn(com.bytedance.sdk.component.rb.sg sgVar) {
        this.ums = sgVar;
    }

    public void fxn(int i) {
        this.iwp = i;
    }

    public void fxn(com.bytedance.sdk.component.rb.gff.fxn fxnVar) {
        this.bx = fxnVar;
    }

    public boolean fxn(com.bytedance.sdk.component.rb.rb.jq jqVar) {
        if (this.rlu) {
            return false;
        }
        return this.je.add(jqVar);
    }

    public void fxn(int i, String str, Throwable th) {
        new com.bytedance.sdk.component.rb.rb.tw(i, str, th).fxn(this);
        this.je.clear();
    }
}
