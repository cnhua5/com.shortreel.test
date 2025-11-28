package p161OoooOOoooO;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.ComponentCallbacks2C2741O0OooO0Ooo;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p147Ooo0OOoo0O.Oo0o0Oo0o0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooOƟOoooOˡƟ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1430O0oOOO0oOO implements Handler.Callback {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final InterfaceC1431oOooooOooo f4662O0Oo0O0Oo0 = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC1431oOooooOooo f4663O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ArrayMap f4664O00ooO00oo = new ArrayMap();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f4665O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C1427O0o0oO0o0o f4666O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile ComponentCallbacks2C2741O0OooO0Ooo f4667oOOoooOOoo;

    /* renamed from: OoooOƟOoooOˡƟ.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1431oOooooOooo {
        @Override // p161OoooOOoooO.C1430O0oOOO0oOO.InterfaceC1431oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public ComponentCallbacks2C2741O0OooO0Ooo mo4047oOooOoOooO(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, InterfaceC1425O0OooO0Ooo interfaceC1425O0OooO0Ooo, InterfaceC1432O0oOoO0oOo interfaceC1432O0oOoO0oOo, Context context) {
            return new ComponentCallbacks2C2741O0OooO0Ooo(componentCallbacks2C2758oOooooOooo, interfaceC1425O0OooO0Ooo, interfaceC1432O0oOoO0oOo, context);
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1431oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        ComponentCallbacks2C2741O0OooO0Ooo mo4047oOooOoOooO(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, InterfaceC1425O0OooO0Ooo interfaceC1425O0OooO0Ooo, InterfaceC1432O0oOoO0oOo interfaceC1432O0oOoO0oOo, Context context);
    }

    public C1430O0oOOO0oOO(InterfaceC1431oOooooOooo interfaceC1431oOooooOooo) {
        interfaceC1431oOooooOooo = interfaceC1431oOooooOooo == null ? f4662O0Oo0O0Oo0 : interfaceC1431oOooooOooo;
        this.f4663O000oO000o = interfaceC1431oOooooOooo;
        this.f4666O0OOoO0OOo = new C1427O0o0oO0o0o(interfaceC1431oOooooOooo);
        this.f4665O0O0oO0O0o = m4040oOooooOooo();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m4036O0o00O0o00(Context context) {
        Activity activityM4038oOoOoOoO = m4038oOoOoOoO(context);
        return activityM4038oOoOoOoO == null || !activityM4038oOoOoOoO.isFinishing();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m4037oOOoooOOoo(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m4037oOOoooOOoo(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Activity m4038oOoOoOoO(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m4038oOoOoOoO(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m4039oOooOoOooO(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m4040oOooooOooo() {
        return (Oo0o0Oo0o0.f4289O00ooO00oo && Oo0o0Oo0o0.f4288O000oO000o) ? new O0OOoO0OOo() : new O00ooO00oo();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Fragment m4041O000oO000o(View view, FragmentActivity fragmentActivity) {
        this.f4664O00ooO00oo.clear();
        m4037oOOoooOOoo(fragmentActivity.getSupportFragmentManager().getFragments(), this.f4664O00ooO00oo);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f4664O00ooO00oo.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f4664O00ooO00oo.clear();
        return fragment;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public ComponentCallbacks2C2741O0OooO0Ooo m4042O00ooO00oo(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (O0o00O0o00.m16119O0oooO0ooo() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m4045O0Oo0O0Oo0((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m4042O00ooO00oo(contextWrapper.getBaseContext());
                }
            }
        }
        return m4046O0OooO0Ooo(context);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ComponentCallbacks2C2741O0OooO0Ooo m4043O0O0oO0O0o(View view) {
        if (O0o00O0o00.m16120O0ooO0oo()) {
            return m4042O00ooO00oo(view.getContext().getApplicationContext());
        }
        AbstractC6160O0OooO0Ooo.m16100O000oO000o(view);
        AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM4038oOoOoOoO = m4038oOoOoOoO(view.getContext());
        if (activityM4038oOoOoOoO == null) {
            return m4042O00ooO00oo(view.getContext().getApplicationContext());
        }
        if (!(activityM4038oOoOoOoO instanceof FragmentActivity)) {
            return m4042O00ooO00oo(view.getContext().getApplicationContext());
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activityM4038oOoOoOoO;
        Fragment fragmentM4041O000oO000o = m4041O000oO000o(view, fragmentActivity);
        return fragmentM4041O000oO000o != null ? m4044O0OOoO0OOo(fragmentM4041O000oO000o) : m4045O0Oo0O0Oo0(fragmentActivity);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ComponentCallbacks2C2741O0OooO0Ooo m4044O0OOoO0OOo(Fragment fragment) {
        AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (O0o00O0o00.m16120O0ooO0oo()) {
            return m4042O00ooO00oo(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f4665O0O0oO0O0o.mo4028oOooOoOooO(fragment.getActivity());
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f4666O0OOoO0OOo.m4034oOooooOooo(context, ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public ComponentCallbacks2C2741O0OooO0Ooo m4045O0Oo0O0Oo0(FragmentActivity fragmentActivity) {
        if (O0o00O0o00.m16120O0ooO0oo()) {
            return m4042O00ooO00oo(fragmentActivity.getApplicationContext());
        }
        m4039oOooOoOooO(fragmentActivity);
        this.f4665O0O0oO0O0o.mo4028oOooOoOooO(fragmentActivity);
        boolean zM4036O0o00O0o00 = m4036O0o00O0o00(fragmentActivity);
        return this.f4666O0OOoO0OOo.m4034oOooooOooo(fragmentActivity, ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zM4036O0o00O0o00);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final ComponentCallbacks2C2741O0OooO0Ooo m4046O0OooO0Ooo(Context context) {
        if (this.f4667oOOoooOOoo == null) {
            synchronized (this) {
                try {
                    if (this.f4667oOOoooOOoo == null) {
                        this.f4667oOOoooOOoo = this.f4663O000oO000o.mo4047oOooOoOooO(ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context.getApplicationContext()), new C1437oOooOoOooO(), new O0O0oO0O0o(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f4667oOOoooOOoo;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }
}
