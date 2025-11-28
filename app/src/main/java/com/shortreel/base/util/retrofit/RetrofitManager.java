package com.shortreel.base.util.retrofit;

import android.content.Context;
import android.util.Base64;
import com.google.gson.Gson;
import com.shortreel.base.util.utils.EncryptionUtil;
import com.thinkup.expressad.foundation.on.o;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import p112Oo0OOo0O.O000oO000o;
import p228o0oOo0oO.AbstractC6434oOooooOooo;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/shortreel/base/util/retrofit/RetrofitManager;", "", "<init>", "()V", "", "ivString", "password", "data", "oOooOęoOooOၑę", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "oOOooşoOOooವş", "(Landroid/content/Context;)V", "Ljava/security/Key;", "oOoooĚoOoooюĚ", "(Ljava/lang/String;)Ljava/security/Key;", "Lretrofit2/Retrofit;", "value", "Lretrofit2/Retrofit;", "oOoOŞoOoO๓Ş", "()Lretrofit2/Retrofit;", "getRetrofit$annotations", "retrofit", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RetrofitManager {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final RetrofitManager f13852oOooOoOooO = new RetrofitManager();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static Retrofit retrofit;

    /* renamed from: com.shortreel.base.util.retrofit.RetrofitManager$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Interceptor {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Context f13854oOooOoOooO;

        public oOooOoOooO(Context context) {
            this.f13854oOooOoOooO = context;
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Request request = chain.request();
            Gson gson = new Gson();
            HashMap mapM2780O0OooO0Ooo = p123Oo0oOo0o.oOooOoOooO.m2780O0OooO0Ooo(this.f13854oOooOoOooO);
            String strM12228oOooOoOooO = EncryptionUtil.m12228oOooOoOooO();
            String str = (String) mapM2780O0OooO0Ooo.get("uuid2");
            HashMap map = new HashMap();
            String[] strArr = {"device", "id", "mode", "manu", "brand", "carrier", "channel", "net", "imsi", "mac", "oaid", "ua", "imei", "adjustId", "aaid"};
            for (int i = 0; i < 15; i++) {
                String str2 = strArr[i];
                String str3 = (String) mapM2780O0OooO0Ooo.get(str2);
                Intrinsics.checkNotNull(mapM2780O0OooO0Ooo);
                mapM2780O0OooO0Ooo.put(str2, "");
                map.put(str2, str3);
            }
            Request.Builder builderNewBuilder = request.newBuilder();
            String strM17323O0o00O0o00 = AbstractC6434oOooooOooo.m17323O0o00O0o00();
            Intrinsics.checkNotNullExpressionValue(strM17323O0o00O0o00, "getToken(...)");
            Request.Builder builderHeader = builderNewBuilder.header("x-mygold-auth", strM17323O0o00O0o00);
            String json = gson.toJson(mapM2780O0OooO0Ooo);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Request.Builder builderHeader2 = builderHeader.header("x-mygold-trace", json).header("x-vi-session", strM12228oOooOoOooO);
            String string = new StringBuilder(str).reverse().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Response responseProceed = chain.proceed(builderHeader2.header("Cookie", "Session=" + URLEncoder.encode(RetrofitManager.m12223oOooOoOooO(strM12228oOooOoOooO, string, gson.toJson(map)), o.moo0)).build());
            if (responseProceed.code() == 401 && AbstractC6434oOooooOooo.m17325O0o0oO0o0o()) {
                AbstractC6434oOooooOooo.m17328O0oOoO0oOo("");
                O000oO000o.m2522O0Oo0O0Oo0(AndroidInitializeBoldSDK.MSG_NETWORK, "", 0L, 0L, "error", "401", null);
            }
            return responseProceed;
        }
    }

    private RetrofitManager() {
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final void m12221oOOoooOOoo(Context context) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(3L, timeUnit).readTimeout(10L, timeUnit).writeTimeout(5L, timeUnit);
        builder.addInterceptor(new oOooOoOooO(context)).addInterceptor(new p094OOooOOoo.oOooOoOooO());
        retrofit = new Retrofit.Builder().client(builder.build()).baseUrl("https://int.dodotok.com/").addConverterFactory(GsonConverterFactory.create()).build();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Retrofit m12222oOoOoOoO() {
        return retrofit;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String m12223oOooOoOooO(String ivString, String password, String data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(ivString, "ivString");
        Intrinsics.checkNotNullParameter(password, "password");
        if (password.length() < 8) {
            throw new RuntimeException("key less 8");
        }
        if (data == null) {
            return null;
        }
        try {
            Key keyM12224oOooooOooo = f13852oOooOoOooO.m12224oOooooOooo(password);
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = ivString.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            cipher.init(1, keyM12224oOooooOooo, new IvParameterSpec(bytes));
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes2 = data.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return Base64.encodeToString(cipher.doFinal(bytes2), 3);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Key m12224oOooooOooo(String password) throws InvalidKeySpecException {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = password.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(bytes));
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateSecret, "generateSecret(...)");
        return secretKeyGenerateSecret;
    }
}
