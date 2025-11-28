package com.thinkup.basead.n0;

import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.no;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.UByte;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes7.dex */
public class o {
    protected static final String m = "User-Agent";
    public static final int m0 = 5;
    protected static final String n = "Accept-Language";
    protected static final String o0 = "Accept";
    protected static final String om = "Content-Type";
    protected static final String on = "application/json";
    protected static final String oo = "application/x-www-form-urlencoded,application/json,text/plain,text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8";
    protected String mm;
    protected o0o mn;
    protected boolean mo;
    private oom no;
    final String o = o.class.getSimpleName();
    int n0 = 0;

    public o(oom oomVar) {
        this.no = oomVar;
    }

    public final void m() {
        this.mo = true;
    }

    public final void o(final String str, o0o o0oVar) {
        this.mn = o0oVar;
        com.thinkup.core.common.ooo.m.m.o().o(new com.thinkup.core.common.ooo.m.o0() { // from class: com.thinkup.basead.n0.o.1
            final /* synthetic */ int o = AVMDLDataLoader.KeyIsEnableEventInfo;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:190:0x0263 A[Catch: all -> 0x01c9, TryCatch #31 {all -> 0x01c9, blocks: (B:88:0x0159, B:188:0x0256, B:190:0x0263, B:191:0x0267, B:201:0x028b, B:203:0x029b, B:204:0x029f, B:214:0x02c3, B:216:0x02d0, B:217:0x02d4, B:227:0x02f8, B:229:0x0305, B:230:0x0309, B:240:0x032d, B:250:0x0349, B:260:0x036f, B:270:0x0395, B:280:0x03bb, B:290:0x03e1), top: B:373:0x0003 }] */
            /* JADX WARN: Removed duplicated region for block: B:199:0x0287  */
            /* JADX WARN: Removed duplicated region for block: B:203:0x029b A[Catch: all -> 0x01c9, TryCatch #31 {all -> 0x01c9, blocks: (B:88:0x0159, B:188:0x0256, B:190:0x0263, B:191:0x0267, B:201:0x028b, B:203:0x029b, B:204:0x029f, B:214:0x02c3, B:216:0x02d0, B:217:0x02d4, B:227:0x02f8, B:229:0x0305, B:230:0x0309, B:240:0x032d, B:250:0x0349, B:260:0x036f, B:270:0x0395, B:280:0x03bb, B:290:0x03e1), top: B:373:0x0003 }] */
            /* JADX WARN: Removed duplicated region for block: B:212:0x02bf  */
            /* JADX WARN: Removed duplicated region for block: B:216:0x02d0 A[Catch: all -> 0x01c9, TryCatch #31 {all -> 0x01c9, blocks: (B:88:0x0159, B:188:0x0256, B:190:0x0263, B:191:0x0267, B:201:0x028b, B:203:0x029b, B:204:0x029f, B:214:0x02c3, B:216:0x02d0, B:217:0x02d4, B:227:0x02f8, B:229:0x0305, B:230:0x0309, B:240:0x032d, B:250:0x0349, B:260:0x036f, B:270:0x0395, B:280:0x03bb, B:290:0x03e1), top: B:373:0x0003 }] */
            /* JADX WARN: Removed duplicated region for block: B:225:0x02f4  */
            /* JADX WARN: Removed duplicated region for block: B:229:0x0305 A[Catch: all -> 0x01c9, TryCatch #31 {all -> 0x01c9, blocks: (B:88:0x0159, B:188:0x0256, B:190:0x0263, B:191:0x0267, B:201:0x028b, B:203:0x029b, B:204:0x029f, B:214:0x02c3, B:216:0x02d0, B:217:0x02d4, B:227:0x02f8, B:229:0x0305, B:230:0x0309, B:240:0x032d, B:250:0x0349, B:260:0x036f, B:270:0x0395, B:280:0x03bb, B:290:0x03e1), top: B:373:0x0003 }] */
            /* JADX WARN: Removed duplicated region for block: B:238:0x0329  */
            /* JADX WARN: Removed duplicated region for block: B:248:0x0345  */
            /* JADX WARN: Removed duplicated region for block: B:258:0x036b  */
            /* JADX WARN: Removed duplicated region for block: B:268:0x0391  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x03b7  */
            /* JADX WARN: Removed duplicated region for block: B:288:0x03dd  */
            /* JADX WARN: Removed duplicated region for block: B:298:0x0403  */
            /* JADX WARN: Removed duplicated region for block: B:307:0x0418  */
            /* JADX WARN: Removed duplicated region for block: B:345:0x031f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:347:0x0324 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:349:0x03a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:351:0x03ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:353:0x02b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:355:0x03b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:357:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:359:0x0336 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:361:0x02ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:365:0x033b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:369:0x0340 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:374:0x03ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:376:0x03d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:378:0x03d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:380:0x035c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:382:0x0361 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:384:0x02e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:386:0x0366 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:388:0x02ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:390:0x02ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:392:0x03f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:394:0x0278 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:396:0x03f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:398:0x027d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:400:0x03fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:402:0x0382 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:404:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:406:0x0387 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:408:0x0409 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:410:0x038c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:412:0x040e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:414:0x0413 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:416:0x031a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:428:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:429:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:430:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:431:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:432:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:433:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:434:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:435:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:436:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:437:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:438:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v10 */
            /* JADX WARN: Type inference failed for: r11v11 */
            /* JADX WARN: Type inference failed for: r11v12 */
            /* JADX WARN: Type inference failed for: r11v13 */
            /* JADX WARN: Type inference failed for: r11v14 */
            /* JADX WARN: Type inference failed for: r11v15 */
            /* JADX WARN: Type inference failed for: r11v16 */
            /* JADX WARN: Type inference failed for: r11v17 */
            /* JADX WARN: Type inference failed for: r11v18 */
            /* JADX WARN: Type inference failed for: r11v19 */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v20 */
            /* JADX WARN: Type inference failed for: r11v21 */
            /* JADX WARN: Type inference failed for: r11v22 */
            /* JADX WARN: Type inference failed for: r11v23, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v24, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v25, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v26, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v27, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v28, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v29, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v3 */
            /* JADX WARN: Type inference failed for: r11v30, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v31, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v32, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v33, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r11v35, types: [java.net.HttpURLConnection, java.net.URLConnection] */
            /* JADX WARN: Type inference failed for: r11v36 */
            /* JADX WARN: Type inference failed for: r11v37 */
            /* JADX WARN: Type inference failed for: r11v38 */
            /* JADX WARN: Type inference failed for: r11v39 */
            /* JADX WARN: Type inference failed for: r11v4 */
            /* JADX WARN: Type inference failed for: r11v40 */
            /* JADX WARN: Type inference failed for: r11v41 */
            /* JADX WARN: Type inference failed for: r11v42 */
            /* JADX WARN: Type inference failed for: r11v43 */
            /* JADX WARN: Type inference failed for: r11v44 */
            /* JADX WARN: Type inference failed for: r11v45 */
            /* JADX WARN: Type inference failed for: r11v46 */
            /* JADX WARN: Type inference failed for: r11v5 */
            /* JADX WARN: Type inference failed for: r11v6 */
            /* JADX WARN: Type inference failed for: r11v7 */
            /* JADX WARN: Type inference failed for: r11v8 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v11 */
            /* JADX WARN: Type inference failed for: r3v12 */
            /* JADX WARN: Type inference failed for: r3v13 */
            /* JADX WARN: Type inference failed for: r3v14 */
            /* JADX WARN: Type inference failed for: r3v15 */
            /* JADX WARN: Type inference failed for: r3v16 */
            /* JADX WARN: Type inference failed for: r3v17 */
            /* JADX WARN: Type inference failed for: r3v18 */
            /* JADX WARN: Type inference failed for: r3v19 */
            /* JADX WARN: Type inference failed for: r3v2 */
            /* JADX WARN: Type inference failed for: r3v20, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v21, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v22, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v23, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v24, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v25, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v26, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v27, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v28, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v29, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v3 */
            /* JADX WARN: Type inference failed for: r3v30, types: [java.io.InputStreamReader] */
            /* JADX WARN: Type inference failed for: r3v31 */
            /* JADX WARN: Type inference failed for: r3v32 */
            /* JADX WARN: Type inference failed for: r3v33 */
            /* JADX WARN: Type inference failed for: r3v34 */
            /* JADX WARN: Type inference failed for: r3v35 */
            /* JADX WARN: Type inference failed for: r3v36 */
            /* JADX WARN: Type inference failed for: r3v37 */
            /* JADX WARN: Type inference failed for: r3v38 */
            /* JADX WARN: Type inference failed for: r3v39 */
            /* JADX WARN: Type inference failed for: r3v4 */
            /* JADX WARN: Type inference failed for: r3v45 */
            /* JADX WARN: Type inference failed for: r3v47 */
            /* JADX WARN: Type inference failed for: r3v49 */
            /* JADX WARN: Type inference failed for: r3v5 */
            /* JADX WARN: Type inference failed for: r3v51 */
            /* JADX WARN: Type inference failed for: r3v53 */
            /* JADX WARN: Type inference failed for: r3v55 */
            /* JADX WARN: Type inference failed for: r3v57 */
            /* JADX WARN: Type inference failed for: r3v58 */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v60 */
            /* JADX WARN: Type inference failed for: r3v62 */
            /* JADX WARN: Type inference failed for: r3v64 */
            /* JADX WARN: Type inference failed for: r3v65, types: [java.io.InputStreamReader, java.io.Reader] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v78 */
            /* JADX WARN: Type inference failed for: r3v8 */
            /* JADX WARN: Type inference failed for: r3v9 */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private void m(java.lang.String r11) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 1052
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n0.o.AnonymousClass1.m(java.lang.String):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
            @Override // com.thinkup.core.common.ooo.m.o0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void o() throws java.lang.Throwable {
                /*
                    r5 = this;
                    java.lang.String r0 = "9999"
                    com.thinkup.basead.n0.o r1 = com.thinkup.basead.n0.o.this     // Catch: java.lang.Exception -> Le java.lang.StackOverflowError -> L10 java.lang.OutOfMemoryError -> L12
                    com.thinkup.core.common.n0.o0o r1 = r1.mn     // Catch: java.lang.Exception -> Le java.lang.StackOverflowError -> L10 java.lang.OutOfMemoryError -> L12
                    if (r1 == 0) goto L14
                    int r2 = r5.o     // Catch: java.lang.Exception -> Le java.lang.StackOverflowError -> L10 java.lang.OutOfMemoryError -> L12
                    r1.onLoadStart(r2)     // Catch: java.lang.Exception -> Le java.lang.StackOverflowError -> L10 java.lang.OutOfMemoryError -> L12
                    goto L14
                Le:
                    r1 = move-exception
                    goto L1a
                L10:
                    r1 = move-exception
                    goto L3c
                L12:
                    r1 = move-exception
                    goto L3c
                L14:
                    java.lang.String r1 = r2     // Catch: java.lang.Exception -> Le java.lang.StackOverflowError -> L10 java.lang.OutOfMemoryError -> L12
                    r5.m(r1)     // Catch: java.lang.Exception -> Le java.lang.StackOverflowError -> L10 java.lang.OutOfMemoryError -> L12
                    return
                L1a:
                    java.lang.String r2 = r1.getMessage()
                    java.lang.String r3 = r1.getMessage()
                    if (r3 == 0) goto L28
                    java.lang.String r2 = r1.getMessage()
                L28:
                    com.thinkup.basead.n0.o r3 = com.thinkup.basead.n0.o.this
                    com.thinkup.core.common.n0.o0o r3 = r3.mn
                    if (r3 == 0) goto L60
                    int r4 = r5.o
                    java.lang.String r1 = r1.getMessage()
                    com.thinkup.core.api.AdError r0 = com.thinkup.core.api.ErrorCode.getErrorCode(r0, r0, r1)
                    r3.onLoadError(r4, r2, r0)
                    goto L60
                L3c:
                    java.lang.System.gc()
                    java.lang.String r2 = r1.getMessage()
                    java.lang.String r3 = r1.getMessage()
                    if (r3 == 0) goto L4d
                    java.lang.String r2 = r1.getMessage()
                L4d:
                    com.thinkup.basead.n0.o r3 = com.thinkup.basead.n0.o.this
                    com.thinkup.core.common.n0.o0o r3 = r3.mn
                    if (r3 == 0) goto L60
                    int r4 = r5.o
                    java.lang.String r1 = r1.getMessage()
                    com.thinkup.core.api.AdError r0 = com.thinkup.core.api.ErrorCode.getErrorCode(r0, r0, r1)
                    r3.onLoadError(r4, r2, r0)
                L60:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n0.o.AnonymousClass1.o():void");
            }
        }, 10);
    }

    public static Map<String, String> o() {
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("User-Agent", no.m0());
        map.put(n, Locale.getDefault().toString());
        map.put(o0, oo);
        map.put("Content-Type", "application/json");
        return map;
    }

    public static InputStream o(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception unused) {
        }
        if (!"gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"))) {
            return inputStream;
        }
        try {
            byte[] bArr = new byte[2];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedInputStream.mark(2);
            int i = bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
            return (i == -1 || (((bArr[1] & UByte.MAX_VALUE) << 8) | (bArr[0] & UByte.MAX_VALUE)) != 35615) ? bufferedInputStream : new GZIPInputStream(bufferedInputStream);
        } catch (Exception unused2) {
            return inputStream;
        }
    }

    public final void o(int i, Object obj) {
        o0o o0oVar = this.mn;
        if (o0oVar != null) {
            o0oVar.onLoadFinish(i, obj);
        }
    }

    public final void o(int i) {
        o0o o0oVar = this.mn;
        if (o0oVar != null) {
            o0oVar.onLoadCanceled(i);
        }
    }

    public final void o(int i, String str, AdError adError) {
        o0o o0oVar = this.mn;
        if (o0oVar != null) {
            o0oVar.onLoadError(i, str, adError);
        }
    }

    public final void o(int i, ConnectTimeoutException connectTimeoutException) {
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.exception, ErrorCode.exception, connectTimeoutException.getMessage());
        o0o o0oVar = this.mn;
        if (o0oVar != null) {
            o0oVar.onLoadError(i, "Connect timeout.", errorCode);
        }
    }
}
