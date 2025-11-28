package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.applog.IHeaderCustomTimelyCallback;
import com.bytedance.applog.IPullAbTestConfigCallback;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.applog.util.UriConstants;
import com.bytedance.bdtracker.oOOoooOOoo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6191O0o0oO0o0o;
import p186o00o0o00o0.AbstractC6194O0oOOO0oOO;
import p186o00o0o00o0.AbstractC6223Oo0OoOo0Oo;
import p186o00o0o00o0.AbstractC6224Oo0o0Oo0o0;
import p186o00o0o00o0.AbstractC6271oO0OOoO0OO;
import p186o00o0o00o0.AbstractC6276oO0ooO0o;
import p186o00o0o00o0.AbstractC6307ooO0OooO0O;
import p186o00o0o00o0.C6198O0oooO0ooo;
import p186o00o0o00o0.C6209OOOoOOOo;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.C6214OOoOOOoO;
import p186o00o0o00o0.C6229OoOoOOoOoO;
import p186o00o0o00o0.C6231OoOoOoOo;
import p186o00o0o00o0.C6233Ooo0OOoo0O;
import p186o00o0o00o0.C6236Oooo0Oooo0;
import p186o00o0o00o0.C6239OoooOooo;
import p186o00o0o00o0.C6241o000oo000o;
import p186o00o0o00o0.C6243o00Ooo00Oo;
import p186o00o0o00o0.C6256o0Ooo0Oo;
import p186o00o0o00o0.C6284oOOo0oOOo0;
import p186o00o0o00o0.C6292oOooOoOooO;
import p186o00o0o00o0.C6294oOoooOoo;
import p186o00o0o00o0.C6306ooO00ooO00;
import p186o00o0o00o0.C6322oooooooo;
import p186o00o0o00o0.InterfaceC6240o000Oo000O;
import p186o00o0o00o0.InterfaceC6260o0oO0o0oO0;
import p186o00o0o00o0.O0O0oO0O0o;
import p186o00o0o00o0.O0OOoO0OOo;
import p186o00o0o00o0.O0Oo0O0Oo0;
import p186o00o0o00o0.OO00OOO00O;
import p186o00o0o00o0.OO0OOO0O;
import p186o00o0o00o0.OO0o0OO0o0;
import p186o00o0o00o0.OO0oOOO0oO;
import p186o00o0o00o0.o0000o0000;
import p186o00o0o00o0.oO000oO000;

/* renamed from: com.bytedance.bdtracker.oOoooĚoOoooюĚ */
/* loaded from: classes3.dex */
public class C2763oOooooOooo implements Handler.Callback, Comparator {

    /* renamed from: O000oŠO000o͗Š */
    public O0Oo0O0Oo0 f8290O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f8291O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C6210OOo0OOo0 f8292O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final C6322oooooooo f8293O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public C6214OOoOOOoO f8294O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public volatile C6198O0oooO0ooo f8296O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final OO00OOO00O f8297O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public volatile Handler f8298O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public C6241o000oo000o f8299O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public C6243o00Ooo00Oo f8300O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public volatile C6292oOooOoOooO f8301O0oOoO0oOo;

    /* renamed from: O0oooŷO0oooـŷ */
    public final Handler f8303O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public UriConfig f8304O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public InterfaceC6260o0oO0o0oO0 f8305OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public volatile boolean f8306OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public AbstractC6194O0oOOO0oOO f8307OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public volatile C6236Oooo0Oooo0 f8308Oo00oOo00o;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public volatile boolean f8310Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public volatile long f8311Oo0o0Oo0o0;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public final oO000oO000 f8313OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public volatile InitConfig.IpcDataChecker f8314OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public volatile AbstractC6224Oo0o0Oo0o0 f8315OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public final j f8316OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public long f8317OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ */
    public final C6306ooO00ooO00 f8319OoOoOoOo;

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public final j3 f8321Ooo0OOoo0O;

    /* renamed from: oOOooşoOOooವş */
    public long f8322oOOoooOOoo = 10000;

    /* renamed from: O0OooūO0Oooېū */
    public final ArrayList f8295O0OooO0Ooo = new ArrayList(32);

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final CopyOnWriteArrayList f8309Oo0OOOo0OO = new CopyOnWriteArrayList();

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public final List f8312Oo0oOOo0oO = new ArrayList();

    /* renamed from: OoOooƔOoOooғƔ */
    public volatile boolean f8318OoOooOoOoo = false;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final com.bytedance.bdtracker.oOOoooOOoo f8302O0oo0O0oo0 = new com.bytedance.bdtracker.oOOoooOOoo(this);

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public final C6231OoOoOoOo f8320Ooo00Ooo00 = new C6231OoOoOoOo(this);

    /* renamed from: com.bytedance.bdtracker.oOoooĚoOoooюĚ$O000oŠO000o͗Š */
    public class O000oO000o extends oOOoooOOoo {
        public O000oO000o(String str) {
            super(str);
        }
    }

    /* renamed from: com.bytedance.bdtracker.oOoooĚoOoooюĚ$oOOooşoOOooವş */
    public static abstract class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę */
        public Object f8324oOooOoOooO;

