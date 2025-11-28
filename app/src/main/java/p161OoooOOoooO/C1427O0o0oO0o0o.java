package p161OoooOOoooO;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.ComponentCallbacks2C2741O0OooO0Ooo;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p161OoooOOoooO.C1430O0oOOO0oOO;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooOƟOoooOˡƟ.O0o0oůO0o0oͻů */
/* loaded from: classes3.dex */
public final class C1427O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę */
    public final Map f4656oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ */
    public final C1430O0oOOO0oOO.InterfaceC1431oOooooOooo f4657oOooooOooo;

    /* renamed from: OoooOƟOoooOˡƟ.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ */
    public final class C1428oOooooOooo implements InterfaceC1432O0oOoO0oOo {

        /* renamed from: oOooOęoOooOၑę */
        public final FragmentManager f4660oOooOoOooO;

        public C1428oOooooOooo(FragmentManager fragmentManager) {
            this.f4660oOooOoOooO = fragmentManager;
        }

        @Override // p161OoooOOoooO.InterfaceC1432O0oOoO0oOo
        /* renamed from: oOooOęoOooOၑę */
        public Set mo4029oOooOoOooO() {
            HashSet hashSet = new HashSet();
            m4035oOooooOooo(this.f4660oOooOoOooO, hashSet);
            return hashSet;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final void m4035oOooooOooo(FragmentManager fragmentManager, Set set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                m4035oOooooOooo(fragment.getChildFragmentManager(), set);
                ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0OooM4033oOooOoOooO = C1427O0o0oO0o0o.this.m4033oOooOoOooO(fragment.getLifecycle());
                if (componentCallbacks2C2741O0OooO0OooM4033oOooOoOooO != null) {
                    set.add(componentCallbacks2C2741O0OooO0OooM4033oOooOoOooO);
                }
            }
        }
    }

    public C1427O0o0oO0o0o(C1430O0oOOO0oOO.InterfaceC1431oOooooOooo interfaceC1431oOooooOooo) {
        this.f4657oOooooOooo = interfaceC1431oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę */
    public ComponentCallbacks2C2741O0OooO0Ooo m4033oOooOoOooO(Lifecycle lifecycle) {
        O0o00O0o00.m16129oOooOoOooO();
        return (ComponentCallbacks2C2741O0OooO0Ooo) this.f4656oOooOoOooO.get(lifecycle);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public ComponentCallbacks2C2741O0OooO0Ooo m4034oOooooOooo(Context context, ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        O0o00O0o00.m16129oOooOoOooO();
        ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0OooM4033oOooOoOooO = m4033oOooOoOooO(lifecycle);
        if (componentCallbacks2C2741O0OooO0OooM4033oOooOoOooO != null) {
            return componentCallbacks2C2741O0OooO0OooM4033oOooOoOooO;
        }
        O0o00O0o00 o0o00O0o00 = new O0o00O0o00(lifecycle);
        ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0OooMo4047oOooOoOooO = this.f4657oOooooOooo.mo4047oOooOoOooO(componentCallbacks2C2758oOooooOooo, o0o00O0o00, new C1428oOooooOooo(fragmentManager), context);
        this.f4656oOooOoOooO.put(lifecycle, componentCallbacks2C2741O0OooO0OooMo4047oOooOoOooO);
        o0o00O0o00.mo4031oOooOoOooO(new oOooOoOooO(lifecycle));
        if (z) {
            componentCallbacks2C2741O0OooO0OooMo4047oOooOoOooO.onStart();
        }
        return componentCallbacks2C2741O0OooO0OooMo4047oOooOoOooO;
    }

    /* renamed from: OoooOƟOoooOˡƟ.O0o0oůO0o0oͻů$oOooOęoOooOၑę */
    public class oOooOoOooO implements InterfaceC1426O0o0OO0o0O {

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Lifecycle f4659oOOoooOOoo;

        public oOooOoOooO(Lifecycle lifecycle) {
            this.f4659oOOoooOOoo = lifecycle;
        }

        @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
        public void onDestroy() {
            C1427O0o0oO0o0o.this.f4656oOooOoOooO.remove(this.f4659oOOoooOOoo);
        }

        @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
        public void onStart() {
        }

        @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
        public void onStop() {
        }
    }
}
