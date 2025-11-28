package com.chartboost.sdk.impl;

import com.chartboost.sdk.impl.c2;
import com.chartboost.sdk.impl.ma;
import com.chartboost.sdk.internal.Model.CBError;
import com.kuaishou.weapon.p0.bg;
import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;

/* loaded from: classes4.dex */
public class i7<T> implements Runnable, Comparable<i7<T>> {
    public final Executor b;
    public final j7 c;
    public final h2 d;
    public final ba e;
    public final sa f;
    public final c2<T> g;
    public final l4 h;
    public e2<T> i;
    public CBNetworkServerResponse j;
    public boolean k = true;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c2.b.values().length];
            a = iArr;
            try {
                iArr[c2.b.UI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c2.b.ASYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public i7(Executor executor, j7 j7Var, h2 h2Var, ba baVar, sa saVar, c2<T> c2Var, l4 l4Var) {
        this.b = executor;
        this.c = j7Var;
        this.d = h2Var;
        this.e = baVar;
        this.f = saVar;
        this.g = c2Var;
        this.h = l4Var;
    }

    public static boolean b(int i) {
        return ((100 <= i && i < 200) || i == 204 || i == 304) ? false : true;
    }

    public final void a(Map<String, String> map, HttpsURLConnection httpsURLConnection) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpsURLConnection.addRequestProperty(str, map.get(str));
            }
        }
    }

    public final void c(HttpsURLConnection httpsURLConnection) throws IOException {
        File file = new File(this.g.outputFile.getParentFile(), this.g.outputFile.getName() + bg.k);
        if (this.g instanceof tb) {
            if (file.exists()) {
                return;
            }
            if (!file.createNewFile()) {
                throw new IOException("Video temp file was not created and doesn't exist");
            }
        }
        c2<T> c2Var = this.g;
        if (c2Var instanceof tb) {
            a(c2Var.getCom.ss.ttvideoengine.model.VideoThumbInfo.KEY_URI java.lang.String(), a(httpsURLConnection));
        }
        InputStream inputStream = httpsURLConnection.getInputStream();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (this.g instanceof tb) {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            if (!file.exists()) {
                                throw new IOException("Temp file was deleted during download");
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                } else {
                    i3.a.a(inputStream, fileOutputStream);
                }
                fileOutputStream.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                if (file.renameTo(this.g.outputFile)) {
                    return;
                }
                if (file.delete()) {
                    String str = "Unable to move " + file.getAbsolutePath() + " to " + this.g.outputFile.getAbsolutePath();
                    a(str);
                    throw new IOException(str);
                }
                String str2 = "Unable to delete " + file.getAbsolutePath() + " after failing to rename to " + this.g.outputFile.getAbsolutePath();
                a(str2);
                throw new IOException(str2);
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:41:0x00a4, B:43:0x00ac, B:47:0x00bc, B:46:0x00b6, B:53:0x00ec, B:55:0x00f4, B:57:0x0101, B:56:0x00fb, B:18:0x003a, B:20:0x0042, B:22:0x0050, B:33:0x0069, B:34:0x0076), top: B:72:0x003a, inners: #4, #5, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:41:0x00a4, B:43:0x00ac, B:47:0x00bc, B:46:0x00b6, B:53:0x00ec, B:55:0x00f4, B:57:0x0101, B:56:0x00fb, B:18:0x003a, B:20:0x0042, B:22:0x0050, B:33:0x0069, B:34:0x0076), top: B:72:0x003a, inners: #4, #5, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.i7.run():void");
    }

    public final /* synthetic */ Unit b() {
        run();
        return Unit.INSTANCE;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i7 i7Var) {
        return this.g.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY java.lang.String().getValue() - i7Var.g.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY java.lang.String().getValue();
    }

    public final void a(String str, long j) {
        if (this.k) {
            this.k = false;
            this.g.a(str, j);
        }
    }

    public final byte[] b(HttpsURLConnection httpsURLConnection) throws IOException {
        InputStream errorStream;
        byte[] bArrA;
        InputStream inputStream = null;
        try {
            try {
                errorStream = httpsURLConnection.getInputStream();
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            errorStream = httpsURLConnection.getErrorStream();
        }
        InputStream inputStream2 = errorStream;
        if (inputStream2 != null) {
            bArrA = i3.a.a(new BufferedInputStream(inputStream2));
        } else {
            bArrA = new byte[0];
        }
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException unused3) {
            }
        }
        return bArrA;
    }

    public final byte[] a(HttpsURLConnection httpsURLConnection, int i, long j) throws IOException {
        byte[] bArrB;
        byte[] bArr = new byte[0];
        try {
            if (b(i)) {
                if (this.g.outputFile != null) {
                    c(httpsURLConnection);
                    return bArr;
                }
                bArrB = b(httpsURLConnection);
            } else {
                bArrB = new byte[0];
            }
            bArr = bArrB;
            return bArr;
        } finally {
            this.g.readDataNs = this.e.b() - j;
        }
    }

    public final CBNetworkServerResponse a(c2<T> c2Var, int i) throws IOException {
        this.k = true;
        d2 d2VarA = c2Var.a();
        Map<String, String> map = d2VarA.com.ss.ttvideoengine.log.IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS java.lang.String;
        HttpsURLConnection httpsURLConnectionA = this.c.a(c2Var);
        httpsURLConnectionA.setSSLSocketFactory(k2.a());
        httpsURLConnectionA.setConnectTimeout(i);
        httpsURLConnectionA.setReadTimeout(i);
        httpsURLConnectionA.setUseCaches(false);
        httpsURLConnectionA.setDoInput(true);
        try {
            a(map, httpsURLConnectionA);
            httpsURLConnectionA.setRequestMethod(c2Var.getMethod().name());
            a(d2VarA, httpsURLConnectionA);
            long jB = this.e.b();
            try {
                int responseCode = httpsURLConnectionA.getResponseCode();
                long jB2 = this.e.b();
                c2Var.getResponseCodeNs = jB2 - jB;
                if (responseCode != -1) {
                    return new CBNetworkServerResponse(responseCode, a(httpsURLConnectionA, responseCode, jB2));
                }
                throw new IOException("Could not retrieve response code from HttpsURLConnection.");
            } catch (Throwable th) {
                c2Var.getResponseCodeNs = this.e.b() - jB;
                throw th;
            }
        } finally {
            httpsURLConnectionA.disconnect();
        }
    }

    public final void c() {
        c2<T> c2Var = this.g;
        if (c2Var == null || c2Var.outputFile == null || !(c2Var instanceof tb)) {
            return;
        }
        File file = new File(this.g.outputFile.getParentFile(), this.g.outputFile.getName() + bg.k);
        if (file.exists()) {
            file.delete();
        }
    }

    public final CBNetworkServerResponse a(c2<T> c2Var) throws IOException {
        int i = 10000;
        int i2 = 0;
        while (true) {
            try {
                return a(c2Var, i);
            } catch (SocketTimeoutException e) {
                if (i2 >= 1) {
                    throw e;
                }
                i *= 2;
                i2++;
            }
        }
    }

    public final void a(ma maVar, String str) {
        try {
            c();
            this.h.mo7160track(r3.a(maVar, str));
        } catch (Exception unused) {
        }
    }

    public final void a(String str) {
        this.h.mo7160track(r3.a(ma.h.RESPONSE_DATA_WRITE_ERROR, str));
    }

    public final e2<T> a(int i) {
        return e2.a(new CBError(CBError.c.NETWORK_FAILURE, "Failure due to HTTP status code " + i));
    }

    public final e2<T> a() {
        return e2.a(new CBError(CBError.c.INTERNET_UNAVAILABLE, "Internet Unavailable"));
    }

    public final e2<T> a(IOException iOException) {
        return e2.a(new CBError(CBError.c.NETWORK_FAILURE, iOException.toString()));
    }

    public final e2<T> a(Throwable th) {
        return e2.a(new CBError(CBError.c.MISCELLANEOUS, th.toString()));
    }

    public final void a(d2 d2Var, HttpsURLConnection httpsURLConnection) throws IOException {
        if (!c2.c.POST.equals(this.g.getMethod()) || d2Var.body == null) {
            return;
        }
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setFixedLengthStreamingMode(d2Var.body.length);
        if (d2Var.getContentType() != null) {
            httpsURLConnection.addRequestProperty("Content-Type", d2Var.getContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
        try {
            dataOutputStream.write(d2Var.body);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final long a(HttpsURLConnection httpsURLConnection) {
        return httpsURLConnection.getContentLengthLong();
    }
}
