package p161OoooOOoooO;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p161OoooOOoooO.InterfaceC1438oOooooOooo;
import p180o00OOo00OO.O000oO000o;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0ooO0oo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static volatile O0ooO0oo f4672oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f4673oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOoOoOoO f4674oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Set f4675oOooooOooo = new HashSet();

    /* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements oOoOoOoO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ConnectivityManager.NetworkCallback f4676oOOoooOOoo = new oOooOoOooO();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final O000oO000o.InterfaceC6159oOooooOooo f4677oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f4678oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC1438oOooooOooo.oOooOoOooO f4679oOooooOooo;

        /* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ$oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends ConnectivityManager.NetworkCallback {

            /* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ$oOOooşoOOooವş$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
            public class RunnableC0066oOooOoOooO implements Runnable {

                /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
                public final /* synthetic */ boolean f4682oOOoooOOoo;

                public RunnableC0066oOooOoOooO(boolean z) {
                    this.f4682oOOoooOOoo = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    oOooOoOooO.this.m4066oOooOoOooO(this.f4682oOOoooOOoo);
                }
            }

            public oOooOoOooO() {
            }

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public void m4066oOooOoOooO(boolean z) {
                O0o00O0o00.m16129oOooOoOooO();
                oOOoooOOoo oooooooooo = oOOoooOOoo.this;
                boolean z2 = oooooooooo.f4678oOooOoOooO;
                oooooooooo.f4678oOooOoOooO = z;
                if (z2 != z) {
                    oooooooooo.f4679oOooooOooo.mo4069oOooOoOooO(z);
                }
            }

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public final void m4067oOooooOooo(boolean z) {
                O0o00O0o00.m16124Oo00oOo00o(new RunnableC0066oOooOoOooO(z));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                m4067oOooooOooo(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                m4067oOooooOooo(false);
            }
        }

        public oOOoooOOoo(O000oO000o.InterfaceC6159oOooooOooo interfaceC6159oOooooOooo, InterfaceC1438oOooooOooo.oOooOoOooO oooooooooo) {
            this.f4677oOoOoOoO = interfaceC6159oOooooOooo;
            this.f4679oOooooOooo = oooooooooo;
        }

        @Override // p161OoooOOoooO.O0ooO0oo.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo4064oOooOoOooO() {
            ((ConnectivityManager) this.f4677oOoOoOoO.get()).unregisterNetworkCallback(this.f4676oOOoooOOoo);
        }

        @Override // p161OoooOOoooO.O0ooO0oo.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean mo4065oOooooOooo() {
            this.f4678oOooOoOooO = ((ConnectivityManager) this.f4677oOoOoOoO.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f4677oOoOoOoO.get()).registerDefaultNetworkCallback(this.f4676oOOoooOOoo);
                return true;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                return false;
            }
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę */
        void mo4064oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        boolean mo4065oOooooOooo();
    }

    /* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C1435oOooOoOooO implements O000oO000o.InterfaceC6159oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Context f4683oOooOoOooO;

        public C1435oOooOoOooO(Context context) {
            this.f4683oOooOoOooO = context;
        }

        @Override // p180o00OOo00OO.O000oO000o.InterfaceC6159oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f4683oOooOoOooO.getSystemService("connectivity");
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C1436oOooooOooo implements InterfaceC1438oOooooOooo.oOooOoOooO {
        public C1436oOooooOooo() {
        }

        @Override // p161OoooOOoooO.InterfaceC1438oOooooOooo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo4069oOooOoOooO(boolean z) {
            ArrayList arrayList;
            O0o00O0o00.m16129oOooOoOooO();
            synchronized (O0ooO0oo.this) {
                arrayList = new ArrayList(O0ooO0oo.this.f4675oOooooOooo);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1438oOooooOooo.oOooOoOooO) it.next()).mo4069oOooOoOooO(z);
            }
        }
    }

    public O0ooO0oo(Context context) {
        this.f4674oOooOoOooO = new oOOoooOOoo(O000oO000o.m16087oOooOoOooO(new C1435oOooOoOooO(context)), new C1436oOooooOooo());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0ooO0oo m4059oOooOoOooO(Context context) {
        if (f4672oOOoooOOoo == null) {
            synchronized (O0ooO0oo.class) {
                try {
                    if (f4672oOOoooOOoo == null) {
                        f4672oOOoooOOoo = new O0ooO0oo(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f4672oOOoooOOoo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized void m4060O000oO000o(InterfaceC1438oOooooOooo.oOooOoOooO oooooooooo) {
        this.f4675oOooooOooo.remove(oooooooooo);
        m4062oOoOoOoO();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized void m4061oOOoooOOoo(InterfaceC1438oOooooOooo.oOooOoOooO oooooooooo) {
        this.f4675oOooooOooo.add(oooooooooo);
        m4063oOooooOooo();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m4062oOoOoOoO() {
        if (this.f4673oOoOoOoO && this.f4675oOooooOooo.isEmpty()) {
            this.f4674oOooOoOooO.mo4064oOooOoOooO();
            this.f4673oOoOoOoO = false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m4063oOooooOooo() {
        if (this.f4673oOoOoOoO || this.f4675oOooooOooo.isEmpty()) {
            return;
        }
        this.f4673oOoOoOoO = this.f4674oOooOoOooO.mo4065oOooooOooo();
    }
}
