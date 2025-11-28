package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ums;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.io.File;
import java.io.FileFilter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class fxn {
    private static final HashMap<String, fxn> fxn = new HashMap<>();
    private static final HashMap<String, C0175fxn> kg = new HashMap<>();
    private final Map<jz, Long> bh = Collections.synchronizedMap(new HashMap());

    @SuppressLint({"StaticFieldLeak"})
    private final Context gff;
    private final C0175fxn hm;
    private final String rb;

    private fxn(Context context, String str) {
        this.gff = context;
        C0175fxn c0175fxn = kg.get(str);
        this.hm = c0175fxn == null ? new C0175fxn(str) : c0175fxn;
        this.rb = str;
    }

    public void gff(String str) {
        this.hm.bh(str);
    }

    public boolean hm(String str) {
        return this.hm.sg(str);
    }

    public String kg(String str) {
        try {
            String strKg = this.hm.kg(str);
            if (TextUtils.isEmpty(strKg)) {
                return null;
            }
            return strKg;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.common.fxn$fxn, reason: collision with other inner class name */
    public static class C0175fxn {
        protected final String fxn;

        /* renamed from: sg, reason: collision with root package name */
        private final HashSet<String> f20069sg = new HashSet<>();
        String kg = "material_data";
        String gff = "has_played";
        String hm = "create_time";
        String rb = "in_use_process";
        String bh = "req_id";

        public C0175fxn(String str) {
            this.fxn = TextUtils.isEmpty(str) ? "" : str;
        }

        public void bh(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(fxn(str), this.rb, ums.kg(com.bytedance.sdk.openadsdk.core.rmu.fxn()));
                this.f20069sg.add(str);
            } catch (Throwable unused) {
            }
        }

        public String fxn(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.fxn + "_cache_" + str;
        }

        public String gff(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.hm.hm.kg(fxn(str), this.bh, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public long hm(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(fxn(str), this.hm, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public String kg(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.hm.hm.kg(fxn(str), this.kg, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public boolean rb(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(fxn(str), this.gff, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public boolean sg(String str) {
            String strFxn;
            String strKg;
            try {
                strFxn = fxn(str);
                strKg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg(strFxn, this.rb, "");
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(strKg)) {
                return false;
            }
            if (strKg.equals(ums.kg(com.bytedance.sdk.openadsdk.core.rmu.fxn())) && !this.f20069sg.contains(str)) {
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(strFxn, this.rb, "");
                return false;
            }
            return true;
        }

        public void tw(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(fxn(str));
                this.f20069sg.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void fxn(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strFxn = fxn(codeId);
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(strFxn, this.gff, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(strFxn, this.hm, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(strFxn, this.kg, str);
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(strFxn, this.rb, "");
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn(strFxn, this.bh, str2);
                this.f20069sg.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public static fxn fxn(String str) {
        fxn fxnVar;
        HashMap<String, fxn> map = fxn;
        fxn fxnVar2 = map.get(str);
        if (fxnVar2 != null) {
            return fxnVar2;
        }
        synchronized (fxn.class) {
            try {
                fxnVar = map.get(str);
                if (fxnVar == null) {
                    fxnVar = new fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str);
                    map.put(str, fxnVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fxnVar;
    }

    private String kg() {
        return CacheDirFactory.getICacheDir(0).fxn();
    }

    public static void fxn(String str, C0175fxn c0175fxn) {
        kg.put(str, c0175fxn);
    }

    public void fxn(String str, jz jzVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strGff = this.hm.gff(str);
        String strEtc = jzVar != null ? jzVar.etc() : "";
        if (TextUtils.isEmpty(strGff) || TextUtils.isEmpty(strEtc) || strGff.equals(strEtc)) {
            this.hm.tw(str);
        }
    }

    public void fxn() {
        String str;
        File[] fileArrListFiles;
        try {
            boolean zSg = com.bytedance.sdk.openadsdk.core.jq.sg(this.rb);
            if (zSg) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.gff.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.fxn.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(fxn.this.rb);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zSg) {
                        try {
                            com.bytedance.sdk.component.utils.sg.gff(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.gff.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(kg());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.sg.gff(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    public void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        jz jzVarBh;
        if ((fxnVar != null && fxnVar.bh() != null && fxnVar.bh().xir()) || fxnVar == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (jzVarBh = fxnVar.bh()) == null || jzVarBh.rnc() == 2) {
            return;
        }
        try {
            this.hm.fxn(adSlot, fxnVar.zu(), fxnVar.kg());
        } catch (Throwable unused) {
        }
    }

    public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, boolean z) {
        if (fxnVar == null || !fxnVar.rb()) {
            return false;
        }
        if (z) {
            Iterator<jz> it = fxnVar.hm().iterator();
            while (it.hasNext()) {
                if (!fxn(it.next())) {
                    it.remove();
                }
            }
        }
        return fxnVar.rb();
    }

    public String fxn(String str, long j) {
        long jHm = this.hm.hm(str);
        boolean zRb = this.hm.rb(str);
        if (System.currentTimeMillis() - jHm >= j || zRb) {
            return null;
        }
        return kg(str);
    }

    private boolean fxn(jz jzVar) {
        if (jzVar != null) {
            return ggo.gff(jzVar) || jzVar.zc() != null;
        }
        return false;
    }
}
