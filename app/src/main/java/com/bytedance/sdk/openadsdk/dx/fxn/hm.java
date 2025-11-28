package com.bytedance.sdk.openadsdk.dx.fxn;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.dx.fxn.fxn;
import com.bytedance.sdk.openadsdk.mvp.bh;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class hm {
    private static volatile hm kg;
    private final Handler fxn;
    private int gff = 0;
    private int hm = 2;
    private int rb = Constants.ONE_HOUR;
    private final ArrayList<kg> bh = new ArrayList<>();

    /* renamed from: com.bytedance.sdk.openadsdk.dx.fxn.hm$1 */
    public class AnonymousClass1 extends tw {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.gff = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_pre_render_enable", 0);
            hm.this.hm = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_pre_render_max_count", 2);
            if (hm.this.hm <= 0 || hm.this.hm > 4) {
                hm.this.hm = 2;
            }
            hm.this.rb = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_pre_render_alive_time", Constants.ONE_HOUR);
            if (hm.this.rb <= 0 || hm.this.rb > 3600000) {
                hm.this.rb = Constants.ONE_HOUR;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.fxn.hm$2 */
    public class AnonymousClass2 implements Handler.Callback {
        public AnonymousClass2() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!(message.obj instanceof kg)) {
                return false;
            }
            hm.this.bh.remove(message.obj);
            ((kg) message.obj).hm();
            return true;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.fxn.hm$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ jz fxn;
        final /* synthetic */ String kg;

        /* renamed from: com.bytedance.sdk.openadsdk.dx.fxn.hm$3$1 */
        public class AnonymousClass1 implements fxn.InterfaceC0210fxn {
            final /* synthetic */ kg fxn;

            public AnonymousClass1(kg kgVar) {
                kgVar = kgVar;
            }

            @Override // com.bytedance.sdk.openadsdk.dx.fxn.fxn.InterfaceC0210fxn
            public void fxn() {
                hm.this.fxn.removeMessages(str.hashCode());
                hm.this.bh.remove(kgVar);
                kgVar.hm();
            }
        }

        public AnonymousClass3(jz jzVar, String str) {
            jzVar = jzVar;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (hm.this.bh.size() >= hm.this.hm) {
                    hm.this.bh.size();
                    kg kgVar = (kg) hm.this.bh.remove(0);
                    if (kgVar != null) {
                        hm.this.fxn.removeMessages(kgVar.jq().hashCode());
                        kgVar.hm();
                    }
                }
                jzVar.mvp(true);
                Context contextFxn = rmu.fxn();
                jz jzVar = jzVar;
                kg kgVar2 = new kg(contextFxn, jzVar, jzVar.hyg(), true, new FrameLayout(rmu.fxn()), str);
                hm.this.bh.add(kgVar2);
                kgVar2.tw();
                Message messageObtain = Message.obtain();
                messageObtain.what = str.hashCode();
                messageObtain.obj = kgVar2;
                hm.this.fxn.sendMessageDelayed(messageObtain, hm.this.rb);
                kgVar2.fxn(new fxn.InterfaceC0210fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.hm.3.1
                    final /* synthetic */ kg fxn;

                    public AnonymousClass1(kg kgVar22) {
                        kgVar = kgVar22;
                    }

                    @Override // com.bytedance.sdk.openadsdk.dx.fxn.fxn.InterfaceC0210fxn
                    public void fxn() {
                        hm.this.fxn.removeMessages(str.hashCode());
                        hm.this.bh.remove(kgVar);
                        kgVar.hm();
                    }
                });
                jz jzVar2 = jzVar;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar2, qhf.gff(jzVar2.rrd().getDurationSlotType()), "PL_start_pre_render", 1);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    private hm() {
        yws.kg((tw) new tw("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.dx.fxn.hm.1
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                hm.this.gff = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_pre_render_enable", 0);
                hm.this.hm = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_pre_render_max_count", 2);
                if (hm.this.hm <= 0 || hm.this.hm > 4) {
                    hm.this.hm = 2;
                }
                hm.this.rb = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_pre_render_alive_time", Constants.ONE_HOUR);
                if (hm.this.rb <= 0 || hm.this.rb > 3600000) {
                    hm.this.rb = Constants.ONE_HOUR;
                }
            }
        });
        this.fxn = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.hm.2
            public AnonymousClass2() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                if (!(message.obj instanceof kg)) {
                    return false;
                }
                hm.this.bh.remove(message.obj);
                ((kg) message.obj).hm();
                return true;
            }
        });
    }

    public static hm fxn() {
        if (kg == null) {
            synchronized (hm.class) {
                try {
                    if (kg == null) {
                        kg = new hm();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kg;
    }

    public boolean kg() {
        return this.gff == 1;
    }

    @MainThread
    public void fxn(@Nullable jz jzVar) {
        if (kg() && jzVar != null && ggo.bh(jzVar)) {
            String strEtc = jzVar.etc();
            if (TextUtils.isEmpty(strEtc)) {
                return;
            }
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.hm.3
                final /* synthetic */ jz fxn;
                final /* synthetic */ String kg;

                /* renamed from: com.bytedance.sdk.openadsdk.dx.fxn.hm$3$1 */
                public class AnonymousClass1 implements fxn.InterfaceC0210fxn {
                    final /* synthetic */ kg fxn;

                    public AnonymousClass1(kg kgVar22) {
                        kgVar = kgVar22;
                    }

                    @Override // com.bytedance.sdk.openadsdk.dx.fxn.fxn.InterfaceC0210fxn
                    public void fxn() {
                        hm.this.fxn.removeMessages(str.hashCode());
                        hm.this.bh.remove(kgVar);
                        kgVar.hm();
                    }
                }

                public AnonymousClass3(jz jzVar2, String strEtc2) {
                    jzVar = jzVar2;
                    str = strEtc2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (hm.this.bh.size() >= hm.this.hm) {
                            hm.this.bh.size();
                            kg kgVar = (kg) hm.this.bh.remove(0);
                            if (kgVar != null) {
                                hm.this.fxn.removeMessages(kgVar.jq().hashCode());
                                kgVar.hm();
                            }
                        }
                        jzVar.mvp(true);
                        Context contextFxn = rmu.fxn();
                        jz jzVar2 = jzVar;
                        kg kgVar22 = new kg(contextFxn, jzVar2, jzVar2.hyg(), true, new FrameLayout(rmu.fxn()), str);
                        hm.this.bh.add(kgVar22);
                        kgVar22.tw();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = str.hashCode();
                        messageObtain.obj = kgVar22;
                        hm.this.fxn.sendMessageDelayed(messageObtain, hm.this.rb);
                        kgVar22.fxn(new fxn.InterfaceC0210fxn() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.hm.3.1
                            final /* synthetic */ kg fxn;

                            public AnonymousClass1(kg kgVar222) {
                                kgVar = kgVar222;
                            }

                            @Override // com.bytedance.sdk.openadsdk.dx.fxn.fxn.InterfaceC0210fxn
                            public void fxn() {
                                hm.this.fxn.removeMessages(str.hashCode());
                                hm.this.bh.remove(kgVar);
                                kgVar.hm();
                            }
                        });
                        jz jzVar22 = jzVar;
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar22, qhf.gff(jzVar22.rrd().getDurationSlotType()), "PL_start_pre_render", 1);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            });
        }
    }

    @MainThread
    public kg fxn(@NonNull jz jzVar, FrameLayout frameLayout, bh bhVar) {
        kg kgVar;
        if (kg() && jzVar.rrd() != null && !TextUtils.isEmpty(jzVar.rrd().getBidAdm()) && ggo.bh(jzVar) && frameLayout != null) {
            String strEtc = jzVar.etc();
            if (TextUtils.isEmpty(strEtc)) {
                return null;
            }
            int i = 0;
            while (true) {
                if (i >= this.bh.size()) {
                    i = -1;
                    kgVar = null;
                    break;
                }
                kgVar = this.bh.get(i);
                if (strEtc.equals(kgVar.jq())) {
                    break;
                }
                i++;
            }
            if (kgVar != null) {
                this.fxn.removeMessages(strEtc.hashCode());
                this.bh.remove(i);
                this.bh.size();
                jzVar.mvp(true);
                kgVar.fxn(frameLayout, bhVar);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, qhf.gff(jzVar.rrd().getDurationSlotType()), "PL_use_pre_render", 1);
                return kgVar;
            }
        }
        return null;
    }
}
