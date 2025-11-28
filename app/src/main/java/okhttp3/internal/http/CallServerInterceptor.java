package okhttp3.internal.http;

import com.unity3d.services.core.network.core.OkHttp3Client;
import kotlin.Metadata;
import okhttp3.Interceptor;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "shouldIgnoreAndWaitForRealResponse", "", "code", "", OkHttp3Client.NETWORK_CLIENT_OKHTTP}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CallServerInterceptor implements Interceptor {

    @NotNull
    public static final CallServerInterceptor INSTANCE = new CallServerInterceptor();

    private CallServerInterceptor() {
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[Catch: IOException -> 0x007d, TRY_ENTER, TryCatch #3 {IOException -> 0x007d, blocks: (B:22:0x0068, B:24:0x006e, B:35:0x00a6, B:37:0x00ac, B:27:0x007f, B:28:0x008e, B:30:0x009b), top: B:108:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[Catch: IOException -> 0x007d, TRY_LEAVE, TryCatch #3 {IOException -> 0x007d, blocks: (B:22:0x0068, B:24:0x006e, B:35:0x00a6, B:37:0x00ac, B:27:0x007f, B:28:0x008e, B:30:0x009b), top: B:108:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102 A[Catch: IOException -> 0x010f, TryCatch #1 {IOException -> 0x010f, blocks: (B:52:0x00fc, B:54:0x0102, B:56:0x010b, B:59:0x0112, B:60:0x0139, B:65:0x0145, B:68:0x0150, B:69:0x0157, B:72:0x015b, B:78:0x016d, B:82:0x01b5, B:84:0x01c4, B:91:0x01d9, B:94:0x01e8, B:95:0x020e, B:86:0x01ce, B:80:0x0199, B:81:0x019c), top: B:106:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0199 A[Catch: IOException -> 0x010f, TryCatch #1 {IOException -> 0x010f, blocks: (B:52:0x00fc, B:54:0x0102, B:56:0x010b, B:59:0x0112, B:60:0x0139, B:65:0x0145, B:68:0x0150, B:69:0x0157, B:72:0x015b, B:78:0x016d, B:82:0x01b5, B:84:0x01c4, B:91:0x01d9, B:94:0x01e8, B:95:0x020e, B:86:0x01ce, B:80:0x0199, B:81:0x019c), top: B:106:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ce A[Catch: IOException -> 0x010f, TryCatch #1 {IOException -> 0x010f, blocks: (B:52:0x00fc, B:54:0x0102, B:56:0x010b, B:59:0x0112, B:60:0x0139, B:65:0x0145, B:68:0x0150, B:69:0x0157, B:72:0x015b, B:78:0x016d, B:82:0x01b5, B:84:0x01c4, B:91:0x01d9, B:94:0x01e8, B:95:0x020e, B:86:0x01ce, B:80:0x0199, B:81:0x019c), top: B:106:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0215  */
    @Override // okhttp3.Interceptor
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response intercept(@org.jetbrains.annotations.NotNull okhttp3.Interceptor.Chain r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.CallServerInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
