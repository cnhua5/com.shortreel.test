package com.thinkup.expressad.foundation.on.om.o0;

import com.thinkup.expressad.foundation.on.om.mm;
import java.io.UnsupportedEncodingException;

/* loaded from: classes7.dex */
public abstract class oo<T> extends mm<T> {
    private static final String n = "oo";
    private final String o0;

    public oo(int i, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<T> ooVar) {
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

    public oo(int i, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<T> ooVar, boolean z) {
        super(i, str, ooVar, z);
        this.o0 = str2;
    }
}
