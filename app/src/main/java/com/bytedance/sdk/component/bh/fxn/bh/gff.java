package com.bytedance.sdk.component.bh.fxn.bh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.bh.fxn.tw;
import com.mbridge.msdk.foundation.download.Command;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff implements kg {
    private final Context fxn;
    private final rb kg;

    @SuppressLint({"StaticFieldLeak"})
    public class fxn extends com.bytedance.sdk.component.bh.fxn.rb.rb {
        private final String gff;
        private final Map<String, String> hm;
        private final hm kg;

        private String gff(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.gff)) ? str.replace("{UID}", this.gff).replace("__UID__", this.gff) : str;
        }

        public boolean fxn(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("http://") || str.startsWith("https://");
        }

        public String kg(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(gff.gff().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception unused) {
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.bh.fxn.rb.hm hmVarFxn;
            com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
            if (rbVarXdg == null || tw.sg().bh() == null || !rbVarXdg.gff() || !fxn(this.kg.kg())) {
                return;
            }
            if (this.kg.hm() >= rbVarXdg.gff(this.kg.bh())) {
                gff.this.kg.gff(this.kg);
                return;
            }
            try {
                rbVarXdg.rlu();
                if (this.kg.dgx()) {
                    gff.this.kg.fxn(this.kg);
                }
                if (rbVarXdg.fxn(gff.this.fxn())) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strKg = this.kg.kg();
                    if (rbVarXdg.bh() == 0) {
                        strKg = gff(this.kg.kg());
                        if (this.kg.gff()) {
                            strKg = kg(strKg);
                        }
                    }
                    com.bytedance.sdk.component.bh.fxn.rb.gff gffVarHie = rbVarXdg.hie();
                    if (gffVarHie == null) {
                        return;
                    }
                    gffVarHie.fxn(Command.HTTP_HEADER_USER_AGENT, rbVarXdg.jq());
                    gffVarHie.fxn("csj_client_source_from", "1");
                    if (this.hm != null) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : this.hm.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        gffVarHie.fxn("csj_extra_info", jSONObject.toString());
                    }
                    gffVarHie.fxn(strKg);
                    try {
                        hmVarFxn = gffVarHie.fxn();
                        try {
                            rbVarXdg.fxn(hmVarFxn.fxn());
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        hmVarFxn = null;
                    }
                    hm hmVar = this.kg;
                    hmVar.fxn(hmVar.hm() + 1);
                    if (hmVarFxn != null && hmVarFxn.fxn()) {
                        gff.this.kg.gff(this.kg);
                        this.kg.kg();
                        rbVarXdg.fxn(true, 200, System.currentTimeMillis() - jCurrentTimeMillis, this.kg);
                        return;
                    }
                    if (hmVarFxn != null) {
                        this.kg.kg(hmVarFxn.kg());
                        this.kg.gff(hmVarFxn.gff());
                    }
                    if (hmVarFxn == null || hmVarFxn.kg() != 8848) {
                        this.kg.kg();
                        if (this.kg.hm() >= rbVarXdg.gff(this.kg.bh())) {
                            gff.this.kg.gff(this.kg);
                            this.kg.kg();
                        } else {
                            gff.this.kg.kg(this.kg);
                        }
                    } else {
                        hmVarFxn.gff();
                        gff.this.kg.gff(this.kg);
                    }
                    rbVarXdg.fxn(false, this.kg.tw(), System.currentTimeMillis() - jCurrentTimeMillis, this.kg);
                }
            } catch (Throwable unused3) {
            }
        }

        private fxn(hm hmVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.kg = hmVar;
            this.gff = str;
            this.hm = map;
        }
    }

    public gff(Context context, rb rbVar) {
        this.fxn = context;
        this.kg = rbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random gff() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public Context fxn() {
        Context context = this.fxn;
        return context == null ? tw.sg().bh() : context;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.kg
    public void fxn(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || tw.sg().bh() == null || rbVarXdg.hm() == null || !rbVarXdg.gff() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            rbVarXdg.hm().execute(new fxn(new hm(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, i, str2), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.kg
    public Runnable fxn(final hm hmVar, final String str, final Map<String, String> map) {
        if (hmVar == null || TextUtils.isEmpty(hmVar.fxn())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.bh.fxn.bh.gff.1
            @Override // java.lang.Runnable
            public void run() {
                if (gff.this.kg.fxn(hmVar.fxn()) != null) {
                    new fxn(hmVar, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.kg
    public void fxn(final String str, final boolean z) {
        com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || tw.sg().bh() == null || !rbVarXdg.gff()) {
            return;
        }
        com.bytedance.sdk.component.bh.fxn.rb.rb rbVar = new com.bytedance.sdk.component.bh.fxn.rb.rb("trackFailedUrls") { // from class: com.bytedance.sdk.component.bh.fxn.bh.gff.2
            @Override // java.lang.Runnable
            public void run() {
                gff.this.fxn(gff.this.kg.fxn(), str, z);
            }
        };
        rbVar.fxn(1);
        if (rbVarXdg.hm() != null) {
            rbVarXdg.hm().execute(rbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(List<hm> list, String str, boolean z) {
        String str2;
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
        for (hm hmVar : list) {
            if (rbVarXdg == null || rbVarXdg.hm() == null) {
                str2 = str;
            } else {
                hmVar.fxn(z);
                str2 = str;
                rbVarXdg.hm().execute(new fxn(hmVar, str2, null));
            }
            str = str2;
        }
    }
}
