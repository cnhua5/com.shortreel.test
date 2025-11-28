package com.kwai.network.a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.e0;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.ss.texturerender.TextureRenderKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001'B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0011\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0016\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/kwai/network/sdk/core/network/service/callback/NetWorkCallBack;", "T", "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;", "", TextureRenderKeys.KEY_IS_CALLBACK, "<init>", "(Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;)V", "Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;", NotificationCompat.CATEGORY_CALL, "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "netWorkException", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/Exception;)V", "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;", "httpResponse", "onFailure", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/Exception;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)V", "response", "onResponse", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)V", "parseCommonResponse", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)Ljava/lang/Object;", "responseData", "Lcom/kwai/network/framework/adRequest/response/Response;", "parseJSONResponse", "(Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback$HttpResponse;)Lcom/kwai/network/framework/adRequest/response/Response;", "Ljava/lang/Runnable;", "runnable", "runMain", "(Ljava/lang/Runnable;)V", "status", "tryReportNetWorkException", "(Ljava/lang/String;Lcom/kuaishou/overseas/ads/service/INetworkService$IRequest;Ljava/lang/Exception;)V", "Lcom/kuaishou/overseas/ads/service/INetworkService$ICallback;", "", "callbacked", "Z", "Companion", "adCore_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class kv<T> implements e0.b<String> {
    public static volatile int c;
    public static volatile int d;
    public volatile boolean a;
    public final e0.b<T> b;

    public static final class a implements Runnable {
        public final /* synthetic */ e0.c b;
        public final /* synthetic */ Exception c;
        public final /* synthetic */ e0.b.a d;

        public a(e0.c cVar, Exception exc, e0.b.a aVar) {
            this.b = cVar;
            this.c = exc;
            this.d = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e0.b<T> bVar = kv.this.b;
            if (bVar != null) {
                bVar.a(this.b, this.c, this.d);
            }
        }
    }

    public kv(@Nullable e0.b<T> bVar) {
        this.b = bVar;
    }

    @Override // com.kwai.network.a.e0.b
    public void a(@Nullable e0.c cVar, @Nullable Exception exc, @NotNull e0.b.a httpResponse) {
        String str;
        String str2 = "";
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        if (this.a) {
            nd.c("NetworkService", "onFailure callbacked");
            return;
        }
        this.a = true;
        a(new a(cVar, exc, httpResponse));
        StringBuilder sb = new StringBuilder();
        sb.append("errCode:");
        sb.append(httpResponse.a);
        sb.append(" errMsg");
        sb.append(exc != null ? exc.getMessage() : null);
        String string = sb.toString();
        if (cVar != null) {
            x6 x6Var = x6.i;
            if (!x6Var.f() || !x6Var.a() || TextUtils.isEmpty(cVar.b()) || cVar.a() == null || cVar.a().size() <= 0) {
                return;
            }
            String strA = x6Var.a(w6.b(), cVar.b());
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            String hostType = w6.b();
            Intrinsics.checkNotNullParameter(hostType, "hostType");
            if (strA == null || strA.length() == 0) {
                return;
            }
            nd.d("NetIdcManager", "trySwitchHost hostType = " + hostType + ' ' + strA);
            String str3 = x6Var.c().get(hostType);
            try {
                Integer num = x6Var.b().get(hostType);
                if (num == null) {
                    num = 0;
                }
                Intrinsics.checkNotNullExpressionValue(num, "currentUsingHostIndex[hostType] ?: 0");
                int iIntValue = num.intValue();
                AllianceColdConfig.CdnConfigItem cdnConfigItem = x6Var.d().get(hostType);
                List<String> list = cdnConfigItem != null ? cdnConfigItem.b : null;
                if (list != null && !list.isEmpty()) {
                    int i = iIntValue + 1;
                    if (i >= list.size()) {
                        nd.a("NetIdcManager", "当前正在使用的域名是最后一个，切换到第一个");
                        d7 d7Var = d7.e;
                        AllianceColdConfig.CdnConfigItem cdnConfigItem2 = x6Var.d().get(hostType);
                        d7Var.a(cdnConfigItem2 != null ? cdnConfigItem2.c : null);
                        i = 0;
                    }
                    String str4 = list.get(i);
                    Intrinsics.checkNotNullExpressionValue(str4, "hostList[newIndex]");
                    str2 = str4;
                }
            } catch (Exception e) {
                nd.b("NetIdcManager", "getNextBackUpHost error", e);
            }
            if (str2.length() <= 0 || strA.length() <= 0 || str3 == null || str3.length() <= 0 || !TextUtils.equals(strA, str3)) {
                str = "不符合域名切换条件";
            } else {
                e7 e7Var = x6Var.e().get(hostType);
                if (e7Var == null) {
                    e7Var = new e7(SystemClock.elapsedRealtime());
                }
                Intrinsics.checkNotNullExpressionValue(e7Var, "hostSwitchInfoMap[hostTy…mClock.elapsedRealtime())");
                try {
                    if (e7Var.a.compareAndSet(false, true)) {
                        try {
                            x6Var.b(hostType, str2);
                            if (Intrinsics.areEqual(hostType, "api")) {
                                nd.a("NetIdcManager", "当前非主域名 存一份数据，方便后面域名回退");
                                x6Var.e().put(hostType, e7Var);
                            } else {
                                nd.a("NetIdcManager", "直接切换，不用备份域名回滚");
                            }
                            t6.d.a(strA, str2, false, string);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        e7Var.a.set(false);
                        return;
                    }
                    str = "域名切换中，不能立马修改域名";
                } catch (Throwable th) {
                    e7Var.a.set(false);
                    throw th;
                }
            }
            nd.a("NetIdcManager", str);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:328|(2:331|(3:334|(1:343)(2:340|(1:342)(0))|(8:410|(1:412)|413|(2:415|(2:420|(1:(1:429)(2:430|(1:439)))))|440|(1:442)(1:444)|443|496)(1:477)))|344|(1:346)(1:347)|348|494|349|(10:351|352|485|353|354|484|355|(1:357)(3:360|491|(2:362|(3:364|365|366)(2:369|370))(1:371))|372|(0)(0))(3:377|379|(1:407)(5:383|481|384|482|(4:386|(1:388)(2:391|(2:393|(1:395)(2:396|397))(2:398|399))|400|(0)(0))(2:403|404)))) */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0281, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0282, code lost:
    
        r14 = r17;
        r13 = r18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0430 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v58, types: [DATA, com.kwai.network.a.a9] */
    /* JADX WARN: Type inference failed for: r12v3, types: [DATA, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.kwai.network.a.q6] */
    /* JADX WARN: Type inference failed for: r15v9, types: [DATA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19, types: [DATA, java.lang.CharSequence, java.lang.String] */
    @Override // com.kwai.network.a.e0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.kwai.network.a.e0.c r21, java.lang.String r22, com.kwai.network.a.e0.b.a r23) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 1073
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.kv.a(com.kwai.network.a.e0$c, java.lang.Object, com.kwai.network.a.e0$b$a):void");
    }

    public final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        h0 h0Var = (h0) ServiceManager.get(h0.class);
        if (h0Var != null) {
            h0Var.a(runnable);
        }
    }

    public final void a(String str, e0.c cVar, Exception exc) throws JSONException {
        String strB;
        String message;
        StringBuilder sb = new StringBuilder();
        sb.append("tryReportNetWorkException ");
        sb.append(str);
        sb.append(' ');
        sb.append(exc != null ? exc.getMessage() : null);
        nd.c("NetworkService", sb.toString());
        if (d <= 5 && c <= 50) {
            JSONObject jSONObject = new JSONObject();
            String str2 = " ";
            if (cVar == null || (strB = cVar.b()) == null) {
                strB = " ";
            }
            jSONObject.put("url", strB);
            jSONObject.put("error_times", d);
            jSONObject.put("total_error_times", c);
            if (exc != null && (message = exc.getMessage()) != null) {
                str2 = message;
            }
            jSONObject.put("msg", str2);
            jSONObject.put("status", str);
            ((ja) ia.d).b("alliance_network_error", jSONObject);
        }
    }
}
