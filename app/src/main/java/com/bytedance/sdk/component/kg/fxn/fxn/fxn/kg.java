package com.bytedance.sdk.component.kg.fxn.fxn.fxn;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.rlu;
import com.bytedance.sdk.component.kg.fxn.tw;
import com.bytedance.sdk.component.kg.fxn.zu;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class kg implements com.bytedance.sdk.component.kg.fxn.kg {
    private static List<Object> hm;
    mvp fxn;
    private AtomicBoolean gff = new AtomicBoolean(false);
    com.bytedance.sdk.component.kg.fxn.hm kg;

    /* renamed from: com.bytedance.sdk.component.kg.fxn.fxn.fxn.kg$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.kg.fxn.tw {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.component.kg.fxn.tw
        public zu fxn(tw.fxn fxnVar) throws IOException {
            return kg.this.fxn(fxnVar.fxn());
        }
    }

    /* renamed from: com.bytedance.sdk.component.kg.fxn.fxn.fxn.kg$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.tw.gff.kg {
        final /* synthetic */ com.bytedance.sdk.component.kg.fxn.gff fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, String str, com.bytedance.sdk.component.kg.fxn.gff gffVar) {
            super(i, str);
            gffVar = gffVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                zu zuVarKg = kg.this.kg();
                if (zuVarKg == null) {
                    gffVar.fxn(kg.this, new IOException("response is null"));
                } else {
                    gffVar.fxn(kg.this, zuVarKg);
                }
            } catch (IOException e) {
                gffVar.fxn(kg.this, e);
            }
        }
    }

    static {
        try {
            hm = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum enumValueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (enumValueOf != null) {
                hm.add(enumValueOf);
            }
            Enum enumValueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (enumValueOf2 != null) {
                hm.add(enumValueOf2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public kg(mvp mvpVar, com.bytedance.sdk.component.kg.fxn.hm hmVar) {
        this.fxn = mvpVar;
        this.kg = hmVar;
    }

    private boolean rb() {
        if (this.fxn.hm() == null) {
            return false;
        }
        return this.fxn.hm().containsKey("Content-Type");
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg
    public mvp fxn() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg
    public void gff() {
        this.gff.set(true);
    }

    /* renamed from: hm */
    public com.bytedance.sdk.component.kg.fxn.kg clone() {
        return new kg(this.fxn, this.kg);
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg
    public zu kg() throws IOException {
        List<com.bytedance.sdk.component.kg.fxn.tw> list;
        com.bytedance.sdk.component.gff.fxn.fxn fxnVar;
        mvp mvpVar = this.fxn;
        if (mvpVar != null && (fxnVar = mvpVar.kg) != null) {
            if (fxnVar.zu() == 0) {
                this.fxn.kg.ckl();
            }
            this.fxn.kg.fxn();
        }
        this.kg.gff().remove(this);
        this.kg.hm().add(this);
        com.bytedance.sdk.component.kg.fxn.hm hmVar = this.kg;
        if ((hmVar instanceof bh) && (hmVar.gff().size() + this.kg.hm().size() > this.kg.fxn() || this.gff.get())) {
            this.kg.hm().remove(this);
            return new tw(tw.fxn, "Maximum number of requests exceeded", this.fxn);
        }
        try {
            dgx dgxVar = this.fxn.fxn;
            if (dgxVar == null || (list = dgxVar.fxn) == null || list.size() <= 0) {
                return fxn(this.fxn);
            }
            ArrayList arrayList = new ArrayList(this.fxn.fxn.fxn);
            arrayList.add(new com.bytedance.sdk.component.kg.fxn.tw() { // from class: com.bytedance.sdk.component.kg.fxn.fxn.fxn.kg.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.component.kg.fxn.tw
                public zu fxn(tw.fxn fxnVar2) throws IOException {
                    return kg.this.fxn(fxnVar2.fxn());
                }
            });
            return ((com.bytedance.sdk.component.kg.fxn.tw) arrayList.get(0)).fxn(new gff(arrayList, this.fxn));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    private boolean fxn(rlu rluVar) {
        mvp mvpVar;
        byte[] bArr;
        return rluVar != null && (mvpVar = this.fxn) != null && ShareTarget.METHOD_POST.equalsIgnoreCase(mvpVar.gff()) && rluVar.bh == rlu.fxn.BYTE_ARRAY_TYPE && (bArr = rluVar.rb) != null && bArr.length > 0;
    }

    public zu fxn(mvp mvpVar) throws IOException {
        return fxn(mvpVar, com.bytedance.sdk.component.sg.fxn.rb());
    }

    public zu fxn(mvp mvpVar, boolean z) throws IOException {
        HttpURLConnection httpURLConnection;
        IOException e;
        String strFxn;
        int responseCode = tw.fxn;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(mvpVar.kg().fxn().toString()).openConnection();
                if (z) {
                    try {
                        if (!"setting".equals(mvpVar.bh()) && !"gecko".equals(mvpVar.bh()) && !"load_ug_t".equals(mvpVar.bh())) {
                            fxn(httpURLConnection);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (responseCode == -1 && z) {
                            zu zuVarFxn = fxn(mvpVar, false);
                            this.kg.hm().remove(this);
                            return zuVarFxn;
                        }
                        strFxn = fxn(httpURLConnection, e);
                        this.kg.hm().remove(this);
                        return new tw(responseCode, strFxn, mvpVar);
                    } catch (Exception e3) {
                        e = e3;
                        httpURLConnection2 = httpURLConnection;
                        strFxn = fxn(httpURLConnection2, e);
                        this.kg.hm().remove(this);
                        return new tw(responseCode, strFxn, mvpVar);
                    }
                }
                if (mvpVar.hm() != null && mvpVar.hm().size() > 0) {
                    for (Map.Entry<String, List<String>> entry : mvpVar.hm().entrySet()) {
                        String key = entry.getKey();
                        for (String str : entry.getValue()) {
                            if ("_disable_retry".equals(key) && "1".equals(str)) {
                                kg(httpURLConnection);
                            } else {
                                httpURLConnection.addRequestProperty(key, str);
                            }
                        }
                    }
                }
                dgx dgxVar = mvpVar.fxn;
                if (dgxVar != null) {
                    TimeUnit timeUnit = dgxVar.gff;
                    if (timeUnit != null) {
                        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(dgxVar.kg));
                    }
                    dgx dgxVar2 = mvpVar.fxn;
                    if (dgxVar2.gff != null) {
                        httpURLConnection.setReadTimeout((int) dgxVar2.rb.toMillis(dgxVar2.hm));
                    }
                }
                if (mvpVar.tw() == null) {
                    httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                } else {
                    if (!rb() && mvpVar.tw().gff != null) {
                        httpURLConnection.addRequestProperty("Content-Type", mvpVar.tw().gff.fxn());
                    }
                    httpURLConnection.setRequestMethod(mvpVar.gff());
                    if (ShareTarget.METHOD_POST.equalsIgnoreCase(mvpVar.gff())) {
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        if (fxn(mvpVar.tw())) {
                            outputStream.write(mvpVar.tw().rb);
                        } else if (kg(mvpVar.tw())) {
                            outputStream.write(mvpVar.tw().hm.getBytes());
                        }
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                com.bytedance.sdk.component.gff.fxn.fxn fxnVar = mvpVar.kg;
                if (fxnVar != null) {
                    fxnVar.kg();
                }
                httpURLConnection.connect();
                com.bytedance.sdk.component.gff.fxn.fxn fxnVar2 = mvpVar.kg;
                if (fxnVar2 != null) {
                    fxnVar2.gff();
                }
                responseCode = httpURLConnection.getResponseCode();
                com.bytedance.sdk.component.gff.fxn.fxn fxnVar3 = mvpVar.kg;
                if (fxnVar3 != null) {
                    fxnVar3.rb();
                }
            } catch (IOException e4) {
                httpURLConnection = null;
                e = e4;
            } catch (Exception e5) {
                e = e5;
            }
            if (this.gff.get()) {
                httpURLConnection.disconnect();
                this.kg.hm().remove(this);
                strFxn = "internal error";
                return new tw(responseCode, strFxn, mvpVar);
            }
            tw twVar = new tw(httpURLConnection, mvpVar);
            this.kg.hm().remove(this);
            return twVar;
        } catch (Throwable th) {
            this.kg.hm().remove(this);
            throw th;
        }
    }

    private boolean kg(rlu rluVar) {
        mvp mvpVar;
        return (rluVar == null || (mvpVar = this.fxn) == null || !ShareTarget.METHOD_POST.equalsIgnoreCase(mvpVar.gff()) || rluVar.bh != rlu.fxn.STRING_TYPE || TextUtils.isEmpty(rluVar.hm)) ? false : true;
    }

    private static void kg(HttpURLConnection httpURLConnection) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    private static String fxn(HttpURLConnection httpURLConnection, Exception exc) {
        try {
            return httpURLConnection.getErrorStream().toString();
        } catch (Throwable unused) {
            return exc.getMessage();
        }
    }

    private static void fxn(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (hm.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", List.class).invoke(obj2, hm);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg
    public void fxn(com.bytedance.sdk.component.kg.fxn.gff gffVar) {
        com.bytedance.sdk.component.gff.fxn.fxn fxnVar;
        mvp mvpVar = this.fxn;
        if (mvpVar != null && (fxnVar = mvpVar.kg) != null) {
            fxnVar.ckl();
        }
        this.kg.kg().submit(new com.bytedance.sdk.component.tw.gff.kg(this.fxn.sg(), this.fxn.bh()) { // from class: com.bytedance.sdk.component.kg.fxn.fxn.fxn.kg.2
            final /* synthetic */ com.bytedance.sdk.component.kg.fxn.gff fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(int i, String str, com.bytedance.sdk.component.kg.fxn.gff gffVar2) {
                super(i, str);
                gffVar = gffVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    zu zuVarKg = kg.this.kg();
                    if (zuVarKg == null) {
                        gffVar.fxn(kg.this, new IOException("response is null"));
                    } else {
                        gffVar.fxn(kg.this, zuVarKg);
                    }
                } catch (IOException e) {
                    gffVar.fxn(kg.this, e);
                }
            }
        });
    }
}
