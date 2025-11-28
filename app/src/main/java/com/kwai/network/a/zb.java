package com.kwai.network.a;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class zb implements yb {
    public final yb a;
    public final Comparator<String> b;

    public zb(yb ybVar, Comparator<String> comparator) {
        this.a = ybVar;
        this.b = comparator;
    }

    @Override // com.kwai.network.a.yb
    public nb a(String str) {
        return this.a.a(str);
    }

    @Override // com.kwai.network.a.yb
    public nb b(String str) {
        return this.a.b(str);
    }

    @Override // com.kwai.network.a.yb
    public Collection<String> a() {
        return this.a.a();
    }

    @Override // com.kwai.network.a.yb
    public boolean a(String str, nb nbVar) {
        String next;
        synchronized (this.a) {
            try {
                Iterator<String> it = this.a.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (this.b.compare(str, next) == 0) {
                        break;
                    }
                }
                if (next != null) {
                    this.a.b(next);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.a.a(str, nbVar);
    }
}
