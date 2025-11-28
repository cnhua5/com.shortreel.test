package com.bytedance.sdk.component.rb.hm.gff;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes3.dex */
public class gff implements jq {
    private ImageView.ScaleType bh;
    private int bx;
    private boolean ckl;
    private int dgx;
    private com.bytedance.sdk.component.rb.sg dx;
    Future<?> fxn;
    private String gff;
    private byte[] ggo;
    private tw hie;
    private String hm;
    private bh iwp;
    private final Handler je;
    private int jq;
    private com.bytedance.sdk.component.rb.kg jz;
    private ExecutorService ke;
    private String kg;
    private boolean mve;
    private WeakReference<ImageView> mvp;
    private xdg rb;
    private volatile boolean rlu;
    private int rmu;

    /* renamed from: sg */
    private Bitmap.Config f20029sg;
    private int tw;
    private boolean ud;
    private int uhw;
    private int ums;
    private ud xdg;
    private zu zn;
    private boolean zu;

    /* renamed from: com.bytedance.sdk.component.rb.hm.gff.gff$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gff gffVar = gff.this;
            com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar = new com.bytedance.sdk.component.rb.hm.gff.fxn(gffVar, gffVar.xdg);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.kg());
                arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.rb());
                arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.fxn());
                arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.gff());
                arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.hm());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (gff.this.rlu) {
                        fxnVar.fxn(1003, "canceled", null);
                        return;
                    }
                    com.bytedance.sdk.component.rb.hm.kg.bh bhVar = (com.bytedance.sdk.component.rb.hm.kg.bh) arrayList.get(i);
                    if (gff.this.xdg != null && bhVar != null && !"data_intercept".equals(bhVar.fxn())) {
                        gff.this.xdg.fxn(bhVar.fxn(), gff.this);
                    }
                    gff gffVar2 = gff.this;
                    boolean zFxn = bhVar.fxn(gffVar2, gffVar2.xdg, fxnVar);
                    if (gff.this.xdg != null && !"data_intercept".equals(bhVar.fxn())) {
                        gff.this.xdg.kg(bhVar.fxn(), gff.this);
                    }
                    if (!zFxn) {
                        return;
                    }
                }
            } catch (Throwable th) {
                fxnVar.fxn(2000, th.getMessage(), th);
            }
        }
    }

    public class fxn implements xdg {
        private xdg kg;

        /* renamed from: com.bytedance.sdk.component.rb.hm.gff.gff$fxn$1 */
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

        /* renamed from: com.bytedance.sdk.component.rb.hm.gff.gff$fxn$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ Drawable fxn;
            final /* synthetic */ ImageView kg;

