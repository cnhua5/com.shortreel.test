package com.bytedance.sdk.component.adexpress.fxn.kg;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.fxn.gff.fxn;
import com.bytedance.sdk.component.adexpress.hm.jq;
import com.thinkup.expressad.foundation.on.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg {
    static Object fxn = new Object();

    /* renamed from: com.bytedance.sdk.component.adexpress.fxn.kg.kg$1 */
    public static class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ com.bytedance.sdk.component.adexpress.fxn.gff.kg fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVar) {
            super(str);
            kgVar = kgVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (kg.fxn) {
                bh.fxn().fxn(kgVar, true);
            }
        }
    }

    private static String bh() {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarHm = hm();
        if (fxnVarHm == null) {
            return null;
        }
        return fxnVarHm.hm();
    }

    public static void fxn() {
        rb.kg();
    }

    public static String gff() {
        return bh.gff();
    }

    public static com.bytedance.sdk.component.adexpress.fxn.gff.fxn hm() {
        return rb.kg().bh();
    }

    public static void kg() {
        try {
            tw.hm();
            File fileTw = rb.tw();
            if (fileTw == null || !fileTw.exists()) {
                return;
            }
            if (fileTw.getParentFile() != null) {
                com.bytedance.sdk.component.utils.sg.gff(fileTw.getParentFile());
            } else {
                com.bytedance.sdk.component.utils.sg.gff(fileTw);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean rb() {
        return rb.kg().rb();
    }

    private static File sg(String str) {
        List<Pair<String, String>> listKg;
        fxn.kg kgVarRb = hm().rb();
        if (kgVarRb != null && (listKg = kgVarRb.kg()) != null && listKg.size() > 0) {
            for (Pair<String, String> pair : listKg) {
                Object obj = pair.second;
                if (obj != null && ((String) obj).equals(str)) {
                    return new File(rb.tw(), (String) pair.first);
                }
            }
        }
        return null;
    }

    public static com.bytedance.sdk.component.adexpress.fxn.gff.kg fxn(String str) {
        return sg.fxn().fxn(str);
    }

    public static com.bytedance.sdk.component.adexpress.fxn.gff.kg gff(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVarFxn = sg.fxn().fxn(str);
        if (kgVarFxn != null) {
            kgVarFxn.fxn(Long.valueOf(System.currentTimeMillis()));
            fxn(kgVarFxn);
        }
        return kgVarFxn;
    }

    public static String hm(String str) {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar;
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarHm = hm();
        if (fxnVarHm == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return bh();
        }
        Map<String, com.bytedance.sdk.component.adexpress.fxn.gff.fxn> mapFxn = fxnVarHm.fxn();
        if (mapFxn == null || mapFxn.size() <= 0 || (fxnVar = mapFxn.get(str)) == null) {
            return null;
        }
        return fxnVar.hm();
    }

    private static boolean rb(String str) {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarHm;
        List<fxn.C0153fxn> listBh;
        if (!rb() || (fxnVarHm = hm()) == null || (listBh = fxnVarHm.bh()) == null) {
            return false;
        }
        for (fxn.C0153fxn c0153fxn : listBh) {
            if (c0153fxn != null && TextUtils.equals(str, c0153fxn.fxn())) {
                return true;
            }
        }
        return false;
    }

    private static File bh(String str) throws IOException {
        if (rb()) {
            Iterator<fxn.C0153fxn> it = hm().bh().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                fxn.C0153fxn next = it.next();
                if (next.fxn() != null && next.fxn().equals(str)) {
                    File file = new File(rb.tw(), com.bytedance.sdk.component.utils.rb.fxn(next.fxn()));
                    String strFxn = com.bytedance.sdk.component.utils.rb.fxn(file);
                    if (next.kg() == null || !next.kg().equals(strFxn)) {
                        break;
                    }
                    return file;
                }
            }
        }
        return null;
    }

    public static void fxn(com.bytedance.sdk.component.adexpress.fxn.gff.hm hmVar) {
        sg.fxn().fxn(hmVar, hmVar.bh);
    }

    private static void fxn(com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVar) {
        com.bytedance.sdk.component.adexpress.hm.hm.fxn(new com.bytedance.sdk.component.tw.tw("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.fxn.kg.kg.1
            final /* synthetic */ com.bytedance.sdk.component.adexpress.fxn.gff.kg fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVar2) {
                super(str);
                kgVar = kgVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (kg.fxn) {
                    bh.fxn().fxn(kgVar, true);
                }
            }
        }, 10);
    }

    public static fxn fxn(String str, jq.fxn fxnVar, String str2, String str3) throws IOException {
        File fileBh;
        fxn fxnVar2 = new fxn();
        if (TextUtils.isEmpty(str3)) {
            fileBh = null;
        } else {
            fileBh = kg(str3, str);
            if (fileBh != null) {
                fxnVar2.fxn(1);
            }
        }
        if (fileBh == null && (fileBh = sg(str)) != null) {
            fxnVar2.fxn(3);
        }
        if (fileBh == null && (fileBh = bh(str)) != null) {
            fxnVar2.fxn(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!fxn(str, str3)) {
                fxnVar2.fxn(4);
            }
        } else if (!rb(str)) {
            fxnVar2.fxn(6);
        }
        fxnVar2.kg();
        if (fileBh != null) {
            try {
                fxnVar2.fxn(new WebResourceResponse(fxnVar.fxn(), o.moo0, new FileInputStream(fileBh)));
            } catch (Throwable unused) {
            }
        }
        return fxnVar2;
    }

    public static Set<String> kg(String str) {
        return sg.fxn().kg(str);
    }

    private static File kg(String str, String str2) throws IOException {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar;
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarHm = hm();
        if (fxnVarHm != null && rb()) {
            Map<String, com.bytedance.sdk.component.adexpress.fxn.gff.fxn> mapFxn = fxnVarHm.fxn();
            if (mapFxn.size() != 0 && (fxnVar = mapFxn.get(str)) != null) {
                Iterator<fxn.C0153fxn> it = fxnVar.bh().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    fxn.C0153fxn next = it.next();
                    if (next.fxn() != null && next.fxn().equals(str2)) {
                        File file = new File(rb.tw(), com.bytedance.sdk.component.utils.rb.fxn(next.fxn()));
                        String strFxn = com.bytedance.sdk.component.utils.rb.fxn(file);
                        if (next.kg() == null || !next.kg().equals(strFxn)) {
                            break;
                        }
                        return file;
                    }
                }
            }
        }
        return null;
    }

    public static boolean kg(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    private static boolean fxn(String str, String str2) {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarHm;
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar;
        if (!rb() || (fxnVarHm = hm()) == null) {
            return false;
        }
        Map<String, com.bytedance.sdk.component.adexpress.fxn.gff.fxn> mapFxn = fxnVarHm.fxn();
        if (mapFxn.size() == 0 || (fxnVar = mapFxn.get(str2)) == null) {
            return false;
        }
        for (fxn.C0153fxn c0153fxn : fxnVar.bh()) {
            if (c0153fxn != null && TextUtils.equals(str, c0153fxn.fxn())) {
                return true;
            }
        }
        return false;
    }

    public static boolean fxn(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }
}
