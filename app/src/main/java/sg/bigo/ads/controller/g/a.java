package sg.bigo.ads.controller.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.core.common.o0.on;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.u.a;

/* loaded from: classes6.dex */
public abstract class a<T extends sg.bigo.ads.common.u.a> {
    protected final int a;
    protected final sg.bigo.ads.common.g b;
    protected final sg.bigo.ads.controller.a.b c;
    protected final long d;

    @Nullable
    protected final String e;

    @Nullable
    protected final String f;

    @Nullable
    protected final String g;
    public final q h;
    public String i;
    private final sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.b, sg.bigo.ads.common.u.c.d> j;

    /* renamed from: sg.bigo.ads.controller.g.a$a, reason: collision with other inner class name */
    public static class C0826a extends sg.bigo.ads.common.u.b.b<sg.bigo.ads.controller.a.f> {
        private final long o;

        public C0826a(Context context, int i, @NonNull sg.bigo.ads.controller.a.f fVar, long j) {
            super(i, fVar, context);
            this.o = j;
        }

        @Override // sg.bigo.ads.common.u.b.c
        public final void h() throws JSONException {
            super.h();
            sg.bigo.ads.controller.a.f fVar = (sg.bigo.ads.controller.a.f) this.j;
            HashMap map = new HashMap();
            map.put("pre_host", fVar.f());
            map.put("host_cfg_clear", Integer.valueOf(fVar.h() ? 1 : 0));
            map.put("host_src", fVar.i());
            sg.bigo.ads.controller.a.j jVarG = fVar.g();
            if (jVarG != null) {
                map.put("host_type", Integer.valueOf(jVarG.d()));
            }
            a(map);
            long j = this.o;
            if (j > 0) {
                fVar.a(j);
            }
        }
    }

    public interface b {
        void a(String str, Object obj);
    }

    public a(@NonNull sg.bigo.ads.common.g gVar, @Nullable sg.bigo.ads.controller.a.b bVar) {
        this(gVar, bVar, 15000L);
    }

    public final int a() {
        return this.a;
    }

    public abstract void a(int i, int i2, String str);

    public abstract void a(@NonNull String str, @NonNull Map<String, Object> map);

    public abstract void a(@NonNull b bVar);

