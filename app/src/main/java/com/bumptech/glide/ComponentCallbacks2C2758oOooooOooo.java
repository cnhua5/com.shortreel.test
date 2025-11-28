package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.O0ooO0oo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.O0o00O0o00;
import p132OoOO0OoOO0.O0OOoO0OOo;
import p161OoooOOoooO.C1430O0oOOO0oOO;
import p161OoooOOoooO.oOoOoOoO;
import p172o0000o0000.AbstractC6139oOooOoOooO;
import p173o000Oo000O.O00ooO00oo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: com.bumptech.glide.oOoooĚoOoooюĚ */
/* loaded from: classes3.dex */
public class ComponentCallbacks2C2758oOooooOooo implements ComponentCallbacks2 {

    /* renamed from: O0oO0űO0oO0ƙű */
    public static volatile ComponentCallbacks2C2758oOooooOooo f8165O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static volatile boolean f8166O0oOOO0oOO;

    /* renamed from: O000oŠO000o͗Š */
    public final oOOoooOOoo f8167O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final O0OOoO0OOo f8168O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final oOOoooOOoo f8169O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final InterfaceC1233oOooooOooo f8170O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C1430O0oOOO0oOO f8171O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final oOoOoOoO f8172O0OooO0Ooo;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final oOooOoOooO f8174O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş */
    public final O0o00O0o00 f8176oOOoooOOoo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final List f8173O0o00O0o00 = new ArrayList();

    /* renamed from: O0o0oůO0o0oͻů */
    public O00ooO00oo f8175O0o0oO0o0o = O00ooO00oo.NORMAL;

