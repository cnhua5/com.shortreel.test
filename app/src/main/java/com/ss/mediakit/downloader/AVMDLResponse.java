package com.ss.mediakit.downloader;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.io.IOException;
import java.util.Locale;
import okhttp3.Call;
import okhttp3.Response;

/* loaded from: classes6.dex */
public class AVMDLResponse {
    private static final String TAG = "AVMDLResponse";
    public Call call;
    public long readOff;
    public AVMDLRequest request;
    public Response response;
    public long contentlength = -1;
    public int statusCode = -1;
    public boolean isReadErr = false;

    public AVMDLResponse(AVMDLRequest aVMDLRequest, Response response, Call call) {
        this.request = aVMDLRequest;
        this.response = response;
        this.call = call;
        this.readOff = aVMDLRequest.reqOff;
        parseResponse();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ String m13029oOoOoOoO(AVMDLResponse aVMDLResponse, int i) {
        aVMDLResponse.getClass();
        return String.format(Locale.US, "after read,ret:%d off:%d reqoff:%d req size:%d", Integer.valueOf(i), Long.valueOf(aVMDLResponse.readOff), Long.valueOf(aVMDLResponse.request.reqOff), Long.valueOf(aVMDLResponse.request.size));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m13030oOooOoOooO(AVMDLResponse aVMDLResponse, long j) {
        aVMDLResponse.getClass();
        return String.format(Locale.US, "check readoff:%d reqoff:%d reqsize:%d contentlen:%d endoff:%d", Long.valueOf(aVMDLResponse.readOff), Long.valueOf(aVMDLResponse.request.reqOff), Long.valueOf(aVMDLResponse.request.size), Long.valueOf(aVMDLResponse.contentlength), Long.valueOf(j));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ String m13031oOooooOooo(AVMDLResponse aVMDLResponse) {
        aVMDLResponse.getClass();
        return String.format(Locale.US, "before read off:%d reqoff:%d req size:%d", Long.valueOf(aVMDLResponse.readOff), Long.valueOf(aVMDLResponse.request.reqOff), Long.valueOf(aVMDLResponse.request.size));
    }

    private void parseResponse() {
        int iLastIndexOf;
        Response response = this.response;
        if (response == null) {
            return;
        }
        int iCode = response.code();
        this.statusCode = iCode;
        if (iCode == 200) {
            this.contentlength = toInt(this.response.header("Content-Length"));
            return;
        }
        if (iCode == 206) {
            String strHeader = this.response.header("Content-Range");
            if (TextUtils.isEmpty(strHeader) || (iLastIndexOf = strHeader.lastIndexOf("/")) < 0 || iLastIndexOf >= strHeader.length() - 1) {
                return;
            }
            this.contentlength = toInt(strHeader.substring(iLastIndexOf + 1), -1);
        }
    }

    public static int toInt(String str) {
        return toInt(str, 0);
    }

    public void cancel() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public boolean isFinish() {
        AVMDLRequest aVMDLRequest = this.request;
        long j = aVMDLRequest.size;
        final long j2 = j >= 0 ? aVMDLRequest.reqOff + j : this.contentlength;
        long j3 = this.contentlength;
        if (j2 > j3) {
            j2 = j3;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.O0Oo0ũO0Oo0ಒũ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLResponse.m13030oOooOoOooO(this.f14763oOooOoOooO, j2);
            }
        });
        return this.readOff >= j2;
    }

    public boolean isOpenSuccessful() {
        int i = this.statusCode;
        return i >= 200 && i < 300;
    }

    public boolean isReadSuccessful() {
        return !this.isReadErr;
    }

    @SuppressLint({"CI_DefaultLocale"})
    public int readData(byte[] bArr) throws IOException {
        if (this.response.body() == null) {
            return 0;
        }
        try {
            final int i = this.response.body().byteStream().read(bArr);
            if (i <= 0) {
                return -1;
            }
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.O0O0oŦO0O0oࢼŦ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLResponse.m13031oOooooOooo(this.f14760oOooOoOooO);
                }
            });
            long j = i;
            this.readOff += j;
            AVMDLRequest aVMDLRequest = this.request;
            aVMDLRequest.reqOff += j;
            long j2 = aVMDLRequest.size;
            if (j2 > 0) {
                aVMDLRequest.size = j2 - j;
            }
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.O0OOoŨO0OOoચŨ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLResponse.m13029oOoOoOoO(this.f14761oOooOoOooO, i);
                }
            });
            return i;
        } catch (IOException e) {
            this.isReadErr = true;
            AVMDLLog.e(TAG, "read data exception:" + e.getLocalizedMessage());
            return -1;
        }
    }

    public void reset() {
        this.response = null;
        this.call = null;
        this.contentlength = -1L;
        this.statusCode = -1;
        this.isReadErr = false;
    }

    public static int toInt(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
