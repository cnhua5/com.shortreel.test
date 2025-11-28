package com.bytedance.sdk.openadsdk.core.rlu.fxn;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.bh;
import com.bytedance.sdk.openadsdk.core.rlu.kg.rb;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.dx;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.hm.sg;
import com.bytedance.sdk.openadsdk.rmu.hm;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes4.dex */
public abstract class fxn implements gff, mve.fxn, com.bytedance.sdk.openadsdk.core.rlu.kg.fxn {
    protected long ax;
    protected com.bytedance.sdk.openadsdk.core.rlu.hm.gff bh;
    protected kg bx;

    @NonNull
    protected final Context dgx;
    protected bh ggo;
    protected SurfaceHolder hm;
    private long ij;
    protected boolean iwp;
    protected final ViewGroup ke;
    protected WeakReference<gff.kg> mve;
    protected SurfaceTexture rb;
    protected long rz;

    /* renamed from: sg */
    protected rb f20159sg;

    @NonNull
    protected final jz tw;
    protected boolean uhw;
    protected boolean xdg;
    protected gff.fxn zn;
    protected String fxn = "TTAD.VideoController";
    protected final int kg = 100;
    protected final mve gff = new mve(Looper.getMainLooper(), this);
    protected long jq = 0;
    protected long hie = 0;
    protected final List<Runnable> mvp = new ArrayList();
    protected boolean rlu = false;
    protected boolean zu = false;
    protected boolean ckl = true;
    protected boolean rmu = false;
    protected boolean je = false;
    protected boolean ud = false;
    protected AtomicBoolean dx = new AtomicBoolean(false);
    protected AtomicBoolean ums = new AtomicBoolean(false);
    protected boolean jz = true;
    protected boolean ci = false;
    protected Runnable ils = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = fxn.this.rlu;
            fxn.this.dx();
        }
    };
    private long yws = 0;
    private boolean swx = true;
    private int qhf = 1;
    private final AtomicBoolean wc = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = fxn.this.rlu;
            fxn.this.dx();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn$2 */
    public class AnonymousClass2 implements hm {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            try {
                fxnVar.kg("video_player");
                fxnVar.hm(qhf.fxn(fxn.this.tw));
                fxnVar.fxn(BuildConfig.VERSION_NAME);
            } catch (Throwable unused) {
            }
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fxn fxnVar = fxn.this;
            if (fxnVar.bh != null) {
                boolean z = fxnVar.rlu;
                fxn.this.bh.hie();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ boolean fxn;

        public AnonymousClass4(boolean z) {
            z = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            fxn.this.ggo.fxn(z);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn$5 */
    public class AnonymousClass5 implements hm {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            try {
                fxnVar.kg("video_player");
                fxnVar.hm(qhf.fxn(fxn.this.tw));
                fxnVar.fxn(BuildConfig.VERSION_NAME);
            } catch (Throwable unused) {
            }
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn$6 */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[dx.fxn.values().length];
            fxn = iArr;
            try {
                iArr[dx.fxn.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[dx.fxn.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                fxn[dx.fxn.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public fxn(Context context, @NonNull jz jzVar, ViewGroup viewGroup) {
        this.tw = jzVar;
        this.dgx = context;
        this.ke = viewGroup;
        this.fxn += hashCode();
    }

    private boolean xdg() {
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            return rbVar.rlu() instanceof com.bykv.vk.openvk.fxn.fxn.fxn.bh.hm;
        }
        return false;
    }

    private void yws() {
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.hm(0);
            this.f20159sg.fxn(false, false);
            this.f20159sg.gff(false);
            this.f20159sg.rb();
            this.f20159sg.sg();
        }
    }

    public final void ax() throws JSONException {
        this.ci = true;
        ckl.fxn fxnVar = new ckl.fxn();
        fxnVar.kg(bh());
        fxnVar.hm(jq() / rz());
        fxnVar.gff(sg());
        fxnVar.fxn(rmu());
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.f20159sg, fxnVar);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public long bh() {
        return this.jq;
    }

    public boolean bx() {
        return this.xdg;
    }

    public final void ci() throws JSONException {
        this.ci = true;
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.tw, this.f20159sg, this.bx);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean ckl() {
        return true;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public com.bykv.vk.openvk.fxn.fxn.fxn.fxn dgx() {
        return this.bh;
    }

    public void dx() {
        this.gff.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                fxn fxnVar = fxn.this;
                if (fxnVar.bh != null) {
                    boolean z = fxnVar.rlu;
                    fxn.this.bh.hie();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
    }

    public void gff(long j) {
        this.yws = j;
    }

    public final void ggo() throws JSONException {
        this.ci = true;
        ckl.fxn fxnVar = new ckl.fxn();
        fxnVar.kg(bh());
        fxnVar.hm(jq() / rz());
        fxnVar.gff(sg());
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.kg(mvp(), fxnVar);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final int hie() {
        return com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(this.hie, this.rz);
    }

    public void hm(long j) {
        this.rz = j;
    }

    public final void ij() {
        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.bx.fxn.fxn(this.tw.um(), true, this.tw), 5, this.tw.gq());
    }

    public final long ils() {
        return bh() + sg();
    }

    public boolean iwp() {
        return this.ckl;
    }

    public void je() {
        if (this.bh == null) {
            return;
        }
        if (xdg()) {
            SurfaceTexture surfaceTexture = this.rb;
            if (surfaceTexture == null || surfaceTexture == this.bh.ud()) {
                return;
            }
            this.bh.fxn(this.rb);
            return;
        }
        SurfaceHolder surfaceHolder = this.hm;
        if (surfaceHolder == null || surfaceHolder == this.bh.je()) {
            return;
        }
        this.bh.fxn(this.hm);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final long jq() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar == null) {
            return 0L;
        }
        return gffVar.xdg();
    }

    public boolean jz() {
        return this.rmu;
    }

    public final boolean ke() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        return gffVar == null || gffVar.kg();
    }

    public void kg(long j) {
        this.jq = j;
        this.hie = Math.max(this.hie, j);
    }

    public final boolean mve() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        return gffVar != null && gffVar.bh();
    }

    public void rb(boolean z) {
        this.jz = z;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean rlu() {
        return this.zu;
    }

    public long rmu() {
        return this.ax;
    }

    public int rz() {
        return this.qhf;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final long sg() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar == null) {
            return 0L;
        }
        return gffVar.zu();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final int tw() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar == null) {
            return 0;
        }
        return gffVar.ckl();
    }

    public void ud() {
        if (this.mvp.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.mvp).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.mvp.clear();
    }

    public boolean uhw() {
        return this.swx;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    /* renamed from: ums */
    public final rb mvp() {
        return this.f20159sg;
    }

    public final void zn() {
        if (jz.bh(this.tw) && this.ums.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.rmu.gff.kg(new hm() { // from class: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn.5
                public AnonymousClass5() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    try {
                        fxnVar.kg("video_player");
                        fxnVar.hm(qhf.fxn(fxn.this.tw));
                        fxnVar.fxn(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return fxnVar;
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final boolean zu() {
        return this.uhw;
    }

    public void fxn(gff.hm hmVar) {
    }

    public void gff(boolean z) {
        this.ud = z;
    }

    public final void hm(boolean z) {
        this.swx = z;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void rb(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view) {
        fxn(kgVar, view, false);
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view, boolean z) {
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void gff(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view) {
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.jq();
        }
        fxn(true, 3);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void hm(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view) {
        if (this.ud) {
            gff(false);
            rb rbVar = this.f20159sg;
            if (rbVar != null) {
                rbVar.kg(this.ke);
            }
            fxn(1);
            return;
        }
        fxn(true, 3);
    }

    public void kg(Runnable runnable) {
        this.mvp.add(runnable);
    }

    public final void rb(long j) {
        this.jq = j;
        this.hie = Math.max(this.hie, j);
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn();
        }
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn(true, this.jq, this.xdg);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        if (!jz.bh(this.tw)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.rmu.gff.fxn(new hm() { // from class: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                try {
                    fxnVar.kg("video_player");
                    fxnVar.hm(qhf.fxn(fxn.this.tw));
                    fxnVar.fxn(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return fxnVar;
            }
        });
        return false;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, SurfaceHolder surfaceHolder) {
        this.rlu = false;
        this.hm = null;
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn(false);
        }
    }

    private boolean gff(int i) {
        return this.f20159sg.kg(i);
    }

    public void fxn(Runnable runnable) {
        if (this.f20159sg.iwp() && this.rlu) {
            runnable.run();
        } else {
            kg(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, SurfaceTexture surfaceTexture) {
        this.rlu = false;
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn(false);
        }
        this.rb = null;
        ud();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, SurfaceHolder surfaceHolder) {
        this.rlu = true;
        this.hm = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar == null) {
            return;
        }
        gffVar.fxn(surfaceHolder);
        ud();
    }

    public final void kg(boolean z) {
        this.zu = z;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, SurfaceTexture surfaceTexture) {
        this.rlu = true;
        this.rb = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn(surfaceTexture);
            this.bh.fxn(this.rlu);
        }
        ud();
    }

    public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        kg kgVar = (kg) gffVar;
        this.bx = kgVar;
        this.xdg = kgVar.dgx();
        gffVar.hm(String.valueOf(this.tw.xs()));
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void kg(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view) {
        kg(kgVar, view, false, false);
    }

    public final void kg(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view, boolean z, boolean z2) {
        gff(!this.ud);
        Context context = this.dgx;
        if (context != null && (context instanceof Activity)) {
            if (this.ud) {
                fxn(z ? 8 : 0);
                rb rbVar = this.f20159sg;
                if (rbVar != null) {
                    rbVar.fxn(this.ke);
                    this.f20159sg.gff(false);
                }
            } else {
                fxn(1);
                rb rbVar2 = this.f20159sg;
                if (rbVar2 != null) {
                    rbVar2.kg(this.ke);
                    this.f20159sg.gff(false);
                }
            }
            WeakReference<gff.kg> weakReference = this.mve;
            gff.kg kgVar2 = weakReference != null ? weakReference.get() : null;
            if (kgVar2 != null) {
                kgVar2.fxn(this.ud);
            }
        }
    }

    public void fxn(boolean z) {
        this.ckl = z;
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.hm(z);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final void fxn(boolean z, String str) throws JSONException {
        this.xdg = z;
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.kg(z);
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.f20159sg, z, str);
        }
        if (this.ggo != null) {
            if (com.bykv.vk.openvk.fxn.fxn.kg.kg.fxn.fxn()) {
                this.ggo.fxn(z);
            } else {
                this.gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn.4
                    final /* synthetic */ boolean fxn;

                    public AnonymousClass4(boolean z2) {
                        z = z2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        fxn.this.ggo.fxn(z);
                    }
                });
            }
        }
    }

    public final void fxn(gff.kg kgVar) {
        this.mve = new WeakReference<>(kgVar);
    }

    public final void fxn(int i) {
        Context context = this.dgx;
        if (context == null) {
            return;
        }
        boolean z = i == 0 || i == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void kg(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, int i) {
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.bh();
        }
    }

    public final void kg(sg sgVar) throws JSONException {
        this.ci = true;
        ckl.fxn fxnVar = new ckl.fxn();
        fxnVar.kg(bh());
        fxnVar.hm(jq() / rz());
        fxnVar.gff(sg());
        fxnVar.hm(tw());
        fxnVar.fxn(rmu());
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.kg(this.f20159sg, fxnVar, sgVar);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view, boolean z, boolean z2) {
        if (this.ckl) {
            kg();
        }
        if (z && !this.ckl && !ke()) {
            this.f20159sg.kg(!mve(), false);
            this.f20159sg.fxn(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null && gffVar.bh()) {
            this.f20159sg.bh();
            this.f20159sg.rb();
        } else {
            this.f20159sg.bh();
        }
    }

    public void kg(int i) {
        this.qhf = i;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final void kg() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.dgx();
        }
        if (this.iwp || !this.dx.get()) {
            return;
        }
        ax();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, int i, boolean z) {
        if (this.dgx == null) {
            return;
        }
        long j = (long) (((i * r0) * 1.0f) / 100.0f);
        if (this.rz > 0) {
            this.ij = (int) j;
        } else {
            this.ij = 0L;
        }
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn(this.ij);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public final void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, int i) {
        if (this.bh == null) {
            return;
        }
        fxn(this.ij, gff(i));
    }

    private void fxn(long j, boolean z) {
        if (this.bh == null) {
            return;
        }
        if (z) {
            yws();
        }
        this.bh.fxn(j);
    }

    public final void fxn(sg sgVar) throws JSONException {
        if (this.dx.compareAndSet(false, true)) {
            this.ci = true;
            bh bhVar = this.ggo;
            if (bhVar != null) {
                bhVar.fxn(jq(), bx());
            }
            ckl.fxn fxnVar = new ckl.fxn();
            fxnVar.fxn(uhw());
            fxnVar.hm(jq());
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(rmu.fxn(), this.f20159sg, fxnVar, sgVar);
        }
    }

    public final void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn fxnVar) throws JSONException {
        this.ci = true;
        ckl.fxn fxnVar2 = new ckl.fxn();
        fxnVar2.gff(sg());
        fxnVar2.hm(jq() / rz());
        fxnVar2.kg(bh());
        fxnVar2.fxn(fxnVar);
        com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.gff(mvp(), fxnVar2);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public final void fxn(gff.fxn fxnVar) {
        this.zn = fxnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.fxn
    public final void fxn(dx.fxn fxnVar, String str) {
        int i = AnonymousClass6.fxn[fxnVar.ordinal()];
        if (i == 1) {
            kg();
            return;
        }
        if (i == 2) {
            hm();
        } else {
            if (i != 3) {
                return;
            }
            gff();
            this.rmu = false;
            this.je = true;
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(long j) {
        this.ax = j;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean fxn(float f) {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.fxn(f);
        }
        return false;
    }

    public void fxn(long j, long j2) {
        if (!this.wc.get() && com.bytedance.sdk.openadsdk.bh.fxn.fxn().gff() && (j * 1.0d) / j2 > 0.3d) {
            this.wc.set(true);
            if (this.tw != null) {
                com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("videoPercent30", this.tw);
            }
        }
    }
}
