package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.common.collect.o00OOƧo00OOਹƧ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5217o00OOo00OO {

    /* renamed from: com.google.common.collect.o00OOƧo00OOਹƧ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5218oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Field f12516oOooOoOooO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m11080oOooOoOooO(Object obj, int i) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.f12516oOooOoOooO.set(obj, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m11081oOooooOooo(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
            try {
                this.f12516oOooOoOooO.set(obj, obj2);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        public C5218oOooooOooo(Field field) throws SecurityException {
            this.f12516oOooOoOooO = field;
            field.setAccessible(true);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m11076oOOoooOOoo(OoOoOOoOoO ooOoOOoOoO, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(ooOoOOoOoO.mo10756oOooooOooo().size());
        for (Map.Entry entry : ooOoOOoOoO.mo10756oOooooOooo().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m11077oOoOoOoO(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5218oOooooOooo m11078oOooOoOooO(Class cls, String str) {
        try {
            return new C5218oOooooOooo(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m11079oOooooOooo(OoOoOOoOoO ooOoOOoOoO, ObjectInputStream objectInputStream, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            Collection collection = ooOoOOoOoO.get(objectInputStream.readObject());
            int i3 = objectInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }
}