    public final void b() {
        final JSONObject jSONObject;
        String str;
        Object objA;
        String str2;
        sg.bigo.ads.common.u.a aVarF = f();
        sg.bigo.ads.common.u.b.b c0826a = aVarF instanceof sg.bigo.ads.controller.a.f ? new C0826a(this.b.af(), this.a, (sg.bigo.ads.controller.a.f) aVarF, e()) : new sg.bigo.ads.common.u.b.b(this.a, aVarF, this.b.af());
        boolean z = false;
        int i = 0;
        z = false;
        if (sg.bigo.ads.common.x.a.q() && !(this instanceof l)) {
            String str3 = "Missing CCPA consent";
            if (sg.bigo.ads.common.x.a.m() == 2) {
                str2 = "Missing GDPR consent";
                i = 1;
            } else {
                str2 = "Missing CCPA consent";
            }
            if (sg.bigo.ads.common.x.a.o() == 2) {
                i++;
                str2 = "Missing LGPD consent";
            }
            if (sg.bigo.ads.common.x.a.n() == 2) {
                i++;
            } else {
                str3 = str2;
            }
            if (sg.bigo.ads.common.x.a.p() == 2) {
                i++;
                str3 = "Missing COPPA consent";
            }
            if (i > 1) {
                str3 = "Missing user consent";
            }
            this.j.a((sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.b, sg.bigo.ads.common.u.c.d>) c0826a, new sg.bigo.ads.common.u.h(800, str3));
            return;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt("app_key", sg.bigo.ads.common.utils.q.a(this.b.a()));
            jSONObject.putOpt(on.o.on, sg.bigo.ads.common.utils.q.a(this.b.b()));
            jSONObject.putOpt("pkg_ver", sg.bigo.ads.common.utils.q.a(this.b.c()));
            jSONObject.putOpt("pkg_vc", Integer.valueOf(this.b.d()));
            jSONObject.putOpt("pkg_ch", this.b.e());
            jSONObject.putOpt("os", sg.bigo.ads.common.utils.q.a(this.b.i()));
            jSONObject.putOpt("os_ver", sg.bigo.ads.common.utils.q.a(this.b.j()));
            jSONObject.putOpt("os_lang", this.b.k());
            jSONObject.putOpt("vendor", this.b.l());
            jSONObject.putOpt("model", this.b.m());
            jSONObject.putOpt(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, this.b.o());
            jSONObject.putOpt("dpi", Integer.valueOf(this.b.p()));
            jSONObject.putOpt("dpi_f", this.b.q());
            jSONObject.putOpt("net", this.b.r());
            jSONObject.putOpt("timezone", this.b.s());
            jSONObject.putOpt("country", this.b.t());
            jSONObject.putOpt("sdk_ver", sg.bigo.ads.common.utils.q.a(this.b.y()));
            jSONObject.putOpt("sdk_vc", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ALLOW_ALL_EXTENSIONS));
            if (sg.bigo.ads.common.x.a.q()) {
                str = "consent_status";
                objA = Integer.valueOf(sg.bigo.ads.core.d.b.b());
            } else {
                jSONObject.putOpt("gaid", sg.bigo.ads.common.utils.q.a(this.b.A()));
                jSONObject.putOpt("hw_id", sg.bigo.ads.common.utils.q.a(this.b.G()));
                jSONObject.putOpt("fire_id", sg.bigo.ads.common.utils.q.a(this.b.ae()));
                str = "af_id";
                objA = sg.bigo.ads.common.utils.q.a(this.b.B());
            }
            jSONObject.putOpt(str, objA);
            jSONObject.putOpt("uid", sg.bigo.ads.common.utils.q.a(this.b.C()));
            long jD = this.b.D();
            jSONObject.putOpt("timestamp", Long.valueOf(jD));
            jSONObject.putOpt("abflags", this.b.E());
            jSONObject.putOpt("batsa", Integer.valueOf(this.b.ag() ? 1 : 0));
            jSONObject.putOpt("datasa", Integer.valueOf(this.b.ah()));
            jSONObject.putOpt("root", Integer.valueOf(this.b.ai() ? 1 : 0));
            String string = UUID.randomUUID().toString();
            jSONObject.putOpt("request_id", sg.bigo.ads.common.utils.q.a(string));
            jSONObject.putOpt("sdk_channel", this.b.aa());
            jSONObject.putOpt("simulator_file", Integer.valueOf(this.b.ab()));
            jSONObject.putOpt("sim_country", this.f);
            jSONObject.putOpt("system_country", this.g);
            jSONObject.putOpt("inst_src", this.b.T());
            a(new b() { // from class: sg.bigo.ads.controller.g.a.3
                @Override // sg.bigo.ads.controller.g.a.b
                public final void a(String str4, Object obj) throws JSONException {
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    try {
                        jSONObject.putOpt(str4, obj);
                    } catch (JSONException unused) {
                    }
                }
            });
            jSONObject.putOpt("sign", sg.bigo.ads.common.utils.m.a(a(jD, string).toString()));
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (sg.bigo.ads.common.x.a.t() && j()) {
            z = true;
        }
        sg.bigo.ads.common.u.f fVarD = d();
        c0826a.b = jSONObject;
        c0826a.c = null;
        c0826a.d = fVarD;
        c0826a.e = z;
        c0826a.l = this.d;
        c0826a.a("SDK-Version-Code", BigoAdSdk.getSDKVersion());
        c0826a.k = c();
        sg.bigo.ads.common.u.b bVar = this.j;
        if (bVar == null) {
            bVar = sg.bigo.ads.common.u.b.d;
        }
        sg.bigo.ads.common.u.g.a.a(c0826a, bVar);
    }

    @Nullable
    public abstract sg.bigo.ads.common.n.e c();

    public sg.bigo.ads.common.u.f d() {
        return sg.bigo.ads.common.u.b.b.a;
    }

    public long e() {
        return 0L;
    }

    @NonNull
    public abstract T f();

    public boolean g() {
        return true;
    }

    public boolean h() {
        return true;
    }

    public abstract void i();

    public abstract boolean j();

