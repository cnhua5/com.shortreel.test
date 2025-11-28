package p075OOOoOOOo;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: OOOoɁOOOoćɁ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1094oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ByteArrayOutputStream f2132oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final DataOutputStream f2133oOooooOooo;

    public C1094oOooooOooo() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f2132oOooOoOooO = byteArrayOutputStream;
        this.f2133oOooooOooo = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m1572oOooooOooo(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] m1573oOooOoOooO(EventMessage eventMessage) throws IOException {
        this.f2132oOooOoOooO.reset();
        try {
            m1572oOooooOooo(this.f2133oOooooOooo, eventMessage.f10584oOOoooOOoo);
            String str = eventMessage.f10579O000oO000o;
            if (str == null) {
                str = "";
            }
            m1572oOooooOooo(this.f2133oOooooOooo, str);
            this.f2133oOooooOooo.writeLong(eventMessage.f10580O00ooO00oo);
            this.f2133oOooooOooo.writeLong(eventMessage.f10581O0O0oO0O0o);
            this.f2133oOooooOooo.write(eventMessage.f10582O0OOoO0OOo);
            this.f2133oOooooOooo.flush();
            return this.f2132oOooOoOooO.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
