package com.thinkup.core.common.n0.o;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class mm {
    public int m;
    public String n;
    public mo o;
    public Throwable o0;
    public Map<String, List<String>> om;
    public mn oo;

    public static class o {
        private int m;
        private String n;
        private mo o;
        private Throwable o0;
        private Map<String, List<String>> om;
        private mn oo;

        public final o o(mo moVar) {
            this.o = moVar;
            return this;
        }

        public final o o(int i) {
            this.m = i;
            return this;
        }

        public final o o(String str) {
            this.n = str;
            return this;
        }

        public final o o(Throwable th) {
            this.o0 = th;
            return this;
        }

        public final o o(mn mnVar) {
            this.oo = mnVar;
            return this;
        }

        public final o o(Map<String, List<String>> map) {
            this.om = map;
            return this;
        }

        public final mm o() {
            mm mmVar = new mm((byte) 0);
            mmVar.o = this.o;
            mmVar.m = this.m;
            mmVar.n = this.n;
            mmVar.o0 = this.o0;
            mmVar.oo = this.oo;
            mmVar.om = this.om;
            return mmVar;
        }
    }

    public /* synthetic */ mm(byte b) {
        this();
    }

    private boolean o() {
        int i = this.m;
        return i == 200 || i == 201 || i == 204;
    }

    public final String toString() {
        return "NetBridgeResponse{request=" + this.o + ", code=" + this.m + ", errorMsg='" + this.n + "', exception=" + this.o0 + ", responseBody=" + this.oo + ", responseHeader=" + this.om + AbstractJsonLexerKt.END_OBJ;
    }

    private mm() {
    }
}
