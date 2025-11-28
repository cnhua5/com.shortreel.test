package p184o00Oo00O;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import p039O0ooOO0ooO.O000oO000o;
import p039O0ooOO0ooO.O0O0oO0O0o;
import p184o00Oo00O.InterfaceC6180OOoOOOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o00Oɝo00Oඉɝ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC6180OOoOOOoO {

    /* renamed from: o00Oɝo00Oඉɝ.OOoOŽOOoOࣗŽ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Handler f16350oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC6180OOoOOOoO f16351oOooooOooo;

        public oOooOoOooO(Handler handler, InterfaceC6180OOoOOOoO interfaceC6180OOoOOOoO) {
            this.f16350oOooOoOooO = interfaceC6180OOoOOOoO != null ? (Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(handler) : null;
            this.f16351oOooooOooo = interfaceC6180OOoOOOoO;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static /* synthetic */ void m16265O0Oo0O0Oo0(oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o) {
            ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo.f16351oOooooOooo)).m16260O0OOoO0OOo(c4857o0o0o0o0);
            ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo.f16351oOooooOooo)).mo9072oOOoooOOoo(c4857o0o0o0o0, o0O0oO0O0o);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static /* synthetic */ void m16268oOoOoOoO(oOooOoOooO oooooooooo, O000oO000o o000oO000o) {
            oooooooooo.getClass();
            o000oO000o.m784oOoOoOoO();
            ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo.f16351oOooooOooo)).mo9073oOoOoOoO(o000oO000o);
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public void m16271O0o00O0o00(final String str, final long j, final long j2) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0ooŵO0ooॷŵ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16343oOOoooOOoo.f16351oOooooOooo)).onVideoDecoderInitialized(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public void m16272O0o0OO0o0O(final String str) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0oOOŲO0oOOࢲŲ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16333oOOoooOOoo.f16351oOooooOooo)).onVideoDecoderReleased(str);
                    }
                });
            }
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public void m16273O0o0oO0o0o(final O000oO000o o000oO000o) {
            o000oO000o.m784oOoOoOoO();
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0oOoųO0oOoৈų
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC6180OOoOOOoO.oOooOoOooO.m16268oOoOoOoO(this.f16335oOOoooOOoo, o000oO000o);
                    }
                });
            }
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public void m16274O0oO0O0oO0(final int i, final long j) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0o0oůO0o0oͻů
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16328oOOoooOOoo.f16351oOooooOooo)).onDroppedFrames(i, j);
                    }
                });
            }
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
        public void m16275O0oOOO0oOO(final O000oO000o o000oO000o) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0oooŷO0oooـŷ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16339oOOoooOOoo.f16351oOooooOooo)).mo9071O000oO000o(o000oO000o);
                    }
                });
            }
        }

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
        public void m16276O0oOoO0oOo(final C4857o0o0o0o0 c4857o0o0o0o0, final O0O0oO0O0o o0O0oO0O0o) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.OOOoźOOOoօź
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC6180OOoOOOoO.oOooOoOooO.m16265O0Oo0O0Oo0(this.f16346oOOoooOOoo, c4857o0o0o0o0, o0O0oO0O0o);
                    }
                });
            }
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
        public void m16277O0oo0O0oo0(final Object obj) {
            if (this.f16350oOooOoOooO != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f16350oOooOoOooO.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0oO0űO0oO0ƙű
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16331oOOoooOOoo.f16351oOooooOooo)).onRenderedFirstFrame(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
        public void m16278O0oooO0ooo(final Exception exc) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0oo0ŴO0oo0ဉŴ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16337oOOoooOOoo.f16351oOooooOooo)).onVideoCodecError(exc);
                    }
                });
            }
        }

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
        public void m16279O0ooO0oo(final long j, final int i) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.OOo0ŻOOo0૭Ż
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16349oOOoooOOoo.f16351oOooooOooo)).onVideoFrameProcessingOffset(j, i);
                    }
                });
            }
        }

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
        public void m16280OOOoOOOo(final Oo0OOOo0OO oo0OOOo0OO) {
            Handler handler = this.f16350oOooOoOooO;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o00Oɝo00Oඉɝ.O0o0OŮO0o0OࢎŮ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC6180OOoOOOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f16325oOOoooOOoo.f16351oOooooOooo)).onVideoSizeChanged(oo0OOOo0OO);
                    }
                });
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    void mo9071O000oO000o(O000oO000o o000oO000o);

    /* renamed from: oOOooşoOOooವş */
    void mo9072oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o);

    /* renamed from: oOoOŞoOoO๓Ş */
    void mo9073oOoOoOoO(O000oO000o o000oO000o);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoFrameProcessingOffset(long j, int i);

    void onVideoSizeChanged(Oo0OOOo0OO oo0OOOo0OO);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    default void m16260O0OOoO0OOo(C4857o0o0o0o0 c4857o0o0o0o0) {
    }
}
