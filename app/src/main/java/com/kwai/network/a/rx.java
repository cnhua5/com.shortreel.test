package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kuaishou.weapon.p0.IWeaponInitParams;
import com.kuaishou.weapon.p0.WeaponHI;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class rx extends bx {

    public class a implements IWeaponInitParams {
        public a(rx rxVar) {
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public boolean getAPPLISTSwitch() {
            return false;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getAppKey() {
            return "500000";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getChannel() {
            return "GOOGLE";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getDeviceId() {
            return h8.a();
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public boolean getPrivacySwitch() {
            return true;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getProductName() {
            return "ksadsdk";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getSecKey() {
            return "d662fd25fbe6e3c2d10adbd11edbb950";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getUserId() {
            return null;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public boolean isLoadSo() {
            return false;
        }
    }

    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002012;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "WeaponInitTask";
    }

    @Override // com.kwai.network.a.bx
    public void a(Context context) {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        Boolean boolValueOf = g0Var != null ? Boolean.valueOf(g0Var.a((j0) v5.SWITCH_ENABLE_INIT_WEAPON_TASK, true)) : null;
        nd.a("SwitchKeyConstants", "switch_enable_init_weapon_task:" + boolValueOf);
        if (boolValueOf != null ? boolValueOf.booleanValue() : true) {
            WeaponHI.init(context.getApplicationContext(), new a(this));
            nd.a("init", "WeaponInitTask init finish");
        }
    }
}
