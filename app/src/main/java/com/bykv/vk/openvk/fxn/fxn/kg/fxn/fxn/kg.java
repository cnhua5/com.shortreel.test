package com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.kg.fxn.ckl;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.zu;
import com.bytedance.sdk.component.utils.dx;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg implements gff {
    private final com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff dgx;
    private File gff;
    private RandomAccessFile hie;
    private File hm;
    private long rb;
    private volatile long fxn = -2147483648L;
    private final Object kg = new Object();
    private volatile long bh = -1;

    /* renamed from: sg, reason: collision with root package name */
    private volatile int f19855sg = -100;
    private volatile boolean tw = false;
    private volatile boolean jq = false;

    public kg(Context context, com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        this.rb = 0L;
        this.hie = null;
        this.dgx = gffVar;
        try {
            this.gff = com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.kg(gffVar.rb(), gffVar.rmu());
            this.hm = com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.gff(gffVar.rb(), gffVar.rmu());
            if (hm()) {
                this.hie = new RandomAccessFile(this.hm, "r");
            } else {
                this.hie = new RandomAccessFile(this.gff, "rw");
            }
            if (hm()) {
                return;
            }
            this.rb = this.gff.length();
            fxn();
        } catch (Throwable unused) {
            gffVar.xdg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bh() throws IOException {
        synchronized (this.kg) {
            if (hm()) {
                this.dgx.xdg();
                this.dgx.rmu();
                return;
            }
            try {
            } finally {
            }
            if (!this.gff.renameTo(this.hm)) {
                throw new IOException("Error renaming file " + this.gff + " to " + this.hm + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.hie;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.hie = new RandomAccessFile(this.hm, "rw");
            this.dgx.rmu();
            this.dgx.xdg();
        }
    }

    private boolean hm() {
        return this.hm.exists();
    }

    private long rb() {
        return hm() ? this.hm.length() : this.gff.length();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn.gff
    public long gff() throws IOException {
        if (hm()) {
            this.fxn = this.hm.length();
        } else {
            synchronized (this.kg) {
                int i = 0;
                while (this.fxn == -2147483648L) {
                    try {
                        i += 15;
                        try {
                            this.kg.wait(5L);
                            if (i > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.fxn;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn.gff
    public void kg() {
        try {
            if (!this.tw) {
                this.hie.close();
            }
            File file = this.gff;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.hm;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.tw = true;
    }

    public void fxn() {
        dgx.fxn fxnVar;
        if (com.bykv.vk.openvk.fxn.fxn.fxn.gff.hm() != null) {
            fxnVar = com.bykv.vk.openvk.fxn.fxn.fxn.gff.hm().kg();
        } else {
            fxnVar = new dgx.fxn("v_cache");
        }
        long jUd = this.dgx.ud();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fxnVar.fxn(jUd, timeUnit).kg(this.dgx.dx(), timeUnit).gff(this.dgx.ums(), timeUnit);
        dgx dgxVarFxn = fxnVar.fxn();
        this.dgx.rmu();
        dgxVarFxn.fxn(new mvp.fxn().fxn("RANGE", "bytes=" + this.rb + "-").kg(this.dgx.xdg()).fxn().fxn("videoLoadWhenPlaying").fxn(9).kg()).fxn(new com.bytedance.sdk.component.kg.fxn.gff() { // from class: com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn.kg.1
            @Override // com.bytedance.sdk.component.kg.fxn.gff
            public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
                kg.this.fxn(30000, iOException.getMessage());
            }

            @Override // com.bytedance.sdk.component.kg.fxn.gff
            public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, zu zuVar) throws IOException {
                ckl cklVarBh;
                boolean z;
                if (zuVar == null) {
                    kg.this.fxn(Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE, "response is empty");
                    return;
                }
                InputStream inputStreamGff = null;
                try {
                    try {
                        kg.this.jq = zuVar.hm();
                        if (kg.this.jq) {
                            cklVarBh = zuVar.bh();
                            try {
                                if (kg.this.jq && cklVarBh != null) {
                                    kg.this.fxn = cklVarBh.fxn() + kg.this.rb;
                                    inputStreamGff = cklVarBh.gff();
                                }
                                if (inputStreamGff == null) {
                                    kg.this.fxn(Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, "input_stream is empty");
                                    if (inputStreamGff != null) {
                                        inputStreamGff.close();
                                    }
                                    if (cklVarBh != null) {
                                        cklVarBh.close();
                                    }
                                    zuVar.close();
                                    if (!kg.this.jq || kg.this.gff.length() != kg.this.fxn) {
                                        return;
                                    }
                                    kg.this.bh();
                                }
                                byte[] bArr = new byte[8192];
                                long j = kg.this.rb;
                                long j2 = 0;
                                loop0: while (true) {
                                    int i = 0;
                                    do {
                                        int i2 = inputStreamGff.read(bArr, i, 8192 - i);
                                        if (i2 == -1) {
                                            break loop0;
                                        }
                                        i += i2;
                                        j2 += i2;
                                        z = j2 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j2 == kg.this.fxn - kg.this.rb;
                                        long unused = kg.this.fxn;
                                        long unused2 = kg.this.rb;
                                        kg.this.dgx.rmu();
                                        kg.this.dgx.xdg();
                                    } while (!z);
                                    synchronized (kg.this.kg) {
                                        com.bykv.vk.openvk.fxn.fxn.kg.hm.kg.fxn(kg.this.hie, bArr, Long.valueOf(j).intValue(), i, kg.this.dgx.rmu());
                                    }
                                    j += i;
                                }
                                long unused3 = kg.this.rb;
                                long unused4 = kg.this.fxn;
                                long unused5 = kg.this.fxn;
                                long unused6 = kg.this.rb;
                                kg.this.dgx.xdg();
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    kg.this.fxn(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, th.getMessage());
                                    if (inputStreamGff != null) {
                                        inputStreamGff.close();
                                    }
                                    if (cklVarBh != null) {
                                        cklVarBh.close();
                                    }
                                    zuVar.close();
                                    if (kg.this.jq && kg.this.gff.length() == kg.this.fxn) {
                                        kg.this.bh();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    if (inputStreamGff != null) {
                                        try {
                                            inputStreamGff.close();
                                        } catch (Throwable unused7) {
                                            throw th2;
                                        }
                                    }
                                    if (cklVarBh != null) {
                                        cklVarBh.close();
                                    }
                                    zuVar.close();
                                    if (kg.this.jq && kg.this.gff.length() == kg.this.fxn) {
                                        kg.this.bh();
                                    }
                                    throw th2;
                                }
                            }
                        } else {
                            kg.this.fxn(zuVar.gff(), zuVar.rb());
                            cklVarBh = null;
                        }
                        if (inputStreamGff != null) {
                            inputStreamGff.close();
                        }
                        if (cklVarBh != null) {
                            cklVarBh.close();
                        }
                        zuVar.close();
                        if (!kg.this.jq || kg.this.gff.length() != kg.this.fxn) {
                            return;
                        }
                        kg.this.bh();
                    } catch (Throwable th3) {
                        th = th3;
                        cklVarBh = null;
                    }
                } catch (Throwable unused8) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(int i, String str) {
        JSONObject jSONObjectGff;
        this.jq = false;
        this.f19855sg = i;
        this.fxn = this.bh;
        dx.kg("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i), " ", str);
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar = this.dgx;
        if (gffVar == null || !gffVar.fxn() || (jSONObjectGff = this.dgx.gff()) == null) {
            return;
        }
        try {
            jSONObjectGff.put("error_real_code", i);
            jSONObjectGff.put("error_real_msg", str);
        } catch (Throwable th) {
            dx.fxn("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn.gff
    public int fxn(long j, byte[] bArr, int i, int i2) throws IOException {
        try {
            if (j == this.fxn) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.tw) {
                synchronized (this.kg) {
                    try {
                        if (j < rb()) {
                            this.hie.seek(j);
                            i4 = this.hie.read(bArr, i, i2);
                        } else {
                            i3 += 33;
                            this.kg.wait(33L);
                        }
                    } finally {
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar = this.dgx;
                if (gffVar != null && gffVar.fxn() && this.f19855sg != -100 && (!this.jq || this.fxn == this.bh)) {
                    throw new IOException();
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }
}
