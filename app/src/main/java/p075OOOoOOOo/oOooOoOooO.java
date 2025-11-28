package p075OOOoOOOo;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p071OOOOOOOO.O000oO000o;
import p071OOOOOOOO.oOoOoOoO;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOOoɁOOOoćɁ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O000oO000o {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public EventMessage m1571oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return new EventMessage((String) AbstractC6466oOooOoOooO.m17693O000oO000o(c6454Oo0oOOo0oO.m17511OoO0OoO0()), (String) AbstractC6466oOooOoOooO.m17693O000oO000o(c6454Oo0oOOo0oO.m17511OoO0OoO0()), c6454Oo0oOOo0oO.m17508Oo0oOOo0oO(), c6454Oo0oOOo0oO.m17508Oo0oOOo0oO(), Arrays.copyOfRange(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo(), c6454Oo0oOOo0oO.m17488O0O0oO0O0o()));
    }

    @Override // p071OOOOOOOO.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public Metadata mo1513oOooooOooo(oOoOoOoO oooooooo, ByteBuffer byteBuffer) {
        return new Metadata(m1571oOoOoOoO(new C6454Oo0oOOo0oO(byteBuffer.array(), byteBuffer.limit())));
    }
}
