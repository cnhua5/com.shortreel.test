package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.common.collect.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5233oOoOoOoO extends AbstractC5228oOOoooOOoo implements OoO0OOoO0O {
    private static final long serialVersionUID = 6588350623831699109L;

    public AbstractC5233oOoOoOoO(Map map) {
        super(map);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo
    /* renamed from: OoO0oƋOoO0oǯƋ */
    public Collection mo11124OoO0oOoO0o(Object obj, Collection collection) {
        return m11123OoO0OOoO0O(obj, (List) collection, null);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo
    /* renamed from: OoO0ƊOoO0јƊ */
    public Collection mo11125OoO0OoO0(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.O00ooO00oo
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public Map mo10756oOooooOooo() {
        return super.mo10756oOooooOooo();
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.OoOoOOoOoO
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.OoOoOOoOoO, com.google.common.collect.OoO0OOoO0O
    public List get(Object obj) {
        return (List) super.get(obj);
    }
}
