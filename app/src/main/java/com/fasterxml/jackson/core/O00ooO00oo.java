package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.oOoOoOoO;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.fasterxml.jackson.core.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public class O00ooO00oo implements Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final O00ooO00oo f9463O000oO000o = new O00ooO00oo(oOoOoOoO.m8050O0oO0O0oO0(), -1, -1, -1, -1);
    private static final long serialVersionUID = 2;
    protected final int _columnNr;
    protected final oOoOoOoO _contentReference;
    protected final int _lineNr;
    protected final long _totalBytes;
    protected final long _totalChars;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient String f9464oOOoooOOoo;

    public O00ooO00oo(oOoOoOoO oooooooo, long j, long j2, int i, int i2) {
        this._contentReference = oooooooo == null ? oOoOoOoO.m8050O0oO0O0oO0() : oooooooo;
        this._totalBytes = j;
        this._totalChars = j2;
        this._lineNr = i;
        this._columnNr = i2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof O00ooO00oo)) {
            return false;
        }
        O00ooO00oo o00ooO00oo = (O00ooO00oo) obj;
        oOoOoOoO oooooooo = this._contentReference;
        if (oooooooo == null) {
            if (o00ooO00oo._contentReference != null) {
                return false;
            }
        } else if (!oooooooo.equals(o00ooO00oo._contentReference)) {
            return false;
        }
        return this._lineNr == o00ooO00oo._lineNr && this._columnNr == o00ooO00oo._columnNr && this._totalChars == o00ooO00oo._totalChars && this._totalBytes == o00ooO00oo._totalBytes;
    }

    public int hashCode() {
        return ((((this._contentReference == null ? 1 : 2) ^ this._lineNr) + this._columnNr) ^ ((int) this._totalChars)) + ((int) this._totalBytes);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public StringBuilder m8037oOooOoOooO(StringBuilder sb) {
        if (this._contentReference.m8058O0o0OO0o0O()) {
            sb.append("line: ");
            int i = this._lineNr;
            if (i >= 0) {
                sb.append(i);
            } else {
                sb.append("UNKNOWN");
            }
            sb.append(", column: ");
            int i2 = this._columnNr;
            if (i2 >= 0) {
                sb.append(i2);
                return sb;
            }
            sb.append("UNKNOWN");
            return sb;
        }
        if (this._lineNr > 0) {
            sb.append("line: ");
            sb.append(this._lineNr);
            if (this._columnNr > 0) {
                sb.append(", column: ");
                sb.append(this._columnNr);
            }
            return sb;
        }
        sb.append("byte offset: #");
        long j = this._totalBytes;
        if (j >= 0) {
            sb.append(j);
            return sb;
        }
        sb.append("UNKNOWN");
        return sb;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m8038oOooooOooo() {
        if (this.f9464oOOoooOOoo == null) {
            this.f9464oOOoooOOoo = this._contentReference.m8054O0OOoO0OOo();
        }
        return this.f9464oOOoooOOoo;
    }

    public String toString() {
        String strM8038oOooooOooo = m8038oOooooOooo();
        StringBuilder sb = new StringBuilder(strM8038oOooooOooo.length() + 40);
        sb.append("[Source: ");
        sb.append(strM8038oOooooOooo);
        sb.append("; ");
        StringBuilder sbM8037oOooOoOooO = m8037oOooOoOooO(sb);
        sbM8037oOooOoOooO.append(AbstractJsonLexerKt.END_LIST);
        return sbM8037oOooOoOooO.toString();
    }
}
