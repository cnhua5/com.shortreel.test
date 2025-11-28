package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.AbstractC4709O0oO0O0oO0;
import com.fasterxml.jackson.databind.cfg.OOo0OOo0;
import com.fasterxml.jackson.databind.ser.std.AbstractC4748O0OooO0Ooo;
import com.fasterxml.jackson.databind.ser.std.AbstractC4755O0oo0O0oo0;
import com.fasterxml.jackson.databind.ser.std.C4751O0o0oO0o0o;
import com.fasterxml.jackson.databind.ser.std.C4753O0oOOO0oOO;
import com.fasterxml.jackson.databind.ser.std.C4756oOooOoOooO;
import com.fasterxml.jackson.databind.ser.std.C4757oOooooOooo;
import com.fasterxml.jackson.databind.ser.std.O0OOoO0OOo;
import com.fasterxml.jackson.databind.ser.std.O0Oo0O0Oo0;
import com.fasterxml.jackson.databind.ser.std.oOOoooOOoo;
import com.fasterxml.jackson.databind.util.O0o00O0o00;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.ser.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4744oOooOoOooO extends O0O0oO0O0o implements Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final HashMap f9795O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final HashMap f9796oOOoooOOoo;
    protected final OOo0OOo0 _factoryConfig;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(String.class.getName(), new C4751O0o0oO0o0o());
        C4753O0oOOO0oOO c4753O0oOOO0oOO = C4753O0oOOO0oOO.f9804O000oO000o;
        map2.put(StringBuffer.class.getName(), c4753O0oOOO0oOO);
        map2.put(StringBuilder.class.getName(), c4753O0oOOO0oOO);
        map2.put(Character.class.getName(), c4753O0oOOO0oOO);
        map2.put(Character.TYPE.getName(), c4753O0oOOO0oOO);
        O0Oo0O0Oo0.m8125oOooOoOooO(map2);
        map2.put(Boolean.TYPE.getName(), new C4756oOooOoOooO(true));
        map2.put(Boolean.class.getName(), new C4756oOooOoOooO(false));
        map2.put(BigInteger.class.getName(), new O0OOoO0OOo(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new O0OOoO0OOo(BigDecimal.class));
        map2.put(Calendar.class.getName(), C4757oOooooOooo.f9807O000oO000o);
        map2.put(Date.class.getName(), oOOoooOOoo.f9806O000oO000o);
        for (Map.Entry entry : AbstractC4748O0OooO0Ooo.m8126oOooOoOooO()) {
            Object value = entry.getValue();
            if (value instanceof AbstractC4709O0oO0O0oO0) {
                map2.put(((Class) entry.getKey()).getName(), (AbstractC4709O0oO0O0oO0) value);
            } else {
                map.put(((Class) entry.getKey()).getName(), (Class) value);
            }
        }
        map.put(O0o00O0o00.class.getName(), AbstractC4755O0oo0O0oo0.class);
        f9796oOOoooOOoo = map2;
        f9795O000oO000o = map;
    }

    public AbstractC4744oOooOoOooO(OOo0OOo0 oOo0OOo0) {
        this._factoryConfig = oOo0OOo0 == null ? new OOo0OOo0() : oOo0OOo0;
    }
}
