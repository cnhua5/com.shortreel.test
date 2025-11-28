package p071OOOOOOOO;

import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOOOȿOOOOդȿ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o implements InterfaceC1087oOooOoOooO {
    @Override // p071OOOOOOOO.InterfaceC1087oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Metadata mo1526oOooOoOooO(oOoOoOoO oooooooo) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo.f10333O00ooO00oo);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (oooooooo.m812O00ooO00oo()) {
            return null;
        }
        return mo1513oOooooOooo(oooooooo, byteBuffer);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract Metadata mo1513oOooooOooo(oOoOoOoO oooooooo, ByteBuffer byteBuffer);
}
