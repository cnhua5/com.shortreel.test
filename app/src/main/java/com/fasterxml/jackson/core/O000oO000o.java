package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;

/* renamed from: com.fasterxml.jackson.core.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o implements Closeable, Flushable {

    /* renamed from: com.fasterxml.jackson.core.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        ESCAPE_NON_ASCII(false),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false),
        USE_FAST_DOUBLE_WRITER(false),
        WRITE_HEX_UPPER_CASE(true),
        ESCAPE_FORWARD_SLASHES(false),
        COMBINE_UNICODE_SURROGATES_IN_UTF8(false);

        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        oOooOoOooO(boolean z) {
            this._defaultState = z;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static int m8034oOooOoOooO() {
            int iM8035oOoOoOoO = 0;
            for (oOooOoOooO oooooooooo : values()) {
                if (oooooooooo.m8036oOooooOooo()) {
                    iM8035oOoOoOoO |= oooooooooo.m8035oOoOoOoO();
                }
            }
            return iM8035oOoOoOoO;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int m8035oOoOoOoO() {
            return this._mask;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m8036oOooooOooo() {
            return this._defaultState;
        }
    }
}
