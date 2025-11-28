package com.fasterxml.jackson.databind.deser;

import com.airbnb.lottie.O0ooO0oo;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.util.Iterator;
import java.util.List;
import p296oo0Oooo0Oo.oOooOoOooO;

/* loaded from: classes4.dex */
public class UnresolvedForwardReference extends JsonMappingException {
    private static final long serialVersionUID = 1;
    private oOooOoOooO _roid;
    private List<Object> _unresolvedIds;

    @Override // java.lang.Throwable
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public synchronized UnresolvedForwardReference fillInStackTrace() {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JsonMappingException, com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this._unresolvedIds == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(message);
        Iterator<Object> it = this._unresolvedIds.iterator();
        if (it.hasNext()) {
            O0ooO0oo.m6003oOooOoOooO(it.next());
            throw null;
        }
        sb.append('.');
        return sb.toString();
    }
}