    /* renamed from: com.bumptech.glide.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public interface oOooOoOooO {
        O00ooO00oo build();
    }

    public ComponentCallbacks2C2758oOooooOooo(Context context, O0o00O0o00 o0o00O0o00, O0OOoO0OOo o0OOoO0OOo, oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, C1430O0oOOO0oOO c1430O0oOOO0oOO, oOoOoOoO oooooooo, int i, oOooOoOooO oooooooooo2, Map map, List list, List list2, AbstractC6139oOooOoOooO abstractC6139oOooOoOooO, O000oO000o o000oO000o) {
        this.f8176oOOoooOOoo = o0o00O0o00;
        this.f8167O000oO000o = oooooooooo;
        this.f8170O0OOoO0OOo = interfaceC1233oOooooOooo;
        this.f8168O00ooO00oo = o0OOoO0OOo;
        this.f8171O0Oo0O0Oo0 = c1430O0oOOO0oOO;
        this.f8172O0OooO0Ooo = oooooooo;
        this.f8174O0o0OO0o0O = oooooooooo2;
        this.f8169O0O0oO0O0o = new oOOoooOOoo(context, interfaceC1233oOooooOooo, O0OOoO0OOo.m6701oOOoooOOoo(this, list2, abstractC6139oOooOoOooO), new p174o000oo000o.O00ooO00oo(), oooooooooo2, map, list, o0o00O0o00, o000oO000o, i);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static C1430O0oOOO0oOO m6893O0o0OO0o0O(Context context) {
        AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m6901oOoOoOoO(context).m6909O0o00O0o00();
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static void m6894O0o0oO0o0o(Context context, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        m6895O0oO0O0oO0(context, new oOoOoOoO(), generatedAppGlideModule);
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m6895O0oO0O0oO0(Context context, oOoOoOoO oooooooo, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Context applicationContext = context.getApplicationContext();
        List listM15867oOooooOooo = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.m15869oOoOoOoO()) {
            listM15867oOooooOooo = new p172o0000o0000.oOOoooOOoo(applicationContext).m15867oOooooOooo();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.m6695oOOoooOOoo().isEmpty()) {
            generatedAppGlideModule.m6695oOOoooOOoo();
            Iterator it = listM15867oOooooOooo.iterator();
            if (it.hasNext()) {
                O0ooO0oo.m6003oOooOoOooO(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listM15867oOooooOooo.iterator();
            if (it2.hasNext()) {
                O0ooO0oo.m6003oOooOoOooO(it2.next());
                new StringBuilder().append("Discovered GlideModule from manifest: ");
                throw null;
            }
        }
        oooooooo.m6892oOooooOooo(generatedAppGlideModule != null ? generatedAppGlideModule.m6694O000oO000o() : null);
        Iterator it3 = listM15867oOooooOooo.iterator();
        if (it3.hasNext()) {
            O0ooO0oo.m6003oOooOoOooO(it3.next());
            throw null;
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.m15870oOooooOooo(applicationContext, oooooooo);
        }
        ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOoooM6891oOooOoOooO = oooooooo.m6891oOooOoOooO(applicationContext, listM15867oOooooOooo, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C2758oOooooOoooM6891oOooOoOooO);
        f8165O0oO0O0oO0 = componentCallbacks2C2758oOooooOoooM6891oOooOoOooO;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static void m6896O0oo0O0oo0(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: OOOoźOOOoօź */
    public static ComponentCallbacks2C2741O0OooO0Ooo m6897OOOoOOOo(Context context) {
        return m6893O0o0OO0o0O(context).m4042O00ooO00oo(context);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static ComponentCallbacks2C2741O0OooO0Ooo m6898OOo0OOo0(View view) {
        return m6893O0o0OO0o0O(view.getContext()).m4043O0O0oO0O0o(view);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static ComponentCallbacks2C2741O0OooO0Ooo m6899OOoOOOoO(FragmentActivity fragmentActivity) {
        return m6893O0o0OO0o0O(fragmentActivity).m4045O0Oo0O0Oo0(fragmentActivity);
    }

    /* renamed from: oOOooşoOOooವş */
    public static GeneratedAppGlideModule m6900oOOoooOOoo(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e) {
            m6896O0oo0O0oo0(e);
            return null;
        } catch (InstantiationException e2) {
            m6896O0oo0O0oo0(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            m6896O0oo0O0oo0(e3);
            return null;
        } catch (InvocationTargetException e4) {
            m6896O0oo0O0oo0(e4);
            return null;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static ComponentCallbacks2C2758oOooooOooo m6901oOoOoOoO(Context context) {
        if (f8165O0oO0O0oO0 == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM6900oOOoooOOoo = m6900oOOoooOOoo(context.getApplicationContext());
            synchronized (ComponentCallbacks2C2758oOooooOooo.class) {
                try {
                    if (f8165O0oO0O0oO0 == null) {
                        m6902oOooOoOooO(context, generatedAppGlideModuleM6900oOOoooOOoo);
                    }
                } finally {
                }
            }
        }
        return f8165O0oO0O0oO0;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m6902oOooOoOooO(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f8166O0oOOO0oOO) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f8166O0oOOO0oOO = true;
        try {
            m6894O0o0oO0o0o(context, generatedAppGlideModule);
        } finally {
            f8166O0oOOO0oOO = false;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public InterfaceC1233oOooooOooo m6903O000oO000o() {
        return this.f8170O0OOoO0OOo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public oOOoooOOoo m6904O00ooO00oo() {
        return this.f8167O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public oOoOoOoO m6905O0O0oO0O0o() {
        return this.f8172O0OooO0Ooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public Context m6906O0OOoO0OOo() {
        return this.f8169O0O0oO0O0o.getBaseContext();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public oOOoooOOoo m6907O0Oo0O0Oo0() {
        return this.f8169O0O0oO0O0o;
    }

    /* renamed from: O0OooūO0Oooېū */
    public Registry m6908O0OooO0Ooo() {
        return this.f8169O0O0oO0O0o.m6886O0Oo0O0Oo0();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public C1430O0oOOO0oOO m6909O0o00O0o00() {
        return this.f8171O0Oo0O0Oo0;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void m6910O0oOOO0oOO(ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0Ooo) {
        synchronized (this.f8173O0o00O0o00) {
            try {
                if (this.f8173O0o00O0o00.contains(componentCallbacks2C2741O0OooO0Ooo)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f8173O0o00O0o00.add(componentCallbacks2C2741O0OooO0Ooo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public boolean m6911O0oOoO0oOo(p174o000oo000o.O0OOoO0OOo o0OOoO0OOo) {
        synchronized (this.f8173O0o00O0o00) {
            try {
                Iterator it = this.f8173O0o00O0o00.iterator();
                while (it.hasNext()) {
                    if (((ComponentCallbacks2C2741O0OooO0Ooo) it.next()).m6740Oo0OOOo0OO(o0OOoO0OOo)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public void m6912O0oooO0ooo(ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0Ooo) {
        synchronized (this.f8173O0o00O0o00) {
            try {
                if (!this.f8173O0o00O0o00.contains(componentCallbacks2C2741O0OooO0Ooo)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f8173O0o00O0o00.remove(componentCallbacks2C2741O0OooO0Ooo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public void m6913O0ooO0oo(int i) {
        p180o00OOo00OO.O0o00O0o00.m16129oOooOoOooO();
        synchronized (this.f8173O0o00O0o00) {
            try {
                Iterator it = this.f8173O0o00O0o00.iterator();
                while (it.hasNext()) {
                    ((ComponentCallbacks2C2741O0OooO0Ooo) it.next()).onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8168O00ooO00oo.mo3096oOooOoOooO(i);
        this.f8167O000oO000o.mo2834oOooOoOooO(i);
        this.f8170O0OOoO0OOo.mo2865oOooOoOooO(i);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m6914oOooooOooo() {
        p180o00OOo00OO.O0o00O0o00.m16129oOooOoOooO();
        this.f8168O00ooO00oo.m3097oOooooOooo();
        this.f8167O000oO000o.mo2835oOooooOooo();
        this.f8170O0OOoO0OOo.mo2866oOooooOooo();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m6914oOooooOooo();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m6913O0ooO0oo(i);
    }
}
