package p132OoOO0OoOO0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoOO0ƏOoOO0ҞƏ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f3733oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C1261oOooooOooo f3734oOooooOooo = new C1261oOooooOooo();

    /* renamed from: OoOO0ƏOoOO0ҞƏ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Lock f3735oOooOoOooO = new ReentrantLock();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f3736oOooooOooo;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1261oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Queue f3737oOooOoOooO = new ArrayDeque();

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO m3112oOooOoOooO() {
            oOooOoOooO oooooooooo;
            synchronized (this.f3737oOooOoOooO) {
                oooooooooo = (oOooOoOooO) this.f3737oOooOoOooO.poll();
            }
            return oooooooooo == null ? new oOooOoOooO() : oooooooooo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m3113oOooooOooo(oOooOoOooO oooooooooo) {
            synchronized (this.f3737oOooOoOooO) {
                try {
                    if (this.f3737oOooOoOooO.size() < 10) {
                        this.f3737oOooOoOooO.offer(oooooooooo);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m3110oOooOoOooO(String str) {
        oOooOoOooO ooooooooooM3112oOooOoOooO;
        synchronized (this) {
            try {
                ooooooooooM3112oOooOoOooO = (oOooOoOooO) this.f3733oOooOoOooO.get(str);
                if (ooooooooooM3112oOooOoOooO == null) {
                    ooooooooooM3112oOooOoOooO = this.f3734oOooooOooo.m3112oOooOoOooO();
                    this.f3733oOooOoOooO.put(str, ooooooooooM3112oOooOoOooO);
                }
                ooooooooooM3112oOooOoOooO.f3736oOooooOooo++;
            } catch (Throwable th) {
                throw th;
            }
        }
        ooooooooooM3112oOooOoOooO.f3735oOooOoOooO.lock();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m3111oOooooOooo(String str) {
        oOooOoOooO oooooooooo;
        synchronized (this) {
            try {
                oooooooooo = (oOooOoOooO) AbstractC6160O0OooO0Ooo.m16100O000oO000o((oOooOoOooO) this.f3733oOooOoOooO.get(str));
                int i = oooooooooo.f3736oOooooOooo;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + oooooooooo.f3736oOooooOooo);
                }
                int i2 = i - 1;
                oooooooooo.f3736oOooooOooo = i2;
                if (i2 == 0) {
                    oOooOoOooO oooooooooo2 = (oOooOoOooO) this.f3733oOooOoOooO.remove(str);
                    if (!oooooooooo2.equals(oooooooooo)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + oooooooooo + ", but actually removed: " + oooooooooo2 + ", safeKey: " + str);
                    }
                    this.f3734oOooooOooo.m3113oOooooOooo(oooooooooo2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        oooooooooo.f3735oOooOoOooO.unlock();
    }
}
