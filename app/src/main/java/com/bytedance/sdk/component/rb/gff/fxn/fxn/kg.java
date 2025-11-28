package com.bytedance.sdk.component.rb.gff.fxn.fxn;

import android.util.Log;
import com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn;
import com.bytedance.sdk.component.utils.hie;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class kg implements com.bytedance.sdk.component.rb.gff {
    private long fxn;
    private fxn kg;

    public kg(File file, long j, ExecutorService executorService) {
        this.fxn = j;
        try {
            this.kg = fxn.fxn(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.toString());
        }
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public boolean kg(String str) throws IOException {
        try {
            try {
                fxn.gff gffVarFxn = this.kg.fxn(str);
                boolean z = gffVarFxn != null;
                hie.fxn(gffVarFxn);
                return z;
            } catch (IOException e) {
                Log.w("LruCountDiskCache", e.getMessage());
                hie.fxn(null);
                return false;
            }
        } catch (Throwable th) {
            hie.fxn(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.io.InputStream] */
    @Override // com.bytedance.sdk.component.rb.fxn
    /* renamed from: kg, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] fxn(String str) throws Throwable {
        Closeable closeable;
        Closeable closeable2;
        ByteArrayOutputStream byteArrayOutputStream;
        fxn fxnVar = this.kg;
        Closeable closeable3 = null;
        if (fxnVar != null) {
            try {
                if (str != 0) {
                    try {
                        fxn.gff gffVarFxn = fxnVar.fxn((String) str);
                        if (gffVarFxn == null) {
                            hie.fxn(null);
                            hie.fxn(null);
                            return null;
                        }
                        str = gffVarFxn.fxn(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                            } catch (IOException e) {
                                e = e;
                                byteArrayOutputStream = null;
                                closeable2 = str;
                                Log.w("LruCountDiskCache", e.toString());
                                hie.fxn(closeable2);
                                hie.fxn(byteArrayOutputStream);
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                closeable3 = str;
                                hie.fxn(closeable3);
                                hie.fxn(closeable);
                                throw th;
                            }
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = str.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            } catch (IOException e2) {
                                e = e2;
                                closeable2 = str;
                                Log.w("LruCountDiskCache", e.toString());
                                hie.fxn(closeable2);
                                hie.fxn(byteArrayOutputStream);
                                return null;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        hie.fxn(str);
                        hie.fxn(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e3) {
                        e = e3;
                        closeable2 = null;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        hie.fxn(closeable3);
                        hie.fxn(closeable);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.rb.gff
    public InputStream fxn(String str) throws Throwable {
        fxn fxnVar = this.kg;
        if (fxnVar == null) {
            return null;
        }
        try {
            fxn.gff gffVarFxn = fxnVar.fxn(str);
            if (gffVarFxn != null) {
                return gffVarFxn.fxn(0);
            }
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.rb.fxn
    public boolean fxn(String str, byte[] bArr) throws Throwable {
        Closeable closeable;
        fxn fxnVar = this.kg;
        if (fxnVar == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable2 = null;
        fxn.C0161fxn c0161fxn = null;
        try {
            try {
                fxn.C0161fxn c0161fxnKg = fxnVar.kg(str);
                try {
                    if (c0161fxnKg == null) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                        hie.fxn(null);
                        return false;
                    }
                    OutputStream outputStreamFxn = c0161fxnKg.fxn(0);
                    if (outputStreamFxn == fxn.gff) {
                        Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                        hie.fxn(outputStreamFxn);
                        return false;
                    }
                    outputStreamFxn.write(bArr);
                    c0161fxnKg.fxn();
                    this.kg.fxn();
                    hie.fxn(outputStreamFxn);
                    return true;
                } catch (IOException e) {
                    e = e;
                    closeable = null;
                    c0161fxn = c0161fxnKg;
                    try {
                        Log.w("LruCountDiskCache", e.toString());
                        if (c0161fxn != null) {
                            try {
                                c0161fxn.kg();
                            } catch (IOException unused) {
                            }
                        }
                        hie.fxn(closeable);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = closeable;
                        hie.fxn(closeable2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                hie.fxn(closeable2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            closeable = null;
        }
    }
}
