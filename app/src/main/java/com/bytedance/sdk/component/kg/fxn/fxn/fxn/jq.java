package com.bytedance.sdk.component.kg.fxn.fxn.fxn;

import com.bytedance.sdk.component.kg.fxn.ckl;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* loaded from: classes3.dex */
public class jq extends ckl {
    HttpURLConnection fxn;
    InputStream kg;

    public jq(HttpURLConnection httpURLConnection) throws IOException {
        this.fxn = httpURLConnection;
        this.kg = new sg(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.kg.fxn.ckl, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.kg.close();
            this.fxn.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.kg.fxn.ckl
    public long fxn() {
        try {
            return this.fxn.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.kg.fxn.ckl
    public InputStream gff() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.ckl
    public byte[] hm() throws IOException {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = this.kg.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.kg.fxn.ckl
    public String kg() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.kg));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + "\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.kg.fxn.ckl
    public com.bytedance.sdk.component.kg.fxn.jq rb() {
        if (this.fxn.getContentType() != null) {
            return com.bytedance.sdk.component.kg.fxn.jq.fxn(this.fxn.getContentType());
        }
        return null;
    }

    public jq(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.fxn = httpURLConnection;
        this.kg = new sg(inputStream, httpURLConnection);
    }
}
