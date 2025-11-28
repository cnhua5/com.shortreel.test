package com.kwai.network.a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwai.network.a.e0;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes6.dex */
public class lr {
    public final Deque<String> a = new LinkedList();
    public final Map<String, or> b = new HashMap();
    public final Map<String, mr> c = new HashMap();
    public long d = 0;

    public synchronized void a(@NonNull or orVar) {
        a(orVar.b);
        this.b.put(orVar.b, orVar);
    }

    public final synchronized void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.offerFirst(str);
    }

    public synchronized void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        nd.a("MMPDataOperator", "联盟埋点链接移除remove by: " + str + " token: " + str2);
        this.a.remove(str2);
        this.b.remove(str2);
        this.c.remove(str2);
    }

    public synchronized void a(String str, @Nullable e0.c cVar, @Nullable e0.b.a aVar, @Nullable Exception exc) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (aa.b()) {
                nd.d("MMPDataOperator", "mmp上报失败，添加到失败缓存");
                mr mrVar = this.c.get(str);
                if (mrVar != null) {
                    mrVar.b++;
                } else {
                    this.c.put(str, new mr(Long.valueOf(SystemClock.elapsedRealtime()), cVar, aVar, exc));
                }
                a(str);
            } else {
                a("un retry", str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public synchronized or a() {
        String strPollFirst = this.a.pollFirst();
        if (TextUtils.isEmpty(strPollFirst)) {
            return null;
        }
        mr mrVar = this.c.get(strPollFirst);
        if (mrVar == null) {
            return this.b.get(strPollFirst);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - mrVar.a.longValue();
        long j = this.d;
        if (j == 0) {
            this.d = TTAdConstant.AD_MAX_EVENT_TIME;
            nd.d("MMPDataOperator", "获取到的有效期的值 time: " + TTAdConstant.AD_MAX_EVENT_TIME + " effectTime:" + this.d);
            j = this.d;
        }
        if (jElapsedRealtime >= j || mrVar.b > 10) {
            a("timeout", strPollFirst);
            return a();
        }
        or orVar = this.b.get(strPollFirst);
        if (orVar != null) {
            orVar.a = mrVar.b;
        }
        return orVar;
    }
}
