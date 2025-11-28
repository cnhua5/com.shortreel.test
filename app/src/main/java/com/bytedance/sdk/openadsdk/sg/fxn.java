package com.bytedance.sdk.openadsdk.sg;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.kg.fxn.bh;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.gff;
import com.bytedance.sdk.component.kg.fxn.jq;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.rb;
import com.bytedance.sdk.component.kg.fxn.rlu;
import com.bytedance.sdk.component.kg.fxn.zu;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class fxn implements INetWork {
    protected dgx fxn;
    protected dgx kg;

    public fxn() {
        dgx.fxn fxnVar = new dgx.fxn();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.fxn = fxnVar.fxn(10L, timeUnit).kg(10L, timeUnit).gff(10L, timeUnit).fxn();
        this.kg = new dgx.fxn().fxn(10L, timeUnit).kg(30L, timeUnit).gff(30L, timeUnit).fxn();
    }

    private Map<String, String> fxn(bh bhVar) {
        if (bhVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < bhVar.fxn(); i++) {
            map.put(bhVar.fxn(i), bhVar.kg(i));
        }
        return map;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        zu zuVarKg = this.fxn.fxn(new mvp.fxn().fxn().kg(str).fxn("gecko").kg()).kg();
        return new Response(fxn(zuVarKg.sg()), zuVarKg.gff() == 200 ? zuVarKg.bh().kg() : null, zuVarKg.gff(), zuVarKg.rb());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        rb.fxn fxnVar = new rb.fxn();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                fxnVar.fxn((String) pair.first, (String) pair.second);
            }
        }
        zu zuVarKg = this.fxn.fxn(new mvp.fxn().kg(str).fxn((rlu) fxnVar.fxn()).fxn("gecko").kg()).kg();
        return new Response(fxn(zuVarKg.sg()), zuVarKg.gff() == 200 ? zuVarKg.bh().kg() : null, zuVarKg.gff(), zuVarKg.rb());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0044: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:69), block:B:12:0x0044 */
    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        Exception e;
        Closeable closeable;
        Closeable closeable2 = null;
        int i = 0;
        try {
            try {
                try {
                    zu zuVarKg = this.kg.fxn(new mvp.fxn().fxn().fxn("gecko").kg(str).kg()).kg();
                    int iGff = zuVarKg.gff();
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(zuVarKg.bh().gff());
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i2 = bufferedInputStream.read(bArr, 0, 2048);
                                if (i2 == -1) {
                                    CloseableUtils.close(bufferedInputStream);
                                    return;
                                }
                                bufferOutputStream.write(bArr, 0, i2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            i = iGff;
                            throw new RuntimeException("downloadFile failed, code: " + i + ", url:" + str + ", caused by:" + e.getMessage(), e);
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th) {
                    th = th;
                    CloseableUtils.close(closeable2);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.fxn.fxn(new mvp.fxn().fxn().kg(str).fxn("gecko").kg()).fxn(new gff() { // from class: com.bytedance.sdk.openadsdk.sg.fxn.1
            @Override // com.bytedance.sdk.component.kg.fxn.gff
            public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, zu zuVar) throws IOException {
            }

            @Override // com.bytedance.sdk.component.kg.fxn.gff
            public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
            }
        });
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        zu zuVarKg = this.fxn.fxn(new mvp.fxn().kg(str).fxn(rlu.fxn(jq.fxn("application/json; charset=utf-8"), str2)).fxn("gecko").kg()).kg();
        return new Response(fxn(zuVarKg.sg()), zuVarKg.gff() == 200 ? zuVarKg.bh().kg() : null, zuVarKg.gff(), zuVarKg.rb());
    }
}
