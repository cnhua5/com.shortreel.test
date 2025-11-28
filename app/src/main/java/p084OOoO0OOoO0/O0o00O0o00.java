package p084OOoO0OOoO0;

import androidx.media3.extractor.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import p101Oo00Oo00.C1149oOooOoOooO;
import p133OoOOOoOO.C1266oOooOoOooO;
import p133OoOOOoOO.oOoOoOoO;
import p165OoooOooo.C1448oOooOoOooO;
import p165OoooOooo.O0OOoO0OOo;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface O0o00O0o00 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final O0o00O0o00 f2258oOooOoOooO = new oOooOoOooO();

    /* renamed from: OOoO0ɊOOoO0ͼɊ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements O0o00O0o00 {
        @Override // p084OOoO0OOoO0.O0o00O0o00
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo1759oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
            String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // p084OOoO0OOoO0.O0o00O0o00
        /* renamed from: oOoooĚoOoooюĚ */
        public InterfaceC1109O0OooO0Ooo mo1760oOooooOooo(C4857o0o0o0o0 c4857o0o0o0o0) {
            String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new p141OoOoOoOo.oOooOoOooO(c4857o0o0o0o0.f10922O0oo0O0oo0);
                    case "application/pgs":
                        return new p155OooOOooO.oOooOoOooO();
                    case "application/x-mp4-vtt":
                        return new C1448oOooOoOooO();
                    case "text/vtt":
                        return new O0OOoO0OOo();
                    case "application/x-quicktime-tx3g":
                        return new p195o0O0o0O0.oOooOoOooO(c4857o0o0o0o0.f10922O0oo0O0oo0);
                    case "text/x-ssa":
                        return new C1149oOooOoOooO(c4857o0o0o0o0.f10922O0oo0O0oo0);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C1266oOooOoOooO(str, c4857o0o0o0o0.f10937OoOoOOoOoO, Cea608Decoder.MIN_DATA_CHANNEL_TIMEOUT_MS);
                    case "text/x-exoplayer-cues":
                        return new O0O0oO0O0o();
                    case "application/cea-708":
                        return new oOoOoOoO(c4857o0o0o0o0.f10937OoOoOOoOoO, c4857o0o0o0o0.f10922O0oo0O0oo0);
                    case "application/x-subrip":
                        return new p183o00Oo00O.oOooOoOooO();
                    case "application/ttml+xml":
                        return new p188o00oo00o.oOoOoOoO();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    boolean mo1759oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    InterfaceC1109O0OooO0Ooo mo1760oOooooOooo(C4857o0o0o0o0 c4857o0o0o0o0);
}
