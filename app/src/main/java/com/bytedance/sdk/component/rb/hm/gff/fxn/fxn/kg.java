package com.bytedance.sdk.component.rb.hm.gff.fxn.fxn;

import com.bytedance.sdk.component.rb.gff;
import com.bytedance.sdk.component.utils.hie;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class kg implements gff {
    private int fxn;
    private fxn kg;

    public kg(File file, long j) {
        int i = (int) j;
        this.fxn = i;
        this.kg = fxn.fxn(i, file);
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public boolean kg(String str) throws IOException {
        try {
            InputStream inputStreamFxn = this.kg.fxn(str);
            boolean z = inputStreamFxn != null;
            hie.fxn(inputStreamFxn);
            return z;
        } catch (Throwable th) {
            try {
                th.getMessage();
                return false;
            } finally {
                hie.fxn(null);
            }
        }
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    /* renamed from: kg, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] fxn(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStreamFxn;
        fxn fxnVar = this.kg;
        if (fxnVar != null && str != null) {
            try {
                inputStreamFxn = fxnVar.fxn(str);
                if (inputStreamFxn != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (IOException unused) {
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = null;
                        hie.fxn(inputStreamFxn);
                        hie.fxn(byteArrayOutputStream);
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamFxn.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                        hie.fxn(inputStreamFxn);
                        hie.fxn(byteArrayOutputStream);
                        throw th;
                    }
                } else {
                    byteArrayOutputStream = null;
                }
                if (byteArrayOutputStream != null) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    hie.fxn(inputStreamFxn);
                    hie.fxn(byteArrayOutputStream);
                    return byteArray;
                }
            } catch (IOException unused3) {
                inputStreamFxn = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th = th4;
                inputStreamFxn = null;
            }
            hie.fxn(inputStreamFxn);
            hie.fxn(byteArrayOutputStream);
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.rb.gff
    public InputStream fxn(String str) {
        fxn fxnVar = this.kg;
        if (fxnVar == null) {
            return null;
        }
        return fxnVar.fxn(str);
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    public boolean fxn(String str, byte[] bArr) {
        fxn fxnVar = this.kg;
        if (fxnVar == null || bArr == null || str == null) {
            return false;
        }
        return fxnVar.fxn(str, bArr);
    }
}
