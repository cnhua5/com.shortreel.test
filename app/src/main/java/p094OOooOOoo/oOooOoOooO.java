package p094OOooOOoo;

import android.text.TextUtils;
import java.io.IOException;
import java.net.URL;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import p112Oo0OOo0O.O000oO000o;

/* renamed from: OOoo̤OOooദ̤.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOooOoOooO implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        long jNanoTime = System.nanoTime();
        Response responseProceed = chain.proceed(request);
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
        HttpUrl httpUrlUrl = request.url();
        if (httpUrlUrl != null && !TextUtils.isEmpty(httpUrlUrl.getUrl())) {
            O000oO000o.m2523O0OooO0Ooo(new URL(httpUrlUrl.url().toString()).getPath(), jNanoTime2);
        }
        return responseProceed;
    }
}
