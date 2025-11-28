package p186o00o0o00o0;

import com.bytedance.bdtracker.oOOoooOOoo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: o00o0Ʃo00o0శƩ.ooO00ǒooO00Οǒ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6306ooO00ooO00 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final LinkedList f16855oOooOoOooO = new LinkedList();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final LinkedList f16856oOooooOooo = new LinkedList();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16638oOoOoOoO(String[] strArr) {
        synchronized (this.f16856oOooooOooo) {
            try {
                if (this.f16856oOooooOooo.size() > 300) {
                    this.f16856oOooooOooo.poll();
                }
                this.f16856oOooooOooo.addAll(Arrays.asList(strArr));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m16639oOooOoOooO(ArrayList arrayList, C6210OOo0OOo0 c6210OOo0OOo0, oOOoooOOoo oooooooooo) {
        int size;
        synchronized (this.f16855oOooOoOooO) {
            try {
                size = this.f16855oOooOoOooO.size();
                Iterator it = this.f16855oOooOoOooO.iterator();
                while (it.hasNext()) {
                    OO0OOO0O oo0ooo0o = (OO0OOO0O) it.next();
                    oooooooooo.m6939oOOoooOOoo(c6210OOo0OOo0, oo0ooo0o, arrayList);
                    arrayList.add(oo0ooo0o);
                }
                this.f16855oOooOoOooO.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return size;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16640oOooooOooo(OO0OOO0O oo0ooo0o) {
        synchronized (this.f16855oOooOoOooO) {
            try {
                if (this.f16855oOooOoOooO.size() > 300) {
                    this.f16855oOooOoOooO.poll();
                }
                this.f16855oOooOoOooO.add(oo0ooo0o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
