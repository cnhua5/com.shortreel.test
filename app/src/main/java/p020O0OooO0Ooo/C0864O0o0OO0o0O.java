package p020O0OooO0Ooo;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p033O0oOoO0oOo.C0951O0OooO0Ooo;

/* renamed from: O0OooūO0Oooېū.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes3.dex */
public class C0864O0o0OO0o0O implements InterfaceC0865O0o0oO0o0o, InterfaceC0863O0OooO0Ooo {

    /* renamed from: O00ooťO00ooӂť */
    public final C0951O0OooO0Ooo f176O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final String f177oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę */
    public final Path f179oOooOoOooO = new Path();

    /* renamed from: oOoooĚoOoooюĚ */
    public final Path f180oOooooOooo = new Path();

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Path f178oOoOoOoO = new Path();

    /* renamed from: O000oŠO000o͗Š */
    public final List f175O000oO000o = new ArrayList();

    /* renamed from: O0OooūO0Oooېū.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f181oOooOoOooO;

        static {
            int[] iArr = new int[C0951O0OooO0Ooo.oOooOoOooO.values().length];
            f181oOooOoOooO = iArr;
            try {
                iArr[C0951O0OooO0Ooo.oOooOoOooO.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f181oOooOoOooO[C0951O0OooO0Ooo.oOooOoOooO.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f181oOooOoOooO[C0951O0OooO0Ooo.oOooOoOooO.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f181oOooOoOooO[C0951O0OooO0Ooo.oOooOoOooO.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f181oOooOoOooO[C0951O0OooO0Ooo.oOooOoOooO.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C0864O0o0OO0o0O(C0951O0OooO0Ooo c0951O0OooO0Ooo) {
        this.f177oOOoooOOoo = c0951O0OooO0Ooo.m607oOoOoOoO();
        this.f176O00ooO00oo = c0951O0OooO0Ooo;
    }

    @Override // p020O0OooO0Ooo.InterfaceC0863O0OooO0Ooo
    /* renamed from: O00ooťO00ooӂť */
    public void mo149O00ooO00oo(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC0871oOoOoOoO interfaceC0871oOoOoOoO = (InterfaceC0871oOoOoOoO) listIterator.previous();
            if (interfaceC0871oOoOoOoO instanceof InterfaceC0865O0o0oO0o0o) {
                this.f175O000oO000o.add((InterfaceC0865O0o0oO0o0o) interfaceC0871oOoOoOoO);
                listIterator.remove();
            }
        }
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo138O0OOoO0OOo(List list, List list2) {
        for (int i = 0; i < this.f175O000oO000o.size(); i++) {
            ((InterfaceC0865O0o0oO0o0o) this.f175O000oO000o.get(i)).mo138O0OOoO0OOo(list, list2);
        }
    }

    @Override // p020O0OooO0Ooo.InterfaceC0865O0o0oO0o0o
    public Path getPath() {
        this.f178oOoOoOoO.reset();
        if (this.f176O00ooO00oo.m606oOOoooOOoo()) {
            return this.f178oOoOoOoO;
        }
        int i = oOooOoOooO.f181oOooOoOooO[this.f176O00ooO00oo.m608oOooooOooo().ordinal()];
        if (i == 1) {
            m151oOooOoOooO();
        } else if (i == 2) {
            m150oOoOoOoO(Path.Op.UNION);
        } else if (i == 3) {
            m150oOoOoOoO(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            m150oOoOoOoO(Path.Op.INTERSECT);
        } else if (i == 5) {
            m150oOoOoOoO(Path.Op.XOR);
        }
        return this.f178oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m150oOoOoOoO(Path.Op op) {
        this.f180oOooooOooo.reset();
        this.f179oOooOoOooO.reset();
        for (int size = this.f175O000oO000o.size() - 1; size >= 1; size--) {
            InterfaceC0865O0o0oO0o0o interfaceC0865O0o0oO0o0o = (InterfaceC0865O0o0oO0o0o) this.f175O000oO000o.get(size);
            if (interfaceC0865O0o0oO0o0o instanceof oOOoooOOoo) {
                oOOoooOOoo oooooooooo = (oOOoooOOoo) interfaceC0865O0o0oO0o0o;
                List listM172O0o0OO0o0O = oooooooooo.m172O0o0OO0o0O();
                for (int size2 = listM172O0o0OO0o0O.size() - 1; size2 >= 0; size2--) {
                    Path path = ((InterfaceC0865O0o0oO0o0o) listM172O0o0OO0o0O.get(size2)).getPath();
                    path.transform(oooooooooo.m173O0o0oO0o0o());
                    this.f180oOooooOooo.addPath(path);
                }
            } else {
                this.f180oOooooOooo.addPath(interfaceC0865O0o0oO0o0o.getPath());
            }
        }
        InterfaceC0865O0o0oO0o0o interfaceC0865O0o0oO0o0o2 = (InterfaceC0865O0o0oO0o0o) this.f175O000oO000o.get(0);
        if (interfaceC0865O0o0oO0o0o2 instanceof oOOoooOOoo) {
            oOOoooOOoo oooooooooo2 = (oOOoooOOoo) interfaceC0865O0o0oO0o0o2;
            List listM172O0o0OO0o0O2 = oooooooooo2.m172O0o0OO0o0O();
            for (int i = 0; i < listM172O0o0OO0o0O2.size(); i++) {
                Path path2 = ((InterfaceC0865O0o0oO0o0o) listM172O0o0OO0o0O2.get(i)).getPath();
                path2.transform(oooooooooo2.m173O0o0oO0o0o());
                this.f179oOooOoOooO.addPath(path2);
            }
        } else {
            this.f179oOooOoOooO.set(interfaceC0865O0o0oO0o0o2.getPath());
        }
        this.f178oOoOoOoO.op(this.f179oOooOoOooO, this.f180oOooooOooo, op);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m151oOooOoOooO() {
        for (int i = 0; i < this.f175O000oO000o.size(); i++) {
            this.f178oOoOoOoO.addPath(((InterfaceC0865O0o0oO0o0o) this.f175O000oO000o.get(i)).getPath());
        }
    }
}
