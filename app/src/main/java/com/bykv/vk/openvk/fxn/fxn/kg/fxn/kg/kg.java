package com.bykv.vk.openvk.fxn.fxn.kg.fxn.kg;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn;
import com.bytedance.sdk.component.kg.fxn.ckl;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.zu;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class kg {
    private Context fxn;
    private File hm;
    private com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff kg;
    private File rb;
    private volatile boolean gff = false;
    private final List<fxn.InterfaceC0125fxn> bh = new ArrayList();

    /* renamed from: sg */
    private volatile boolean f19856sg = false;

    public kg(Context context, com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        this.hm = null;
        this.rb = null;
        this.fxn = context;
        this.kg = gffVar;
        this.hm = com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.kg(gffVar.rb(), gffVar.rmu());
        this.rb = com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.gff(gffVar.rb(), gffVar.rmu());
    }

    /* renamed from: com.bykv.vk.openvk.fxn.fxn.kg.fxn.kg.kg$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.kg.fxn.gff {
        final /* synthetic */ long fxn;

        public AnonymousClass1(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.component.kg.fxn.gff
        public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
            kg kgVar2 = kg.this;
            kgVar2.fxn(kgVar2.kg, 601, iOException.getMessage());
            gff.fxn(kg.this.kg);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v3 */
        @Override // com.bytedance.sdk.component.kg.fxn.gff
        public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, zu zuVar) throws IOException {
            InputStream inputStreamGff;
            Closeable closeable;
            ckl cklVarBh;
            RandomAccessFile randomAccessFile;
            long jFxn;
            long j = j;
            ckl cklVar = null;
            try {
            } catch (Throwable th) {
                th = th;
                inputStreamGff = null;
                closeable = null;
            }
            if (zuVar != null) {
                boolean zHm = zuVar.hm();
                if (!zHm) {
                    kg kgVar2 = kg.this;
                    kgVar2.fxn(kgVar2.kg, zuVar.gff(), zuVar.rb());
                    kg.this.fxn((Closeable) null);
                    kg.this.fxn((Closeable) null);
                    kg.this.fxn(cklVar);
                    kg.this.fxn(zuVar);
                    kg.this.kg.xdg();
                    kg.this.kg.bh();
                    gff.fxn(kg.this.kg);
                }
                cklVarBh = zuVar.bh();
                try {
                    cklVarBh = zuVar.bh();
                    if (!zHm || cklVarBh == null) {
                        inputStreamGff = null;
                        jFxn = 0;
                    } else {
                        jFxn = j + cklVarBh.fxn();
                        inputStreamGff = cklVarBh.gff();
                    }
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = cklVar;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamGff = null;
                    randomAccessFile = 0;
                }
                if (inputStreamGff == null) {
                    kg kgVar3 = kg.this;
                    kgVar3.fxn(kgVar3.kg, zuVar.gff(), zuVar.rb());
                } else {
                    randomAccessFile = new RandomAccessFile(kg.this.hm, "rw");
                    try {
                        byte[] bArr = new byte[8192];
                        int i = 0;
                        long j2 = 0;
                        while (true) {
                            int i2 = inputStreamGff.read(bArr, i, 8192 - i);
                            if (i2 != -1) {
                                if (kg.this.gff) {
                                    kg kgVar4 = kg.this;
                                    kgVar4.kg(kgVar4.kg, zuVar.gff());
                                    kg.this.fxn(randomAccessFile);
                                    break;
                                } else {
                                    i += i2;
                                    j2 += i2;
                                    if (j2 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j2 == jFxn - j) {
                                        com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.fxn(randomAccessFile, bArr, Long.valueOf(j).intValue(), i, kg.this.kg.rmu());
                                        j += i;
                                        i = 0;
                                    }
                                }
                            } else {
                                if (kg.this.kg.rlu() && jFxn == kg.this.hm.length()) {
                                    kg.this.rb();
                                }
                                kg kgVar5 = kg.this;
                                kgVar5.fxn(kgVar5.kg, zuVar.gff());
                                cklVar = randomAccessFile;
                            }
                        }
                        kg.this.fxn(inputStreamGff);
                        kg.this.fxn(cklVarBh);
                    } catch (Throwable th4) {
                        th = th4;
                        cklVar = cklVarBh;
                        closeable = randomAccessFile;
                        try {
                            kg.this.hm();
                            kg kgVar6 = kg.this;
                            kgVar6.fxn(kgVar6.kg, zuVar != null ? zuVar.gff() : 601, th.getMessage());
                            kg.this.fxn(closeable);
                            kg.this.fxn(inputStreamGff);
                            kg.this.fxn(cklVar);
                            kg.this.fxn(zuVar);
                            kg.this.kg.xdg();
                            kg.this.kg.bh();
                            gff.fxn(kg.this.kg);
                        } catch (Throwable th5) {
                            kg.this.fxn(closeable);
                            kg.this.fxn(inputStreamGff);
                            kg.this.fxn(cklVar);
                            kg.this.fxn(zuVar);
                            kg.this.kg.xdg();
                            kg.this.kg.bh();
                            gff.fxn(kg.this.kg);
                            throw th5;
                        }
                    }
                    kg.this.fxn(zuVar);
                    kg.this.kg.xdg();
                    kg.this.kg.bh();
                    gff.fxn(kg.this.kg);
                }
            } else {
                kg kgVar7 = kg.this;
                kgVar7.fxn(kgVar7.kg, 601, "Network link failed.");
                cklVarBh = null;
                inputStreamGff = null;
            }
            kg.this.fxn(cklVar);
            kg.this.fxn(inputStreamGff);
            kg.this.fxn(cklVarBh);
            kg.this.fxn(zuVar);
            kg.this.kg.xdg();
            kg.this.kg.bh();
            gff.fxn(kg.this.kg);
        }
    }

    private void gff() {
        dgx.fxn fxnVarKg = com.bykv.vk.openvk.fxn.fxn.fxn.gff.hm() != null ? com.bykv.vk.openvk.fxn.fxn.fxn.gff.hm().kg() : new dgx.fxn("v_preload");
        long jUd = this.kg.ud();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fxnVarKg.fxn(jUd, timeUnit).kg(this.kg.dx(), timeUnit).gff(this.kg.ums(), timeUnit);
        dgx dgxVarFxn = fxnVarKg.fxn();
        mvp.fxn fxnVar = new mvp.fxn();
        long length = this.hm.length();
        int iBh = this.kg.bh();
        boolean zRlu = this.kg.rlu();
        int iHm = this.kg.hm();
        if (iHm > 0) {
            if (iHm >= this.kg.mvp()) {
                zRlu = true;
            } else {
                iBh = iHm;
            }
        }
        fxnVar.fxn("videoPreload").fxn(6);
        if (zRlu) {
            fxnVar.fxn("RANGE", "bytes=" + length + "-").kg(this.kg.xdg()).fxn().kg();
        } else {
            fxnVar.fxn("RANGE", "bytes=" + length + "-" + iBh).kg(this.kg.xdg()).fxn().kg();
        }
        dgxVarFxn.fxn(fxnVar.kg()).fxn(new com.bytedance.sdk.component.kg.fxn.gff() { // from class: com.bykv.vk.openvk.fxn.fxn.kg.fxn.kg.kg.1
            final /* synthetic */ long fxn;

            public AnonymousClass1(long length2) {
                j = length2;
            }

            @Override // com.bytedance.sdk.component.kg.fxn.gff
            public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
                kg kgVar2 = kg.this;
                kgVar2.fxn(kgVar2.kg, 601, iOException.getMessage());
                gff.fxn(kg.this.kg);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r13v3 */
            @Override // com.bytedance.sdk.component.kg.fxn.gff
            public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, zu zuVar) throws IOException {
                InputStream inputStreamGff;
                Closeable closeable;
                ckl cklVarBh;
                RandomAccessFile randomAccessFile;
                long jFxn;
                long j = j;
                ckl cklVar = null;
                try {
                } catch (Throwable th) {
                    th = th;
                    inputStreamGff = null;
                    closeable = null;
                }
                if (zuVar != null) {
                    boolean zHm = zuVar.hm();
                    if (!zHm) {
                        kg kgVar2 = kg.this;
                        kgVar2.fxn(kgVar2.kg, zuVar.gff(), zuVar.rb());
                        kg.this.fxn((Closeable) null);
                        kg.this.fxn((Closeable) null);
                        kg.this.fxn(cklVar);
                        kg.this.fxn(zuVar);
                        kg.this.kg.xdg();
                        kg.this.kg.bh();
                        gff.fxn(kg.this.kg);
                    }
                    cklVarBh = zuVar.bh();
                    try {
                        cklVarBh = zuVar.bh();
                        if (!zHm || cklVarBh == null) {
                            inputStreamGff = null;
                            jFxn = 0;
                        } else {
                            jFxn = j + cklVarBh.fxn();
                            inputStreamGff = cklVarBh.gff();
                        }
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile = cklVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamGff = null;
                        randomAccessFile = 0;
                    }
                    if (inputStreamGff == null) {
                        kg kgVar3 = kg.this;
                        kgVar3.fxn(kgVar3.kg, zuVar.gff(), zuVar.rb());
                    } else {
                        randomAccessFile = new RandomAccessFile(kg.this.hm, "rw");
                        try {
                            byte[] bArr = new byte[8192];
                            int i = 0;
                            long j2 = 0;
                            while (true) {
                                int i2 = inputStreamGff.read(bArr, i, 8192 - i);
                                if (i2 != -1) {
                                    if (kg.this.gff) {
                                        kg kgVar4 = kg.this;
                                        kgVar4.kg(kgVar4.kg, zuVar.gff());
                                        kg.this.fxn(randomAccessFile);
                                        break;
                                    } else {
                                        i += i2;
                                        j2 += i2;
                                        if (j2 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j2 == jFxn - j) {
                                            com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.fxn(randomAccessFile, bArr, Long.valueOf(j).intValue(), i, kg.this.kg.rmu());
                                            j += i;
                                            i = 0;
                                        }
                                    }
                                } else {
                                    if (kg.this.kg.rlu() && jFxn == kg.this.hm.length()) {
                                        kg.this.rb();
                                    }
                                    kg kgVar5 = kg.this;
                                    kgVar5.fxn(kgVar5.kg, zuVar.gff());
                                    cklVar = randomAccessFile;
                                }
                            }
                            kg.this.fxn(inputStreamGff);
                            kg.this.fxn(cklVarBh);
                        } catch (Throwable th4) {
                            th = th4;
                            cklVar = cklVarBh;
                            closeable = randomAccessFile;
                            try {
                                kg.this.hm();
                                kg kgVar6 = kg.this;
                                kgVar6.fxn(kgVar6.kg, zuVar != null ? zuVar.gff() : 601, th.getMessage());
                                kg.this.fxn(closeable);
                                kg.this.fxn(inputStreamGff);
                                kg.this.fxn(cklVar);
                                kg.this.fxn(zuVar);
                                kg.this.kg.xdg();
                                kg.this.kg.bh();
                                gff.fxn(kg.this.kg);
                            } catch (Throwable th5) {
                                kg.this.fxn(closeable);
                                kg.this.fxn(inputStreamGff);
                                kg.this.fxn(cklVar);
                                kg.this.fxn(zuVar);
                                kg.this.kg.xdg();
                                kg.this.kg.bh();
                                gff.fxn(kg.this.kg);
                                throw th5;
                            }
                        }
                        kg.this.fxn(zuVar);
                        kg.this.kg.xdg();
                        kg.this.kg.bh();
                        gff.fxn(kg.this.kg);
                    }
                } else {
                    kg kgVar7 = kg.this;
                    kgVar7.fxn(kgVar7.kg, 601, "Network link failed.");
                    cklVarBh = null;
                    inputStreamGff = null;
                }
                kg.this.fxn(cklVar);
                kg.this.fxn(inputStreamGff);
                kg.this.fxn(cklVarBh);
                kg.this.fxn(zuVar);
                kg.this.kg.xdg();
                kg.this.kg.bh();
                gff.fxn(kg.this.kg);
            }
        });
    }

    public void hm() {
        try {
            this.rb.delete();
            this.hm.delete();
        } catch (Throwable unused) {
        }
    }

    public void rb() {
        try {
            if (this.hm.renameTo(this.rb)) {
                return;
            }
            throw new IOException("Error renaming file " + this.hm + " to " + this.rb + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean kg() {
        if (this.rb.exists()) {
            return true;
        }
        if (!this.kg.rlu()) {
            if (this.hm.length() >= this.kg.bh()) {
                return true;
            }
            if (this.kg.hm() > 0 && this.hm.length() >= this.kg.hm()) {
                return true;
            }
        }
        return false;
    }

    public void fxn(fxn.InterfaceC0125fxn interfaceC0125fxn) {
        if (this.f19856sg) {
            synchronized (fxn.InterfaceC0125fxn.class) {
                this.bh.add(interfaceC0125fxn);
            }
            return;
        }
        this.bh.add(interfaceC0125fxn);
        if (kg()) {
            this.kg.tw(1);
            fxn(this.kg, 200);
            gff.fxn(this.kg);
        } else {
            this.f19856sg = true;
            this.kg.tw(0);
            gff();
        }
    }

    public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
        synchronized (fxn.InterfaceC0125fxn.class) {
            try {
                for (fxn.InterfaceC0125fxn interfaceC0125fxn : this.bh) {
                    if (interfaceC0125fxn != null) {
                        interfaceC0125fxn.kg(gffVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void fxn(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff fxn() {
        return this.kg;
    }

    public void fxn(boolean z) {
        this.gff = z;
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
        synchronized (fxn.InterfaceC0125fxn.class) {
            try {
                for (fxn.InterfaceC0125fxn interfaceC0125fxn : this.bh) {
                    if (interfaceC0125fxn != null) {
                        interfaceC0125fxn.fxn(gffVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
        synchronized (fxn.InterfaceC0125fxn.class) {
            try {
                for (fxn.InterfaceC0125fxn interfaceC0125fxn : this.bh) {
                    if (interfaceC0125fxn != null) {
                        interfaceC0125fxn.fxn(gffVar, i, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
