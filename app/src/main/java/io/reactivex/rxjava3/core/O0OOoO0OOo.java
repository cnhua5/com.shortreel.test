package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.internal.operators.flowable.C5898O0OooO0Ooo;
import io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O;
import io.reactivex.rxjava3.internal.operators.flowable.C5902O0o0oO0o0o;
import io.reactivex.rxjava3.internal.operators.flowable.C5903O0oO0O0oO0;
import io.reactivex.rxjava3.internal.operators.flowable.C5905O0oOoO0oOo;
import io.reactivex.rxjava3.internal.operators.flowable.C5906O0oo0O0oo0;
import io.reactivex.rxjava3.internal.operators.flowable.O000oO000o;
import io.reactivex.rxjava3.internal.operators.flowable.O00ooO00oo;
import io.reactivex.rxjava3.internal.operators.flowable.O0Oo0O0Oo0;
import io.reactivex.rxjava3.internal.operators.flowable.O0o00O0o00;
import io.reactivex.rxjava3.internal.operators.flowable.O0ooO0oo;
import io.reactivex.rxjava3.internal.operators.flowable.oOOoooOOoo;
import io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p095OOooOOoo.AbstractC1140oOooooOooo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.core.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class O0OOoO0OOo implements oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int f15458oOOoooOOoo = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O0OOoO0OOo m13774O00ooO00oo() {
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(O000oO000o.f15482O000oO000o);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static O0OOoO0OOo m13775O0Oo0O0Oo0(oOooOoOooO oooooooooo) {
        if (oooooooooo instanceof O0OOoO0OOo) {
            return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00((O0OOoO0OOo) oooooooooo);
        }
        Objects.requireNonNull(oooooooooo, "publisher is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new io.reactivex.rxjava3.internal.operators.flowable.O0OOoO0OOo(oooooooooo));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static O0OOoO0OOo m13776O0OooO0Ooo(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return m13777O0o00O0o00(j, j2, j3, j4, timeUnit, p080OOOoOOOo.oOooOoOooO.m1619oOooOoOooO());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static O0OOoO0OOo m13777O0o00O0o00(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return m13774O00ooO00oo().m13797oOOoooOOoo(j3, timeUnit, abstractC5888OOoOOOoO);
        }
        long j5 = (j2 - 1) + j;
        if (j > 0 && j5 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5898O0OooO0Ooo(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, abstractC5888OOoOOOoO));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O0OOoO0OOo m13778oOoOoOoO(InterfaceC5880O0OooO0Ooo interfaceC5880O0OooO0Ooo, EnumC5893oOooOoOooO enumC5893oOooOoOooO) {
        Objects.requireNonNull(interfaceC5880O0OooO0Ooo, "source is null");
        Objects.requireNonNull(enumC5893oOooOoOooO, "mode is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new oOoOoOoO(interfaceC5880O0OooO0Ooo, enumC5893oOooOoOooO));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m13779oOooOoOooO() {
        return f15458oOOoooOOoo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0OOoO0OOo m13780O000oO000o(long j, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new oOOoooOOoo(this, Math.max(0L, j), timeUnit, abstractC5888OOoOOOoO, z));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O0OOoO0OOo m13781O0O0oO0O0o(p079OOOoOOOo.O000oO000o o000oO000o) {
        return m13782O0OOoO0OOo(o000oO000o, false, Integer.MAX_VALUE);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final O0OOoO0OOo m13782O0OOoO0OOo(p079OOOoOOOo.O000oO000o o000oO000o, boolean z, int i) {
        Objects.requireNonNull(o000oO000o, "mapper is null");
        AbstractC1140oOooooOooo.m2067oOooOoOooO(i, "maxConcurrency");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new O00ooO00oo(this, o000oO000o, z, i));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final O0OOoO0OOo m13783O0o0OO0o0O(p079OOOoOOOo.O000oO000o o000oO000o) {
        Objects.requireNonNull(o000oO000o, "mapper is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new O0o00O0o00(this, o000oO000o));
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final O0OOoO0OOo m13784O0o0oO0o0o(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        return m13785O0oO0O0oO0(abstractC5888OOoOOOoO, false, m13779oOooOoOooO());
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final O0OOoO0OOo m13785O0oO0O0oO0(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z, int i) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        AbstractC1140oOooooOooo.m2067oOooOoOooO(i, "bufferSize");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5900O0o0OO0o0O(this, abstractC5888OOoOOOoO, z, i));
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final O0OOoO0OOo m13786O0oOOO0oOO() {
        return m13787O0oOoO0oOo(m13779oOooOoOooO(), false, true);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final O0OOoO0OOo m13787O0oOoO0oOo(int i, boolean z, boolean z2) {
        AbstractC1140oOooooOooo.m2067oOooOoOooO(i, "capacity");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5902O0o0oO0o0o(this, i, z2, z, p095OOooOOoo.oOooOoOooO.f2642oOoOoOoO, p095OOooOOoo.oOooOoOooO.m2063oOooOoOooO()));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final O0OOoO0OOo m13788O0oo0O0oo0() {
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5903O0oO0O0oO0(this));
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final p070OOOOoOOOOo.oOoOoOoO m13789O0oooO0ooo(p079OOOoOOOo.oOOoooOOoo oooooooooo) {
        return m13791OOOoOOOo(oooooooooo, p095OOooOOoo.oOooOoOooO.f2635O00ooO00oo, p095OOooOOoo.oOooOoOooO.f2642oOoOoOoO);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final O0OOoO0OOo m13790O0ooO0oo() {
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5905O0oOoO0oOo(this, null));
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final p070OOOOoOOOOo.oOoOoOoO m13791OOOoOOOo(p079OOOoOOOo.oOOoooOOoo oooooooooo, p079OOOoOOOo.oOOoooOOoo oooooooooo2, InterfaceC1097oOooOoOooO interfaceC1097oOooOoOooO) {
        Objects.requireNonNull(oooooooooo, "onNext is null");
        Objects.requireNonNull(oooooooooo2, "onError is null");
        Objects.requireNonNull(interfaceC1097oOooOoOooO, "onComplete is null");
        io.reactivex.rxjava3.internal.subscribers.oOoOoOoO oooooooo = new io.reactivex.rxjava3.internal.subscribers.oOoOoOoO(oooooooooo, oooooooooo2, interfaceC1097oOooOoOooO, O0Oo0O0Oo0.INSTANCE);
        m13792OOo0OOo0(oooooooo);
        return oooooooo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m13792OOo0OOo0(O0o00O0o00 o0o00O0o00) {
        Objects.requireNonNull(o0o00O0o00, "subscriber is null");
        try {
            InterfaceC1197oOooooOooo interfaceC1197oOooooOoooM2821OOOoOOOo = p124Oo0oOo0o.oOooOoOooO.m2821OOOoOOOo(this, o0o00O0o00);
            Objects.requireNonNull(interfaceC1197oOooooOoooM2821OOOoOOOo, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo13793OOoOOOoO(interfaceC1197oOooooOoooM2821OOOoOOOo);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public abstract void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo);

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final O0OOoO0OOo m13794Oo00oOo00o(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return m13795Oo0OOOo0OO(abstractC5888OOoOOOoO, !(this instanceof oOoOoOoO));
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final O0OOoO0OOo m13795Oo0OOOo0OO(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5906O0oo0O0oo0(this, abstractC5888OOoOOOoO, z));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final O0OOoO0OOo m13796Oo0OoOo0Oo(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new O0ooO0oo(this, abstractC5888OOoOOOoO));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0OOoO0OOo m13797oOOoooOOoo(long j, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        return m13780O000oO000o(j, timeUnit, abstractC5888OOoOOOoO, false);
    }

    @Override // p119Oo0oOOo0oO.oOooOoOooO
    public final void subscribe(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        if (interfaceC1197oOooooOooo instanceof O0o00O0o00) {
            m13792OOo0OOo0((O0o00O0o00) interfaceC1197oOooooOooo);
        } else {
            Objects.requireNonNull(interfaceC1197oOooooOooo, "subscriber is null");
            m13792OOo0OOo0(new io.reactivex.rxjava3.internal.subscribers.oOOoooOOoo(interfaceC1197oOooooOooo));
        }
    }
}
