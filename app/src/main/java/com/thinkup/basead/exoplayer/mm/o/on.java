package com.thinkup.basead.exoplayer.mm.o;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mm.o.o;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.TreeSet;

/* loaded from: classes7.dex */
final class on {
    private static final int n = 2;
    private static final int o0 = Integer.MAX_VALUE;
    public final String m;
    public final int o;
    private boolean on;
    private n0 om = n0.m;
    private final TreeSet<nm> oo = new TreeSet<>();

    public on(int i, String str) {
        this.o = i;
        this.m = str;
    }

    public static on o(int i, DataInputStream dataInputStream) throws IOException {
        on onVar = new on(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i >= 2) {
            onVar.om = n0.o(dataInputStream);
            return onVar;
        }
        long j = dataInputStream.readLong();
        mn mnVar = new mn();
        mm.o(mnVar, j);
        onVar.o(mnVar);
        return onVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && on.class == obj.getClass()) {
            on onVar = (on) obj;
            if (this.o == onVar.o && this.m.equals(onVar.m) && this.oo.equals(onVar.oo) && this.om.equals(onVar.om)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (o(Integer.MAX_VALUE) * 31) + this.oo.hashCode();
    }

    public final boolean m() {
        return this.on;
    }

    public final TreeSet<nm> n() {
        return this.oo;
    }

    public final boolean o0() {
        return this.oo.isEmpty();
    }

    public final nm m(nm nmVar) throws o.C0469o {
        com.thinkup.basead.exoplayer.mn.o.m(this.oo.remove(nmVar));
        nm nmVarO = nmVar.o(this.o);
        if (nmVar.oo.renameTo(nmVarO.oo)) {
            this.oo.add(nmVarO);
            return nmVarO;
        }
        throw new o.C0469o("Renaming of " + nmVar.oo + " to " + nmVarO.oo + " failed.");
    }

    public final void o(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.o);
        dataOutputStream.writeUTF(this.m);
        this.om.o(dataOutputStream);
    }

    public final mo o() {
        return this.om;
    }

    public final boolean o(mn mnVar) {
        n0 n0Var = this.om;
        n0 n0VarO = n0Var.o(mnVar);
        this.om = n0VarO;
        return !n0VarO.equals(n0Var);
    }

    public final void o(boolean z) {
        this.on = z;
    }

    public final void o(nm nmVar) {
        this.oo.add(nmVar);
    }

    public final nm o(long j) {
        nm nmVarO = nm.o(this.m, j);
        nm nmVarFloor = this.oo.floor(nmVarO);
        if (nmVarFloor != null && nmVarFloor.m + nmVarFloor.n > j) {
            return nmVarFloor;
        }
        nm nmVarCeiling = this.oo.ceiling(nmVarO);
        if (nmVarCeiling == null) {
            return nm.m(this.m, j);
        }
        return nm.o(this.m, j, nmVarCeiling.m - j);
    }

    public final long o(long j, long j2) {
        nm nmVarO = o(j);
        if (nmVarO.m()) {
            return -Math.min(nmVarO.o() ? Long.MAX_VALUE : nmVarO.n, j2);
        }
        long j3 = j + j2;
        long jMax = nmVarO.m + nmVarO.n;
        if (jMax < j3) {
            for (nm nmVar : this.oo.tailSet(nmVarO, false)) {
                long j4 = nmVar.m;
                if (j4 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j4 + nmVar.n);
                if (jMax >= j3) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public final boolean o(oo ooVar) {
        if (!this.oo.remove(ooVar)) {
            return false;
        }
        ooVar.oo.delete();
        return true;
    }

    public final int o(int i) {
        int i2;
        int iHashCode;
        int iHashCode2 = (this.o * 31) + this.m.hashCode();
        if (i < 2) {
            long jO = mm.o(this.om);
            i2 = iHashCode2 * 31;
            iHashCode = (int) (jO ^ (jO >>> 32));
        } else {
            i2 = iHashCode2 * 31;
            iHashCode = this.om.hashCode();
        }
        return i2 + iHashCode;
    }
}
