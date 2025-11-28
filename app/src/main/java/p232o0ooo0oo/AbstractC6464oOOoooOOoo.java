package p232o0ooo0oo;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: o0ooɜo0ooșɜ.oOOooşoOOooವş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6464oOOoooOOoo {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static SparseArray m17684O000oO000o(SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), ((InterfaceC4777O0OooO0Ooo) sparseArray.valueAt(i)).toBundle());
        }
        return sparseArray2;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ArrayList m17685oOOoooOOoo(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC4777O0OooO0Ooo) it.next()).toBundle());
        }
        return arrayList;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SparseArray m17686oOoOoOoO(InterfaceC4777O0OooO0Ooo.oOooOoOooO oooooooooo, SparseArray sparseArray) {
        SparseArray sparseArray2 = new SparseArray(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), oooooooooo.fromBundle((Bundle) sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m17687oOooOoOooO(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(AbstractC6464oOOoooOOoo.class.getClassLoader()));
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Oo00oOo00o m17688oOooooOooo(InterfaceC4777O0OooO0Ooo.oOooOoOooO oooooooooo, List list) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        for (int i = 0; i < list.size(); i++) {
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(oooooooooo.fromBundle((Bundle) AbstractC6466oOooOoOooO.m17693O000oO000o((Bundle) list.get(i))));
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }
}
