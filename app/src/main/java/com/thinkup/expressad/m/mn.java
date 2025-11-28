package com.thinkup.expressad.m;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import com.thinkup.core.common.n.mo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.UByte;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mn {
    private static final byte m = 2;
    private static final byte n = 3;
    private static final String o = "SocketSpider";
    private static volatile AtomicInteger o0 = new AtomicInteger(1);
    private String om;
    private int on = mo.on.m.o;
    private com.thinkup.expressad.om.o oo;

    public mn() {
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        this.oo = oVarM;
        if (oVarM == null) {
            com.thinkup.expressad.om.m.o();
            this.oo = com.thinkup.expressad.om.m.n();
        }
    }

    private JSONObject m(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                String encodedQuery = uri.getEncodedQuery();
                this.om = host;
                jSONObject.put(VideoThumbInfo.KEY_URI, "https://" + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z && !z2) {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
            }
            if (o0Var != null) {
                if (z && o0Var.m00() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
                }
                if (z2 && o0Var.onn() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
                }
            } else {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
            }
            jSONObject2.put("Accept-Encoding", "gzip");
            if (this.oo.ooo() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put(com.thinkup.expressad.foundation.o0.on.mm, jSONObject2);
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return jSONObject;
    }

    public final com.thinkup.expressad.m.o.o o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z, boolean z2) {
        com.thinkup.expressad.m.o.o oVar = new com.thinkup.expressad.m.o.o();
        oVar.on = str;
        if (TextUtils.isEmpty(str)) {
            oVar.m0 = "request url can not null.";
            return oVar;
        }
        String strReplace = str.replace(" ", "%20");
        JSONObject jSONObjectM = m(strReplace, o0Var, z, z2);
        if (jSONObjectM.length() == 0) {
            oVar.m0 = "request content generation failed.";
            return oVar;
        }
        if (TextUtils.isEmpty(jSONObjectM.optString(VideoThumbInfo.KEY_URI))) {
            oVar.m0 = "request url parse error.";
            return oVar;
        }
        if (o0Var != null) {
            int iOomn = o0Var.oomn();
            if (iOomn == 0) {
                iOomn = mo.on.m.o;
            }
            this.on = iOomn;
        }
        if (!TextUtils.isEmpty(this.om)) {
            return o(strReplace, jSONObjectM.toString());
        }
        oVar.m0 = "request url parse error.";
        return oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.thinkup.expressad.m.o.o o(String str, String str2) throws IOException {
        OutputStream outputStream;
        Socket socket;
        InputStream inputStream;
        int i;
        boolean z;
        byte b;
        byte[] bArr;
        String str3;
        com.thinkup.expressad.m.o.o oVar = new com.thinkup.expressad.m.o.o();
        Socket socket2 = null;
        byte[] byteArray = null;
        try {
            try {
                socket = new Socket(this.om, this.on);
                try {
                    socket.setSoTimeout(15000);
                    outputStream = socket.getOutputStream();
                    try {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byteBufferWrap.order(byteOrder);
                        byteBufferWrap.put((byte) 2);
                        byteBufferWrap.put((byte) 3);
                        byteBufferWrap.putShort((short) o0.getAndIncrement());
                        if (TextUtils.isEmpty(str2)) {
                            byteBufferWrap.putInt(0);
                            outputStream.write(byteBufferWrap.array());
                        } else {
                            if (!TextUtils.isEmpty(str2)) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                gZIPOutputStream.write(str2.getBytes());
                                gZIPOutputStream.close();
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            byteBufferWrap.putInt(byteArray.length);
                            outputStream.write(byteBufferWrap.array());
                            outputStream.write(byteArray);
                        }
                        outputStream.flush();
                        Arrays.toString(byteBufferWrap.array());
                        inputStream = socket.getInputStream();
                        byte[] bArr2 = new byte[8];
                        inputStream.read(bArr2, 0, 8);
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
                        byteBufferWrap2.order(byteOrder);
                        i = byteBufferWrap2.getInt(4);
                        z = true;
                        byte b2 = bArr2[1];
                        boolean z2 = b2 == 3;
                        b = b2 == 2;
                        Arrays.toString(bArr2);
                        bArr = new byte[i];
                        new DataInputStream(socket.getInputStream()).readFully(bArr);
                        if (z2 || i <= 2 || ((bArr[0] << 8) | (bArr[1] & UByte.MAX_VALUE)) != 8075) {
                            z = z2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        socket2 = socket;
                        try {
                            th.getMessage();
                            oVar.m0 = th.getMessage();
                            if (socket2 != null) {
                                socket2.close();
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                            }
                            return oVar;
                        } catch (Throwable th2) {
                            if (socket2 != null) {
                                try {
                                    socket2.close();
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                } catch (Exception e) {
                                    e.getMessage();
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                outputStream = null;
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
        if (b == true && i == 0) {
            oVar.om = 200;
            oVar.on = str;
            oVar.oo = 0;
            try {
                socket.close();
                outputStream.close();
                return oVar;
            } catch (Exception e3) {
                e3.getMessage();
                return oVar;
            }
        }
        if (i <= 0) {
            oVar.om = 200;
            oVar.on = str;
            oVar.oo = 0;
            try {
                socket.close();
                outputStream.close();
                return oVar;
            } catch (Exception e4) {
                e4.getMessage();
                return oVar;
            }
        }
        try {
            if (z) {
                str3 = o(bArr);
            } else {
                str3 = new String(bArr);
            }
        } catch (Throwable th5) {
            th5.getMessage();
            oVar.m0 = th5.getMessage();
        }
        if (!TextUtils.isEmpty(str3)) {
            oVar.om = 200;
            oVar.on = str;
            oVar.oo = 0;
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str3).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("location");
                    if (!TextUtils.isEmpty(strOptString)) {
                        oVar.om = 302;
                        oVar.o = strOptString;
                    }
                }
            } catch (Throwable th6) {
                th6.getMessage();
            }
            socket.close();
        } else {
            inputStream.close();
            socket.close();
        }
        outputStream.close();
        return oVar;
    }

    private static byte[] o(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private static String o(byte[] bArr) throws IOException {
        if (bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i = gZIPInputStream.read(bArr2, 0, 1024);
            if (i > 0) {
                byteArrayOutputStream.write(bArr2, 0, i);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }
}
