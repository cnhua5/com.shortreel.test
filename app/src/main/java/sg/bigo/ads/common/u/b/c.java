package sg.bigo.ads.common.u.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.sharing.ShareTarget;
import com.mbridge.msdk.foundation.download.Command;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import sg.bigo.ads.common.u.a;
import sg.bigo.ads.common.u.f;

/* loaded from: classes8.dex */
public abstract class c<T extends sg.bigo.ads.common.u.a> {
    public final int i;
    public final T j;

    @Nullable
    public Executor k;
    public long l = 15000;
    public final Map<String, Set<String>> m = new HashMap();
    public final boolean n;

    public c(int i, @NonNull T t, boolean z, Context context) {
        this.i = i;
        this.j = t;
        this.n = z;
        a("BIGO-Ad-Request-Id", String.valueOf(i));
        a(Command.HTTP_HEADER_USER_AGENT, sg.bigo.ads.common.aa.c.c(context));
    }

    @NonNull
    private Set<String> b(@NonNull String str) {
        Set<String> set = this.m.get(str);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.m.put(str, hashSet);
        return hashSet;
    }

    @NonNull
    public String a() {
        return ShareTarget.METHOD_GET;
    }

    @Nullable
    public byte[] c() {
        return null;
    }

    @Nullable
    public String d() {
        return null;
    }

    public int e() {
        return -1;
    }

    public boolean f() {
        return false;
    }

    @NonNull
    public final String g() {
        return this.j.a();
    }

    public void h() {
    }

    public final void a(String str) {
        b(str).clear();
    }

    @Nullable
    public f b() {
        return null;
    }

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        b(str).add(str2);
    }
}
