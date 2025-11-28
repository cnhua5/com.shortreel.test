package com.fasterxml.jackson.databind.exc;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class PropertyBindingException extends MismatchedInputException {
    protected final Collection<Object> _propertyIds;
    protected final String _propertyName;
    protected final Class<?> _referringClass;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient String f9752oOOoooOOoo;

    @Override // com.fasterxml.jackson.core.JsonProcessingException
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo8033oOooooOooo() {
        String str = this.f9752oOOoooOOoo;
        if (str != null || this._propertyIds == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(100);
        int size = this._propertyIds.size();
        if (size != 1) {
            sb.append(" (");
            sb.append(size);
            sb.append(" known properties: ");
            Iterator<Object> it = this._propertyIds.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sb.append('\"');
                sb.append(String.valueOf(it.next()));
                sb.append('\"');
                if (sb.length() > 1000) {
                    sb.append(" [truncated]");
                    break;
                }
                if (it.hasNext()) {
                    sb.append(", ");
                }
            }
        } else {
            sb.append(" (one known property: \"");
            sb.append(String.valueOf(this._propertyIds.iterator().next()));
            sb.append('\"');
        }
        sb.append("])");
        String string = sb.toString();
        this.f9752oOOoooOOoo = string;
        return string;
    }
}
