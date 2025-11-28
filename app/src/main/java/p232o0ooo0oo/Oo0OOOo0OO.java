package p232o0ooo0oo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: o0ooɜo0ooșɜ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo0OOOo0OO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Oo0OOOo0OO f17639O000oO000o;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Handler f17642oOooOoOooO = new Handler(Looper.getMainLooper());

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f17643oOooooOooo = new CopyOnWriteArrayList();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Object f17641oOoOoOoO = new Object();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17640oOOoooOOoo = 0;

    /* renamed from: o0ooɜo0ooșɜ.Oo0OOƂOo0OOஐƂ$oOOooşoOOooವş, reason: invalid class name */
    public final class oOOoooOOoo extends BroadcastReceiver {
        public oOOoooOOoo() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iM17456O0O0oO0O0o = Oo0OOOo0OO.m17456O0O0oO0O0o(context);
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 31 || iM17456O0O0oO0O0o != 5) {
                Oo0OOOo0OO.this.m17464O0OooO0Ooo(iM17456O0O0oO0O0o);
            } else {
                C6452oOooooOooo.m17465oOooOoOooO(context, Oo0OOOo0OO.this);
            }
        }
    }

    /* renamed from: o0ooɜo0ooșɜ.Oo0OOƂOo0OOஐƂ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        void onNetworkTypeChanged(int i);
    }

    /* renamed from: o0ooɜo0ooșɜ.Oo0OOƂOo0OOஐƂ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6452oOooooOooo {

        /* renamed from: o0ooɜo0ooșɜ.Oo0OOƂOo0OOஐƂ$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public static final class oOooOoOooO extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final Oo0OOOo0OO f17645oOooOoOooO;

            public oOooOoOooO(Oo0OOOo0OO oo0OOOo0OO) {
                this.f17645oOooOoOooO = oo0OOOo0OO;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f17645oOooOoOooO.m17464O0OooO0Ooo(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m17465oOooOoOooO(Context context, Oo0OOOo0OO oo0OOOo0OO) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) AbstractC6466oOooOoOooO.m17693O000oO000o((TelephonyManager) context.getSystemService("phone"));
                oOooOoOooO oooooooooo = new oOooOoOooO(oo0OOOo0OO);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), oooooooooo);
                telephonyManager.unregisterTelephonyCallback(oooooooooo);
            } catch (RuntimeException unused) {
                oo0OOOo0OO.m17464O0OooO0Ooo(5);
            }
        }
    }

    public Oo0OOOo0OO(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new oOOoooOOoo(), intentFilter);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m17455O000oO000o(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29 ? 9 : 0;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m17456O0O0oO0O0o(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m17455O000oO000o(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static synchronized Oo0OOOo0OO m17457oOOoooOOoo(Context context) {
        try {
            if (f17639O000oO000o == null) {
                f17639O000oO000o = new Oo0OOOo0OO(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f17639O000oO000o;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m17461O00ooO00oo() {
        int i;
        synchronized (this.f17641oOoOoOoO) {
            i = this.f17640oOOoooOOoo;
        }
        return i;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m17462O0OOoO0OOo(final oOoOoOoO oooooooo) {
        m17463O0Oo0O0Oo0();
        this.f17643oOooooOooo.add(new WeakReference(oooooooo));
        this.f17642oOooOoOooO.post(new Runnable() { // from class: o0ooɜo0ooșɜ.Oo00oƀOo00oરƀ
            @Override // java.lang.Runnable
            public final void run() {
                oooooooo.onNetworkTypeChanged(this.f17638oOOoooOOoo.m17461O00ooO00oo());
            }
        });
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m17463O0Oo0O0Oo0() {
        Iterator it = this.f17643oOooooOooo.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == null) {
                this.f17643oOooooOooo.remove(weakReference);
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m17464O0OooO0Ooo(int i) {
        synchronized (this.f17641oOoOoOoO) {
            try {
                if (this.f17640oOOoooOOoo == i) {
                    return;
                }
                this.f17640oOOoooOOoo = i;
                Iterator it = this.f17643oOooooOooo.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    oOoOoOoO oooooooo = (oOoOoOoO) weakReference.get();
                    if (oooooooo != null) {
                        oooooooo.onNetworkTypeChanged(i);
                    } else {
                        this.f17643oOooooOooo.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
