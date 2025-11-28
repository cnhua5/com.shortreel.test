package com.thinkup.expressad.foundation.on.om.o0;

import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.n0;
import java.io.UnsupportedEncodingException;

/* loaded from: classes7.dex */
public class on extends mm<String> {
    private static final String n = "on";
    private String o0;

    public on(int i, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<String> ooVar) {
        super(i, str, ooVar);
        this.o0 = str2;
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final byte[] m0() {
        try {
            String str = this.o0;
            if (str == null) {
                return null;
            }
            return str.getBytes(com.thinkup.expressad.foundation.on.o.moo0);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final n0<String> o(com.thinkup.expressad.foundation.on.om.om.n nVar) {
        try {
            return n0.o(new String(nVar.m, com.thinkup.expressad.foundation.on.om.on.o0.o(nVar.o0)), nVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return n0.o(new com.thinkup.expressad.foundation.on.om.o.o(8, nVar));
        }
    }
}
