package com.mbridge.msdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.foundation.o0.on;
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

/* loaded from: classes6.dex */
public class n {
    private static final AtomicInteger d = new AtomicInteger(1);
    private com.mbridge.msdk.setting.g a;
    private String b;
    private int c = mo.on.m.o;

    public n() {
        com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        this.a = gVarD;
        if (gVarD == null) {
            this.a = com.mbridge.msdk.setting.h.b().a();
        }
    }

    private JSONObject b(String str, CampaignEx campaignEx, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                String encodedQuery = uri.getEncodedQuery();
                this.b = host;
                jSONObject.put(VideoThumbInfo.KEY_URI, "https://" + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            p0.b("SocketSpider", th.getMessage());
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z && !z2) {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            if (campaignEx != null) {
                if (z && campaignEx.getcUA() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
                }
                if (z2 && campaignEx.getImpUA() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
                }
            } else {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            jSONObject2.put("Accept-Encoding", "gzip");
            if (this.a.I0() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put(on.mm, jSONObject2);
        } catch (Throwable th2) {
            p0.b("SocketSpider", th2.getMessage());
        }
        return jSONObject;
    }

    public com.mbridge.msdk.click.entity.a a(String str, CampaignEx campaignEx, boolean z, boolean z2) {
        com.mbridge.msdk.click.entity.a aVar = new com.mbridge.msdk.click.entity.a();
        aVar.g = str;
        if (TextUtils.isEmpty(str)) {
            aVar.h = "request url can not null.";
            return aVar;
        }
        String strReplace = str.replace(" ", "%20");
        JSONObject jSONObjectB = b(strReplace, campaignEx, z, z2);
        if (jSONObjectB.length() == 0) {
            aVar.h = "request content generation failed.";
            return aVar;
        }
        if (TextUtils.isEmpty(jSONObjectB.optString(VideoThumbInfo.KEY_URI))) {
            aVar.h = "request url parse error.";
            return aVar;
        }
        if (campaignEx != null) {
            int trackingTcpPort = campaignEx.getTrackingTcpPort();
            if (trackingTcpPort == 0) {
                trackingTcpPort = mo.on.m.o;
            }
            this.c = trackingTcpPort;
        }
        if (!TextUtils.isEmpty(this.b)) {
            return a(strReplace, jSONObjectB.toString());
        }
        aVar.h = "request url parse error.";
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.mbridge.msdk.click.entity.a a(String str, String str2) throws IOException {
        OutputStream outputStream;
        Socket socket;
        int length;
        InputStream inputStream;
        int i;
        boolean z;
        byte b;
        byte[] bArr;
        String str3;
        com.mbridge.msdk.click.entity.a aVar = new com.mbridge.msdk.click.entity.a();
        Socket socket2 = null;
        OutputStream outputStream2 = null;
        try {
            socket = new Socket(this.b, this.c);
        } catch (Throwable th) {
            th = th;
            outputStream = null;
        }
        try {
            socket.setSoTimeout(15000);
            outputStream2 = socket.getOutputStream();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.put((byte) 2);
            byteBufferWrap.put((byte) 3);
            byteBufferWrap.putShort((short) d.getAndIncrement());
            if (TextUtils.isEmpty(str2)) {
                byteBufferWrap.putInt(0);
                outputStream2.write(byteBufferWrap.array());
                length = 0;
            } else {
                byte[] bArrA = a(str2);
                length = bArrA.length;
                byteBufferWrap.putInt(length);
                outputStream2.write(byteBufferWrap.array());
                outputStream2.write(bArrA);
            }
            outputStream2.flush();
            p0.a("SocketSpider", "Socket Request : header : " + Arrays.toString(byteBufferWrap.array()) + " length : " + length);
            inputStream = socket.getInputStream();
            byte[] bArr2 = new byte[8];
            inputStream.read(bArr2, 0, 8);
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
            byteBufferWrap2.order(byteOrder);
            i = byteBufferWrap2.getInt(4);
            byte b2 = bArr2[1];
            z = b2 == 3;
            b = b2 == 2;
            p0.b("SocketSpider", "Socket Response : header : " + Arrays.toString(bArr2) + " length : " + i + " isGzip : " + z);
            bArr = new byte[i];
            new DataInputStream(socket.getInputStream()).readFully(bArr);
            if (!z && i > 2 && ((bArr[0] << 8) | (bArr[1] & UByte.MAX_VALUE)) == 8075) {
                z = true;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = outputStream2;
            socket2 = socket;
            try {
                p0.a("SocketSpider", "Socket exception: " + th.getMessage());
                aVar.h = th.getMessage();
                if (socket2 != null) {
                    try {
                        socket2.close();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                    } catch (Exception e) {
                        p0.b("SocketSpider", e.getMessage());
                    }
                }
                return aVar;
            } finally {
            }
        }
        if (b == true && i == 0) {
            aVar.f = 200;
            aVar.g = str;
            aVar.e = 0;
            try {
                socket.close();
                outputStream2.close();
                return aVar;
            } catch (Exception e2) {
                p0.b("SocketSpider", e2.getMessage());
                return aVar;
            }
        }
        if (i < 1) {
            aVar.f = 200;
            aVar.g = str;
            aVar.e = 0;
            try {
                socket.close();
                outputStream2.close();
                return aVar;
            } catch (Exception e3) {
                p0.b("SocketSpider", e3.getMessage());
                return aVar;
            }
        }
        try {
            if (z) {
                str3 = a(bArr);
            } else {
                str3 = new String(bArr);
            }
        } catch (Throwable th3) {
            p0.b("SocketSpider", th3.getMessage());
            aVar.h = th3.getMessage();
        }
        if (!TextUtils.isEmpty(str3)) {
            aVar.f = 200;
            aVar.g = str;
            aVar.e = 0;
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str3).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("location");
                    if (!TextUtils.isEmpty(strOptString)) {
                        aVar.f = 302;
                        aVar.a = strOptString;
                    }
                }
            } catch (Throwable th4) {
                p0.b("SocketSpider", th4.getMessage());
            }
            try {
                socket.close();
                outputStream2.close();
            } catch (Exception e4) {
                p0.b("SocketSpider", e4.getMessage());
            }
        } else {
            inputStream.close();
            try {
                socket.close();
                outputStream2.close();
            } catch (Exception e5) {
                p0.b("SocketSpider", e5.getMessage());
            }
        }
        return aVar;
    }

    public byte[] a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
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
