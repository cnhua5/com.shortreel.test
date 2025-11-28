package p256oOO0oOO0;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.view.AbstractC1783O0oooO0ooo;
import androidx.collection.ArrayMap;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p028O0o0O0o0.C0938oOooooOooo;
import p149Ooo0Ooo0.EnumC1381Oo0oOOo0oO;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p286oOoooOoo.C6548O0oO0O0oO0;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O00ooO00oo;
import p286oOoooOoo.OOOoOOOo;

/* renamed from: oOO0ɥoOO0గɥ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Object f18093O0o00O0o00 = new Object();

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final Map f18094O0o0OO0o0O = new ArrayMap();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final OOOoOOOo f18097O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC6468oOooooOooo f18098O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6548O0oO0O0oO0 f18101oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0o00O0o00 f18102oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f18103oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f18104oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicBoolean f18095O000oO000o = new AtomicBoolean(false);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AtomicBoolean f18096O00ooO00oo = new AtomicBoolean();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final List f18099O0Oo0O0Oo0 = new CopyOnWriteArrayList();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final List f18100O0OooO0Ooo = new CopyOnWriteArrayList();

    /* renamed from: oOO0ɥoOO0గɥ.O000oŠO000o͗Š$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends BroadcastReceiver {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static AtomicReference f18105oOooooOooo = new AtomicReference();

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f18106oOooOoOooO;

        public oOoOoOoO(Context context) {
            this.f18106oOooOoOooO = context;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static void m18037oOooooOooo(Context context) {
            if (f18105oOooooOooo.get() == null) {
                oOoOoOoO oooooooo = new oOoOoOoO(context);
                if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(f18105oOooooOooo, null, oooooooo)) {
                    context.registerReceiver(oooooooo, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m18038oOoOoOoO() {
            this.f18106oOooOoOooO.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (O000oO000o.f18093O0o00O0o00) {
                try {
                    Iterator it = O000oO000o.f18094O0o0OO0o0O.values().iterator();
                    while (it.hasNext()) {
                        ((O000oO000o) it.next()).m18032O0ooO0oo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m18038oOoOoOoO();
        }
    }

    /* renamed from: oOO0ɥoOO0గɥ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onBackgroundStateChanged(boolean z);
    }

    /* renamed from: oOO0ɥoOO0గɥ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6513oOooooOooo implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static AtomicReference f18107oOooOoOooO = new AtomicReference();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static void m18040oOooooOooo(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f18107oOooOoOooO.get() == null) {
                    C6513oOooooOooo c6513oOooooOooo = new C6513oOooooOooo();
                    if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(f18107oOooOoOooO, null, c6513oOooooOooo)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(c6513oOooooOooo);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z) {
            synchronized (O000oO000o.f18093O0o00O0o00) {
                try {
                    Iterator it = new ArrayList(O000oO000o.f18094O0o0OO0o0O.values()).iterator();
                    while (it.hasNext()) {
                        O000oO000o o000oO000o = (O000oO000o) it.next();
                        if (o000oO000o.f18095O000oO000o.get()) {
                            o000oO000o.m18035Oo0OoOo0Oo(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public O000oO000o(final Context context, String str, O0o00O0o00 o0o00O0o00) {
        this.f18103oOooOoOooO = (Context) Preconditions.checkNotNull(context);
        this.f18104oOooooOooo = Preconditions.checkNotEmpty(str);
        this.f18102oOoOoOoO = (O0o00O0o00) Preconditions.checkNotNull(o0o00O0o00);
        AbstractC6515O0o0OO0o0O abstractC6515O0o0OO0o0OM11437oOooooOooo = FirebaseInitProvider.m11437oOooooOooo();
        p028O0o0O0o0.oOoOoOoO.m520oOooooOooo("Firebase");
        p028O0o0O0o0.oOoOoOoO.m520oOooooOooo("ComponentDiscovery");
        List listM18222oOooooOooo = O00ooO00oo.m18220oOoOoOoO(context, ComponentDiscoveryService.class).m18222oOooooOooo();
        p028O0o0O0o0.oOoOoOoO.m519oOooOoOooO();
        p028O0o0O0o0.oOoOoOoO.m520oOooooOooo("Runtime");
        C6548O0oO0O0oO0.C6549oOooooOooo c6549oOooooOoooM18243O00ooO00oo = C6548O0oO0O0oO0.m18229O0o0oO0o0o(EnumC1381Oo0oOOo0oO.INSTANCE).m18244oOOoooOOoo(listM18222oOooooOooo).m18245oOoOoOoO(new FirebaseCommonRegistrar()).m18245oOoOoOoO(new ExecutorsRegistrar()).m18246oOooooOooo(C6559oOoOoOoO.m18301O0oo0O0oo0(context, Context.class, new Class[0])).m18246oOooooOooo(C6559oOoOoOoO.m18301O0oo0O0oo0(this, O000oO000o.class, new Class[0])).m18246oOooooOooo(C6559oOoOoOoO.m18301O0oo0O0oo0(o0o00O0o00, O0o00O0o00.class, new Class[0])).m18243O00ooO00oo(new C0938oOooooOooo());
        if (UserManagerCompat.isUserUnlocked(context) && FirebaseInitProvider.m11435oOoOoOoO()) {
            c6549oOooooOoooM18243O00ooO00oo.m18246oOooooOooo(C6559oOoOoOoO.m18301O0oo0O0oo0(abstractC6515O0o0OO0o0OM11437oOooooOooo, AbstractC6515O0o0OO0o0O.class, new Class[0]));
        }
        C6548O0oO0O0oO0 c6548O0oO0O0oO0M18242O000oO000o = c6549oOooooOoooM18243O00ooO00oo.m18242O000oO000o();
        this.f18101oOOoooOOoo = c6548O0oO0O0oO0M18242O000oO000o;
        p028O0o0O0o0.oOoOoOoO.m519oOooOoOooO();
        this.f18097O0O0oO0O0o = new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: oOO0ɥoOO0గɥ.oOoOŞoOoO๓Ş
            @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
            public final Object get() {
                return O000oO000o.m18023oOooooOooo(this.f18116oOooOoOooO, context);
            }
        });
        this.f18098O0OOoO0OOo = c6548O0oO0O0oO0M18242O000oO000o.mo18294oOOoooOOoo(p226o0oOoo0oOo.O00ooO00oo.class);
        m18024O0O0oO0O0o(new oOooOoOooO() { // from class: oOO0ɥoOO0గɥ.oOOooşoOOooವş
            @Override // p256oOO0oOO0.O000oO000o.oOooOoOooO
            public final void onBackgroundStateChanged(boolean z) {
                O000oO000o.m18022oOooOoOooO(this.f18115oOooOoOooO, z);
            }
        });
        p028O0o0O0o0.oOoOoOoO.m519oOooOoOooO();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static List m18013O0o00O0o00() {
        ArrayList arrayList = new ArrayList();
        synchronized (f18093O0o00O0o00) {
            try {
                Iterator it = f18094O0o0OO0o0O.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(((O000oO000o) it.next()).m18029O0oOOO0oOO());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static O000oO000o m18014O0o0oO0o0o() {
        O000oO000o o000oO000o;
        synchronized (f18093O0o00O0o00) {
            try {
                o000oO000o = (O000oO000o) f18094O0o0OO0o0O.get("[DEFAULT]");
                if (o000oO000o == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((p226o0oOoo0oOo.O00ooO00oo) o000oO000o.f18098O0OOoO0OOo.get()).m17297O0O0oO0O0o();
            } catch (Throwable th) {
                throw th;
            }
        }
        return o000oO000o;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static O000oO000o m18015O0oO0O0oO0(String str) {
        O000oO000o o000oO000o;
        String str2;
        synchronized (f18093O0o00O0o00) {
            try {
                o000oO000o = (O000oO000o) f18094O0o0OO0o0O.get(m18019Oo0OOOo0OO(str));
                if (o000oO000o == null) {
                    List listM18013O0o00O0o00 = m18013O0o00O0o00();
                    if (listM18013O0o00O0o00.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", listM18013O0o00O0o00);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                ((p226o0oOoo0oOo.O00ooO00oo) o000oO000o.f18098O0OOoO0OOo.get()).m17297O0O0oO0O0o();
            } finally {
            }
        }
        return o000oO000o;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static O000oO000o m18016O0oooO0ooo(Context context) {
        synchronized (f18093O0o00O0o00) {
            try {
                if (f18094O0o0OO0o0O.containsKey("[DEFAULT]")) {
                    return m18014O0o0oO0o0o();
                }
                O0o00O0o00 o0o00O0o00M18041oOooOoOooO = O0o00O0o00.m18041oOooOoOooO(context);
                if (o0o00O0o00M18041oOooOoOooO == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m18017OOOoOOOo(context, o0o00O0o00M18041oOooOoOooO);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static O000oO000o m18017OOOoOOOo(Context context, O0o00O0o00 o0o00O0o00) {
        return m18018OOo0OOo0(context, o0o00O0o00, "[DEFAULT]");
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static O000oO000o m18018OOo0OOo0(Context context, O0o00O0o00 o0o00O0o00, String str) {
        O000oO000o o000oO000o;
        C6513oOooooOooo.m18040oOooooOooo(context);
        String strM18019Oo0OOOo0OO = m18019Oo0OOOo0OO(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f18093O0o00O0o00) {
            Map map = f18094O0o0OO0o0O;
            Preconditions.checkState(!map.containsKey(strM18019Oo0OOOo0OO), "FirebaseApp name " + strM18019Oo0OOOo0OO + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            o000oO000o = new O000oO000o(context, strM18019Oo0OOOo0OO, o0o00O0o00);
            map.put(strM18019Oo0OOOo0OO, o000oO000o);
        }
        o000oO000o.m18032O0ooO0oo();
        return o000oO000o;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static String m18019Oo0OOOo0OO(String str) {
        return str.trim();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m18022oOooOoOooO(O000oO000o o000oO000o, boolean z) {
        if (z) {
            o000oO000o.getClass();
        } else {
            ((p226o0oOoo0oOo.O00ooO00oo) o000oO000o.f18098O0OOoO0OOo.get()).m17297O0O0oO0O0o();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ p005O00OO00O.oOooOoOooO m18023oOooooOooo(O000oO000o o000oO000o, Context context) {
        return new p005O00OO00O.oOooOoOooO(context, o000oO000o.m18031O0oo0O0oo0(), (p225o0oOOo0oOO.oOoOoOoO) o000oO000o.f18101oOOoooOOoo.mo18295oOooOoOooO(p225o0oOOo0oOO.oOoOoOoO.class));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m18024O0O0oO0O0o(oOooOoOooO oooooooooo) {
        m18026O0Oo0O0Oo0();
        if (this.f18095O000oO000o.get() && BackgroundDetector.getInstance().isInBackground()) {
            oooooooooo.onBackgroundStateChanged(true);
        }
        this.f18099O0Oo0O0Oo0.add(oooooooooo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m18025O0OOoO0OOo(O00ooO00oo o00ooO00oo) {
        m18026O0Oo0O0Oo0();
        Preconditions.checkNotNull(o00ooO00oo);
        this.f18100O0OooO0Ooo.add(o00ooO00oo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m18026O0Oo0O0Oo0() {
        Preconditions.checkState(!this.f18096O00ooO00oo.get(), "FirebaseApp was deleted");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Object m18027O0OooO0Ooo(Class cls) {
        m18026O0Oo0O0Oo0();
        return this.f18101oOOoooOOoo.mo18295oOooOoOooO(cls);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Context m18028O0o0OO0o0O() {
        m18026O0Oo0O0Oo0();
        return this.f18103oOooOoOooO;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public String m18029O0oOOO0oOO() {
        m18026O0Oo0O0Oo0();
        return this.f18104oOooooOooo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public O0o00O0o00 m18030O0oOoO0oOo() {
        m18026O0Oo0O0Oo0();
        return this.f18102oOoOoOoO;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String m18031O0oo0O0oo0() {
        return Base64Utils.encodeUrlSafeNoPadding(m18029O0oOOO0oOO().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(m18030O0oOoO0oOo().m18044oOoOoOoO().getBytes(Charset.defaultCharset()));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m18032O0ooO0oo() {
        if (!UserManagerCompat.isUserUnlocked(this.f18103oOooOoOooO)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m18029O0oOOO0oOO());
            oOoOoOoO.m18037oOooooOooo(this.f18103oOooOoOooO);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m18029O0oOOO0oOO());
        this.f18101oOOoooOOoo.m18235O0oOoO0oOo(m18034Oo00oOo00o());
        ((p226o0oOoo0oOo.O00ooO00oo) this.f18098O0OOoO0OOo.get()).m17297O0O0oO0O0o();
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean m18033OOoOOOoO() {
        m18026O0Oo0O0Oo0();
        return ((p005O00OO00O.oOooOoOooO) this.f18097O0O0oO0O0o.get()).m56oOooooOooo();
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean m18034Oo00oOo00o() {
        return "[DEFAULT]".equals(m18029O0oOOO0oOO());
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m18035Oo0OoOo0Oo(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f18099O0Oo0O0Oo0.iterator();
        while (it.hasNext()) {
            ((oOooOoOooO) it.next()).onBackgroundStateChanged(z);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof O000oO000o) {
            return this.f18104oOooooOooo.equals(((O000oO000o) obj).m18029O0oOOO0oOO());
        }
        return false;
    }

    public int hashCode() {
        return this.f18104oOooooOooo.hashCode();
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.f18104oOooooOooo).add("options", this.f18102oOoOoOoO).toString();
    }
}
