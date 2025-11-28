package p027O0o0O0o0;

import android.os.Looper;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.util.List;
import p039O0ooOO0ooO.O000oO000o;
import p039O0ooOO0ooO.O0O0oO0O0o;
import p211o0Ooo0Oo.oOOoooOOoo;

/* renamed from: O0o0ȢO0o0ၭȢ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC0936oOooOoOooO extends InterfaceC4909oo0Ooo0O.oOOoooOOoo, InterfaceC4937O0OooO0Ooo, oOOoooOOoo.oOooOoOooO, InterfaceC4823oOooooOooo {
    /* renamed from: O000oŠO000o͗Š */
    void mo349O000oO000o(O000oO000o o000oO000o);

    /* renamed from: O00ooťO00ooӂť */
    void mo350O00ooO00oo(O000oO000o o000oO000o);

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    void mo351O0O0oO0O0o(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, Looper looper);

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    void mo360O0oo0O0oo0(InterfaceC0937oOooooOooo interfaceC0937oOooooOooo);

    /* renamed from: O0oooŷO0oooـŷ */
    void mo361O0oooO0ooo(List list, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo);

    /* renamed from: oOOooşoOOooವş */
    void mo375oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o);

    /* renamed from: oOoOŞoOoO๓Ş */
    void mo376oOoOoOoO(O000oO000o o000oO000o);

    /* renamed from: oOooOęoOooOၑę */
    void mo377oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo378oOooooOooo(O000oO000o o000oO000o);

    void onAudioCodecError(Exception exc);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i, long j, long j2);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoFrameProcessingOffset(long j, int i);

    void release();
}
