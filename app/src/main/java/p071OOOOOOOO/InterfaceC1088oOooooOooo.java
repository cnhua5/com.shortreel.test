package p071OOOOOOOO;

import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import p076OOOoOOOo.C1095oOooooOooo;

/* renamed from: OOOOȿOOOOդȿ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC1088oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final InterfaceC1088oOooooOooo f2087oOooOoOooO = new oOooOoOooO();

    /* renamed from: OOOOȿOOOOդȿ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1088oOooooOooo {
        @Override // p071OOOOOOOO.InterfaceC1088oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo1527oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
            String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || MimeTypes.APPLICATION_AIT.equals(str);
        }

        @Override // p071OOOOOOOO.InterfaceC1088oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public InterfaceC1087oOooOoOooO mo1528oOooooOooo(C4857o0o0o0o0 c4857o0o0o0o0) {
            String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new p068OOOOOOOOOO.oOooOoOooO();
                    case "application/x-icy":
                        return new p082OOo0OOo0.oOooOoOooO();
                    case "application/id3":
                        return new C1095oOooooOooo();
                    case "application/x-emsg":
                        return new p075OOOoOOOo.oOooOoOooO();
                    case "application/x-scte35":
                        return new p093OOooOOoo.oOooOoOooO();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    boolean mo1527oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    InterfaceC1087oOooOoOooO mo1528oOooooOooo(C4857o0o0o0o0 c4857o0o0o0o0);
}
