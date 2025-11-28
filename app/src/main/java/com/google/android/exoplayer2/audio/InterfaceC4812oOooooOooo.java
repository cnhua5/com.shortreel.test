package com.google.android.exoplayer2.audio;

import android.os.Handler;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo;
import p039O0ooOO0ooO.O000oO000o;
import p039O0ooOO0ooO.O0O0oO0O0o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.audio.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4812oOooooOooo {

    /* renamed from: com.google.android.exoplayer2.audio.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Handler f10330oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC4812oOooooOooo f10331oOooooOooo;

        public oOooOoOooO(Handler handler, InterfaceC4812oOooooOooo interfaceC4812oOooooOooo) {
            this.f10330oOooOoOooO = interfaceC4812oOooooOooo != null ? (Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(handler) : null;
            this.f10331oOooooOooo = interfaceC4812oOooooOooo;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static /* synthetic */ void m8550O0Oo0O0Oo0(oOooOoOooO oooooooooo, O000oO000o o000oO000o) {
            oooooooooo.getClass();
            o000oO000o.m784oOoOoOoO();
            ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo.f10331oOooooOooo)).mo8545oOooooOooo(o000oO000o);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static /* synthetic */ void m8552oOOoooOOoo(oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o) {
            ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo.f10331oOooooOooo)).m8543O0OooO0Ooo(c4857o0o0o0o0);
            ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo.f10331oOooooOooo)).mo8544oOooOoOooO(c4857o0o0o0o0, o0O0oO0O0o);
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public void m8556O0o00O0o00(final Exception exc) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0o00ŬO0o00̹Ŭ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1205oOOoooOOoo.f10331oOooooOooo)).onAudioCodecError(exc);
                    }
                });
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public void m8557O0o0OO0o0O(final Exception exc) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0oOoųO0oOoৈų
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1216oOOoooOOoo.f10331oOooooOooo)).onAudioSinkError(exc);
                    }
                });
            }
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public void m8558O0o0oO0o0o(final String str, final long j, final long j2) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0OooūO0Oooېū
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1203oOOoooOOoo.f10331oOooooOooo)).onAudioDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public void m8559O0oO0O0oO0(final String str) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0O0oŦO0O0oࢼŦ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1193oOOoooOOoo.f10331oOooooOooo)).onAudioDecoderReleased(str);
                    }
                });
            }
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
        public void m8560O0oOOO0oOO(final O000oO000o o000oO000o) {
            o000oO000o.m784oOoOoOoO();
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0oO0űO0oO0ƙű
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4812oOooooOooo.oOooOoOooO.m8550O0Oo0O0Oo0(this.f1211oOOoooOOoo, o000oO000o);
                    }
                });
            }
        }

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
        public void m8561O0oOoO0oOo(final O000oO000o o000oO000o) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0o0oůO0o0oͻů
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1209oOOoooOOoo.f10331oOooooOooo)).mo8542O00ooO00oo(o000oO000o);
                    }
                });
            }
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
        public void m8562O0oo0O0oo0(final C4857o0o0o0o0 c4857o0o0o0o0, final O0O0oO0O0o o0O0oO0O0o) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0oOOŲO0oOOࢲŲ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4812oOooooOooo.oOooOoOooO.m8552oOOoooOOoo(this.f1214oOOoooOOoo, c4857o0o0o0o0, o0O0oO0O0o);
                    }
                });
            }
        }

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
        public void m8563O0oooO0ooo(final boolean z) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0Oo0ũO0Oo0ಒũ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1199oOOoooOOoo.f10331oOooooOooo)).onSkipSilenceEnabledChanged(z);
                    }
                });
            }
        }

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
        public void m8564O0ooO0oo(final long j) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0o0OŮO0o0OࢎŮ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1207oOOoooOOoo.f10331oOooooOooo)).onAudioPositionAdvancing(j);
                    }
                });
            }
        }

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
        public void m8565OOOoOOOo(final int i, final long j, final long j2) {
            Handler handler = this.f10330oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: O0oȥO0oࡐȥ.O0OOoŨO0OOoચŨ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4812oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1197oOOoooOOoo.f10331oOooooOooo)).onAudioUnderrun(i, j, j2);
                    }
                });
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    void mo8542O00ooO00oo(O000oO000o o000oO000o);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    default void m8543O0OooO0Ooo(C4857o0o0o0o0 c4857o0o0o0o0) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void mo8544oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void mo8545oOooooOooo(O000oO000o o000oO000o);

    void onAudioCodecError(Exception exc);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i, long j, long j2);

    void onSkipSilenceEnabledChanged(boolean z);
}