            public AnonymousClass2(Drawable drawable, ImageView imageView) {
                drawable = drawable;
                imageView = imageView;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawable = drawable;
                    if (C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
                        C1419oOooooOooo.m3993oOooOoOooO(drawable).start();
                    }
                }
                imageView.setImageDrawable(drawable);
            }
        }

        /* renamed from: com.bytedance.sdk.component.rb.hm.gff.gff$fxn$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ dgx fxn;

            public AnonymousClass3(dgx dgxVar) {
                dgxVar = dgxVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (fxn.this.kg != null) {
                    fxn.this.kg.fxn(dgxVar);
                }
            }
        }

        /* renamed from: com.bytedance.sdk.component.rb.hm.gff.gff$fxn$4 */
        public class AnonymousClass4 implements Runnable {
            final /* synthetic */ int fxn;
            final /* synthetic */ Throwable gff;
            final /* synthetic */ String kg;

            public AnonymousClass4(int i, String str, Throwable th) {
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
            if (imageView != null && gff.this.dgx != 3 && fxn(imageView)) {
                Object objKg = dgxVar.kg();
                if (objKg instanceof Bitmap) {
                    gff.this.je.post(new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.gff.gff.fxn.1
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
                } else if (objKg instanceof Drawable) {
                    gff.this.je.post(new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.gff.gff.fxn.2
                        final /* synthetic */ Drawable fxn;
                        final /* synthetic */ ImageView kg;

                        public AnonymousClass2(Drawable drawable, ImageView imageView2) {
                            drawable = drawable;
                            imageView = imageView2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Drawable drawable = drawable;
                                if (C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
                                    C1419oOooooOooo.m3993oOooOoOooO(drawable).start();
                                }
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            }
            try {
                if (gff.this.hie != null && (dgxVar.kg() instanceof Bitmap) && (bitmapFxn = gff.this.hie.fxn((Bitmap) dgxVar.kg())) != null) {
                    dgxVar.fxn(bitmapFxn);
                }
            } catch (Throwable unused) {
            }
            if (gff.this.rmu == 5) {
                gff.this.je.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.gff.gff.fxn.3
                    final /* synthetic */ dgx fxn;

                    public AnonymousClass3(dgx dgxVar2) {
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
                gff.this.je.post(new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.gff.gff.fxn.4
                    final /* synthetic */ int fxn;
                    final /* synthetic */ Throwable gff;
                    final /* synthetic */ String kg;

                    public AnonymousClass4(int i2, String str2, Throwable th2) {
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
        private ExecutorService dx;
        private xdg fxn;
        private String gff;
        private String hm;
        private zu iwp;
        private int je;
        private ImageView kg;
        private boolean mvp;
        private ImageView.ScaleType rb;
        private boolean rlu;
        private tw rmu;

        /* renamed from: sg */
        private int f20030sg;
        private int tw;
        private int ud;
        private boolean ums;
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
            this.f20030sg = i;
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
            return new gff(this).ums();
        }

        @Override // com.bytedance.sdk.component.rb.hie
        public jq fxn(ImageView imageView) {
            this.kg = imageView;
            return new gff(this).ums();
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

    public jq ums() {
        try {
            if (this.iwp == null) {
                xdg xdgVar = this.rb;
                if (xdgVar != null) {
                    xdgVar.fxn(1005, "not init !", null);
                    return this;
                }
            } else {
                String strFxn = fxn();
                if (TextUtils.isEmpty(strFxn)) {
                    this.rb.fxn(2000, "url is empty", null);
                    return this;
                }
                ums umsVarBh = this.iwp.bh();
                if (!strFxn.startsWith("http://") && !strFxn.startsWith("https://") && umsVarBh != null) {
                    umsVarBh.fxn(1006, "url is not validate ".concat(strFxn));
                }
                ExecutorService executorServiceRb = this.ke == null ? this.iwp.rb() : null;
                AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.gff.gff.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        gff gffVar = gff.this;
                        com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar = new com.bytedance.sdk.component.rb.hm.gff.fxn(gffVar, gffVar.xdg);
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.kg());
                            arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.rb());
                            arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.fxn());
                            arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.gff());
                            arrayList.add(new com.bytedance.sdk.component.rb.hm.kg.hm());
                            for (int i = 0; i < arrayList.size(); i++) {
                                if (gff.this.rlu) {
                                    fxnVar.fxn(1003, "canceled", null);
                                    return;
                                }
                                com.bytedance.sdk.component.rb.hm.kg.bh bhVar = (com.bytedance.sdk.component.rb.hm.kg.bh) arrayList.get(i);
                                if (gff.this.xdg != null && bhVar != null && !"data_intercept".equals(bhVar.fxn())) {
                                    gff.this.xdg.fxn(bhVar.fxn(), gff.this);
                                }
                                gff gffVar2 = gff.this;
                                boolean zFxn = bhVar.fxn(gffVar2, gffVar2.xdg, fxnVar);
                                if (gff.this.xdg != null && !"data_intercept".equals(bhVar.fxn())) {
                                    gff.this.xdg.kg(bhVar.fxn(), gff.this);
                                }
                                if (!zFxn) {
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            fxnVar.fxn(2000, th.getMessage(), th);
                        }
                    }
                };
                if (this.mve) {
                    anonymousClass1.run();
                    return this;
                }
                ExecutorService executorService = this.ke;
                if (executorService != null) {
                    this.fxn = executorService.submit(anonymousClass1);
                    return this;
                }
                if (executorServiceRb != null) {
                    this.fxn = executorServiceRb.submit(anonymousClass1);
                }
            }
            return this;
        } catch (Exception e) {
            Log.e("ImageRequest", e.getMessage());
            return this;
        }
    }

    public com.bytedance.sdk.component.rb.sg ckl() {
        return this.dx;
    }

    public Bitmap.Config dgx() {
        return this.f20029sg;
    }

    public String dx() {
        return hie() + mvp();
    }

    public String hie() {
        return this.gff;
    }

    public com.bytedance.sdk.component.rb.kg je() {
        return this.jz;
    }

    public int mvp() {
        return this.dgx;
    }

    public boolean rlu() {
        return this.ud;
    }

    public bh rmu() {
        return this.iwp;
    }

    public zu ud() {
        return this.zn;
    }

    public int xdg() {
        return this.ums;
    }

    public byte[] zu() {
        return this.ggo;
    }

    private gff(kg kgVar) {
        this.je = new Handler(Looper.getMainLooper());
        this.ud = true;
        this.ggo = null;
        this.kg = kgVar.hm;
        this.rb = new fxn(kgVar.fxn);
        this.mvp = new WeakReference<>(kgVar.kg);
        this.bh = kgVar.rb;
        this.f20029sg = kgVar.bh;
        this.tw = kgVar.f20030sg;
        this.jq = kgVar.tw;
        this.dgx = kgVar.jq;
        this.rmu = kgVar.hie;
        this.xdg = kgVar.dgx;
        this.jz = fxn(kgVar);
        if (!TextUtils.isEmpty(kgVar.gff)) {
            kg(kgVar.gff);
            fxn(kgVar.gff);
        }
        this.zu = kgVar.mvp;
        this.ckl = kgVar.rlu;
        this.iwp = kgVar.xdg;
        this.hie = kgVar.rmu;
        this.uhw = kgVar.ud;
        this.bx = kgVar.je;
        this.ke = kgVar.dx;
        this.mve = kgVar.ums;
        this.zn = kgVar.iwp;
    }

    private com.bytedance.sdk.component.rb.kg fxn(kg kgVar) {
        return kgVar.ckl != null ? kgVar.ckl : !TextUtils.isEmpty(kgVar.zu) ? com.bytedance.sdk.component.rb.hm.gff.fxn.kg.fxn(new File(kgVar.zu)) : com.bytedance.sdk.component.rb.hm.gff.fxn.kg.hie();
    }

    public int bh() {
        return this.bx;
    }

    @Override // com.bytedance.sdk.component.rb.jq
    public int gff() {
        return this.jq;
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
        return this.f20029sg;
    }

    public int sg() {
        return this.uhw;
    }

    public xdg tw() {
        return this.rb;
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
        this.ud = z;
    }

    public void fxn(byte[] bArr) {
        this.ggo = bArr;
    }

    public void fxn(int i) {
        this.ums = i;
    }
}
