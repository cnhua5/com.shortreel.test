package com.thinkup.basead;

import android.text.TextUtils;
import com.thinkup.basead.o0.mm;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o0.on;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.ooo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o0 {

    /* renamed from: com.thinkup.basead.o0$1 */
    public class AnonymousClass1 implements on0.o {
        private mm m;

        public AnonymousClass1() {
            this.m = new mm(this.o.o0o(), "");
        }

        @Override // com.thinkup.core.common.on.on0.o
        public final void m(Map<String, Object> map) {
            mm mmVar = this.m;
            mmVar.o0m = map;
            com.thinkup.basead.m.m.o(36, this.o, mmVar);
        }

        @Override // com.thinkup.core.common.on.on0.o
        public final void o(Map<String, Object> map) {
            mm mmVar = this.m;
            mmVar.o0m = map;
            com.thinkup.basead.m.m.o(10, this.o, mmVar);
            com.thinkup.core.common.o.o.o();
            com.thinkup.core.common.o.o.n(o0n.m().on(), ((o00) this.o).oo());
        }
    }

    public static Map<String, Object> o(com.thinkup.basead.om.n nVar) {
        if (nVar != null) {
            return o(nVar.o0());
        }
        return null;
    }

    public static Map<String, Object> o(com.thinkup.basead.m0.n nVar) {
        if (nVar != null) {
            return o(nVar.oo());
        }
        return null;
    }

    public static Map<String, Object> o(ooo oooVar) {
        if (oooVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("offer_id", oooVar.oom());
        map.put("creative_id", oooVar.oon());
        map.put(TUAdConst.NETWORK_CUSTOM_KEY.IS_DEEPLINK_OFFER, Integer.valueOf((TextUtils.isEmpty(oooVar.ooo()) && TextUtils.isEmpty(oooVar.m0o())) ? 0 : 1));
        if (oooVar instanceof nn0) {
            nn0 nn0Var = (nn0) oooVar;
            map.put("dsp_id", nn0Var.oo0m());
            if (nn0Var.o0m() instanceof nno) {
                map.put(TUAdConst.NETWORK_CUSTOM_KEY.WS_IMP_SWITCH, Integer.valueOf(((nno) nn0Var.o0m()).n()));
            }
            if (oooVar instanceof o00) {
                map.put(TUAdConst.NETWORK_CUSTOM_KEY.WS_ACTION, new on0.o() { // from class: com.thinkup.basead.o0.1
                    private mm m;

                    public AnonymousClass1() {
                        this.m = new mm(this.o.o0o(), "");
                    }

                    @Override // com.thinkup.core.common.on.on0.o
                    public final void m(Map<String, Object> map2) {
                        mm mmVar = this.m;
                        mmVar.o0m = map2;
                        com.thinkup.basead.m.m.o(36, this.o, mmVar);
                    }

                    @Override // com.thinkup.core.common.on.on0.o
                    public final void o(Map<String, Object> map2) {
                        mm mmVar = this.m;
                        mmVar.o0m = map2;
                        com.thinkup.basead.m.m.o(10, this.o, mmVar);
                        com.thinkup.core.common.o.o.o();
                        com.thinkup.core.common.o.o.n(o0n.m().on(), ((o00) this.o).oo());
                    }
                });
                if (!oooVar.mom()) {
                    if (nn0Var.o0m().o00m() == 1) {
                        map.put(TUAdConst.NETWORK_CUSTOM_KEY.RV_ANIM_TYPE, "6");
                    } else if (nn0Var.o0m().o00n() > 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(nn0Var.o0m().o00n());
                        map.put(TUAdConst.NETWORK_CUSTOM_KEY.RV_ANIM_TYPE, sb.toString());
                    }
                }
                o00 o00Var = (o00) oooVar;
                map.put("app_name", o00Var.oomm());
                map.put("app_publisher", o00Var.mon());
                map.put("app_version", o00Var.mm0());
                map.put("app_privacy", o00Var.mmo());
                map.put("app_permission", o00Var.mmm());
                map.put(on.o.mm0, o00Var.m0());
                map.put("app_url", o00Var.m0m());
            }
        }
        return map;
    }
}
