package com.google.common.collect;

import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.common.collect.Oo00oOo00o;
import com.google.common.collect.Oo0o0Oo0o0;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;

/* renamed from: com.google.common.collect.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class Oo0OOOo0OO extends Oo0o0Oo0o0 implements OoO0OOoO0O {
    private static final long serialVersionUID = 0;

    public Oo0OOOo0OO(AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0Oo, int i) {
        super(abstractC5188Oo0OoOo0Oo, i);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static Oo0OOOo0OO m10900Oo00oOo00o() {
        return O0ooO0oo.f12431O0OooO0Ooo;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid key count " + i);
        }
        AbstractC5188Oo0OoOo0Oo.oOooOoOooO ooooooooooM10912oOooOoOooO = AbstractC5188Oo0OoOo0Oo.m10912oOooOoOooO();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i4);
            }
            Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(object2);
            }
            ooooooooooM10912oOooOoOooO.m10923O00ooO00oo(object, c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o());
            i2 += i4;
        }
        try {
            Oo0o0Oo0o0.oOOoooOOoo.f12455oOooOoOooO.m11081oOooooOooo(this, ooooooooooM10912oOooOoOooO.m10928oOoOoOoO());
            Oo0o0Oo0o0.oOOoooOOoo.f12456oOooooOooo.m11080oOooOoOooO(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC5217o00OOo00OO.m11076oOOoooOOoo(this, objectOutputStream);
    }

    @Override // com.google.common.collect.OoOoOOoOoO, com.google.common.collect.OoO0OOoO0O
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Oo00oOo00o get(Object obj) {
        Oo00oOo00o oo00oOo00o = (Oo00oOo00o) this.f12452O0OOoO0OOo.get(obj);
        return oo00oOo00o == null ? Oo00oOo00o.m10882O0oooO0ooo() : oo00oOo00o;
    }
}
