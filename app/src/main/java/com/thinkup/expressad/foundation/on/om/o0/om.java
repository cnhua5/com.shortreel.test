package com.thinkup.expressad.foundation.on.om.o0;

import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.n0;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class om extends mm<String> {
    private static final String n = "om";
    private Map<String, String> o0;
    private String om;
    private com.thinkup.expressad.foundation.on.om.n.m[] oo;

    private om(int i, String str, Map<String, String> map, com.thinkup.expressad.foundation.on.om.n.m[] mVarArr, com.thinkup.expressad.foundation.on.om.oo<String> ooVar) {
        super(i, str, ooVar);
        this.om = "---------Ij5ei4KM7KM7ae0KM7cH2ae0Ij5Ef1";
        this.o0 = map;
        this.oo = mVarArr;
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final byte[] m0() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.o0.entrySet()) {
            sb.append("--");
            sb.append(this.om);
            sb.append("\r\n");
            sb.append("Content-Disposition: form-data; name=\"" + entry.getKey() + "\"\r\n\r\n");
            sb.append(entry.getValue());
            sb.append("\r\n");
        }
        return sb.toString().getBytes();
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final void mo() {
        super.mo();
        HashMap map = new HashMap();
        map.put("Content-Type", "multipart/form-data; boundary=" + this.om);
        o((Map<String, String>) map);
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final void o(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = (DataOutputStream) outputStream;
        try {
            try {
                try {
                    com.thinkup.expressad.foundation.on.om.n.m[] mVarArr = this.oo;
                    if (mVarArr != null) {
                        for (com.thinkup.expressad.foundation.on.om.n.m mVar : mVarArr) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("--");
                            sb.append(this.om);
                            sb.append("\r\n");
                            sb.append("Content-Disposition: form-data;name=\"" + mVar.om() + "\";filename=\"" + mVar.oo() + "\"\r\n");
                            StringBuilder sb2 = new StringBuilder("Content-Type: ");
                            sb2.append(mVar.on());
                            sb2.append("\r\n\r\n");
                            sb.append(sb2.toString());
                            dataOutputStream.write(sb.toString().getBytes());
                            if (mVar.n() != null) {
                                byte[] bArr = new byte[1024];
                                int i = 0;
                                while (true) {
                                    int i2 = mVar.n().read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    dataOutputStream.write(bArr, 0, i2);
                                    i += i2;
                                    com.thinkup.expressad.foundation.on.om.oo<T> ooVar = this.m;
                                    if (ooVar != 0) {
                                        ooVar.o(mVar.o(), i);
                                    }
                                }
                                mVar.n().close();
                            } else {
                                dataOutputStream.write(mVar.o0(), 0, mVar.o0().length);
                            }
                            dataOutputStream.write("\r\n".getBytes());
                        }
                    }
                    dataOutputStream.writeBytes("--" + this.om + "--\r\n");
                    dataOutputStream.flush();
                    dataOutputStream.close();
                } catch (IOException e) {
                    e.getMessage();
                    this.m.o(new com.thinkup.expressad.foundation.on.om.o.o(2, null));
                    dataOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final n0<String> o(com.thinkup.expressad.foundation.on.om.om.n nVar) {
        try {
            return n0.o(new String(nVar.m, com.thinkup.expressad.foundation.on.om.on.o0.o(nVar.o0)), nVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return n0.o(new com.thinkup.expressad.foundation.on.om.o.o(8, nVar));
        }
    }
}
