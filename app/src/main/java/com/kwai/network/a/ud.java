package com.kwai.network.a;

import android.graphics.Rect;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class ud {
    public final ee a = new ee();
    public final HashSet<String> b = new HashSet<>();
    public Map<String, List<fh>> c;
    public Map<String, xd> d;
    public Map<String, rf> e;
    public SparseArrayCompat<sf> f;
    public LongSparseArray<fh> g;
    public List<fh> h;
    public Rect i;
    public float j;
    public float k;
    public float l;

    public float a() {
        return (long) ((b() / this.l) * 1000.0f);
    }

    public float b() {
        return this.k - this.j;
    }

    public List<fh> c() {
        return this.h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<fh> it = this.h.iterator();
        while (it.hasNext()) {
            sb.append(it.next().a("\t"));
        }
        return sb.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public fh a(long j) {
        return this.g.get(j);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(String str) {
        Log.w("LOTTIE", str);
        this.b.add(str);
    }
}
