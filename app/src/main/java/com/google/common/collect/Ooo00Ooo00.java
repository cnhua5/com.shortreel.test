package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.common.collect.Ooo00ƕOoo00ชƕ */
/* loaded from: classes5.dex */
public abstract class Ooo00Ooo00 {

    /* renamed from: com.google.common.collect.Ooo00ƕOoo00ชƕ$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AbstractC5233oOoOoOoO {
        private static final long serialVersionUID = 0;

        /* renamed from: O0OooūO0Oooېū */
        public transient InterfaceC5165OOoOOOoO f12489O0OooO0Ooo;

        public oOooOoOooO(Map map, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
            super(map);
            this.f12489O0OooO0Ooo = (InterfaceC5165OOoOOOoO) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5165OOoOOOoO);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f12489O0OooO0Ooo = (InterfaceC5165OOoOOOoO) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            m11122Oo0oOOo0oO((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f12489O0OooO0Ooo);
            objectOutputStream.writeObject(m11117OOOoOOOo());
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.O00ooO00oo
        /* renamed from: O000oŠO000o͗Š */
        public Map mo10745O000oO000o() {
            return m11119Oo00oOo00o();
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.O00ooO00oo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public Set mo10747O0O0oO0O0o() {
            return m11120Oo0OOOo0OO();
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo
        /* renamed from: OoOO0ƏOoOO0ҞƏ */
        public List mo10759OOo0OOo0() {
            return (List) this.f12489O0OooO0Ooo.get();
        }
    }

    /* renamed from: com.google.common.collect.Ooo00ƕOoo00ชƕ$oOoooĚoOoooюĚ */
    public static abstract class AbstractC5206oOooooOooo extends AbstractCollection {
        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo10757oOooOoOooO().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo10757oOooOoOooO().mo10754oOoOoOoO(entry.getKey(), entry.getValue());
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract OoOoOOoOoO mo10757oOooOoOooO();

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo10757oOooOoOooO().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo10757oOooOoOooO().size();
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m11038oOooOoOooO(OoOoOOoOoO ooOoOOoOoO, Object obj) {
        if (obj == ooOoOOoOoO) {
            return true;
        }
        if (obj instanceof OoOoOOoOoO) {
            return ooOoOOoOoO.mo10756oOooooOooo().equals(((OoOoOOoOoO) obj).mo10756oOooooOooo());
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static OoO0OOoO0O m11039oOooooOooo(Map map, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
        return new oOooOoOooO(map, interfaceC5165OOoOOOoO);
    }
}
