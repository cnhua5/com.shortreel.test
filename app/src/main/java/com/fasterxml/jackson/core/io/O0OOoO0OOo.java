package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.InterfaceC4695O0o0OO0o0O;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: com.fasterxml.jackson.core.io.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo implements InterfaceC4695O0o0OO0o0O, Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final O000oO000o f9518O000oO000o = O000oO000o.m8046oOooOoOooO();
    private static final long serialVersionUID = 1;
    protected volatile char[] _quotedChars;
    protected volatile byte[] _quotedUTF8Ref;
    protected volatile byte[] _unquotedUTF8Ref;
    protected final String _value;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient String f9519oOOoooOOoo;

    public O0OOoO0OOo(String str) {
        Objects.requireNonNull(str, "Null String illegal for SerializedString");
        this._value = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f9519oOOoooOOoo = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this._value);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return this._value.equals(((O0OOoO0OOo) obj)._value);
    }

    public final int hashCode() {
        return this._value.hashCode();
    }

    public Object readResolve() {
        return new O0OOoO0OOo(this.f9519oOOoooOOoo);
    }

    public final String toString() {
        return this._value;
    }
}
