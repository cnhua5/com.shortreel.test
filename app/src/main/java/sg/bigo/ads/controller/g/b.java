package sg.bigo.ads.controller.g;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Map;
import org.json.JSONException;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.g.a;

/* loaded from: classes6.dex */
public class b extends a<sg.bigo.ads.controller.a.f> implements i {
    protected final sg.bigo.ads.api.a.h j;
    protected final sg.bigo.ads.api.b k;
    protected final sg.bigo.ads.api.a.l l;
    protected final sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> m;

    public b(@NonNull sg.bigo.ads.api.a.h hVar, @NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.controller.a.b bVar, @NonNull sg.bigo.ads.api.b bVar2, @NonNull sg.bigo.ads.api.a.l lVar, @NonNull sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> eVar) {
        super(gVar, bVar, lVar.d() * 1000);
        this.j = hVar;
        this.k = bVar2;
        this.l = lVar;
        this.m = eVar;
        bVar2.a(this.e, this.f, this.g);
    }

    @Override // sg.bigo.ads.controller.g.a
    @NonNull
    public final StringBuilder a(long j, String str) {
        StringBuilder sbA = super.a(j, str);
        sbA.append(",");
        sbA.append(q.a(this.l.l()));
        sbA.append(",");
        sbA.append(q.a(this.l.n()));
        return sbA;
    }

    @Override // sg.bigo.ads.controller.g.a
    @Nullable
    public final sg.bigo.ads.common.n.e c() {
        return sg.bigo.ads.common.u.a.e.d();
    }

    @Override // sg.bigo.ads.controller.g.a
    public final long e() {
        sg.bigo.ads.controller.a.b bVar = this.c;
        return bVar != null ? bVar.a.l.b : super.e();
    }

    @Override // sg.bigo.ads.controller.g.a
    public void i() {
        sg.bigo.ads.common.x.a.y();
    }

    @Override // sg.bigo.ads.controller.g.a
    public boolean j() {
        return sg.bigo.ads.api.a.i.a.d() && sg.bigo.ads.common.x.a.x();
    }

    @Override // sg.bigo.ads.controller.g.i
    @NonNull
    public final sg.bigo.ads.api.b k() {
        return this.k;
    }

    @Override // sg.bigo.ads.controller.g.i
    @NonNull
    public final sg.bigo.ads.api.a.l l() {
        return this.l;
    }

    @Override // sg.bigo.ads.controller.g.a
    @NonNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public sg.bigo.ads.controller.a.f f() {
        return this.c.b("/Ad/GetUniAd", null);
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(int i, int i2, String str) {
        sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> eVar = this.m;
        if (eVar != null) {
            eVar.a(a(), i, i2, str, this.l);
        }
    }

    @Override // sg.bigo.ads.controller.g.a
    public void a(@NonNull String str, @NonNull Map<String, Object> map) {
        if (this.m != null) {
            Object obj = map.get("logid");
            sg.bigo.ads.controller.c.b bVarA = sg.bigo.ads.controller.c.b.a(obj instanceof Long ? ((Long) obj).longValue() : 0L, this.k.g, this.l, str);
            if (bVarA != null) {
                this.m.a(a(), this.k, bVarA);
            } else {
                a(1005, 0, "Invalid ad data.");
            }
        }
    }

    @Override // sg.bigo.ads.controller.g.a
    public final void a(@NonNull a.b bVar) throws JSONException {
        int iU;
        bVar.a("slot", q.a(this.l.l()));
        bVar.a("placement_id", q.a(this.l.n()));
        bVar.a("strategy_id", this.l.a());
        bVar.a("support_adx_types", sg.bigo.ads.api.core.b.a(this.k.c()));
        bVar.a("lat_enable", Integer.valueOf(this.b.z() ? 1 : 0));
        bVar.a("hw_lat_enable", Integer.valueOf(this.b.F() ? 1 : 0));
        bVar.a("fire_lat_enable", Integer.valueOf(this.b.ad() ? 1 : 0));
        bVar.a(BidResponsed.KEY_TOKEN, this.j.l());
        bVar.a("slot_abflags", this.l.o());
        bVar.a("global_abflags", this.j.j());
        bVar.a("support_playable_ad", Integer.valueOf(this.l.r()));
        bVar.a("session_id", this.k.g.b);
        int iC = sg.bigo.ads.common.f.b.c();
        bVar.a("req_status", Integer.valueOf(iC));
        this.k.c(iC);
        this.k.b(this.b.X());
        if (sg.bigo.ads.controller.e.h.a().a) {
            bVar.a("algo_info", sg.bigo.ads.controller.e.h.a().e.a(q.a(this.l.l())));
        }
        bVar.a("auc_mode", Integer.valueOf(this.l.v()));
        if (sg.bigo.ads.api.core.b.d(this.l.b())) {
            iU = this.l.q().a("splash_orientation");
        } else {
            sg.bigo.ads.api.a.h hVar = sg.bigo.ads.api.a.i.a;
            iU = hVar == null ? 0 : hVar.u();
        }
        bVar.a("orientation", Integer.valueOf(iU));
        Map<String, Object> mapD = this.k.d();
        if (mapD != null) {
            for (Map.Entry<String, Object> entry : mapD.entrySet()) {
                bVar.a(entry.getKey(), entry.getValue());
            }
        }
        String str = this.k.g.a;
        if (!q.a((CharSequence) str)) {
            bVar.a("load_ext", str);
        }
        String strA = d.a(this.k, this.b);
        if (!TextUtils.isEmpty(strA)) {
            bVar.a("ad_info", strA);
        }
        sg.bigo.ads.common.b bVarAc = this.b.ac();
        bVar.a("bat_stat", bVarAc != null ? String.valueOf(bVarAc.c) : "");
        bVar.a("bat_num", bVarAc != null ? String.valueOf(bVarAc.a) : "");
        bVar.a("bat_scale", bVarAc != null ? String.valueOf(bVarAc.b) : "");
        bVar.a("tc_string", sg.bigo.ads.common.m.b.e());
    }
}
