package com.bytedance.sdk.component.rb.kg;

import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.bytedance.sdk.component.rb.rb;
import com.bytedance.sdk.component.utils.hie;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class fxn implements com.bytedance.sdk.component.rb.hm<gff> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // com.bytedance.sdk.component.rb.hm
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public gff<byte[]> fxn(rb rbVar) throws Throwable {
        Closeable closeable;
        InputStream inputStream;
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream;
        String message;
        Closeable closeable2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2 = null;
        Map<String, String> mapFxn = null;
        int i = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(rbVar.fxn()).openConnection();
                httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
            } catch (MalformedURLException e) {
                e = e;
                inputStream = null;
                byteArray = null;
            } catch (IOException e2) {
                e = e2;
                inputStream = null;
                byteArray = null;
            } catch (Throwable th) {
                th = th;
                closeable = null;
                hie.fxn(inputStream2);
                hie.fxn(closeable);
                throw th;
            }
            try {
                byte[] bArr = new byte[1024];
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    } catch (MalformedURLException e3) {
                        e = e3;
                        byteArray = null;
                    } catch (IOException e4) {
                        e = e4;
                        byteArray = null;
                    }
                }
                i = 200;
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (MalformedURLException e5) {
                e = e5;
                byteArray = null;
                byteArrayOutputStream = byteArray;
                Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());
                message = e.getMessage();
                closeable2 = byteArrayOutputStream;
                hie.fxn(inputStream);
                hie.fxn(closeable2);
                return new gff<>(i, byteArray, message, mapFxn);
            } catch (IOException e6) {
                e = e6;
                byteArray = null;
                byteArrayOutputStream = byteArray;
                Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                message = e.getMessage();
                closeable2 = byteArrayOutputStream;
                hie.fxn(inputStream);
                hie.fxn(closeable2);
                return new gff<>(i, byteArray, message, mapFxn);
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                inputStream2 = inputStream;
                hie.fxn(inputStream2);
                hie.fxn(closeable);
                throw th;
            }
            try {
                mapFxn = rbVar.kg() ? fxn(httpURLConnection) : null;
                hie.fxn(inputStream);
                hie.fxn(byteArrayOutputStream);
                message = "success";
            } catch (MalformedURLException e7) {
                e = e7;
                Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());
                message = e.getMessage();
                closeable2 = byteArrayOutputStream;
                hie.fxn(inputStream);
                hie.fxn(closeable2);
                return new gff<>(i, byteArray, message, mapFxn);
            } catch (IOException e8) {
                e = e8;
                Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                message = e.getMessage();
                closeable2 = byteArrayOutputStream;
                hie.fxn(inputStream);
                hie.fxn(closeable2);
                return new gff<>(i, byteArray, message, mapFxn);
            }
            return new gff<>(i, byteArray, message, mapFxn);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private Map<String, String> fxn(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }
}
