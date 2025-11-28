package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n3 {
    public static final AtomicBoolean f = new AtomicBoolean();
    public static boolean g = false;
    public ua b;
    public JSONObject c;
    public final ConcurrentLinkedQueue<p3> a = new ConcurrentLinkedQueue<>();
    public boolean d = false;
    public boolean e = false;

    public static n3 a() {
        if (f.a == null) {
            f.a = new n3();
        }
        return f.a;
    }

    public synchronized void a(@NonNull ua uaVar, @Nullable JSONObject jSONObject, boolean z, boolean z2) {
        AtomicBoolean atomicBoolean = f;
        if (!atomicBoolean.get() && !g) {
            g = true;
            this.b = uaVar;
            this.c = jSONObject;
            this.d = z;
            this.e = z2;
            atomicBoolean.set(true);
            g = false;
            i8.a(new m3(this));
        }
    }

    public void a(@NonNull p3 p3Var) {
        if (!f.get()) {
            if (this.a.size() > 500) {
                return;
            }
            this.a.add(p3Var);
        } else if (this.b != null) {
            String str = p3Var.a;
            String string = p3Var.toString();
            f0 f0Var = (f0) ServiceManager.get(f0.class);
            if (f0Var != null) {
                f0Var.a(str, string);
            }
        }
    }
}
