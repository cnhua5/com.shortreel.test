package com.kwai.network.a;

import android.util.Log;
import com.kwai.network.a.v;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class o<T extends v, R> implements t<T, R> {
    public final List<t<T, R>> a = new LinkedList();
    public t<T, R> b;
    public sw c;
    public volatile boolean d;
    public final q e;

    public o(@Nullable q qVar) {
        this.e = qVar;
    }

    @Override // com.kwai.network.a.t
    public void a(@NotNull sw context, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = context;
        a(this.a.iterator(), context, callback);
    }

    public final void a(@Nullable t<T, R> tVar) {
        if (tVar != null) {
            this.a.add(tVar);
        }
    }

    public final void a(sw swVar, p pVar, Iterator it) {
        String strA = a();
        StringBuilder sb = new StringBuilder();
        sb.append("doProcessing isMainThread:");
        sb.append(this.e != null ? Boolean.valueOf(k8.a()) : null);
        Log.d(strA, sb.toString());
        t<T, R> tVar = this.b;
        if (tVar != null) {
            tVar.a(swVar, new m(this, pVar, swVar, it));
        }
    }

    public final void a(Iterator it, sw swVar, p pVar) {
        if (!it.hasNext()) {
            sw swVar2 = this.c;
            pVar.a(swVar2 != null ? swVar2.a : null, null);
            rw rwVar = swVar.a;
            if (rwVar != null) {
                rwVar.a = null;
                rwVar.b = null;
            }
            this.a.clear();
            return;
        }
        this.b = (t) it.next();
        q qVar = this.e;
        if (qVar != null) {
            n run = new n(this, swVar, pVar, it);
            Intrinsics.checkNotNullParameter(run, "run");
            if (k8.a()) {
                k8.a.submit(new yv(run));
                return;
            } else {
                run.invoke();
                return;
            }
        }
        a(swVar, pVar, it);
    }

    @Override // com.kwai.network.a.t
    @NotNull
    public String a() {
        Intrinsics.checkNotNullParameter("AdProcessChained", "$this$adProcessTagPrefix");
        return "AdProcess-AdProcessChained";
    }
}
