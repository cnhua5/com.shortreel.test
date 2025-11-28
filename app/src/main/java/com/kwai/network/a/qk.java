package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.jn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class qk implements jn.e {
    public boolean a = false;
    public boolean b = false;
    public int c = 0;
    public final List<jn.e> d = new ArrayList();

    @Override // com.kwai.network.a.jn.e
    public void a(@NonNull jn jnVar) {
        this.a = true;
        Iterator<jn.e> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().a(jnVar);
        }
        if (this.b) {
            jnVar.start();
            int i = this.c;
            if (i > 0) {
                jnVar.a(i);
                this.c = 0;
            }
        }
    }
}
