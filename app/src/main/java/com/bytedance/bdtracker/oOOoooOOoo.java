package com.bytedance.bdtracker;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6307ooO0OooO0O;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.C6227OoO0oOoO0o;
import p186o00o0o00o0.C6252o0OOo0OO;
import p186o00o0o00o0.C6322oooooooo;
import p186o00o0o00o0.O0O0oO0O0o;
import p186o00o0o00o0.OO00OOO00O;
import p186o00o0o00o0.OO0OOO0O;
import p186o00o0o00o0.OO0o0OO0o0;
import p186o00o0o00o0.o0000o0000;

/* renamed from: com.bytedance.bdtracker.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static C2761oOooooOooo f8264O0oo0O0oo0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public volatile String f8265O000oO000o;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public volatile long f8267O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f8268O0OOoO0OOo;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public volatile boolean f8270O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f8271O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f8272O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public String f8273O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public volatile String f8274O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public o0000o0000 f8277oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public o0000o0000 f8278oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long f8279oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C2763oOooooOooo f8280oOooooOooo;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AtomicLong f8266O00ooO00oo = new AtomicLong(1000);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f8269O0Oo0O0Oo0 = -1;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public volatile boolean f8275O0oOOO0oOO = false;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public volatile boolean f8276O0oOoO0oOo = false;

    /* renamed from: com.bytedance.bdtracker.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements EventBus.DataFetcher {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ long f8282oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ C6210OOo0OOo0 f8283oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ boolean f8284oOooooOooo;

        public oOooOoOooO(C6210OOo0OOo0 c6210OOo0OOo0, boolean z, long j) {
            this.f8283oOooOoOooO = c6210OOo0OOo0;
            this.f8284oOooooOooo = z;
            this.f8282oOoOoOoO = j;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(com.thinkup.expressad.videocommon.oo.m.ooo, this.f8283oOooOoOooO.f16547O0o0oO0o0o);
                jSONObject.put(JsonStorageKeyNames.SESSION_ID_KEY, oOOoooOOoo.this.f8265O000oO000o);
                boolean z = true;
                jSONObject.put("isBackground", !this.f8284oOooooOooo);
                if (this.f8282oOoOoOoO == -1) {
                    z = false;
                }
                jSONObject.put("newLaunch", z);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.bdtracker.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C2761oOooooOooo extends C6252o0OOo0OO {
        public /* synthetic */ C2761oOooooOooo(oOooOoOooO oooooooooo) {
        }
    }

    public oOOoooOOoo(C2763oOooooOooo c2763oOooooOooo) {
        this.f8280oOooooOooo = c2763oOooooOooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m6936O0O0oO0O0o(OO0OOO0O oo0ooo0o) {
        if (oo0ooo0o instanceof o0000o0000) {
            return ((o0000o0000) oo0ooo0o).m16511OOoOOOoO();
        }
        return false;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m6937O000oO000o(OO0OOO0O oo0ooo0o, List list, C6210OOo0OOo0 c6210OOo0OOo0) {
        if (!(oo0ooo0o instanceof o0000o0000)) {
            if (oo0ooo0o instanceof C2761oOooooOooo) {
                return;
            }
            list.add(oo0ooo0o);
            return;
        }
        o0000o0000 o0000o0000Var = (o0000o0000) oo0ooo0o;
        if (!o0000o0000Var.m16511OOoOOOoO()) {
            Bundle bundleM6941oOooOoOooO = m6941oOooOoOooO(oo0ooo0o.f16476O00ooO00oo, 0L);
            if (c6210OOo0OOo0 != null && bundleM6941oOooOoOooO != null) {
                c6210OOo0OOo0.onEventV3("play_session", bundleM6941oOooOoOooO, 1);
            }
            this.f8271O0o00O0o00 = o0000o0000Var.f16476O00ooO00oo;
            list.add(oo0ooo0o);
            if (!o0000o0000Var.f16663OoOoOOoOoO) {
                this.f8278oOoOoOoO = o0000o0000Var;
                return;
            } else {
                this.f8277oOOoooOOoo = o0000o0000Var;
                this.f8278oOoOoOoO = null;
                return;
            }
        }
        this.f8271O0o00O0o00 = 0L;
        list.add(oo0ooo0o);
        if (TextUtils.isEmpty(o0000o0000Var.f16654Oo00oOo00o)) {
            o0000o0000 o0000o0000Var2 = this.f8277oOOoooOOoo;
            if (o0000o0000Var2 != null && (o0000o0000Var.f16476O00ooO00oo - o0000o0000Var2.f16476O00ooO00oo) - o0000o0000Var2.f16653OOoOOOoO < 500) {
                o0000o0000Var.f16654Oo00oOo00o = o0000o0000Var2.f16655Oo0OOOo0OO;
                return;
            }
            o0000o0000 o0000o0000Var3 = this.f8278oOoOoOoO;
            if (o0000o0000Var3 == null || (o0000o0000Var.f16476O00ooO00oo - o0000o0000Var3.f16476O00ooO00oo) - o0000o0000Var3.f16653OOoOOOoO >= 500) {
                return;
            }
            o0000o0000Var.f16654Oo00oOo00o = o0000o0000Var3.f16655Oo0OOOo0OO;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m6938O00ooO00oo() {
        return this.f8270O0OooO0Ooo && this.f8271O0o00O0o00 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r11.f8269O0Oo0O0Oo0 > (r13.f16476O00ooO00oo + com.thinkup.core.common.n.mo.mn.o)) goto L20;
     */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6939oOOoooOOoo(p186o00o0o00o0.C6210OOo0OOo0 r12, p186o00o0o00o0.OO0OOO0O r13, java.util.List r14) {
        /*
            r11 = this;
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r0 = r11.f8280oOooooOooo
            o00o0Ʃo00o0శƩ.ooooȑooooސȑ r0 = r0.f8293O0OOoO0OOo
            boolean r0 = r0.m16700O0oO0O0oO0()
            if (r0 == 0) goto L62
            boolean r0 = r13 instanceof p186o00o0o00o0.o0000o0000
            r1 = 0
            if (r0 == 0) goto L17
            r0 = r13
            o00o0Ʃo00o0శƩ.o0000Ơo0000ୋƠ r0 = (p186o00o0o00o0.o0000o0000) r0
            boolean r0 = r0.m16511OOoOOOoO()
            goto L18
        L17:
            r0 = r1
        L18:
            long r2 = r11.f8269O0Oo0O0Oo0
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 1
            if (r2 != 0) goto L22
            goto L5b
        L22:
            boolean r2 = r11.f8270O0OooO0Ooo
            if (r2 != 0) goto L2c
            if (r0 == 0) goto L2c
            r11.m6942oOooooOooo(r12, r13, r14, r3)
            goto L5c
        L2c:
            long r4 = r11.f8271O0o00O0o00
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L4f
            long r6 = r13.f16476O00ooO00oo
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r2 = r11.f8280oOooooOooo
            o00o0Ʃo00o0శƩ.ooooȑooooސȑ r2 = r2.f8293O0OOoO0OOo
            com.bytedance.applog.store.kv.IKVStore r2 = r2.f16903O00ooO00oo
            java.lang.String r8 = "session_interval"
            r9 = 30000(0x7530, double:1.4822E-319)
            long r8 = r2.getLong(r8, r9)
            long r8 = r8 + r4
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 <= 0) goto L4f
            r11.f8275O0oOOO0oOO = r3
        L4b:
            r11.m6942oOooooOooo(r12, r13, r14, r0)
            goto L5c
        L4f:
            long r4 = r11.f8269O0Oo0O0Oo0
            long r6 = r13.f16476O00ooO00oo
            r8 = 7200000(0x6ddd00, double:3.5572727E-317)
            long r6 = r6 + r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 <= 0) goto L5d
        L5b:
            goto L4b
        L5c:
            r1 = r3
        L5d:
            r11.m6940oOoOoOoO(r12, r13)
            r11.f8276O0oOoO0oOo = r1
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.oOOoooOOoo.m6939oOOoooOOoo(o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż, o00o0Ʃo00o0శƩ.OO0OȲOO0OൊȲ, java.util.List):void");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m6940oOoOoOoO(IAppLogInstance iAppLogInstance, OO0OOO0O oo0ooo0o) {
        JSONObject jSONObject;
        if (oo0ooo0o != null) {
            OO00OOO00O oo00ooo00o = this.f8280oOooooOooo.f8297O0o0OO0o0O;
            oo0ooo0o.f16486O0oOoO0oOo = iAppLogInstance.getAppId();
            oo0ooo0o.f16479O0Oo0O0Oo0 = this.f8279oOooOoOooO;
            oo0ooo0o.f16480O0OooO0Ooo = oo00ooo00o.m16437OoOooOoOoo();
            oo0ooo0o.f16481O0o00O0o00 = oo00ooo00o.m16439Ooo00Ooo00();
            oo0ooo0o.f16482O0o0OO0o0O = oo00ooo00o.m16435OoOO0OoOO0();
            oo0ooo0o.f16478O0OOoO0OOo = this.f8265O000oO000o;
            oo0ooo0o.f16477O0O0oO0O0o = this.f8266O00ooO00oo.incrementAndGet();
            String strM16448oOooooOooo = oo0ooo0o.f16483O0o0oO0o0o;
            String strM16416O0o00O0o00 = oo00ooo00o.m16416O0o00O0o00();
            if (TextUtils.isEmpty(strM16448oOooooOooo)) {
                strM16448oOooooOooo = strM16416O0o00O0o00;
            } else if (!TextUtils.isEmpty(strM16416O0o00O0o00)) {
                Set setM16420O0oOOO0oOO = oo00ooo00o.m16420O0oOOO0oOO(strM16416O0o00O0o00);
                setM16420O0oOOO0oOO.addAll(oo00ooo00o.m16420O0oOOO0oOO(strM16448oOooooOooo));
                strM16448oOooooOooo = oo00ooo00o.m16448oOooooOooo(setM16420O0oOOO0oOO);
            }
            oo0ooo0o.f16483O0o0oO0o0o = strM16448oOooooOooo;
            oo0ooo0o.f16484O0oO0O0oO0 = O00ooO00oo.m6918oOoOoOoO(this.f8280oOooooOooo.m6957O0o00O0o00(), true).a;
            if ((oo0ooo0o instanceof C2762oOooOoOooO) && this.f8269O0Oo0O0Oo0 > 0 && AbstractC6307ooO0OooO0O.m16655O0ooO0oo(((C2762oOooOoOooO) oo0ooo0o).f8289Oo0OOOo0OO, "$crash") && (jSONObject = oo0ooo0o.f16489O0ooO0oo) != null) {
                try {
                    jSONObject.put("$session_duration", System.currentTimeMillis() - this.f8269O0Oo0O0Oo0);
                } catch (Throwable unused) {
                }
            }
            this.f8280oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("[event_process] fillSessionParams data: " + oo0ooo0o, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized android.os.Bundle m6941oOooOoOooO(long r5, long r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f8267O0O0oO0O0o     // Catch: java.lang.Throwable -> L4e
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r2 = r4.f8280oOooooOooo     // Catch: java.lang.Throwable -> L4e
            o00o0Ʃo00o0శƩ.ooooȑooooސȑ r2 = r2.f8293O0OOoO0OOo     // Catch: java.lang.Throwable -> L4e
            com.bytedance.applog.InitConfig r2 = r2.f16918oOoOoOoO     // Catch: java.lang.Throwable -> L4e
            boolean r2 = r2.isPlayEnable()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L50
            boolean r2 = r4.m6938O00ooO00oo()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L50
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L50
            long r0 = r5 - r0
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 <= 0) goto L50
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> L4e
            r7.<init>()     // Catch: java.lang.Throwable -> L4e
            int r8 = r4.f8272O0o0OO0o0O     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "session_no"
            r7.putInt(r2, r8)     // Catch: java.lang.Throwable -> L4e
            int r8 = r4.f8268O0OOoO0OOo     // Catch: java.lang.Throwable -> L4e
            int r8 = r8 + 1
            r4.f8268O0OOoO0OOo = r8     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "send_times"
            r7.putInt(r2, r8)     // Catch: java.lang.Throwable -> L4e
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            java.lang.String r8 = "current_duration"
            r7.putLong(r8, r0)     // Catch: java.lang.Throwable -> L4e
            long r0 = r4.f8269O0Oo0O0Oo0     // Catch: java.lang.Throwable -> L4e
            java.lang.String r8 = p186o00o0o00o0.OO0OOO0O.m16449O0Oo0O0Oo0(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "session_start_time"
            r7.putString(r0, r8)     // Catch: java.lang.Throwable -> L4e
            r4.f8267O0O0oO0O0o = r5     // Catch: java.lang.Throwable -> L4e
            goto L51
        L4e:
            r5 = move-exception
            goto L53
        L50:
            r7 = 0
        L51:
            monitor-exit(r4)
            return r7
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4e
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.oOOoooOOoo.m6941oOooOoOooO(long, long):android.os.Bundle");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized C6227OoO0oOoO0o m6942oOooooOooo(C6210OOo0OOo0 c6210OOo0OOo0, OO0OOO0O oo0ooo0o, List list, boolean z) {
        boolean z2;
        C6227OoO0oOoO0o c6227OoO0oOoO0o;
        try {
            long j = oo0ooo0o instanceof C2761oOooooOooo ? -1L : oo0ooo0o.f16476O00ooO00oo;
            this.f8265O000oO000o = UUID.randomUUID().toString();
            if (LogUtils.isDisabled()) {
                z2 = z;
            } else {
                z2 = z;
                LogUtils.sendJsonFetcher("session_start", new oOooOoOooO(c6210OOo0OOo0, z2, j));
            }
            if (z2 && !this.f8280oOooooOooo.f8310Oo0OoOo0Oo && TextUtils.isEmpty(this.f8274O0oO0O0oO0)) {
                this.f8274O0oO0O0oO0 = this.f8265O000oO000o;
            }
            this.f8266O00ooO00oo.set(1000L);
            this.f8269O0Oo0O0Oo0 = j;
            this.f8270O0OooO0Ooo = z2;
            this.f8271O0o00O0o00 = 0L;
            this.f8267O0O0oO0O0o = 0L;
            if (z2) {
                Calendar calendar = Calendar.getInstance();
                StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("");
                sbM16348oOooooOooo.append(calendar.get(1));
                sbM16348oOooooOooo.append(calendar.get(2));
                sbM16348oOooooOooo.append(calendar.get(5));
                String string = sbM16348oOooooOooo.toString();
                C6322oooooooo c6322oooooooo = this.f8280oOooooOooo.f8293O0OOoO0OOo;
                if (TextUtils.isEmpty(this.f8273O0o0oO0o0o)) {
                    this.f8273O0o0oO0o0o = c6322oooooooo.f16902O000oO000o.getString("session_last_day", "");
                    this.f8272O0o0OO0o0O = c6322oooooooo.f16902O000oO000o.getInt("session_order", 0);
                }
                if (string.equals(this.f8273O0o0oO0o0o)) {
                    this.f8272O0o0OO0o0O++;
                } else {
                    this.f8273O0o0oO0o0o = string;
                    this.f8272O0o0OO0o0O = 1;
                }
                c6322oooooooo.f16902O000oO000o.putString("session_last_day", string).putInt("session_order", this.f8272O0o0OO0o0O);
                this.f8268O0OOoO0OOo = 0;
                this.f8267O0O0oO0O0o = oo0ooo0o.f16476O00ooO00oo;
            }
            if (j != -1) {
                c6227OoO0oOoO0o = new C6227OoO0oOoO0o();
                c6227OoO0oOoO0o.f16486O0oOoO0oOo = oo0ooo0o.f16486O0oOoO0oOo;
                c6227OoO0oOoO0o.f16478O0OOoO0OOo = this.f8265O000oO000o;
                c6227OoO0oOoO0o.f16619Oo0OOOo0OO = !this.f8270O0OooO0Ooo;
                c6227OoO0oOoO0o.f16477O0O0oO0O0o = this.f8266O00ooO00oo.incrementAndGet();
                c6227OoO0oOoO0o.m16452O00ooO00oo(this.f8269O0Oo0O0Oo0);
                c6227OoO0oOoO0o.f16618Oo00oOo00o = this.f8280oOooooOooo.f8297O0o0OO0o0O.m16441Ooo0oOoo0o();
                c6227OoO0oOoO0o.f16617OOoOOOoO = this.f8280oOooooOooo.f8297O0o0OO0o0O.m16440Ooo0OOoo0O();
                c6227OoO0oOoO0o.f16479O0Oo0O0Oo0 = this.f8279oOooOoOooO;
                c6227OoO0oOoO0o.f16480O0OooO0Ooo = this.f8280oOooooOooo.f8297O0o0OO0o0O.m16437OoOooOoOoo();
                c6227OoO0oOoO0o.f16481O0o00O0o00 = this.f8280oOooooOooo.f8297O0o0OO0o0O.m16439Ooo00Ooo00();
                c6227OoO0oOoO0o.f16482O0o0OO0o0O = c6210OOo0OOo0.getSsid();
                c6227OoO0oOoO0o.f16483O0o0oO0o0o = c6210OOo0OOo0.getAbSdkVersion();
                int i = z2 ? this.f8280oOooooOooo.f8293O0OOoO0OOo.f16903O00ooO00oo.getInt("is_first_time_launch", 1) : 0;
                c6227OoO0oOoO0o.f16621Oo0o0Oo0o0 = i;
                if (z2 && i == 1) {
                    this.f8280oOooooOooo.f8293O0OOoO0OOo.f16903O00ooO00oo.putInt("is_first_time_launch", 0);
                }
                o0000o0000 o0000o0000VarM16464oOooOoOooO = OO0o0OO0o0.m16464oOooOoOooO();
                if (o0000o0000VarM16464oOooOoOooO != null) {
                    c6227OoO0oOoO0o.f16624OoO0OoO0 = o0000o0000VarM16464oOooOoOooO.f16655Oo0OOOo0OO;
                    c6227OoO0oOoO0o.f16622Oo0oOOo0oO = o0000o0000VarM16464oOooOoOooO.f16656Oo0OoOo0Oo;
                }
                if ((oo0ooo0o instanceof o0000o0000) && o0000o0000VarM16464oOooOoOooO == null) {
                    o0000o0000 o0000o0000Var = (o0000o0000) oo0ooo0o;
                    c6227OoO0oOoO0o.f16624OoO0OoO0 = o0000o0000Var.f16655Oo0OOOo0OO;
                    c6227OoO0oOoO0o.f16622Oo0oOOo0oO = o0000o0000Var.f16656Oo0OoOo0Oo;
                }
                if (this.f8270O0OooO0Ooo && this.f8275O0oOOO0oOO) {
                    c6227OoO0oOoO0o.f16623OoO0oOoO0o = this.f8275O0oOOO0oOO;
                    this.f8275O0oOOO0oOO = false;
                }
                this.f8280oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("[event_process] fillSessionParams launch: " + c6227OoO0oOoO0o, new Object[0]);
                list.add(c6227OoO0oOoO0o);
            } else {
                c6227OoO0oOoO0o = null;
            }
            C6210OOo0OOo0 c6210OOo0OOo02 = this.f8280oOooooOooo.f8292O0O0oO0O0o;
            if (c6210OOo0OOo02.f16546O0o0OO0o0O <= 0) {
                c6210OOo0OOo02.f16546O0o0OO0o0O = 6;
            }
            c6210OOo0OOo0.f16562OoO0OOoO0O.debug("Start new session:{} with background:{}", this.f8265O000oO000o, Boolean.valueOf(true ^ this.f8270O0OooO0Ooo));
        } catch (Throwable th) {
            throw th;
        }
        return c6227OoO0oOoO0o;
    }
}
