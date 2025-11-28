package com.thinkup.core.common.mn.o0;

import com.thinkup.core.api.ITUBaseAdAdapter;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.ooo.o0o;
import java.util.Map;

/* loaded from: classes7.dex */
public class m {
    public static final int o = -1;
    private Map<String, Object> m;
    private ITUBaseAdAdapter m0;
    private int mo;
    private Map<String, Object> n;
    private int o0;
    private int om;
    private String on;
    private int oo;

    public m(Map<String, Object> map) {
        this.mo = 0;
        this.m = map;
        this.o0 = ((Integer) o0o.o(map, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, -1)).intValue();
        this.oo = ((Integer) o0o.o(map, "ad_type", -1)).intValue();
        this.om = ((Integer) o0o.o(map, mn.ooom, 0)).intValue();
        this.on = (String) o0o.o(map, mn.ooon, "");
        this.mo = ((Integer) o0o.o(map, "render_type", 0)).intValue();
    }

    public final int m() {
        return this.oo;
    }

    public final boolean m0() {
        return String.valueOf(this.o0).equals("3");
    }

    public final boolean mm() {
        return String.valueOf(this.o0).equals("0");
    }

    public final boolean mn() {
        int i;
        int i2 = this.o0;
        return (i2 == -1 || (i = this.oo) == -1 || i2 == i) ? false : true;
    }

    public final boolean mo() {
        return String.valueOf(this.o0).equals("1");
    }

    public final int n() {
        return this.om;
    }

    public final boolean n0() {
        return mn() && this.oo == 0;
    }

    public final boolean nm() {
        return mn() && this.oo == 2;
    }

    public final boolean nn() {
        return mn() && this.oo == 3;
    }

    public final boolean no() {
        return mn() && this.oo == 4;
    }

    public final <T> T o(String str, T t) {
        return (T) o0o.o(this.m, str, t);
    }

    public final String o0() {
        return this.on;
    }

    public final int o00() {
        return this.mo;
    }

    public final ITUBaseAdAdapter o0m() {
        return this.m0;
    }

    public final Map<String, Object> o0o() {
        return this.n;
    }

    public final boolean om() {
        return String.valueOf(this.o0).equals("2");
    }

    public final boolean on() {
        return String.valueOf(this.o0).equals("4");
    }

    public final int oo() {
        return this.o0;
    }

    private void m(int i) {
        this.om = i;
    }

    private void n(int i) {
        this.o0 = i;
    }

    public final Map<String, Object> o() {
        return this.m;
    }

    private void o(int i) {
        this.oo = i;
    }

    private void o(String str) {
        this.on = str;
    }

    public final void o(Map<String, Object> map) {
        this.n = map;
    }

    public final void o(ITUBaseAdAdapter iTUBaseAdAdapter) {
        this.m0 = iTUBaseAdAdapter;
    }
}
