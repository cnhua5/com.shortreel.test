package p331oooooooo;

import android.app.job.JobInfo;
import androidx.work.WorkRequest;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p010O00oO00o.InterfaceC0851oOooOoOooO;
import p317ooOo0ooOo0.O000oO000o;
import p331oooooooo.C6741oOoOoOoO;

/* renamed from: ooooȏoooo࣢ȏ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo {

    /* renamed from: ooooȏoooo࣢ȏ.O00ooťO00ooӂť$oOoOŞoOoO๓Ş, reason: invalid class name */
    public enum oOoOoOoO {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* renamed from: ooooȏoooo࣢ȏ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public InterfaceC0851oOooOoOooO f19336oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Map f19337oOooooOooo = new HashMap();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOooOoOooO m19314oOoOoOoO(InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO) {
            this.f19336oOooOoOooO = interfaceC0851oOooOoOooO;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO m19315oOooOoOooO(O000oO000o o000oO000o, AbstractC6731oOooooOooo abstractC6731oOooooOooo) {
            this.f19337oOooooOooo.put(o000oO000o, abstractC6731oOooooOooo);
            return this;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public O00ooO00oo m19316oOooooOooo() {
            if (this.f19336oOooOoOooO == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f19337oOooooOooo.keySet().size() < O000oO000o.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f19337oOooooOooo;
            this.f19337oOooooOooo = new HashMap();
            return O00ooO00oo.m19306oOOoooOOoo(this.f19336oOooOoOooO, map);
        }
    }

    /* renamed from: ooooȏoooo࣢ȏ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC6731oOooooOooo {

        /* renamed from: ooooȏoooo࣢ȏ.O00ooťO00ooӂť$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public static abstract class oOooOoOooO {
            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public abstract oOooOoOooO mo19321oOOoooOOoo(long j);

            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
            public abstract oOooOoOooO mo19322oOoOoOoO(Set set);

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public abstract AbstractC6731oOooooOooo mo19323oOooOoOooO();

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public abstract oOooOoOooO mo19324oOooooOooo(long j);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m19317oOooOoOooO() {
            return new C6741oOoOoOoO.C6742oOooooOooo().mo19322oOoOoOoO(Collections.EMPTY_SET);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public abstract long mo19318oOOoooOOoo();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public abstract Set mo19319oOoOoOoO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public abstract long mo19320oOooooOooo();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O00ooO00oo m19304O00ooO00oo(InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO) {
        return m19307oOooooOooo().m19315oOooOoOooO(O000oO000o.DEFAULT, AbstractC6731oOooooOooo.m19317oOooOoOooO().mo19324oOooooOooo(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).mo19321oOOoooOOoo(86400000L).mo19323oOooOoOooO()).m19315oOooOoOooO(O000oO000o.HIGHEST, AbstractC6731oOooooOooo.m19317oOooOoOooO().mo19324oOooooOooo(1000L).mo19321oOOoooOOoo(86400000L).mo19323oOooOoOooO()).m19315oOooOoOooO(O000oO000o.VERY_LOW, AbstractC6731oOooooOooo.m19317oOooOoOooO().mo19324oOooooOooo(86400000L).mo19321oOOoooOOoo(86400000L).mo19322oOoOoOoO(m19305O0Oo0O0Oo0(oOoOoOoO.DEVICE_IDLE)).mo19323oOooOoOooO()).m19314oOoOoOoO(interfaceC0851oOooOoOooO).m19316oOooooOooo();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static Set m19305O0Oo0O0Oo0(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static O00ooO00oo m19306oOOoooOOoo(InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, Map map) {
        return new C6744oOooooOooo(interfaceC0851oOooOoOooO, map);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOooOoOooO m19307oOooooOooo() {
        return new oOooOoOooO();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract InterfaceC0851oOooOoOooO mo19308O000oO000o();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long m19309O0O0oO0O0o(O000oO000o o000oO000o, long j, int i) {
        long time = j - mo19308O000oO000o().getTime();
        AbstractC6731oOooooOooo abstractC6731oOooooOooo = (AbstractC6731oOooooOooo) mo19310O0OOoO0OOo().get(o000oO000o);
        return Math.min(Math.max(m19313oOooOoOooO(i, abstractC6731oOooooOooo.mo19320oOooooOooo()), time), abstractC6731oOooooOooo.mo19318oOOoooOOoo());
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public abstract Map mo19310O0OOoO0OOo();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m19311O0OooO0Ooo(JobInfo.Builder builder, Set set) {
        if (set.contains(oOoOoOoO.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(oOoOoOoO.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(oOoOoOoO.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public JobInfo.Builder m19312oOoOoOoO(JobInfo.Builder builder, O000oO000o o000oO000o, long j, int i) {
        builder.setMinimumLatency(m19309O0O0oO0O0o(o000oO000o, j, i));
        m19311O0OooO0Ooo(builder, ((AbstractC6731oOooooOooo) mo19310O0OOoO0OOo().get(o000oO000o)).mo19319oOoOoOoO());
        return builder;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long m19313oOooOoOooO(int i, long j) {
        return (long) (Math.pow(3.0d, i - 1) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * r7)));
    }
}
