package p165OoooOooo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoooɖOoooෞɖ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 implements O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long[] f4751O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long[] f4752O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f4753oOOoooOOoo;

    public O0o00O0o00(List list) {
        this.f4753oOOoooOOoo = Collections.unmodifiableList(new ArrayList(list));
        this.f4751O000oO000o = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            O000oO000o o000oO000o = (O000oO000o) list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f4751O000oO000o;
            jArr[i2] = o000oO000o.f4723oOooooOooo;
            jArr[i2 + 1] = o000oO000o.f4721oOoOoOoO;
        }
        long[] jArr2 = this.f4751O000oO000o;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f4752O00ooO00oo = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f4753oOOoooOOoo.size(); i++) {
            long[] jArr = this.f4751O000oO000o;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                O000oO000o o000oO000o = (O000oO000o) this.f4753oOOoooOOoo.get(i);
                C1116oOooooOooo c1116oOooooOooo = o000oO000o.f4722oOooOoOooO;
                if (c1116oOooooOooo.f2312O0OOoO0OOo == -3.4028235E38f) {
                    arrayList2.add(o000oO000o);
                } else {
                    arrayList.add(c1116oOooooOooo);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: OoooɖOoooෞɖ.O0OooūO0Oooېū
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((O000oO000o) obj).f4723oOooooOooo, ((O000oO000o) obj2).f4723oOooooOooo);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((O000oO000o) arrayList2.get(i3)).f4722oOooOoOooO.m1786oOooooOooo().m1790O0OOoO0OOo((-1) - i3, 1).m1804oOooOoOooO());
        }
        return arrayList;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public long getEventTime(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i < this.f4752O00ooO00oo.length);
        return this.f4752O00ooO00oo[i];
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getEventTimeCount() {
        return this.f4752O00ooO00oo.length;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getNextEventTimeIndex(long j) {
        int iM17584O000oO000o = AbstractC6462OooOoOooOo.m17584O000oO000o(this.f4752O00ooO00oo, j, false, false);
        if (iM17584O000oO000o < this.f4752O00ooO00oo.length) {
            return iM17584O000oO000o;
        }
        return -1;
    }
}
