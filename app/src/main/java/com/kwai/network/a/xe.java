package com.kwai.network.a;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class xe<K, A> {
    public final List<? extends fi<K>> c;

    @Nullable
    public hi<A> e;

    @Nullable
    public fi<K> f;
    public final List<a> a = new ArrayList();
    public boolean b = false;
    public float d = 0.0f;

    public interface a {
        void a();
    }

    public xe(List<? extends fi<K>> list) {
        this.c = list;
    }

    public abstract A a(fi<K> fiVar, float f);

    public void a(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (f < e()) {
            f = e();
        } else if (f > b()) {
            f = b();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        g();
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float b() {
        if (this.c.isEmpty()) {
            return 1.0f;
        }
        return this.c.get(r0.size() - 1).a();
    }

    public float c() {
        if (this.b) {
            return 0.0f;
        }
        fi<K> fiVarA = a();
        if (fiVarA.c()) {
            return 0.0f;
        }
        return (this.d - fiVarA.b()) / (fiVarA.a() - fiVarA.b());
    }

    public float d() {
        return this.d;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public final float e() {
        if (this.c.isEmpty()) {
            return 0.0f;
        }
        return this.c.get(0).b();
    }

    public A f() {
        fi<K> fiVarA = a();
        fi<K> fiVarA2 = a();
        return a(fiVarA, fiVarA2.c() ? 0.0f : fiVarA2.d.getInterpolation(c()));
    }

    public void g() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public final fi<K> a() {
        fi<K> fiVar = this.f;
        if (fiVar != null) {
            float f = this.d;
            if (f >= fiVar.b() && f < fiVar.a()) {
                return this.f;
            }
        }
        fi<K> fiVar2 = this.c.get(r0.size() - 1);
        if (this.d < fiVar2.b()) {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                fiVar2 = this.c.get(size);
                float f2 = this.d;
                if (f2 >= fiVar2.b() && f2 < fiVar2.a()) {
                    break;
                }
            }
        }
        this.f = fiVar2;
        return fiVar2;
    }

    public void a(@Nullable hi<A> hiVar) {
        this.e = hiVar;
    }
}
