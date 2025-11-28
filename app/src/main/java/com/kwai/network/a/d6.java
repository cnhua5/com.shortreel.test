package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* loaded from: classes6.dex */
public class d6 {
    public static boolean a() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 2) != 0;
    }

    public static boolean b() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 16) != 0;
    }

    public static boolean c() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 512) != 0;
    }

    public static boolean d() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 64) != 0;
    }

    public static boolean e() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 8) != 0;
    }

    public static boolean f() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 4) != 0;
    }

    public static boolean g() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 1024) != 0;
    }

    public static boolean h() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        String strA = g0Var != null ? g0Var.a(v5.SWITCH_ENABLE_DEVICE_INFO, "00000000000000") : null;
        nd.a("SwitchKeyConstants", "enable_device_info_permissions: " + strA);
        return (f.a(strA != null ? strA : "00000000000000", 0L, 2) & 128) != 0;
    }
}
