package p268oOOooOOo;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p136OoOo0OoOo0.AbstractC1276oOooooOooo;
import p136OoOo0OoOo0.O00ooO00oo;
import p225o0oOOo0oOO.AbstractC6424oOooOoOooO;
import p225o0oOOo0oOO.InterfaceC6425oOooooOooo;
import p225o0oOOo0oOO.oOOoooOOoo;
import p256oOO0oOO0.AbstractC6517oOooooOooo;
import p256oOO0oOO0.O000oO000o;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;

/* renamed from: oOOoɧoOOoඩɧ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6525oOooooOooo implements InterfaceC6524oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static volatile InterfaceC6524oOooOoOooO f18172oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AppMeasurementSdk f18173oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f18174oOooooOooo;

    /* renamed from: oOOoɧoOOoඩɧ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC6524oOooOoOooO.InterfaceC0704oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f18175oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ C6525oOooooOooo f18176oOooooOooo;

        public oOooOoOooO(C6525oOooooOooo c6525oOooooOooo, String str) {
            this.f18175oOooOoOooO = str;
            Objects.requireNonNull(c6525oOooooOooo);
            this.f18176oOooooOooo = c6525oOooooOooo;
        }
    }

    public C6525oOooooOooo(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f18173oOooOoOooO = appMeasurementSdk;
        this.f18174oOooooOooo = new ConcurrentHashMap();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ void m18092oOOoooOOoo(AbstractC6424oOooOoOooO abstractC6424oOooOoOooO) {
        throw null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC6524oOooOoOooO m18093oOoOoOoO(O000oO000o o000oO000o, Context context, oOOoooOOoo oooooooooo) {
        Preconditions.checkNotNull(o000oO000o);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(oooooooooo);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f18172oOoOoOoO == null) {
            synchronized (C6525oOooooOooo.class) {
                try {
                    if (f18172oOoOoOoO == null) {
                        Bundle bundle = new Bundle(1);
                        if (o000oO000o.m18034Oo00oOo00o()) {
                            oooooooooo.mo17290oOooOoOooO(AbstractC6517oOooooOooo.class, new Executor() { // from class: oOOoɧoOOoඩɧ.oOOooşoOOooವş
                                @Override // java.util.concurrent.Executor
                                public final /* synthetic */ void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new InterfaceC6425oOooooOooo() { // from class: oOOoɧoOOoඩɧ.oOoOŞoOoO๓Ş
                                @Override // p225o0oOOo0oOO.InterfaceC6425oOooooOooo
                                /* renamed from: oOooOęoOooOၑę */
                                public final /* synthetic */ void mo17291oOooOoOooO(AbstractC6424oOooOoOooO abstractC6424oOooOoOooO) {
                                    C6525oOooooOooo.m18092oOOoooOOoo(abstractC6424oOooOoOooO);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", o000oO000o.m18033OOoOOOoO());
                        }
                        f18172oOoOoOoO = new C6525oOooooOooo(zzfb.zza(context, bundle).zzb());
                    }
                } finally {
                }
            }
        }
        return f18172oOoOoOoO;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m18094O000oO000o(String str) {
        if (str.isEmpty()) {
            return false;
        }
        Map map = this.f18174oOooooOooo;
        return map.containsKey(str) && map.get(str) != null;
    }

    @Override // p268oOOooOOo.InterfaceC6524oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo18089oOooOoOooO(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (AbstractC1276oOooooOooo.m3241oOooOoOooO(str) && AbstractC1276oOooooOooo.m3242oOooooOooo(str2, bundle) && AbstractC1276oOooooOooo.m3239oOOoooOOoo(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f18173oOooOoOooO.logEvent(str, str2, bundle);
        }
    }

    @Override // p268oOOooOOo.InterfaceC6524oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public InterfaceC6524oOooOoOooO.InterfaceC0704oOooOoOooO mo18090oOooooOooo(String str, InterfaceC6524oOooOoOooO.oOooooOooo oooooooooo) {
        Preconditions.checkNotNull(oooooooooo);
        if (AbstractC1276oOooooOooo.m3241oOooOoOooO(str) && !m18094O000oO000o(str)) {
            AppMeasurementSdk appMeasurementSdk = this.f18173oOooOoOooO;
            Object oooooooooo2 = AppMeasurement.FIAM_ORIGIN.equals(str) ? new p136OoOo0OoOo0.oOOoooOOoo(appMeasurementSdk, oooooooooo) : "clx".equals(str) ? new O00ooO00oo(appMeasurementSdk, oooooooooo) : null;
            if (oooooooooo2 != null) {
                this.f18174oOooooOooo.put(str, oooooooooo2);
                return new oOooOoOooO(this, str);
            }
        }
        return null;
    }
}
