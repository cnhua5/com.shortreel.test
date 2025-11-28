package com.kwai.network.a;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.kwai.network.a.bd;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes6.dex */
public class ad implements bd {
    public final Context a;
    public final int b;
    public final int c;

    public ad(Context context) {
        this(context, 5000, 20000);
    }

    @Override // com.kwai.network.a.bd
    public InputStream a(String str, Object obj) throws IOException {
        Bitmap thumbnail;
        int iOrdinal = bd.a.c(str).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            HttpURLConnection httpURLConnectionB = b(str, obj);
            for (int i = 0; httpURLConnectionB.getResponseCode() / 100 == 3 && i < 5; i++) {
                httpURLConnectionB = b(httpURLConnectionB.getHeaderField("Location"), obj);
            }
            try {
                InputStream inputStream = httpURLConnectionB.getInputStream();
                if (httpURLConnectionB.getResponseCode() == 200) {
                    return new mc(new BufferedInputStream(inputStream, 32768), httpURLConnectionB.getContentLength());
                }
                f.a(inputStream);
                throw new IOException("Image request failed with response code " + httpURLConnectionB.getResponseCode());
            } catch (IOException e) {
                do {
                } while (httpURLConnectionB.getErrorStream().read(new byte[32768], 0, 32768) != -1);
                throw e;
            }
        }
        if (iOrdinal == 2) {
            String strA = bd.a.FILE.a(str);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
            if (mimeTypeFromExtension == null || !mimeTypeFromExtension.startsWith("video/")) {
                return new mc(new BufferedInputStream(new FileInputStream(strA), 32768), (int) new File(strA).length());
            }
            Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strA, 2);
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                return this.a.getAssets().open(bd.a.ASSETS.a(str));
            }
            if (iOrdinal == 5) {
                return this.a.getResources().openRawResource(Integer.parseInt(bd.a.DRAWABLE.a(str)));
            }
            throw new UnsupportedOperationException(String.format("UIL doesn't support scheme(protocol) by default [%s]. You should implement this support yourself (BaseImageDownloader.getStreamFromOtherSource(...))", str));
        }
        ContentResolver contentResolver = this.a.getContentResolver();
        Uri uri = Uri.parse(str);
        String type = this.a.getContentResolver().getType(uri);
        if (type == null || !type.startsWith("video/") || (thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, Long.valueOf(uri.getLastPathSegment()).longValue(), 1, null)) == null) {
            return contentResolver.openInputStream(uri);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        thumbnail.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
        return new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
    }

    public HttpURLConnection b(String str, Object obj) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).openConnection();
        httpURLConnection.setConnectTimeout(this.b);
        httpURLConnection.setReadTimeout(this.c);
        return httpURLConnection;
    }

    public ad(Context context, int i, int i2) {
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = i2;
    }
}
