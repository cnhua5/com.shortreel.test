package com.fasterxml.jackson.databind;

import com.airbnb.lottie.O0ooO0oo;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class JsonMappingException extends DatabindException {
    private static final long serialVersionUID = 3;
    protected LinkedList<Object> _path;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m8090O000oO000o() {
        String message = super.getMessage();
        if (this._path == null) {
            return message;
        }
        return m8092oOOoooOOoo(message == null ? new StringBuilder() : new StringBuilder(message)).toString();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public StringBuilder m8091O00ooO00oo(StringBuilder sb) {
        m8093oOoOoOoO(sb);
        return sb;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return m8090O000oO000o();
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return m8090O000oO000o();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public StringBuilder m8092oOOoooOOoo(StringBuilder sb) {
        sb.append(" (through reference chain: ");
        StringBuilder sbM8091O00ooO00oo = m8091O00ooO00oo(sb);
        sbM8091O00ooO00oo.append(')');
        return sbM8091O00ooO00oo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m8093oOoOoOoO(StringBuilder sb) {
        LinkedList<Object> linkedList = this._path;
        if (linkedList == null) {
            return;
        }
        Iterator<Object> it = linkedList.iterator();
        if (it.hasNext()) {
            O0ooO0oo.m6003oOooOoOooO(it.next());
            throw null;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
