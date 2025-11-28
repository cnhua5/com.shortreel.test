package com.bytedance.sdk.openadsdk.core.rlu.gff;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.ggo;
import com.bytedance.sdk.component.utils.rb;
import com.bytedance.sdk.component.utils.sg;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.dx.fxn.hm;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.thinkup.expressad.foundation.on.o;
import com.vungle.ads.internal.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private static volatile fxn fxn;
    private String kg;
    private final Map<jz, kg> gff = new ConcurrentHashMap();
    private final Map<String, JSONObject> hm = new ConcurrentHashMap();
    private final AtomicBoolean rb = new AtomicBoolean(false);
    private final Set<String> bh = Collections.synchronizedSet(new HashSet());

    /* renamed from: sg */
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.sg.kg.fxn> f20160sg = new ConcurrentHashMap<>();
    private final Map<String, String> tw = new ConcurrentHashMap();

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn$1 */
    public class AnonymousClass1 extends tw {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] fileArrListFiles;
            try {
                String strHm = fxn.this.hm();
                if (!TextUtils.isEmpty(strHm)) {
                    File file = new File(strHm);
                    if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                        for (File file2 : fileArrListFiles) {
                            if (file2 != null) {
                                try {
                                    File fileFxn = fxn.fxn(file2);
                                    if (fileFxn != null && fileFxn.exists()) {
                                        fxn.this.tw.put(file2.getName(), fileFxn.getAbsolutePath());
                                    }
                                    fxn.this.fxn(fxn.this.hm(fileFxn), true);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            com.bytedance.sdk.openadsdk.dx.fxn.gff.fxn().fxn(fxn.this.tw);
            fxn.this.rb.set(true);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ InterfaceC0201fxn fxn;
        final /* synthetic */ boolean kg;

        public AnonymousClass3(InterfaceC0201fxn interfaceC0201fxn, boolean z) {
            interfaceC0201fxn = interfaceC0201fxn;
            z = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0201fxn interfaceC0201fxn = interfaceC0201fxn;
            if (interfaceC0201fxn != null) {
                interfaceC0201fxn.fxn(z);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn$fxn */
    public interface InterfaceC0201fxn {
        void fxn(boolean z);
    }

    public static class kg {
        long fxn;
        long gff;
        long hm;
        long kg;

        private kg() {
        }

        public long fxn() {
            return this.kg - this.fxn;
        }

        public kg gff(long j) {
            this.gff = j;
            return this;
        }

        public kg hm(long j) {
            this.hm = j;
            return this;
        }

        public long kg() {
            return this.hm - this.gff;
        }

        public /* synthetic */ kg(AnonymousClass1 anonymousClass1) {
            this();
        }

        public kg fxn(long j) {
            this.fxn = j;
            return this;
        }

        public kg kg(long j) {
            this.kg = j;
            return this;
        }
    }

    private fxn() {
    }

    public static void gff(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    public File hm(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return rb(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private boolean rb(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public void kg() {
        if (this.rb.get()) {
            return;
        }
        yws.fxn((tw) new tw("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.1
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strHm = fxn.this.hm();
                    if (!TextUtils.isEmpty(strHm)) {
                        File file = new File(strHm);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2 != null) {
                                    try {
                                        File fileFxn = fxn.fxn(file2);
                                        if (fileFxn != null && fileFxn.exists()) {
                                            fxn.this.tw.put(file2.getName(), fileFxn.getAbsolutePath());
                                        }
                                        fxn.this.fxn(fxn.this.hm(fileFxn), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                com.bytedance.sdk.openadsdk.dx.fxn.gff.fxn().fxn(fxn.this.tw);
                fxn.this.rb.set(true);
            }
        });
    }

    private String rb() {
        if (TextUtils.isEmpty(this.kg)) {
            try {
                File file = new File(rmu.fxn().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.kg = file.getAbsolutePath();
            } catch (Throwable th) {
                dx.gff("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.kg;
    }

    public static void kg(File file) {
        gff(file);
        try {
            jq.kg().zu().fxn(file);
        } catch (Throwable unused) {
        }
    }

    public static fxn fxn() {
        if (fxn == null) {
            synchronized (fxn.class) {
                try {
                    if (fxn == null) {
                        fxn = new fxn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public String hm() {
        File file = new File(rb(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public void kg(jz jzVar) {
        if (jzVar == null || jzVar.zc() == null || TextUtils.isEmpty(jzVar.zc().rlu()) || !com.bytedance.sdk.openadsdk.ums.fxn.fxn("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.sg.kg.fxn fxnVar = this.f20160sg.get(jzVar.zc().rlu());
        if (fxnVar != null) {
            fxnVar.kg();
        }
    }

    public Map<String, String> gff() {
        return this.tw;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.sg.fxn.fxn {
        final /* synthetic */ String fxn;
        final /* synthetic */ File gff;
        final /* synthetic */ InterfaceC0201fxn hm;
        final /* synthetic */ jz kg;

        /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn$2$1 */
        public class AnonymousClass1 extends tw {
            final /* synthetic */ kg fxn;
            final /* synthetic */ com.bytedance.sdk.component.sg.kg kg;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, kg kgVar, com.bytedance.sdk.component.sg.kg kgVar2) {
                super(str);
                kgVar = kgVar;
                kgVar = kgVar2;
            }

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                boolean z;
                long jFxn;
                long jKg;
                try {
                    kg kgVar = kgVar;
                    if (kgVar != null) {
                        kgVar.gff(System.currentTimeMillis());
                    }
                    ggo.fxn(kgVar.rb().getAbsolutePath(), file.getAbsolutePath());
                    kg kgVar2 = kgVar;
                    if (kgVar2 != null) {
                        kgVar2.hm(System.currentTimeMillis());
                    }
                    kg kgVar3 = kgVar;
                    if (kgVar3 != null) {
                        jFxn = kgVar3.fxn();
                        jKg = kgVar.kg();
                    } else {
                        jFxn = 0;
                        jKg = 0;
                    }
                    com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, jFxn, jKg);
                    fxn.kg(file);
                    z = true;
                    try {
                        File fileFxn = fxn.fxn(file);
                        if (fileFxn != null && fileFxn.exists()) {
                            fxn.this.tw.put(file.getName(), fileFxn.getAbsolutePath());
                        }
                        fxn.this.fxn(fxn.this.hm(fileFxn), true);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    dx.fxn("PlayableCache", "unzip error: ", th);
                    com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -704, th.getMessage());
                    z = false;
                }
                try {
                    kgVar.rb().delete();
                } catch (Throwable unused2) {
                }
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                fxn.this.fxn(interfaceC0201fxn, z);
            }
        }

        public AnonymousClass2(String str, jz jzVar, File file, InterfaceC0201fxn interfaceC0201fxn) {
            str = str;
            jzVar = jzVar;
            file = file;
            interfaceC0201fxn = interfaceC0201fxn;
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) throws JSONException {
            fxn.this.bh.remove(str);
            fxn.this.f20160sg.remove(str);
            kg kgVar2 = (kg) fxn.this.gff.remove(jzVar);
            if (kgVar2 != null) {
                kgVar2.kg(System.currentTimeMillis());
            }
            if (kgVar.bh() && kgVar.rb() != null && kgVar.rb().exists()) {
                yws.kg((tw) new tw("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.2.1
                    final /* synthetic */ kg fxn;
                    final /* synthetic */ com.bytedance.sdk.component.sg.kg kg;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(String str, kg kgVar22, com.bytedance.sdk.component.sg.kg kgVar3) {
                        super(str);
                        kgVar = kgVar22;
                        kgVar = kgVar3;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        boolean z;
                        long jFxn;
                        long jKg;
                        try {
                            kg kgVar3 = kgVar;
                            if (kgVar3 != null) {
                                kgVar3.gff(System.currentTimeMillis());
                            }
                            ggo.fxn(kgVar.rb().getAbsolutePath(), file.getAbsolutePath());
                            kg kgVar22 = kgVar;
                            if (kgVar22 != null) {
                                kgVar22.hm(System.currentTimeMillis());
                            }
                            kg kgVar32 = kgVar;
                            if (kgVar32 != null) {
                                jFxn = kgVar32.fxn();
                                jKg = kgVar.kg();
                            } else {
                                jFxn = 0;
                                jKg = 0;
                            }
                            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, jFxn, jKg);
                            fxn.kg(file);
                            z = true;
                            try {
                                File fileFxn = fxn.fxn(file);
                                if (fileFxn != null && fileFxn.exists()) {
                                    fxn.this.tw.put(file.getName(), fileFxn.getAbsolutePath());
                                }
                                fxn.this.fxn(fxn.this.hm(fileFxn), true);
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable th) {
                            dx.fxn("PlayableCache", "unzip error: ", th);
                            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -704, th.getMessage());
                            z = false;
                        }
                        try {
                            kgVar.rb().delete();
                        } catch (Throwable unused2) {
                        }
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        fxn.this.fxn(interfaceC0201fxn, z);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, kgVar3.fxn() != 0 ? kgVar3.fxn() : -700, (String) null);
                fxn.this.fxn(interfaceC0201fxn, false);
            }
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) throws JSONException {
            fxn.this.bh.remove(str);
            fxn.this.f20160sg.remove(str);
            fxn.this.gff.remove(jzVar);
            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -700, iOException.getMessage());
            fxn.this.fxn(interfaceC0201fxn, false);
        }
    }

    public boolean fxn(jz jzVar) {
        if (this.rb.get() && jzVar != null && jzVar.zc() != null && jzVar.zc().rlu() != null) {
            try {
                if (!TextUtils.isEmpty(this.tw.get(rb.fxn(jzVar.zc().rlu())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public JSONObject fxn(File file, boolean z) {
        byte[] bArrHm;
        String strKg;
        try {
            if (!rb(file) || (bArrHm = sg.hm(file)) == null || bArrHm.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                strKg = com.bytedance.sdk.component.utils.fxn.gff(new String(bArrHm));
            } else {
                strKg = com.bytedance.sdk.component.hm.fxn.kg(new String(bArrHm), com.bytedance.sdk.openadsdk.core.fxn.kg());
            }
            if (TextUtils.isEmpty(strKg)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strKg);
            if (z && jSONObject.length() > 0) {
                this.hm.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse fxn(String str, String str2, String str3) {
        WebResourceResponse webResourceResponseFxn;
        String mimeTypeFromExtension;
        File fileFxn;
        try {
            webResourceResponseFxn = com.bytedance.sdk.openadsdk.dx.fxn.gff.fxn().fxn(str3);
        } catch (Throwable th) {
            dx.fxn("PlayableCache", "playable intercept error: ", th);
        }
        if (webResourceResponseFxn != null) {
            return webResourceResponseFxn;
        }
        if (this.rb.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if ((str3.startsWith("http://") || str3.startsWith("https://")) && str3.contains("?")) {
                    str3 = str3.split("\\?")[0];
                    if (str3.endsWith("/")) {
                        str3 = str3.substring(0, str3.length() - 1);
                    }
                }
                mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str3));
            } catch (Throwable unused) {
                mimeTypeFromExtension = null;
            }
            if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                return null;
            }
            String strFxn = rb.fxn(str);
            if (TextUtils.isEmpty(strFxn)) {
                return null;
            }
            String str4 = this.tw.get(strFxn);
            if (!TextUtils.isEmpty(str4)) {
                fileFxn = new File(str4);
            } else {
                fileFxn = fxn(new File(hm(), strFxn));
                if (fileFxn != null && fileFxn.exists()) {
                    this.tw.put(strFxn, fileFxn.getAbsolutePath());
                }
            }
            if (fileFxn != null && fileFxn.exists()) {
                String strFxn2 = fxn(str2);
                if (TextUtils.isEmpty(strFxn2)) {
                    return null;
                }
                String strReplace = str3.replace(strFxn2, "");
                if (!TextUtils.isEmpty(strReplace) && !strReplace.startsWith("https://") && !strReplace.startsWith("http://")) {
                    File file = new File(fileFxn, strReplace);
                    if (file.exists() && fxn(strFxn, strReplace, file) && file.getCanonicalPath().startsWith(fileFxn.getCanonicalPath())) {
                        return new WebResourceResponse(mimeTypeFromExtension, o.moo0, new FileInputStream(file));
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static File fxn(File file) {
        File[] fileArrListFiles;
        if (file != null && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2 != null && file2.isFile() && Constants.AD_INDEX_FILE_NAME.equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : fileArrListFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return fxn(file3);
                }
            }
        }
        return null;
    }

    private String fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            String str3 = strArrSplit[0];
            if (str3 != null && str3.endsWith(Constants.AD_INDEX_FILE_NAME)) {
                str = strArrSplit[0];
            }
        }
        return str.replace(Constants.AD_INDEX_FILE_NAME, "");
    }

    private boolean fxn(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.hm.get(str);
            if (jSONObject == null) {
                return true;
            }
            String strOptString = jSONObject.optString(str2);
            if (strOptString != null && strOptString.equalsIgnoreCase(rb.fxn(file))) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"[ByDesign4.2]BadDomainNameVerifier"})
    public void fxn(jz jzVar, InterfaceC0201fxn interfaceC0201fxn) throws JSONException {
        File file;
        if (hm.fxn().kg() && jzVar != null && com.bytedance.sdk.openadsdk.core.model.ggo.bh(jzVar) && jzVar.rrd() != null && !TextUtils.isEmpty(jzVar.rrd().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -705, "server bidding pre render");
            fxn(interfaceC0201fxn, false);
            return;
        }
        if (jzVar != null && jzVar.zc() != null && !TextUtils.isEmpty(jzVar.zc().rlu())) {
            String strRlu = jzVar.zc().rlu();
            if (this.bh.contains(strRlu)) {
                return;
            }
            this.gff.put(jzVar, new kg().fxn(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar);
            String strFxn = rb.fxn(strRlu);
            File file2 = new File(hm(), strFxn);
            String str = this.tw.get(strFxn);
            if (TextUtils.isEmpty(str)) {
                file = fxn(file2);
                if (file != null && file.exists()) {
                    this.tw.put(strFxn, file.getAbsolutePath());
                }
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -702, (String) null);
                gff(file2);
                this.gff.remove(jzVar);
                fxn(interfaceC0201fxn, true);
                return;
            }
            try {
                sg.gff(file2);
            } catch (Throwable unused) {
            }
            this.bh.add(strRlu);
            File file3 = new File(rb(), strFxn + ".zip");
            com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
            this.f20160sg.put(strRlu, fxnVarHm);
            fxnVarHm.kg(strRlu);
            fxnVarHm.fxn(file3.getParent(), file3.getName());
            fxnVarHm.fxn(7);
            fxnVarHm.fxn("playable_download");
            fxnVarHm.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.2
                final /* synthetic */ String fxn;
                final /* synthetic */ File gff;
                final /* synthetic */ InterfaceC0201fxn hm;
                final /* synthetic */ jz kg;

                /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn$2$1 */
                public class AnonymousClass1 extends tw {
                    final /* synthetic */ kg fxn;
                    final /* synthetic */ com.bytedance.sdk.component.sg.kg kg;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(String str, kg kgVar22, com.bytedance.sdk.component.sg.kg kgVar3) {
                        super(str);
                        kgVar = kgVar22;
                        kgVar = kgVar3;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        boolean z;
                        long jFxn;
                        long jKg;
                        try {
                            kg kgVar3 = kgVar;
                            if (kgVar3 != null) {
                                kgVar3.gff(System.currentTimeMillis());
                            }
                            ggo.fxn(kgVar.rb().getAbsolutePath(), file.getAbsolutePath());
                            kg kgVar22 = kgVar;
                            if (kgVar22 != null) {
                                kgVar22.hm(System.currentTimeMillis());
                            }
                            kg kgVar32 = kgVar;
                            if (kgVar32 != null) {
                                jFxn = kgVar32.fxn();
                                jKg = kgVar.kg();
                            } else {
                                jFxn = 0;
                                jKg = 0;
                            }
                            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, jFxn, jKg);
                            fxn.kg(file);
                            z = true;
                            try {
                                File fileFxn = fxn.fxn(file);
                                if (fileFxn != null && fileFxn.exists()) {
                                    fxn.this.tw.put(file.getName(), fileFxn.getAbsolutePath());
                                }
                                fxn.this.fxn(fxn.this.hm(fileFxn), true);
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable th) {
                            dx.fxn("PlayableCache", "unzip error: ", th);
                            com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -704, th.getMessage());
                            z = false;
                        }
                        try {
                            kgVar.rb().delete();
                        } catch (Throwable unused2) {
                        }
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        fxn.this.fxn(interfaceC0201fxn, z);
                    }
                }

                public AnonymousClass2(String strRlu2, jz jzVar2, File file22, InterfaceC0201fxn interfaceC0201fxn2) {
                    str = strRlu2;
                    jzVar = jzVar2;
                    file = file22;
                    interfaceC0201fxn = interfaceC0201fxn2;
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar3) throws JSONException {
                    fxn.this.bh.remove(str);
                    fxn.this.f20160sg.remove(str);
                    kg kgVar22 = (kg) fxn.this.gff.remove(jzVar);
                    if (kgVar22 != null) {
                        kgVar22.kg(System.currentTimeMillis());
                    }
                    if (kgVar3.bh() && kgVar3.rb() != null && kgVar3.rb().exists()) {
                        yws.kg((tw) new tw("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.2.1
                            final /* synthetic */ kg fxn;
                            final /* synthetic */ com.bytedance.sdk.component.sg.kg kg;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(String str2, kg kgVar222, com.bytedance.sdk.component.sg.kg kgVar32) {
                                super(str2);
                                kgVar = kgVar222;
                                kgVar = kgVar32;
                            }

                            @Override // java.lang.Runnable
                            public void run() throws JSONException {
                                boolean z;
                                long jFxn;
                                long jKg;
                                try {
                                    kg kgVar32 = kgVar;
                                    if (kgVar32 != null) {
                                        kgVar32.gff(System.currentTimeMillis());
                                    }
                                    ggo.fxn(kgVar.rb().getAbsolutePath(), file.getAbsolutePath());
                                    kg kgVar222 = kgVar;
                                    if (kgVar222 != null) {
                                        kgVar222.hm(System.currentTimeMillis());
                                    }
                                    kg kgVar322 = kgVar;
                                    if (kgVar322 != null) {
                                        jFxn = kgVar322.fxn();
                                        jKg = kgVar.kg();
                                    } else {
                                        jFxn = 0;
                                        jKg = 0;
                                    }
                                    com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, jFxn, jKg);
                                    fxn.kg(file);
                                    z = true;
                                    try {
                                        File fileFxn = fxn.fxn(file);
                                        if (fileFxn != null && fileFxn.exists()) {
                                            fxn.this.tw.put(file.getName(), fileFxn.getAbsolutePath());
                                        }
                                        fxn.this.fxn(fxn.this.hm(fileFxn), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th) {
                                    dx.fxn("PlayableCache", "unzip error: ", th);
                                    com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -704, th.getMessage());
                                    z = false;
                                }
                                try {
                                    kgVar.rb().delete();
                                } catch (Throwable unused22) {
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                fxn.this.fxn(interfaceC0201fxn, z);
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, kgVar32.fxn() != 0 ? kgVar32.fxn() : -700, (String) null);
                        fxn.this.fxn(interfaceC0201fxn, false);
                    }
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) throws JSONException {
                    fxn.this.bh.remove(str);
                    fxn.this.f20160sg.remove(str);
                    fxn.this.gff.remove(jzVar);
                    com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar, -700, iOException.getMessage());
                    fxn.this.fxn(interfaceC0201fxn, false);
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.core.rlu.gff.kg.fxn(jzVar2, -701, (String) null);
        fxn(interfaceC0201fxn2, false);
    }

    public void fxn(InterfaceC0201fxn interfaceC0201fxn, boolean z) {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.3
            final /* synthetic */ InterfaceC0201fxn fxn;
            final /* synthetic */ boolean kg;

            public AnonymousClass3(InterfaceC0201fxn interfaceC0201fxn2, boolean z2) {
                interfaceC0201fxn = interfaceC0201fxn2;
                z = z2;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0201fxn interfaceC0201fxn2 = interfaceC0201fxn;
                if (interfaceC0201fxn2 != null) {
                    interfaceC0201fxn2.fxn(z);
                }
            }
        });
    }
}
