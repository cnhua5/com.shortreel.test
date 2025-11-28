package p159OooOOooO;

import java.util.List;

/* renamed from: OooOΙOooŌΙ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class oOooOoOooO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static p098Oo00OOo00O.oOooOoOooO m4007oOooOoOooO(List list, int i) {
        p098Oo00OOo00O.oOooOoOooO oooooooooo;
        if (i >= 0 && i <= list.size() - 1) {
            return (p098Oo00OOo00O.oOooOoOooO) list.get(i);
        }
        p098Oo00OOo00O.oOooOoOooO oooooooooo2 = new p098Oo00OOo00O.oOooOoOooO();
        if (i < 0) {
            oooooooooo = (p098Oo00OOo00O.oOooOoOooO) list.get(0);
        } else {
            i = (i - list.size()) + 1;
            oooooooooo = (p098Oo00OOo00O.oOooOoOooO) list.get(list.size() - 1);
        }
        oooooooooo2.f2709oOooOoOooO = oooooooooo.f2709oOooOoOooO + (oooooooooo.m2135oOooooOooo() * i);
        oooooooooo2.f2710oOooooOooo = oooooooooo.f2710oOooooOooo;
        oooooooooo2.f2708oOoOoOoO = oooooooooo.f2708oOoOoOoO + (oooooooooo.m2135oOooooOooo() * i);
        oooooooooo2.f2707oOOoooOOoo = oooooooooo.f2707oOOoooOOoo;
        oooooooooo2.f2703O000oO000o = oooooooooo.f2703O000oO000o + (oooooooooo.m2135oOooooOooo() * i);
        oooooooooo2.f2704O00ooO00oo = oooooooooo.f2704O00ooO00oo;
        oooooooooo2.f2705O0O0oO0O0o = oooooooooo.f2705O0O0oO0O0o + (i * oooooooooo.m2135oOooooOooo());
        oooooooooo2.f2706O0OOoO0OOo = oooooooooo.f2706O0OOoO0OOo;
        return oooooooooo2;
    }
}
