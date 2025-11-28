package com.airbnb.lottie;

import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p081OOo0OOo0.O0Oo0O0Oo0;

/* renamed from: com.airbnb.lottie.o00O0ƥo00O0υƥ */
/* loaded from: classes3.dex */
public class o00O0o00O0 {

    /* renamed from: oOooOęoOooOၑę */
    public boolean f7178oOooOoOooO = false;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Set f7179oOooooOooo = new ArraySet();

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Map f7177oOoOoOoO = new HashMap();

    /* renamed from: oOOooşoOOooವş */
    public final Comparator f7176oOOoooOOoo = new oOooOoOooO();

    /* renamed from: com.airbnb.lottie.o00O0ƥo00O0υƥ$oOooOęoOooOၑę */
    public class oOooOoOooO implements Comparator {
        public oOooOoOooO() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        /* renamed from: oOooOęoOooOၑę */
        public int compare(Pair pair, Pair pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m6130oOooOoOooO(String str, float f) {
        if (this.f7178oOooOoOooO) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) this.f7177oOoOoOoO.get(str);
            if (o0Oo0O0Oo0 == null) {
                o0Oo0O0Oo0 = new O0Oo0O0Oo0();
                this.f7177oOoOoOoO.put(str, o0Oo0O0Oo0);
            }
            o0Oo0O0Oo0.m1657oOooOoOooO(f);
            if (str.equals("__container")) {
                Iterator it = this.f7179oOooooOooo.iterator();
                if (it.hasNext()) {
                    O0ooO0oo.m6003oOooOoOooO(it.next());
                    throw null;
                }
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m6131oOooooOooo(boolean z) {
        this.f7178oOooOoOooO = z;
    }
}
