package p229o0oo0o0oo0;

import android.graphics.Bitmap;
import com.facebook.common.references.SharedReference;
import java.io.Closeable;
import java.io.IOException;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.AbstractC6393oOooooOooo;
import p222o0oO0o0oO0.oOooOoOooO;

/* renamed from: o0oo0ǅo0oo0࣪ǅ.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public abstract class AbstractC6435oOooOoOooO implements Cloneable, Closeable {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static int f17551O0Oo0O0Oo0;

    /* renamed from: O000oŠO000o͗Š */
    public final SharedReference f17554O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final oOoOoOoO f17555O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Throwable f17556O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public boolean f17557oOOoooOOoo = false;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static Class f17550O0OOoO0OOo = AbstractC6435oOooOoOooO.class;

    /* renamed from: O0OooūO0Oooېū */
    public static final O0O0oO0O0o f17552O0OooO0Ooo = new C0695oOooOoOooO();

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static final oOoOoOoO f17553O0o00O0o00 = new oOooooOooo();

    /* renamed from: o0oo0ǅo0oo0࣪ǅ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę */
        boolean mo17345oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        void mo17346oOooooOooo(SharedReference sharedReference, Throwable th);
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public class C0695oOooOoOooO implements O0O0oO0O0o {
        @Override // p229o0oo0o0oo0.O0O0oO0O0o
        /* renamed from: oOooOęoOooOၑę */
        public void release(Closeable closeable) {
            try {
                AbstractC6393oOooooOooo.m17039oOooOoOooO(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public class oOooooOooo implements oOoOoOoO {
        @Override // p229o0oo0o0oo0.AbstractC6435oOooOoOooO.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo17345oOooOoOooO() {
            return false;
        }

        @Override // p229o0oo0o0oo0.AbstractC6435oOooOoOooO.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo17346oOooooOooo(SharedReference sharedReference, Throwable th) {
            Object objM7192O00ooO00oo = sharedReference.m7192O00ooO00oo();
            oOooOoOooO.m17242O0ooO0oo(AbstractC6435oOooOoOooO.f17550O0OOoO0OOo, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(sharedReference)), objM7192O00ooO00oo == null ? null : objM7192O00ooO00oo.getClass().getName());
        }
    }

    public AbstractC6435oOooOoOooO(SharedReference sharedReference, oOoOoOoO oooooooo, Throwable th) {
        this.f17554O000oO000o = (SharedReference) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(sharedReference);
        sharedReference.m7196oOooooOooo();
        this.f17555O00ooO00oo = oooooooo;
        this.f17556O0O0oO0O0o = th;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static AbstractC6435oOooOoOooO m17336O0OooO0Ooo(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO) {
        if (abstractC6435oOooOoOooO != null) {
            return abstractC6435oOooOoOooO.mo17333O0Oo0O0Oo0();
        }
        return null;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static void m17337O0o00O0o00(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO) {
        if (abstractC6435oOooOoOooO != null) {
            abstractC6435oOooOoOooO.close();
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public static boolean m17338OOOoOOOo(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO) {
        return abstractC6435oOooOoOooO != null && abstractC6435oOooOoOooO.mo17334O0ooO0oo();
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static AbstractC6435oOooOoOooO m17339Oo00oOo00o(Closeable closeable) {
        return m17340Oo0OOOo0OO(closeable, f17552O0OooO0Ooo);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static AbstractC6435oOooOoOooO m17340Oo0OOOo0OO(Object obj, O0O0oO0O0o o0O0oO0O0o) {
        return m17341Oo0OoOo0Oo(obj, o0O0oO0O0o, f17553O0o00O0o00);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static AbstractC6435oOooOoOooO m17341Oo0OoOo0Oo(Object obj, O0O0oO0O0o o0O0oO0O0o, oOoOoOoO oooooooo) {
        if (obj == null) {
            return null;
        }
        return m17342Oo0oOOo0oO(obj, o0O0oO0O0o, oooooooo, oooooooo.mo17345oOooOoOooO() ? new Throwable() : null);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static AbstractC6435oOooOoOooO m17342Oo0oOOo0oO(Object obj, O0O0oO0O0o o0O0oO0O0o, oOoOoOoO oooooooo, Throwable th) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Bitmap) || (obj instanceof oOOoooOOoo)) {
            int i = f17551O0Oo0O0Oo0;
            if (i == 1) {
                return new p229o0oo0o0oo0.oOoOoOoO(obj, o0O0oO0O0o, oooooooo, th);
            }
            if (i == 2) {
                return new O00ooO00oo(obj, o0O0oO0O0o, oooooooo, th);
            }
            if (i == 3) {
                return new O000oO000o(obj);
            }
        }
        return new C6436oOooooOooo(obj, o0O0oO0O0o, oooooooo, th);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public synchronized AbstractC6435oOooOoOooO mo17333O0Oo0O0Oo0() {
        if (!mo17334O0ooO0oo()) {
            return null;
        }
        return clone();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public synchronized Object m17344O0oO0O0oO0() {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!this.f17557oOOoooOOoo);
        return AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f17554O000oO000o.m7192O00ooO00oo());
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public synchronized boolean mo17334O0ooO0oo() {
        return !this.f17557oOOoooOOoo;
    }

    public void close() {
        synchronized (this) {
            try {
                if (this.f17557oOOoooOOoo) {
                    return;
                }
                this.f17557oOOoooOOoo = true;
                this.f17554O000oO000o.m7194oOOoooOOoo();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract AbstractC6435oOooOoOooO clone();

    public AbstractC6435oOooOoOooO(Object obj, O0O0oO0O0o o0O0oO0O0o, oOoOoOoO oooooooo, Throwable th, boolean z) {
        this.f17554O000oO000o = new SharedReference(obj, o0O0oO0O0o, z);
        this.f17555O00ooO00oo = oooooooo;
        this.f17556O0O0oO0O0o = th;
    }
}