    public a(@NonNull sg.bigo.ads.common.g gVar, @Nullable sg.bigo.ads.controller.a.b bVar, long j) {
        this.h = new q();
        this.i = null;
        this.j = new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.b, sg.bigo.ads.common.u.c.d>() { // from class: sg.bigo.ads.controller.g.a.1
            private long b = -1;
            private boolean c = false;

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar) {
                return new sg.bigo.ads.common.u.c.d(aVar);
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar) {
                super.a((AnonymousClass1) cVar);
                this.b = SystemClock.elapsedRealtime();
                this.c = sg.bigo.ads.common.f.b.d();
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
            @Override // sg.bigo.ads.common.u.b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final /* synthetic */ void a(@androidx.annotation.NonNull sg.bigo.ads.common.u.b.c r28, @androidx.annotation.NonNull sg.bigo.ads.common.u.c.c r29) {
                /*
                    Method dump skipped, instructions count: 290
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.g.a.AnonymousClass1.a(sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.c):void");
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.h hVar) {
                int i;
                String str;
                sg.bigo.ads.common.u.b.b bVar2 = (sg.bigo.ads.common.u.b.b) cVar;
                if (a.this.g() && a.this.i == null) {
                    long jElapsedRealtime = this.b > 0 ? SystemClock.elapsedRealtime() - this.b : 0L;
                    String strG = bVar2.g();
                    if (hVar.a == 900) {
                        strG = "https://invalid.url";
                    }
                    String str2 = strG;
                    T t = bVar2.j;
                    String strD = t.e() ? t.d() : "";
                    int i2 = hVar.a;
                    String message = hVar.getMessage();
                    boolean z = this.c;
                    int iE = bVar2.e();
                    a aVar = a.this;
                    String str3 = aVar.e;
                    String str4 = aVar.f;
                    String str5 = aVar.g;
                    sg.bigo.ads.common.g gVar2 = aVar.b;
                    sg.bigo.ads.core.d.b.a(str2, strD, false, jElapsedRealtime, i2, message, z, iE, str3, str4, str5, gVar2 == null ? null : gVar2.X(), bVar2.e, bVar2.f, bVar2.g, bVar2.h);
                }
                int i3 = hVar.a;
                if (i3 == 701 || i3 == 702) {
                    i = 1025;
                    str = "Request timeout.";
                } else {
                    str = "(" + hVar.a + ") " + hVar.getMessage();
                    i = 1026;
                }
                a.this.a(bVar2.g(), i, hVar.a, str, null);
                a.this.a(bVar2.g());
            }
        };
        this.a = sg.bigo.ads.common.y.a.a();
        this.b = gVar;
        this.c = bVar;
        this.d = j;
        this.e = gVar.Q();
        this.f = gVar.R();
        this.g = gVar.S();
    }

    @NonNull
    @CallSuper
    public StringBuilder a(long j, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.a()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.b()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.c()));
        sb.append(",");
        sb.append(this.b.d());
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.i()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.j()));
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(this.b.y()));
        sb.append(",50501");
        sb.append(",");
        sb.append(j);
        boolean zQ = sg.bigo.ads.common.x.a.q();
        sb.append(",");
        if (zQ) {
            sb.append(",");
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.C()));
            sb.append(",");
        } else {
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.A()));
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.B()));
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.C()));
            sb.append(",");
            sb.append(sg.bigo.ads.common.utils.q.a(this.b.G()));
        }
        sb.append(",");
        sb.append(sg.bigo.ads.common.utils.q.a(str));
        return sb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.c != null && h() && this.i == null) {
            this.c.a(100L, str);
        }
    }

    @CallSuper
    public void a(String str, int i, int i2, String str2, @Nullable Map<String, Object> map) {
        a(i, i2, str2);
    }

    @CallSuper
    public void a(String str, @NonNull String str2, @NonNull Map<String, Object> map) {
        a(str2, map);
    }

    public static /* synthetic */ void a(a aVar, final String str, final String str2, final long j) {
        if (aVar.c != null) {
            if (TextUtils.isEmpty(str)) {
                aVar.a(str2);
            } else {
                sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.g.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar2 = a.this;
                        sg.bigo.ads.controller.a.b bVar = aVar2.c;
                        if (bVar == null || bVar.a(str, str2, j, aVar2.g()).d == 0) {
                            return;
                        }
                        a.this.a(str2);
                    }
                });
            }
        }
    }
}
