package com.bytedance.sdk.component.sg.kg;

import android.text.TextUtils;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.zu;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes3.dex */
public class fxn extends gff {
    public File fxn;
    private volatile boolean hie;
    public File kg;

    public fxn(dgx dgxVar) {
        super(dgxVar);
    }

    public static long bh(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                return Long.valueOf(str).longValue();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public static boolean rb(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    public static boolean sg(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* renamed from: com.bytedance.sdk.component.sg.kg.fxn$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.kg.fxn.gff {
        final /* synthetic */ com.bytedance.sdk.component.sg.fxn.fxn fxn;
        final /* synthetic */ long kg;

        public AnonymousClass1(com.bytedance.sdk.component.sg.fxn.fxn fxnVar, long j) {
            fxnVar = fxnVar;
            j = j;
        }

        @Override // com.bytedance.sdk.component.kg.fxn.gff
        public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
            com.bytedance.sdk.component.sg.fxn.fxn fxnVar = fxnVar;
            if (fxnVar != null) {
                fxnVar.fxn(fxn.this, iOException);
            }
            fxn.this.rb();
        }

        /* JADX WARN: Removed duplicated region for block: B:188:0x015c A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:178:0x012f, B:180:0x013d, B:182:0x0141, B:185:0x014b, B:186:0x0152, B:188:0x015c, B:190:0x0168, B:193:0x0179, B:196:0x0184, B:197:0x018b, B:192:0x0170, B:199:0x018e, B:201:0x0196, B:204:0x01a2, B:206:0x01ac, B:208:0x01b8, B:210:0x01c4, B:211:0x01d3, B:212:0x01e0, B:215:0x01fa), top: B:248:0x012f }] */
        /* JADX WARN: Removed duplicated region for block: B:262:0x018c A[SYNTHETIC] */
        @Override // com.bytedance.sdk.component.kg.fxn.gff
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void fxn(com.bytedance.sdk.component.kg.fxn.kg r21, com.bytedance.sdk.component.kg.fxn.zu r22) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 580
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.sg.kg.fxn.AnonymousClass1.fxn(com.bytedance.sdk.component.kg.fxn.kg, com.bytedance.sdk.component.kg.fxn.zu):void");
        }
    }

    public void fxn(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.fxn = new File(str, str2);
        this.kg = new File(str, str2 + ".temp");
    }

    @Override // com.bytedance.sdk.component.sg.kg.gff
    public void kg() {
        this.hie = true;
        super.kg();
    }

    public void rb() {
        try {
            this.fxn.delete();
        } catch (Throwable unused) {
        }
        try {
            this.kg.delete();
        } catch (Throwable unused2) {
        }
    }

    public void fxn(com.bytedance.sdk.component.sg.fxn.fxn fxnVar) {
        File file = this.fxn;
        if (file == null || this.kg == null) {
            if (fxnVar != null) {
                fxnVar.fxn(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.fxn.length() != 0 && fxnVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.sg.kg kgVar = new com.bytedance.sdk.component.sg.kg(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            kgVar.fxn(this.fxn);
            fxnVar.fxn(this, kgVar);
            return;
        }
        long length = this.kg.length();
        long j = length >= 0 ? length : 0L;
        mvp.fxn fxnVar2 = new mvp.fxn();
        fxnVar2.fxn((Object) gff());
        kg(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.tw)) {
            fxnVar.fxn(this, new IOException("Url is Empty"));
            return;
        }
        try {
            fxnVar2.kg(this.tw);
            if (!TextUtils.isEmpty(this.rb)) {
                fxnVar2.fxn(this.rb);
            }
            int i = this.bh;
            if (i > 0) {
                fxnVar2.fxn(i);
            }
            fxn(fxnVar2);
            com.bytedance.sdk.component.kg.fxn.kg kgVarFxn = this.gff.fxn(fxnVar2.fxn().kg());
            if (kgVarFxn == null) {
                fxnVar.fxn(this, new IOException("new call error"));
            } else {
                kgVarFxn.fxn(new com.bytedance.sdk.component.kg.fxn.gff() { // from class: com.bytedance.sdk.component.sg.kg.fxn.1
                    final /* synthetic */ com.bytedance.sdk.component.sg.fxn.fxn fxn;
                    final /* synthetic */ long kg;

                    public AnonymousClass1(com.bytedance.sdk.component.sg.fxn.fxn fxnVar3, long j2) {
                        fxnVar = fxnVar3;
                        j = j2;
                    }

                    @Override // com.bytedance.sdk.component.kg.fxn.gff
                    public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar2, IOException iOException) {
                        com.bytedance.sdk.component.sg.fxn.fxn fxnVar3 = fxnVar;
                        if (fxnVar3 != null) {
                            fxnVar3.fxn(fxn.this, iOException);
                        }
                        fxn.this.rb();
                    }

                    @Override // com.bytedance.sdk.component.kg.fxn.gff
                    public void fxn(com.bytedance.sdk.component.kg.fxn.kg v, zu v2) throws IOException {
                        /*
                            Method dump skipped, instructions count: 580
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.sg.kg.fxn.AnonymousClass1.fxn(com.bytedance.sdk.component.kg.fxn.kg, com.bytedance.sdk.component.kg.fxn.zu):void");
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            fxnVar3.fxn(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x0133 A[PHI: r10
  0x0133: PHI (r10v4 long) = (r10v3 long), (r10v8 long) binds: [B:234:0x00f9, B:237:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x01d6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.sg.kg fxn() {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.sg.kg.fxn.fxn():com.bytedance.sdk.component.sg.kg");
    }
}
