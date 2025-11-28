package com.bytedance.sdk.openadsdk.core.rlu.rb;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff;
import com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn;
import com.bytedance.sdk.component.kg.fxn.sg;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.hm.rb.kg.dgx;
import com.bytedance.sdk.openadsdk.hm.rb.kg.hie;
import com.bytedance.sdk.openadsdk.hm.rb.kg.jq;
import com.bytedance.sdk.openadsdk.hm.rb.kg.mvp;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    public static final com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn fxn = new com.bykv.vk.openvk.fxn.fxn.kg.fxn.kg.fxn();

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.rb.fxn$2 */
    public static class AnonymousClass2 extends tw {
        final /* synthetic */ gff fxn;
        final /* synthetic */ fxn.InterfaceC0125fxn kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, gff gffVar, fxn.InterfaceC0125fxn interfaceC0125fxn) {
            super(str);
            gffVar = gffVar;
            interfaceC0125fxn = interfaceC0125fxn;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                fxn.fxn.fxn(rmu.fxn(), gffVar, interfaceC0125fxn);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    private static boolean fxn(gff gffVar) {
        return true;
    }

    public static void gff(gff gffVar, jz jzVar, AdSlot adSlot) {
        if (fxn(gffVar)) {
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.kg((com.bytedance.sdk.openadsdk.hm.rb.kg.fxn<jq>) new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVar, qhf.gff(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(jzVar, (String) null, -1, gffVar), new jq(gffVar.xdg(), gffVar.bh())));
        }
    }

    private static void kg(gff gffVar, jz jzVar, AdSlot adSlot) {
        if (fxn(gffVar)) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("load_video_start", new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVar, qhf.gff(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(jzVar, (String) null, -1, gffVar), new dgx(gffVar.xdg(), gffVar.rlu() ? gffVar.mvp() : gffVar.bh())));
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.rb.fxn$1 */
    public static class AnonymousClass1 implements fxn.InterfaceC0125fxn {
        final /* synthetic */ AdSlot gff;
        final /* synthetic */ long hm;
        final /* synthetic */ jz kg;
        final /* synthetic */ gff rb;

        public AnonymousClass1(jz jzVar, AdSlot adSlot, long j, gff gffVar) {
            jzVar = jzVar;
            adSlot = adSlot;
            j = j;
            gffVar = gffVar;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(gff gffVar, int i) {
            fxn.InterfaceC0125fxn interfaceC0125fxn = interfaceC0125fxn;
            if (interfaceC0125fxn != null) {
                interfaceC0125fxn.fxn(gffVar, i);
            }
            if (jzVar == null || adSlot == null) {
                return;
            }
            fxn.kg(gffVar, jzVar, adSlot, SystemClock.elapsedRealtime() - j);
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void kg(gff gffVar, int i) {
            AdSlot adSlot;
            fxn.InterfaceC0125fxn interfaceC0125fxn = interfaceC0125fxn;
            if (interfaceC0125fxn != null) {
                interfaceC0125fxn.fxn(gffVar, i);
            }
            jz jzVar = jzVar;
            if (jzVar != null && (adSlot = adSlot) != null) {
                fxn.gff(gffVar, jzVar, adSlot);
            }
            gffVar.rmu();
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(gff gffVar, int i, String str) {
            fxn.InterfaceC0125fxn interfaceC0125fxn = interfaceC0125fxn;
            if (interfaceC0125fxn != null) {
                interfaceC0125fxn.fxn(gffVar, i, str);
            }
            if (jzVar == null || adSlot == null) {
                return;
            }
            fxn.kg(gffVar, jzVar, adSlot, SystemClock.elapsedRealtime() - j, i, str);
        }
    }

    public static void fxn(gff gffVar, fxn.InterfaceC0125fxn interfaceC0125fxn) {
        jz jzVar;
        AdSlot adSlot;
        if ((gffVar.bh() > 0 || gffVar.rlu()) && gffVar.je() != -2) {
            if (gffVar.je() != 1) {
                gffVar.rb(6000);
                gffVar.bh(6000);
                gffVar.sg(6000);
                boolean z = gffVar.rb("material_meta") != null && (gffVar.rb("material_meta") instanceof jz);
                boolean z2 = gffVar.rb("ad_slot") != null && (gffVar.rb("ad_slot") instanceof AdSlot);
                if (z && z2) {
                    jz jzVar2 = (jz) gffVar.rb("material_meta");
                    AdSlot adSlot2 = (AdSlot) gffVar.rb("ad_slot");
                    kg(gffVar, jzVar2, adSlot2);
                    jzVar = jzVar2;
                    adSlot = adSlot2;
                } else {
                    jzVar = null;
                    adSlot = null;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AdSlot adSlot3 = adSlot;
                jz jzVar3 = jzVar;
                AnonymousClass1 anonymousClass1 = new fxn.InterfaceC0125fxn() { // from class: com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.1
                    final /* synthetic */ AdSlot gff;
                    final /* synthetic */ long hm;
                    final /* synthetic */ jz kg;
                    final /* synthetic */ gff rb;

                    public AnonymousClass1(jz jzVar32, AdSlot adSlot32, long jElapsedRealtime2, gff gffVar2) {
                        jzVar = jzVar32;
                        adSlot = adSlot32;
                        j = jElapsedRealtime2;
                        gffVar = gffVar2;
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void fxn(gff gffVar2, int i) {
                        fxn.InterfaceC0125fxn interfaceC0125fxn2 = interfaceC0125fxn;
                        if (interfaceC0125fxn2 != null) {
                            interfaceC0125fxn2.fxn(gffVar2, i);
                        }
                        if (jzVar == null || adSlot == null) {
                            return;
                        }
                        fxn.kg(gffVar, jzVar, adSlot, SystemClock.elapsedRealtime() - j);
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void kg(gff gffVar2, int i) {
                        AdSlot adSlot4;
                        fxn.InterfaceC0125fxn interfaceC0125fxn2 = interfaceC0125fxn;
                        if (interfaceC0125fxn2 != null) {
                            interfaceC0125fxn2.fxn(gffVar2, i);
                        }
                        jz jzVar4 = jzVar;
                        if (jzVar4 != null && (adSlot4 = adSlot) != null) {
                            fxn.gff(gffVar, jzVar4, adSlot4);
                        }
                        gffVar.rmu();
                    }

                    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                    public void fxn(gff gffVar2, int i, String str) {
                        fxn.InterfaceC0125fxn interfaceC0125fxn2 = interfaceC0125fxn;
                        if (interfaceC0125fxn2 != null) {
                            interfaceC0125fxn2.fxn(gffVar2, i, str);
                        }
                        if (jzVar == null || adSlot == null) {
                            return;
                        }
                        fxn.kg(gffVar, jzVar, adSlot, SystemClock.elapsedRealtime() - j, i, str);
                    }
                };
                if (!fxn(gffVar2.xdg())) {
                    if (interfaceC0125fxn != null) {
                        interfaceC0125fxn.fxn(gffVar2, 404, "unexpected url: " + gffVar2.xdg());
                    }
                    kg(gffVar2, jzVar32, adSlot32, SystemClock.elapsedRealtime() - jElapsedRealtime2, -1, "video url is invalid");
                    return;
                }
                AnonymousClass2 anonymousClass2 = new tw("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.2
                    final /* synthetic */ gff fxn;
                    final /* synthetic */ fxn.InterfaceC0125fxn kg;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(String str, gff gffVar2, fxn.InterfaceC0125fxn anonymousClass12) {
                        super(str);
                        gffVar = gffVar2;
                        interfaceC0125fxn = anonymousClass12;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            fxn.fxn.fxn(rmu.fxn(), gffVar, interfaceC0125fxn);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (yws.bh()) {
                    yws.kg((tw) anonymousClass2);
                    return;
                } else {
                    anonymousClass2.run();
                    return;
                }
            }
        }
        if (interfaceC0125fxn != null) {
            interfaceC0125fxn.fxn(gffVar2, 100);
        }
    }

    public static void kg(gff gffVar, jz jzVar, AdSlot adSlot, long j, int i, String str) {
        if (fxn(gffVar)) {
            String strGff = qhf.gff(adSlot.getDurationSlotType());
            JSONObject jSONObjectFxn = com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(jzVar, (String) null, -1, gffVar);
            hie hieVar = new hie();
            hieVar.fxn(gffVar.xdg());
            hieVar.fxn(gffVar.bh());
            hieVar.kg(j);
            hieVar.fxn(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            hieVar.kg(str);
            hieVar.gff("");
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn((com.bytedance.sdk.openadsdk.hm.rb.kg.fxn<hie>) new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVar, strGff, jSONObjectFxn, hieVar));
        }
    }

    public static void kg(gff gffVar, jz jzVar, AdSlot adSlot, long j) {
        if (fxn(gffVar)) {
            String strGff = qhf.gff(adSlot.getDurationSlotType());
            JSONObject jSONObjectFxn = com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(jzVar, (String) null, -1, gffVar);
            mvp mvpVar = new mvp();
            mvpVar.fxn(gffVar.xdg());
            mvpVar.fxn(gffVar.bh());
            mvpVar.kg(j);
            if (gffVar.iwp() == 1) {
                mvpVar.gff(1L);
            } else {
                mvpVar.gff(0L);
            }
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("load_video_success", new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVar, strGff, jSONObjectFxn, mvpVar));
        }
    }

    public static boolean fxn(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str2 = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str2 = "https:" + str.substring(4);
        } else {
            str2 = str;
        }
        return sg.gff(str2) != null;
    }
}