        public oOOoooOOoo(Object obj) {
            this.f8324oOooOoOooO = obj;
        }
    }

    /* renamed from: com.bytedance.bdtracker.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Runnable {

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ List f8326oOOoooOOoo;

        public oOoOoOoO(List list) {
            this.f8326oOOoooOOoo = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6243o00Ooo00Oo c6243o00Ooo00Oo = C2763oOooooOooo.this.f8300O0oOOO0oOO;
            List list = this.f8326oOOoooOOoo;
            if (list == null || list.size() <= 0) {
                return;
            }
            C6233Ooo0OOoo0O c6233Ooo0OOoo0O = new C6233Ooo0OOoo0O();
            C2763oOooooOooo c2763oOooooOooo = C2763oOooooOooo.this;
            C6243o00Ooo00Oo c6243o00Ooo00Oo2 = c2763oOooooOooo.f8300O0oOOO0oOO;
            JSONObject jSONObjectM16662Oo0o0Oo0o0 = AbstractC6307ooO0OooO0O.m16662Oo0o0Oo0o0(c2763oOooooOooo.f8297O0o0OO0o0O.m16427Oo00oOo00o());
            IHeaderCustomTimelyCallback headerCustomCallback = c6243o00Ooo00Oo2.f16428O00ooO00oo.getHeaderCustomCallback();
            if (headerCustomCallback != null) {
                headerCustomCallback.updateHeader(jSONObjectM16662Oo0o0Oo0o0);
            }
            c6233Ooo0OOoo0O.f16645OoO0OoO0 = jSONObjectM16662Oo0o0Oo0o0;
            c6233Ooo0OOoo0O.f16486O0oOoO0oOo = C2763oOooooOooo.this.f8292O0O0oO0O0o.f16547O0o0oO0o0o;
            ArrayList arrayList = new ArrayList();
            for (OO0OOO0O oo0ooo0o : this.f8326oOOoooOOoo) {
                if (oo0ooo0o instanceof C2762oOooOoOooO) {
                    arrayList.add((C2762oOooOoOooO) oo0ooo0o);
                }
            }
            c6233Ooo0OOoo0O.f16637OOoOOOoO = arrayList;
            c6233Ooo0OOoo0O.m16508Oo0OoOo0Oo();
            c6233Ooo0OOoo0O.n();
            c6233Ooo0OOoo0O.f16644OoO0oOoO0o = c6233Ooo0OOoo0O.m16509Oo0o0Oo0o0();
            if (c6243o00Ooo00Oo == null || !c6243o00Ooo00Oo.m16521O0Oo0O0Oo0(c6233Ooo0OOoo0O)) {
                C2763oOooooOooo.this.f8317OoOoOOoOoO = System.currentTimeMillis();
                C2763oOooooOooo.this.f8303O0oooO0ooo.obtainMessage(8, this.f8326oOOoooOOoo).sendToTarget();
            } else {
                C2763oOooooOooo c2763oOooooOooo2 = C2763oOooooOooo.this;
                c2763oOooooOooo2.f8317OoOoOOoOoO = 0L;
                C6198O0oooO0ooo c6198O0oooO0oooM6961O0oOOO0oOO = c2763oOooooOooo2.m6961O0oOOO0oOO();
                c6198O0oooO0oooM6961O0oOOO0oOO.f16442oOoOoOoO.m16370oOooooOooo(this.f8326oOOoooOOoo);
            }
        }
    }

    /* renamed from: com.bytedance.bdtracker.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public class C2764oOooOoOooO implements EventBus.DataFetcher {
        public C2764oOooOoOooO() {
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(com.thinkup.expressad.videocommon.oo.m.ooo, C2763oOooooOooo.this.f8292O0O0oO0O0o.f16547O0o0oO0o0o);
                jSONObject.put("isMainProcess", C2763oOooooOooo.this.f8293O0OOoO0OOo.m16700O0oO0O0oO0());
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.bdtracker.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ */
    public class C0145oOooooOooo implements InterfaceC6240o000Oo000O {
        public C0145oOooooOooo() {
        }

        /* renamed from: oOooOęoOooOၑę */
        public void m6976oOooOoOooO(Map map) {
            if (C2763oOooooOooo.this.f8297O0o0OO0o0O.m16427Oo00oOo00o() == null || C2763oOooooOooo.this.f8297O0o0OO0o0O.m16427Oo00oOo00o().opt("oaid") != null || map == null) {
                return;
            }
            C2763oOooooOooo.this.f8298O0o0oO0o0o.obtainMessage(17, map).sendToTarget();
        }
    }

    public C2763oOooooOooo(C6210OOo0OOo0 c6210OOo0OOo0, C6322oooooooo c6322oooooooo, OO00OOO00O oo00ooo00o, C6306ooO00ooO00 c6306ooO00ooO00) {
        this.f8292O0O0oO0O0o = c6210OOo0OOo0;
        this.f8293O0OOoO0OOo = c6322oooooooo;
        this.f8297O0o0OO0o0O = oo00ooo00o;
        this.f8319OoOoOoOo = c6306ooO00ooO00;
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("bd_tracker_w:");
        sbM16348oOooooOooo.append(c6210OOo0OOo0.f16547O0o0oO0o0o);
        HandlerThread handlerThread = new HandlerThread(sbM16348oOooooOooo.toString());
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f8303O0oooO0ooo = handler;
        j jVar = new j(this);
        this.f8316OoOO0OoOO0 = jVar;
        if (c6322oooooooo.f16918oOoOoOoO.isDeferredALinkEnabled()) {
            c6210OOo0OOo0.addDataObserver(jVar);
        }
        oo00ooo00o.f16459O0OOoO0OOo.f16894oOooooOooo.m16480oOooooOooo(handler);
        if (oo00ooo00o.f16466oOoOoOoO.f16918oOoOoOoO.isMigrateEnabled()) {
            Context context = oo00ooo00o.f16468oOooooOooo;
            try {
                try {
                    if (C6256o0Ooo0Oo.m16548oOooooOooo(context).f16717oOoOoOoO) {
                        C6322oooooooo c6322oooooooo2 = oo00ooo00o.f16466oOoOoOoO;
                        if (c6322oooooooo2 != null) {
                            c6322oooooooo2.f16903O00ooO00oo.remove("google_aid");
                        }
                        IKVStore iKVStore = oo00ooo00o.f16458O0O0oO0O0o;
                        String strM16684O000oO000o = oo00ooo00o.f16459O0OOoO0OOo.m16684O000oO000o();
                        if (iKVStore != null) {
                            iKVStore.putString("old_did", strM16684O000oO000o);
                            iKVStore.putBoolean("is_migrate", true);
                        }
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("openudid");
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("clientudid");
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("serial_number");
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("sim_serial_number");
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("udid");
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("udid_list");
                        oo00ooo00o.f16459O0OOoO0OOo.m16687oOOoooOOoo("device_id");
                        oo00ooo00o.m16417O0o0OO0o0O("clearMigrationInfo");
                    }
                } catch (Exception e) {
                    LoggerImpl.global().debug("detect migrate is error, ", e);
                }
                try {
                    C6256o0Ooo0Oo.m16548oOooooOooo(context).m16549oOoOoOoO();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                try {
                    C6256o0Ooo0Oo.m16548oOooooOooo(context).m16549oOoOoOoO();
                } catch (Throwable unused2) {
                }
                throw th;
            }
        }
        this.f8313OoO0OOoO0O = new oO000oO000(this);
        if (this.f8293O0OOoO0OOo.f16918oOoOoOoO.isClearDidAndIid()) {
            this.f8297O0o0OO0o0O.m16417O0o0OO0o0O(this.f8293O0OOoO0OOo.f16918oOoOoOoO.getClearKey());
        }
        if (this.f8293O0OOoO0OOo.f16918oOoOoOoO.getIpcDataChecker() != null && !this.f8293O0OOoO0OOo.m16700O0oO0O0oO0()) {
            this.f8314OoO0oOoO0o = this.f8293O0OOoO0OOo.f16918oOoOoOoO.getIpcDataChecker();
        }
        if (this.f8293O0OOoO0OOo.m16701O0oOOO0oOO()) {
            this.f8305OOOoOOOo = new C6294oOoooOoo(this);
        }
        this.f8303O0oooO0ooo.sendEmptyMessage(10);
        if (this.f8293O0OOoO0OOo.f16918oOoOoOoO.autoStart()) {
            m6971Oo0OoOo0Oo();
        }
        this.f8321Ooo0OOoo0O = new j3(this);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final void m6951O000oO000o(List list) {
        OO0oOOO0oO.f16512oOooOoOooO.execute(new oOoOoOoO(list));
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m6952O00ooO00oo(AbstractC6194O0oOOO0oOO abstractC6194O0oOOO0oOO) {
        if (this.f8298O0o0oO0o0o == null || abstractC6194O0oOOO0oOO == null || this.f8292O0O0oO0O0o.f16558Oo0OOOo0OO) {
            return;
        }
        abstractC6194O0oOOO0oOO.f16432oOooooOooo = true;
        if (Looper.myLooper() == this.f8298O0o0oO0o0o.getLooper()) {
            abstractC6194O0oOOO0oOO.m16374oOooOoOooO();
        } else {
            this.f8298O0o0oO0o0o.removeMessages(6);
            this.f8298O0o0oO0o0o.sendEmptyMessage(6);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m6953O0O0oO0O0o(OO0OOO0O oo0ooo0o) {
        int size;
        if (oo0ooo0o.f16476O00ooO00oo == 0) {
            this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.warn("Data ts is 0", new Object[0]);
        }
        synchronized (this.f8295O0OooO0Ooo) {
            size = this.f8295O0OooO0Ooo.size();
            this.f8295O0OooO0Ooo.add(oo0ooo0o);
            this.f8302O0oo0O0oo0.m6939oOOoooOOoo(this.f8292O0O0oO0O0o, oo0ooo0o, this.f8295O0OooO0Ooo);
        }
        boolean z = oo0ooo0o instanceof o0000o0000;
        if (size % 10 == 0 || z) {
            this.f8303O0oooO0ooo.removeMessages(4);
            if (z || size != 0) {
                this.f8303O0oooO0ooo.sendEmptyMessage(4);
            } else {
                this.f8303O0oooO0ooo.sendEmptyMessageDelayed(4, 200L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x01c1  */
    /* renamed from: O0OOoŨO0OOoચŨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6954O0OOoO0OOo(java.lang.String[] r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.C2763oOooooOooo.m6954O0OOoO0OOo(java.lang.String[], boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0041 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:35:0x001f, B:41:0x003b, B:43:0x0041, B:45:0x0047, B:38:0x0030), top: B:50:0x001f }] */
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m6955O0Oo0O0Oo0(org.json.JSONObject r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "ssid"
            java.lang.String r2 = ""
            java.lang.String r3 = r8.optString(r1, r2)
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)
            r4 = 1
            if (r3 == 0) goto L14
            return r4
        L14:
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r3 = r7.f8292O0O0oO0O0o
            com.bytedance.applog.log.IAppLogLogger r3 = r3.f16562OoO0OOoO0O
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.String r6 = "Register to get ssid by temp header..."
            r3.debug(r6, r5)
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L50
            r3.<init>()     // Catch: java.lang.Throwable -> L50
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(r3, r8)     // Catch: java.lang.Throwable -> L50
            o00o0Ʃo00o0శƩ.o000oƣo000o০ƣ r5 = r7.f8299O0oO0O0oO0     // Catch: java.lang.Throwable -> L50
            org.json.JSONObject r3 = r5.m16513O0Oo0O0Oo0(r3)     // Catch: java.lang.Throwable -> L50
            if (r3 != 0) goto L30
            goto L3a
        L30:
            java.lang.String r2 = r3.optString(r1, r2)     // Catch: java.lang.Throwable -> L50
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16670OoOoOoOo(r2)     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L3b
        L3a:
            r2 = 0
        L3b:
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r2)     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L5c
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r3 = r7.f8292O0O0oO0O0o     // Catch: java.lang.Throwable -> L50
            com.bytedance.applog.log.IAppLogLogger r3 = r3.f16562OoO0OOoO0O     // Catch: java.lang.Throwable -> L50
            java.lang.String r5 = "Register to get ssid by header success."
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L50
            r3.debug(r5, r6)     // Catch: java.lang.Throwable -> L50
            r8.put(r1, r2)     // Catch: java.lang.Throwable -> L50
            return r4
        L50:
            r8 = move-exception
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r1 = r7.f8292O0O0oO0O0o
            com.bytedance.applog.log.IAppLogLogger r1 = r1.f16562OoO0OOoO0O
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r3 = "JSON handle failed"
            r1.error(r3, r8, r2)
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.C2763oOooooOooo.m6955O0Oo0O0Oo0(org.json.JSONObject):boolean");
    }

    /* renamed from: O0OooūO0Oooېū */
    public boolean m6956O0OooO0Ooo(boolean z) {
        if ((!this.f8291O00ooO00oo || z) && this.f8298O0o0oO0o0o != null) {
            this.f8291O00ooO00oo = true;
            this.f8298O0o0oO0o0o.removeMessages(11);
            this.f8298O0o0oO0o0o.sendEmptyMessage(11);
        }
        return this.f8291O00ooO00oo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public Context m6957O0o00O0o00() {
        return this.f8292O0O0oO0O0o.f16548O0oO0O0oO0;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m6958O0o0OO0o0O(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(this.f8297O0o0OO0o0O.m16437OoOooOoOoo());
        this.f8297O0o0OO0o0O.m16432OoO0OOoO0O(str);
        this.f8297O0o0OO0o0O.m16438OoOoOoOo(str2);
        this.f8297O0o0OO0o0O.m16434OoO0OoO0("");
        this.f8297O0o0OO0o0O.m16424O0ooO0oo("$tr_web_ssid");
        if (this.f8293O0OOoO0OOo.f16918oOoOoOoO.isClearABCacheOnUserChange() && !zIsEmpty) {
            this.f8297O0o0OO0o0O.m16428Oo0OOOo0OO(null);
            this.f8297O0o0OO0o0O.f16464O0o0oO0o0o.clear();
        }
        this.f8310Oo0OoOo0Oo = true;
        if (this.f8298O0o0oO0o0o != null) {
            this.f8298O0o0oO0o0o.sendMessage(this.f8298O0o0oO0o0o.obtainMessage(12, str));
            return;
        }
        synchronized (this.f8312Oo0oOOo0oO) {
            this.f8312Oo0oOOo0oO.add(new O000oO000o(str));
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void m6959O0o0oO0o0o(OO0OOO0O oo0ooo0o) {
        if (this.f8308Oo00oOo00o == null) {
            return;
        }
        if ((oo0ooo0o instanceof C2762oOooOoOooO) || (((oo0ooo0o instanceof o0000o0000) && m6969Oo00oOo00o()) || (oo0ooo0o instanceof C6209OOOoOOOo) || (oo0ooo0o instanceof com.bytedance.bdtracker.oOoOoOoO))) {
            JSONObject jSONObjectM16457O0oooO0ooo = oo0ooo0o.m16457O0oooO0ooo();
            if (oo0ooo0o instanceof o0000o0000) {
                if (!((o0000o0000) oo0ooo0o).m16511OOoOOOoO()) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectM16457O0oooO0ooo.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    try {
                        jSONObjectOptJSONObject.remove("duration");
                        jSONObjectM16457O0oooO0ooo.put("params", jSONObjectOptJSONObject);
                    } catch (Throwable unused) {
                    }
                }
            }
            if ((oo0ooo0o instanceof C6209OOOoOOOo) && !jSONObjectM16457O0oooO0ooo.has("event")) {
                try {
                    jSONObjectM16457O0oooO0ooo.put("event", jSONObjectM16457O0oooO0ooo.optString("log_type", ((C6209OOOoOOOo) oo0ooo0o).f16535OOoOOOoO));
                } catch (Throwable unused2) {
                }
            }
            this.f8292O0O0oO0O0o.f16545O0o00O0o00.m16633O0o0OO0o0O(jSONObjectM16457O0oooO0ooo, this.f8308Oo00oOo00o.f16650O0O0oO0O0o);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public void m6960O0oO0O0oO0(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f8313OoO0OOoO0O.m16562oOOoooOOoo(jSONObject);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public C6198O0oooO0ooo m6961O0oOOO0oOO() {
        if (this.f8296O0o00O0o00 == null) {
            synchronized (this) {
                try {
                    C6198O0oooO0ooo c6198O0oooO0ooo = this.f8296O0o00O0o00;
                    if (c6198O0oooO0ooo == null) {
                        c6198O0oooO0ooo = new C6198O0oooO0ooo(this, this.f8293O0OOoO0OOo.f16918oOoOoOoO.getDbName());
                    }
                    this.f8296O0o00O0o00 = c6198O0oooO0ooo;
                } finally {
                }
            }
        }
        return this.f8296O0o00O0o00;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void m6962O0oOoO0oOo(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f8313OoO0OOoO0O.m16558O000oO000o(jSONObject);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String m6963O0oo0O0oo0() {
        com.bytedance.bdtracker.oOOoooOOoo oooooooooo = this.f8302O0oo0O0oo0;
        if (oooooooooo != null) {
            return oooooooooo.f8265O000oO000o;
        }
        return null;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public UriConfig m6964O0oooO0ooo() {
        if (this.f8304O0ooO0oo == null) {
            UriConfig uriConfig = this.f8293O0OOoO0OOo.f16918oOoOoOoO.getUriConfig();
            this.f8304O0ooO0oo = uriConfig;
            if (uriConfig == null) {
                this.f8304O0ooO0oo = UriConstants.createUriConfig(1);
            }
        }
        return this.f8304O0ooO0oo;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public void m6965O0ooO0oo(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f8313OoO0OOoO0O.m16559O00ooO00oo(jSONObject);
    }

    /* renamed from: OOOoźOOOoօź */
    public void m6966OOOoOOOo(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f8313OoO0OOoO0O.m16560O0O0oO0O0o(jSONObject);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void m6967OOo0OOo0(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f8313OoO0OOoO0O.m16561O0OOoO0OOo(jSONObject);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final boolean m6968OOoOOOoO() {
        return this.f8293O0OOoO0OOo.m16699O0o0oO0o0o() && !TextUtils.isEmpty(m6964O0oooO0ooo().getAbUri());
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public boolean m6969Oo00oOo00o() {
        C6322oooooooo c6322oooooooo = this.f8293O0OOoO0OOo;
        return c6322oooooooo.f16916O0ooO0oo == 1 && c6322oooooooo.f16918oOoOoOoO.isAutoTrackEnabled();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public void m6970Oo0OOOo0OO() {
        this.f8303O0oooO0ooo.sendEmptyMessage(10);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final void m6971Oo0OoOo0Oo() {
        this.f8306OOo0OOo0 = true;
        OO00OOO00O oo00ooo00o = this.f8297O0o0OO0o0O;
        if (oo00ooo00o.f16466oOoOoOoO.m16702O0oOoO0oOo()) {
            AbstractC6271oO0OOoO0OO.m16567O00ooO00oo(oo00ooo00o.f16468oOooooOooo);
        }
        this.f8303O0oooO0ooo.sendEmptyMessage(1);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j = ((OO0OOO0O) obj).f16476O00ooO00oo - ((OO0OOO0O) obj2).f16476O00ooO00oo;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Map<String, ?> all;
        Set set;
        Set set2;
        String str;
        String str2;
        AbstractC6224Oo0o0Oo0o0 c6239OoooOooo = null;
        String[] strArr = null;
        c6239OoooOooo = null;
        c6239OoooOooo = null;
        switch (message.what) {
            case 1:
                this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.info("AppLog is starting...", new Object[0]);
                C6322oooooooo c6322oooooooo = this.f8293O0OOoO0OOo;
                c6322oooooooo.f16916O0ooO0oo = c6322oooooooo.f16903O00ooO00oo.getBoolean("bav_log_collect", c6322oooooooo.f16918oOoOoOoO.isAutoTrackEnabled()) ? 1 : 0;
                if (this.f8297O0o0OO0o0O.m16443Oooo0Oooo0()) {
                    if (this.f8293O0OOoO0OOo.m16700O0oO0O0oO0()) {
                        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("bd_tracker_n:");
                        sbM16348oOooooOooo.append(this.f8292O0O0oO0O0o.f16547O0o0oO0o0o);
                        HandlerThread handlerThread = new HandlerThread(sbM16348oOooooOooo.toString());
                        handlerThread.start();
                        this.f8298O0o0oO0o0o = new Handler(handlerThread.getLooper(), this);
                        this.f8298O0o0oO0o0o.sendEmptyMessage(2);
                        if (this.f8295O0OooO0Ooo.size() > 0) {
                            this.f8303O0oooO0ooo.removeMessages(4);
                            this.f8303O0oooO0ooo.sendEmptyMessageDelayed(4, 1000L);
                        }
                        AbstractC6191O0o0oO0o0o.m16371oOooOoOooO(this.f8292O0O0oO0O0o.f16548O0oO0O0oO0);
                        this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.info("AppLog started on main process.", new Object[0]);
                    } else {
                        this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.info("AppLog started on secondary process.", new Object[0]);
                    }
                    if (!LogUtils.isDisabled()) {
                        LogUtils.sendJsonFetcher("start_end", new C2764oOooOoOooO());
                    }
                } else {
                    this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.info("AppLog is not ready, will try start again after 1 second...", new Object[0]);
                    this.f8303O0oooO0ooo.removeMessages(1);
                    this.f8303O0oooO0ooo.sendEmptyMessageDelayed(1, 1000L);
                }
                return true;
            case 2:
                C6241o000oo000o c6241o000oo000o = new C6241o000oo000o(this);
                this.f8299O0oO0O0oO0 = c6241o000oo000o;
                this.f8309Oo0OOOo0OO.add(c6241o000oo000o);
                InitConfig initConfig = this.f8293O0OOoO0OOo.f16918oOoOoOoO;
                if (initConfig == null || initConfig.isTrackEventEnabled()) {
                    C6243o00Ooo00Oo c6243o00Ooo00Oo = new C6243o00Ooo00Oo(this);
                    this.f8300O0oOOO0oOO = c6243o00Ooo00Oo;
                    this.f8309Oo0OOOo0OO.add(c6243o00Ooo00Oo);
                    this.f8318OoOooOoOoo = true;
                }
                UriConfig uriConfigM6964O0oooO0ooo = m6964O0oooO0ooo();
                if (!TextUtils.isEmpty(uriConfigM6964O0oooO0ooo.getSettingUri())) {
                    C6214OOoOOOoO c6214OOoOOOoO = new C6214OOoOOOoO(this);
                    this.f8294O0Oo0O0Oo0 = c6214OOoOOOoO;
                    this.f8309Oo0OOOo0OO.add(c6214OOoOOOoO);
                }
                if (!TextUtils.isEmpty(uriConfigM6964O0oooO0ooo.getProfileUri())) {
                    Handler handler = this.f8313OoO0OOoO0O.f16732O000oO000o;
                    handler.sendMessage(handler.obtainMessage(106));
                }
                this.f8298O0o0oO0o0o.removeMessages(13);
                this.f8298O0o0oO0o0o.sendEmptyMessage(13);
                String strM16358oOooOoOooO = O0OOoO0OOo.m16358oOooOoOooO(this.f8292O0O0oO0O0o, "sp_filter_name");
                if (this.f8297O0o0OO0o0O.f16458O0O0oO0O0o.getInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0) != this.f8297O0o0OO0o0O.m16440Ooo0OOoo0O() || !TextUtils.equals(this.f8293O0OOoO0OOo.f16903O00ooO00oo.getString("channel", ""), this.f8293O0OOoO0OOo.m16693O0O0oO0O0o())) {
                    C6241o000oo000o c6241o000oo000o2 = this.f8299O0oO0O0oO0;
                    if (c6241o000oo000o2 != null) {
                        c6241o000oo000o2.f16432oOooooOooo = true;
                    }
                    C6214OOoOOOoO c6214OOoOOOoO2 = this.f8294O0Oo0O0Oo0;
                    if (c6214OOoOOOoO2 != null) {
                        c6214OOoOOOoO2.f16432oOooooOooo = true;
                    }
                    if (this.f8293O0OOoO0OOo.f16918oOoOoOoO.isEventFilterEnable()) {
                        this.f8315OoO0OoO0 = AbstractC6224Oo0o0Oo0o0.m16493oOooOoOooO(this.f8292O0O0oO0O0o.f16548O0oO0O0oO0, strM16358oOooOoOooO, null);
                    }
                } else if (this.f8293O0OOoO0OOo.f16918oOoOoOoO.isEventFilterEnable()) {
                    try {
                        IKVStore iKVStoreM16577oOooOoOooO = AbstractC6276oO0ooO0o.m16577oOooOoOooO(this.f8292O0O0oO0O0o.f16548O0oO0O0oO0, strM16358oOooOoOooO);
                        HashSet hashSet = new HashSet();
                        HashMap map = new HashMap();
                        try {
                            all = iKVStoreM16577oOooOoOooO.getAll();
                        } catch (Throwable unused) {
                            all = null;
                        }
                        if (all != null && all.size() > 0) {
                            int i = 0;
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                if (entry != null) {
                                    String key = entry.getKey();
                                    if ("is_block".equals(key)) {
                                        i = iKVStoreM16577oOooOoOooO.getInt("is_block", 0);
                                    } else if ("events".equals(key)) {
                                        try {
                                            set2 = (Set) entry.getValue();
                                        } catch (Throwable unused2) {
                                            set2 = null;
                                        }
                                        if (set2 != null && set2.size() > 0) {
                                            hashSet.addAll(set2);
                                        }
                                    } else if (!TextUtils.isEmpty(key)) {
                                        HashSet hashSet2 = new HashSet();
                                        try {
                                            set = (Set) entry.getValue();
                                        } catch (Throwable unused3) {
                                            set = null;
                                        }
                                        if (set != null && set.size() > 0) {
                                            hashSet2.addAll(set);
                                        }
                                        if (hashSet2.size() > 0) {
                                            map.put(key, hashSet2);
                                        }
                                    }
                                }
                            }
                            c6239OoooOooo = i > 0 ? new C6239OoooOooo(hashSet, map) : new C6229OoOoOOoOoO(hashSet, map);
                        }
                    } catch (Throwable unused4) {
                    }
                    this.f8315OoO0OoO0 = c6239OoooOooo;
                }
                this.f8298O0o0oO0o0o.removeMessages(6);
                this.f8298O0o0oO0o0o.sendEmptyMessage(6);
                InterfaceC6260o0oO0o0oO0 interfaceC6260o0oO0o0oO0 = this.f8305OOOoOOOo;
                if (interfaceC6260o0oO0o0oO0 != null) {
                    C6294oOoooOoo c6294oOoooOoo = (C6294oOoooOoo) interfaceC6260o0oO0o0oO0;
                    C6322oooooooo c6322oooooooo2 = c6294oOoooOoo.f16811O00ooO00oo.f8293O0OOoO0OOo;
                    Intrinsics.checkExpressionValueIsNotNull(c6322oooooooo2, "mEngine.config");
                    if (c6322oooooooo2.m16701O0oOOO0oOO()) {
                        c6294oOoooOoo.f16810O000oO000o.m6933oOooooOooo(new C6284oOOo0oOOo0(c6294oOoooOoo));
                    }
                }
                return true;
            case 3:
            case 5:
            default:
                this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error("Unknown handler message type", new Object[0]);
                return true;
            case 4:
                m6954O0OOoO0OOo((String[]) message.obj, false);
                return true;
            case 6:
                this.f8298O0o0oO0o0o.removeMessages(6);
                long j = 5000;
                if (!this.f8292O0O0oO0O0o.f16558Oo0OOOo0OO && (!this.f8293O0OOoO0OOo.f16918oOoOoOoO.isSilenceInBackground() || this.f8302O0oo0O0oo0.m6938O00ooO00oo())) {
                    Iterator it = this.f8309Oo0OOOo0OO.iterator();
                    long j2 = Long.MAX_VALUE;
                    while (it.hasNext()) {
                        AbstractC6194O0oOOO0oOO abstractC6194O0oOOO0oOO = (AbstractC6194O0oOOO0oOO) it.next();
                        if (!abstractC6194O0oOOO0oOO.f16429oOOoooOOoo) {
                            long jM16374oOooOoOooO = abstractC6194O0oOOO0oOO.m16374oOooOoOooO();
                            if (jM16374oOooOoOooO < j2) {
                                j2 = jM16374oOooOoOooO;
                            }
                        }
                    }
                    long jCurrentTimeMillis = j2 - System.currentTimeMillis();
                    if (jCurrentTimeMillis <= 5000) {
                        j = jCurrentTimeMillis;
                    }
                }
                this.f8298O0o0oO0o0o.sendEmptyMessageDelayed(6, j);
                if (this.f8312Oo0oOOo0oO.size() > 0) {
                    synchronized (this.f8312Oo0oOOo0oO) {
                        try {
                            for (oOOoooOOoo oooooooooo : this.f8312Oo0oOOo0oO) {
                                if (oooooooooo != null) {
                                    O000oO000o o000oO000o = (O000oO000o) oooooooooo;
                                    C2763oOooooOooo.this.m6973oOoOoOoO((String) o000oO000o.f8324oOooOoOooO);
                                }
                            }
                            this.f8312Oo0oOOo0oO.clear();
                        } finally {
                        }
                    }
                }
                return true;
            case 7:
                synchronized (this.f8295O0OooO0Ooo) {
                    try {
                        ArrayList arrayList = this.f8295O0OooO0Ooo;
                        if (com.bytedance.bdtracker.oOOoooOOoo.f8264O0oo0O0oo0 == null) {
                            com.bytedance.bdtracker.oOOoooOOoo.f8264O0oo0O0oo0 = new oOOoooOOoo.C2761oOooooOooo(null);
                        }
                        com.bytedance.bdtracker.oOOoooOOoo.f8264O0oo0O0oo0.m16452O00ooO00oo(0L);
                        arrayList.add(com.bytedance.bdtracker.oOOoooOOoo.f8264O0oo0O0oo0);
                    } finally {
                    }
                }
                m6954O0OOoO0OOo(null, false);
                return true;
            case 8:
                m6961O0oOOO0oOO().f16442oOoOoOoO.m16367oOOoooOOoo((ArrayList) message.obj);
                return true;
            case 9:
                AbstractC6194O0oOOO0oOO abstractC6194O0oOOO0oOO2 = this.f8307OOoOOOoO;
                if (!abstractC6194O0oOOO0oOO2.f16429oOOoooOOoo) {
                    long jM16374oOooOoOooO2 = abstractC6194O0oOOO0oOO2.m16374oOooOoOooO();
                    if (!abstractC6194O0oOOO0oOO2.f16429oOOoooOOoo) {
                        this.f8298O0o0oO0o0o.sendEmptyMessageDelayed(9, jM16374oOooOoOooO2 - System.currentTimeMillis());
                    }
                }
                return true;
            case 10:
                synchronized (this.f8295O0OooO0Ooo) {
                    int iM16639oOooOoOooO = this.f8319OoOoOoOo.m16639oOooOoOooO(this.f8295O0OooO0Ooo, this.f8292O0O0oO0O0o, this.f8302O0oo0O0oo0);
                    this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("[event_process] dumpData size: " + iM16639oOooOoOooO, new Object[0]);
                }
                C6306ooO00ooO00 c6306ooO00ooO00 = this.f8319OoOoOoOo;
                int size = c6306ooO00ooO00.f16856oOooooOooo.size();
                if (size > 0) {
                    strArr = new String[size];
                    c6306ooO00ooO00.f16856oOooooOooo.toArray(strArr);
                    c6306ooO00ooO00.f16856oOooooOooo.clear();
                }
                m6954O0OOoO0OOo(strArr, false);
                return true;
            case 11:
                O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f8290O000oO000o;
                if (o0Oo0O0Oo0 == null) {
                    O0Oo0O0Oo0 o0Oo0O0Oo02 = new O0Oo0O0Oo0(this);
                    this.f8290O000oO000o = o0Oo0O0Oo02;
                    this.f8309Oo0OOOo0OO.add(o0Oo0O0Oo02);
                } else {
                    o0Oo0O0Oo0.f16429oOOoooOOoo = false;
                }
                m6952O00ooO00oo(this.f8290O000oO000o);
                return true;
            case 12:
                Object obj = message.obj;
                m6973oOoOoOoO(obj != null ? obj.toString() : null);
                return true;
            case 13:
                if (m6968OOoOOOoO()) {
                    if (this.f8301O0oOoO0oOo == null) {
                        this.f8301O0oOoO0oOo = new C6292oOooOoOooO(this);
                    }
                    if (!this.f8309Oo0OOOo0OO.contains(this.f8301O0oOoO0oOo)) {
                        this.f8309Oo0OOOo0OO.add(this.f8301O0oOoO0oOo);
                    }
                    m6952O00ooO00oo(this.f8301O0oOoO0oOo);
                } else {
                    if (this.f8301O0oOoO0oOo != null) {
                        this.f8301O0oOoO0oOo.f16429oOOoooOOoo = true;
                        this.f8309Oo0OOOo0OO.remove(this.f8301O0oOoO0oOo);
                        this.f8301O0oOoO0oOo = null;
                    }
                    this.f8297O0o0OO0o0O.m16446oOoOoOoO();
                }
                return true;
            case 14:
                m6954O0OOoO0OOo(null, true);
                return true;
            case 15:
                Object[] objArr = (Object[]) message.obj;
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                String str3 = (String) objArr[1];
                if (this.f8308Oo00oOo00o != null) {
                    this.f8308Oo00oOo00o.f16429oOOoooOOoo = true;
                    this.f8309Oo0OOOo0OO.remove(this.f8308Oo00oOo00o);
                    this.f8308Oo00oOo00o = null;
                }
                if (zBooleanValue) {
                    this.f8308Oo00oOo00o = new C6236Oooo0Oooo0(this, str3);
                    this.f8309Oo0OOOo0OO.add(this.f8308Oo00oOo00o);
                    this.f8298O0o0oO0o0o.removeMessages(6);
                    this.f8298O0o0oO0o0o.sendEmptyMessage(6);
                }
                return true;
            case 16:
                m6959O0o0oO0o0o((OO0OOO0O) message.obj);
                return true;
            case 17:
                Map map2 = (Map) message.obj;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("oaid", new JSONObject(map2));
                    String strM16422O0oo0O0oo0 = this.f8297O0o0OO0o0O.m16422O0oo0O0oo0();
                    String strM16429Oo0OoOo0Oo = this.f8297O0o0OO0o0O.m16429Oo0OoOo0Oo();
                    jSONObject.put("bd_did", strM16422O0oo0O0oo0);
                    jSONObject.put("install_id", strM16429Oo0OoOo0Oo);
                    if (((Boolean) AbstractC6223Oo0OoOo0Oo.f16604oOoOoOoO.m16602oOooooOooo(new Object[0])).booleanValue()) {
                        str = "os";
                        str2 = "Harmony";
                    } else {
                        str = "os";
                        str2 = "Android";
                    }
                    jSONObject.put(str, str2);
                    jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, this.f8297O0o0OO0o0O.m16419O0oO0O0oO0());
                    this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("Report oaid success: {}", this.f8299O0oO0O0oO0.m16514O0OooO0Ooo(jSONObject));
                } catch (Throwable th) {
                    this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error("Report oaid failed", th, new Object[0]);
                }
                return true;
            case 18:
                Object obj2 = message.obj;
                if (obj2 instanceof IPullAbTestConfigCallback) {
                    int i2 = message.arg1;
                    IPullAbTestConfigCallback iPullAbTestConfigCallback = (IPullAbTestConfigCallback) obj2;
                    if (m6968OOoOOOoO()) {
                        if (this.f8301O0oOoO0oOo == null) {
                            this.f8301O0oOoO0oOo = new C6292oOooOoOooO(this);
                        }
                        try {
                            iPullAbTestConfigCallback.onRemoteConfig(this.f8301O0oOoO0oOo.m16606O0OOoO0OOo(i2));
                        } catch (i3 unused5) {
                            iPullAbTestConfigCallback.onTimeoutError();
                        }
                    } else {
                        this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.warn("ABTest is not enabled", new Object[0]);
                    }
                } else {
                    m6952O00ooO00oo(this.f8301O0oOoO0oOo);
                }
                return true;
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public void m6972oOOoooOOoo(String str, String str2) {
        String strM16437OoOooOoOoo = this.f8297O0o0OO0o0O.m16437OoOooOoOoo();
        String strM16439Ooo00Ooo00 = this.f8297O0o0OO0o0O.m16439Ooo00Ooo00();
        boolean z = false;
        if (AbstractC6307ooO0OooO0O.m16655O0ooO0oo(str, strM16437OoOooOoOoo) && AbstractC6307ooO0OooO0O.m16655O0ooO0oo(str2, strM16439Ooo00Ooo00)) {
            this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("setUserUniqueId not change", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        o0000o0000 o0000o0000VarM16464oOooOoOooO = OO0o0OO0o0.m16464oOooOoOooO();
        boolean zM16671Ooo00Ooo00 = AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f8302O0oo0O0oo0.f8265O000oO000o);
        if (zM16671Ooo00Ooo00 && o0000o0000VarM16464oOooOoOooO != null) {
            o0000o0000VarM16464oOooOoOooO = (o0000o0000) o0000o0000VarM16464oOooOoOooO.clone();
            o0000o0000VarM16464oOooOoOooO.f16486O0oOoO0oOo = this.f8292O0O0oO0O0o.f16547O0o0oO0o0o;
            long j = jCurrentTimeMillis - o0000o0000VarM16464oOooOoOooO.f16476O00ooO00oo;
            o0000o0000VarM16464oOooOoOooO.m16452O00ooO00oo(jCurrentTimeMillis);
            if (j < 0) {
                j = 0;
            }
            o0000o0000VarM16464oOooOoOooO.f16653OOoOOOoO = j;
            o0000o0000VarM16464oOooOoOooO.f16662OoOO0OoOO0 = this.f8302O0oo0O0oo0.f8274O0oO0O0oO0;
            this.f8302O0oo0O0oo0.m6940oOoOoOoO(this.f8292O0O0oO0O0o, o0000o0000VarM16464oOooOoOooO);
            arrayList.add(o0000o0000VarM16464oOooOoOooO);
        }
        m6958O0o0OO0o0O(str, str2);
        if (o0000o0000VarM16464oOooOoOooO == null) {
            o0000o0000VarM16464oOooOoOooO = OO0o0OO0o0.f16502O0o0oO0o0o;
        } else {
            z = true;
        }
        if (zM16671Ooo00Ooo00 && o0000o0000VarM16464oOooOoOooO != null) {
            o0000o0000 o0000o0000Var = (o0000o0000) o0000o0000VarM16464oOooOoOooO.clone();
            o0000o0000Var.m16452O00ooO00oo(jCurrentTimeMillis + 1);
            o0000o0000Var.f16653OOoOOOoO = -1L;
            this.f8302O0oo0O0oo0.m6942oOooooOooo(this.f8292O0O0oO0O0o, o0000o0000Var, arrayList, true).f16620Oo0OoOo0Oo = this.f8302O0oo0O0oo0.f8274O0oO0O0oO0;
            if (z) {
                this.f8302O0oo0O0oo0.m6940oOoOoOoO(this.f8292O0O0oO0O0o, o0000o0000Var);
                arrayList.add(o0000o0000Var);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m6953O0O0oO0O0o((OO0OOO0O) it.next());
        }
        this.f8303O0oooO0ooo.sendEmptyMessage(14);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m6973oOoOoOoO(String str) {
        JSONObject jSONObject = new JSONObject();
        AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject, this.f8297O0o0OO0o0O.m16427Oo00oOo00o());
        try {
            C6241o000oo000o c6241o000oo000o = this.f8299O0oO0O0oO0;
            if (c6241o000oo000o == null || !c6241o000oo000o.m16512O0OOoO0OOo(jSONObject)) {
                return;
            }
            if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(str)) {
                this.f8293O0OOoO0OOo.f16903O00ooO00oo.putInt("is_first_time_launch", 1);
            }
            m6956O0OooO0Ooo(true);
        } catch (Throwable th) {
            this.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error("Register new uuid:{} failed", th, str);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m6974oOooOoOooO() {
        AbstractC6271oO0OOoO0OO.m16566O000oO000o(new C0145oOooooOooo());
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m6975oOooooOooo(Long l) {
        long jLongValue = 0;
        if (l != null && l.longValue() > 0) {
            jLongValue = l.longValue();
        }
        this.f8322oOOoooOOoo = jLongValue;
    }
}
