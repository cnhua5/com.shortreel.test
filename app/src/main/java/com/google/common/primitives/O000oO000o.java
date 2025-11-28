package com.google.common.primitives;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.primitives.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O000oO000o implements Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final O000oO000o f12580O000oO000o = new O000oO000o(new int[0]);
    private final int[] array;
    private final int end;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final transient int f12581oOOoooOOoo;

    public O000oO000o(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O000oO000o m11160O00ooO00oo() {
        return f12580O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m11161oOooOoOooO(int[] iArr) {
        return iArr.length == 0 ? f12580O000oO000o : new O000oO000o(Arrays.copyOf(iArr, iArr.length));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m11162O000oO000o() {
        return this.end - this.f12581oOOoooOOoo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int[] m11163O0O0oO0O0o() {
        return Arrays.copyOfRange(this.array, this.f12581oOOoooOOoo, this.end);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public O000oO000o m11164O0OOoO0OOo() {
        return m11165oOOoooOOoo() ? new O000oO000o(m11163O0O0oO0O0o()) : this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O000oO000o)) {
            return false;
        }
        O000oO000o o000oO000o = (O000oO000o) obj;
        if (m11162O000oO000o() != o000oO000o.m11162O000oO000o()) {
            return false;
        }
        for (int i = 0; i < m11162O000oO000o(); i++) {
            if (m11167oOooooOooo(i) != o000oO000o.m11167oOooooOooo(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i = this.f12581oOOoooOOoo; i < this.end; i++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.array[i]);
        }
        return iHashCode;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m11165oOOoooOOoo() {
        return this.f12581oOOoooOOoo > 0 || this.end < this.array.length;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m11166oOoOoOoO() {
        return this.end == this.f12581oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m11167oOooooOooo(int i) {
        AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, m11162O000oO000o());
        return this.array[this.f12581oOOoooOOoo + i];
    }

    public Object readResolve() {
        return m11166oOoOoOoO() ? f12580O000oO000o : this;
    }

    public String toString() {
        if (m11166oOoOoOoO()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(m11162O000oO000o() * 5);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(this.array[this.f12581oOOoooOOoo]);
        int i = this.f12581oOOoooOOoo;
        while (true) {
            i++;
            if (i >= this.end) {
                sb.append(AbstractJsonLexerKt.END_LIST);
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.array[i]);
        }
    }

    public Object writeReplace() {
        return m11164O0OOoO0OOo();
    }

    public O000oO000o(int[] iArr, int i, int i2) {
        this.array = iArr;
        this.f12581oOOoooOOoo = i;
        this.end = i2;
    }
}
