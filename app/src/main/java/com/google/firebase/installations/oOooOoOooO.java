package com.google.firebase.installations;

import android.text.TextUtils;
import com.airbnb.lottie.O0ooO0oo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.oOooOoOooO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p001O000O000.C0845oOooooOooo;
import p001O000O000.oOoOoOoO;
import p134OoOOOoOO.C1268O0OooO0Ooo;
import p134OoOOOoOO.C1269O0o0OO0o0O;
import p134OoOOOoOO.C1271O0oO0O0oO0;
import p134OoOOOoOO.C1273oOooooOooo;
import p134OoOOOoOO.InterfaceC1270O0o0oO0o0o;
import p134OoOOOoOO.O0O0oO0O0o;
import p134OoOOOoOO.O0Oo0O0Oo0;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p240oO00oO00.O00ooO00oo;
import p240oO00oO00.oOOoooOOoo;
import p256oOO0oOO0.O000oO000o;
import p286oOoooOoo.OOOoOOOo;

/* renamed from: com.google.firebase.installations.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOooOoOooO implements O0O0oO0O0o {

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final Object f12717O0o0oO0o0o = new Object();

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final ThreadFactory f12718O0oO0O0oO0 = new ThreadFactoryC0299oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OOOoOOOo f12719O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final C1269O0o0OO0o0O f12720O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Object f12721O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final ExecutorService f12722O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final Executor f12723O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public String f12724O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Set f12725O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final List f12726O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C1271O0oO0O0oO0 f12727oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOoOoOoO f12728oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f12729oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p240oO00oO00.oOoOoOoO f12730oOooooOooo;

    /* renamed from: com.google.firebase.installations.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class ThreadFactoryC0299oOooOoOooO implements ThreadFactory {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final AtomicInteger f12731oOOoooOOoo = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f12731oOOoooOOoo.getAndIncrement())));
        }
    }

    /* renamed from: com.google.firebase.installations.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static /* synthetic */ class oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f12732oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f12733oOooooOooo;

        static {
            int[] iArr = new int[O00ooO00oo.EnumC6480oOooooOooo.values().length];
            f12733oOooooOooo = iArr;
            try {
                iArr[O00ooO00oo.EnumC6480oOooooOooo.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12733oOooooOooo[O00ooO00oo.EnumC6480oOooooOooo.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12733oOooooOooo[O00ooO00oo.EnumC6480oOooooOooo.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[oOOoooOOoo.EnumC6481oOooooOooo.values().length];
            f12732oOooOoOooO = iArr2;
            try {
                iArr2[oOOoooOOoo.EnumC6481oOooooOooo.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12732oOooOoOooO[oOOoooOOoo.EnumC6481oOooooOooo.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public oOooOoOooO(final O000oO000o o000oO000o, InterfaceC6468oOooooOooo interfaceC6468oOooooOooo, ExecutorService executorService, Executor executor) {
        this(executorService, executor, o000oO000o, new p240oO00oO00.oOoOoOoO(o000oO000o.m18028O0o0OO0o0O(), interfaceC6468oOooooOooo), new oOoOoOoO(o000oO000o), C1271O0oO0O0oO0.m3224oOoOoOoO(), new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: OoOOʝOoOOǹʝ.oOoOŞoOoO๓Ş
            @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
            public final Object get() {
                return oOooOoOooO.m11407O000oO000o(o000oO000o);
            }
        }), new C1269O0o0OO0o0O());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ C0845oOooooOooo m11407O000oO000o(O000oO000o o000oO000o) {
        return new C0845oOooooOooo(o000oO000o);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static oOooOoOooO m11408O0oOoO0oOo() {
        return m11409O0oo0O0oo0(O000oO000o.m18014O0o0oO0o0o());
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static oOooOoOooO m11409O0oo0O0oo0(O000oO000o o000oO000o) {
        Preconditions.checkArgument(o000oO000o != null, "Null is not a valid value of FirebaseApp.");
        return (oOooOoOooO) o000oO000o.m18027O0OooO0Ooo(O0O0oO0O0o.class);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Task m11413O00ooO00oo() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m11415O0OOoO0OOo(new O0Oo0O0Oo0(this.f12727oOOoooOOoo, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Task m11414O0O0oO0O0o() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m11415O0OOoO0OOo(new C1268O0OooO0Ooo(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m11415O0OOoO0OOo(InterfaceC1270O0o0oO0o0o interfaceC1270O0o0oO0o0o) {
        synchronized (this.f12721O0O0oO0O0o) {
            this.f12726O0o0OO0o0O.add(interfaceC1270O0o0oO0o0o);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m11416O0Oo0O0Oo0(boolean z) {
        p001O000O000.oOOoooOOoo ooooooooooM11429Oo0OOOo0OO;
        p001O000O000.oOOoooOOoo ooooooooooM11424O0ooO0oo = m11424O0ooO0oo();
        try {
            if (ooooooooooM11424O0ooO0oo.m6O0Oo0O0Oo0() || ooooooooooM11424O0ooO0oo.m9O0o0OO0o0O()) {
                ooooooooooM11429Oo0OOOo0OO = m11429Oo0OOOo0OO(ooooooooooM11424O0ooO0oo);
            } else {
                if (!z && !this.f12727oOOoooOOoo.m3226O00ooO00oo(ooooooooooM11424O0ooO0oo)) {
                    return;
                }
                ooooooooooM11429Oo0OOOo0OO = m11418O0o00O0o00(ooooooooooM11424O0ooO0oo);
            }
            m11426OOo0OOo0(ooooooooooM11429Oo0OOOo0OO);
            m11433OoO0OoO0(ooooooooooM11424O0ooO0oo, ooooooooooM11429Oo0OOOo0OO);
            if (ooooooooooM11429Oo0OOOo0OO.m8O0o00O0o00()) {
                m11432Oo0oOOo0oO(ooooooooooM11429Oo0OOOo0OO.mo18oOOoooOOoo());
            }
            if (ooooooooooM11429Oo0OOOo0OO.m6O0Oo0O0Oo0()) {
                m11430Oo0OoOo0Oo(new FirebaseInstallationsException(FirebaseInstallationsException.oOooOoOooO.BAD_CONFIG));
            } else if (ooooooooooM11429Oo0OOOo0OO.m7O0OooO0Ooo()) {
                m11430Oo0OoOo0Oo(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m11431Oo0o0Oo0o0(ooooooooooM11429Oo0OOOo0OO);
            }
        } catch (FirebaseInstallationsException e) {
            m11430Oo0OoOo0Oo(e);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m11417O0OooO0Ooo(final boolean z) {
        p001O000O000.oOOoooOOoo ooooooooooM11423O0oooO0ooo = m11423O0oooO0ooo();
        if (z) {
            ooooooooooM11423O0oooO0ooo = ooooooooooM11423O0oooO0ooo.m13O0oOoO0oOo();
        }
        m11431Oo0o0Oo0o0(ooooooooooM11423O0oooO0ooo);
        this.f12723O0Oo0O0Oo0.execute(new Runnable() { // from class: OoOOʝOoOOǹʝ.O00ooťO00ooӂť
            @Override // java.lang.Runnable
            public final void run() {
                this.f3839oOOoooOOoo.m11416O0Oo0O0Oo0(z);
            }
        });
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final p001O000O000.oOOoooOOoo m11418O0o00O0o00(p001O000O000.oOOoooOOoo oooooooooo) throws FirebaseInstallationsException {
        O00ooO00oo o00ooO00ooM17861O000oO000o = this.f12730oOooooOooo.m17861O000oO000o(m11419O0o0OO0o0O(), oooooooooo.mo18oOOoooOOoo(), m11425OOOoOOOo(), oooooooooo.mo3O00ooO00oo());
        int i = oOooooOooo.f12733oOooooOooo[o00ooO00ooM17861O000oO000o.mo17832oOooooOooo().ordinal()];
        if (i == 1) {
            return oooooooooo.m12O0oOOO0oOO(o00ooO00ooM17861O000oO000o.mo17831oOoOoOoO(), o00ooO00ooM17861O000oO000o.mo17830oOOoooOOoo(), this.f12727oOOoooOOoo.m3228oOooooOooo());
        }
        if (i == 2) {
            return oooooooooo.m14O0oo0O0oo0("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
        }
        m11432Oo0oOOo0oO(null);
        return oooooooooo.m16O0ooO0oo();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String m11419O0o0OO0o0O() {
        return this.f12729oOooOoOooO.m18030O0oOoO0oOo().m18045oOooooOooo();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public String m11420O0o0oO0o0o() {
        return this.f12729oOooOoOooO.m18030O0oOoO0oOo().m18044oOoOoOoO();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final synchronized String m11421O0oO0O0oO0() {
        return this.f12724O0OooO0Ooo;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final C0845oOooooOooo m11422O0oOOO0oOO() {
        return (C0845oOooooOooo) this.f12719O000oO000o.get();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final p001O000O000.oOOoooOOoo m11423O0oooO0ooo() {
        p001O000O000.oOOoooOOoo ooooooooooM29oOOoooOOoo;
        synchronized (f12717O0o0oO0o0o) {
            try {
                C1273oOooooOooo c1273oOooooOoooM3229oOooOoOooO = C1273oOooooOooo.m3229oOooOoOooO(this.f12729oOooOoOooO.m18028O0o0OO0o0O(), "generatefid.lock");
                try {
                    ooooooooooM29oOOoooOOoo = this.f12728oOoOoOoO.m29oOOoooOOoo();
                    if (ooooooooooM29oOOoooOOoo.m7O0OooO0Ooo()) {
                        ooooooooooM29oOOoooOOoo = this.f12728oOoOoOoO.m32oOooooOooo(ooooooooooM29oOOoooOOoo.m17OOOoOOOo(m11428Oo00oOo00o(ooooooooooM29oOOoooOOoo)));
                    }
                    if (c1273oOooooOoooM3229oOooOoOooO != null) {
                        c1273oOooooOoooM3229oOooOoOooO.m3230oOooooOooo();
                    }
                } catch (Throwable th) {
                    if (c1273oOooooOoooM3229oOooOoOooO != null) {
                        c1273oOooooOoooM3229oOooOoOooO.m3230oOooooOooo();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ooooooooooM29oOOoooOOoo;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final p001O000O000.oOOoooOOoo m11424O0ooO0oo() {
        p001O000O000.oOOoooOOoo ooooooooooM29oOOoooOOoo;
        synchronized (f12717O0o0oO0o0o) {
            try {
                C1273oOooooOooo c1273oOooooOoooM3229oOooOoOooO = C1273oOooooOooo.m3229oOooOoOooO(this.f12729oOooOoOooO.m18028O0o0OO0o0O(), "generatefid.lock");
                try {
                    ooooooooooM29oOOoooOOoo = this.f12728oOoOoOoO.m29oOOoooOOoo();
                    if (c1273oOooooOoooM3229oOooOoOooO != null) {
                        c1273oOooooOoooM3229oOooOoOooO.m3230oOooooOooo();
                    }
                } catch (Throwable th) {
                    if (c1273oOooooOoooM3229oOooOoOooO != null) {
                        c1273oOooooOoooM3229oOooOoOooO.m3230oOooooOooo();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ooooooooooM29oOOoooOOoo;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public String m11425OOOoOOOo() {
        return this.f12729oOooOoOooO.m18030O0oOoO0oOo().m18042O000oO000o();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m11426OOo0OOo0(p001O000O000.oOOoooOOoo oooooooooo) {
        synchronized (f12717O0o0oO0o0o) {
            try {
                C1273oOooooOooo c1273oOooooOoooM3229oOooOoOooO = C1273oOooooOooo.m3229oOooOoOooO(this.f12729oOooOoOooO.m18028O0o0OO0o0O(), "generatefid.lock");
                try {
                    this.f12728oOoOoOoO.m32oOooooOooo(oooooooooo);
                    if (c1273oOooooOoooM3229oOooOoOooO != null) {
                        c1273oOooooOoooM3229oOooOoOooO.m3230oOooooOooo();
                    }
                } catch (Throwable th) {
                    if (c1273oOooooOoooM3229oOooOoOooO != null) {
                        c1273oOooooOoooM3229oOooOoOooO.m3230oOooooOooo();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m11427OOoOOOoO() {
        Preconditions.checkNotEmpty(m11420O0o0oO0o0o(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m11425OOOoOOOo(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m11419O0o0OO0o0O(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(C1271O0oO0O0oO0.m3222O0OOoO0OOo(m11420O0o0oO0o0o()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(C1271O0oO0O0oO0.m3221O0O0oO0O0o(m11419O0o0OO0o0O()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final String m11428Oo00oOo00o(p001O000O000.oOOoooOOoo oooooooooo) {
        if ((!this.f12729oOooOoOooO.m18029O0oOOO0oOO().equals("CHIME_ANDROID_SDK") && !this.f12729oOooOoOooO.m18034Oo00oOo00o()) || !oooooooooo.m10O0o0oO0o0o()) {
            return this.f12720O00ooO00oo.m3220oOooOoOooO();
        }
        String strM37O00ooO00oo = m11422O0oOOO0oOO().m37O00ooO00oo();
        return TextUtils.isEmpty(strM37O00ooO00oo) ? this.f12720O00ooO00oo.m3220oOooOoOooO() : strM37O00ooO00oo;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final p001O000O000.oOOoooOOoo m11429Oo0OOOo0OO(p001O000O000.oOOoooOOoo oooooooooo) throws FirebaseInstallationsException {
        oOOoooOOoo ooooooooooM17869oOOoooOOoo = this.f12730oOooooOooo.m17869oOOoooOOoo(m11419O0o0OO0o0O(), oooooooooo.mo18oOOoooOOoo(), m11425OOOoOOOo(), m11420O0o0oO0o0o(), (oooooooooo.mo18oOOoooOOoo() == null || oooooooooo.mo18oOOoooOOoo().length() != 11) ? null : m11422O0oOOO0oOO().m40O0Oo0O0Oo0());
        int i = oOooooOooo.f12732oOooOoOooO[ooooooooooM17869oOOoooOOoo.mo17839O000oO000o().ordinal()];
        if (i == 1) {
            return oooooooooo.m15O0oooO0ooo(ooooooooooM17869oOOoooOOoo.mo17842oOoOoOoO(), ooooooooooM17869oOOoooOOoo.mo17841oOOoooOOoo(), this.f12727oOOoooOOoo.m3228oOooooOooo(), ooooooooooM17869oOOoooOOoo.mo17843oOooooOooo().mo17831oOoOoOoO(), ooooooooooM17869oOOoooOOoo.mo17843oOooooOooo().mo17830oOOoooOOoo());
        }
        if (i == 2) {
            return oooooooooo.m14O0oo0O0oo0("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.oOooOoOooO.UNAVAILABLE);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m11430Oo0OoOo0Oo(Exception exc) {
        synchronized (this.f12721O0O0oO0O0o) {
            try {
                Iterator it = this.f12726O0o0OO0o0O.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1270O0o0oO0o0o) it.next()).mo3208oOooOoOooO(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m11431Oo0o0Oo0o0(p001O000O000.oOOoooOOoo oooooooooo) {
        synchronized (this.f12721O0O0oO0O0o) {
            try {
                Iterator it = this.f12726O0o0OO0o0O.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1270O0o0oO0o0o) it.next()).mo3209oOooooOooo(oooooooooo)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final synchronized void m11432Oo0oOOo0oO(String str) {
        this.f12724O0OooO0Ooo = str;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final synchronized void m11433OoO0OoO0(p001O000O000.oOOoooOOoo oooooooooo, p001O000O000.oOOoooOOoo oooooooooo2) {
        if (this.f12725O0o00O0o00.size() != 0 && !TextUtils.equals(oooooooooo.mo18oOOoooOOoo(), oooooooooo2.mo18oOOoooOOoo())) {
            Iterator it = this.f12725O0o00O0o00.iterator();
            if (it.hasNext()) {
                O0ooO0oo.m6003oOooOoOooO(it.next());
                oooooooooo2.mo18oOOoooOOoo();
                throw null;
            }
        }
    }

    @Override // p134OoOOOoOO.O0O0oO0O0o
    public Task getId() {
        m11427OOoOOOoO();
        String strM11421O0oO0O0oO0 = m11421O0oO0O0oO0();
        if (strM11421O0oO0O0oO0 != null) {
            return Tasks.forResult(strM11421O0oO0O0oO0);
        }
        Task taskM11414O0O0oO0O0o = m11414O0O0oO0O0o();
        this.f12722O0OOoO0OOo.execute(new Runnable() { // from class: OoOOʝOoOOǹʝ.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                this.f3849oOOoooOOoo.m11417O0OooO0Ooo(false);
            }
        });
        return taskM11414O0O0oO0O0o;
    }

    @Override // p134OoOOOoOO.O0O0oO0O0o
    /* renamed from: oOooOęoOooOၑę */
    public Task mo3207oOooOoOooO(final boolean z) {
        m11427OOoOOOoO();
        Task taskM11413O00ooO00oo = m11413O00ooO00oo();
        this.f12722O0OOoO0OOo.execute(new Runnable() { // from class: OoOOʝOoOOǹʝ.O000oŠO000o͗Š
            @Override // java.lang.Runnable
            public final void run() {
                this.f3837oOOoooOOoo.m11417O0OooO0Ooo(z);
            }
        });
        return taskM11413O00ooO00oo;
    }

    public oOooOoOooO(ExecutorService executorService, Executor executor, O000oO000o o000oO000o, p240oO00oO00.oOoOoOoO oooooooo, oOoOoOoO oooooooo2, C1271O0oO0O0oO0 c1271O0oO0O0oO0, OOOoOOOo oOOoOOOo, C1269O0o0OO0o0O c1269O0o0OO0o0O) {
        this.f12721O0O0oO0O0o = new Object();
        this.f12725O0o00O0o00 = new HashSet();
        this.f12726O0o0OO0o0O = new ArrayList();
        this.f12729oOooOoOooO = o000oO000o;
        this.f12730oOooooOooo = oooooooo;
        this.f12728oOoOoOoO = oooooooo2;
        this.f12727oOOoooOOoo = c1271O0oO0O0oO0;
        this.f12719O000oO000o = oOOoOOOo;
        this.f12720O00ooO00oo = c1269O0o0OO0o0O;
        this.f12722O0OOoO0OOo = executorService;
        this.f12723O0Oo0O0Oo0 = executor;
    }
}
