package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.audio.AbstractC1947oOooOoOooO;
import com.google.android.exoplayer2.audio.C4810oOooOoOooO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f9927O00ooO00oo;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AudioFocusRequest f9929O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f9930O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C4810oOooOoOooO f9931oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public InterfaceC4775oOooooOooo f9932oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AudioManager f9933oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f9934oOooooOooo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f9928O0O0oO0O0o = 1.0f;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f9926O000oO000o = 0;

    /* renamed from: com.google.android.exoplayer2.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Handler f9935oOooOoOooO;

        public oOooOoOooO(Handler handler) {
            this.f9935oOooOoOooO = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f9935oOooOoOooO.post(new Runnable() { // from class: com.google.android.exoplayer2.O000oŠO000o͗Š
                @Override // java.lang.Runnable
                public final void run() {
                    O00ooO00oo.this.m8257O0OOoO0OOo(i);
                }
            });
        }
    }

    /* renamed from: com.google.android.exoplayer2.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4775oOooooOooo {
        void executePlayerCommand(int i);

        void setVolumeMultiplier(float f);
    }

    public O00ooO00oo(Context context, Handler handler, InterfaceC4775oOooooOooo interfaceC4775oOooooOooo) {
        this.f9933oOooOoOooO = (AudioManager) AbstractC6466oOooOoOooO.m17693O000oO000o((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f9932oOoOoOoO = interfaceC4775oOooooOooo;
        this.f9934oOooooOooo = new oOooOoOooO(handler);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m8253O000oO000o(C4810oOooOoOooO c4810oOooOoOooO) {
        if (c4810oOooOoOooO == null) {
            return 0;
        }
        switch (c4810oOooOoOooO.f10319O00ooO00oo) {
            case 0:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (c4810oOooOoOooO.f10323oOOoooOOoo == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AudioFocusManager", "Unidentified audio usage: " + c4810oOooOoOooO.f10319O00ooO00oo);
                return 0;
            case 16:
                return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 19 ? 4 : 2;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m8255O00ooO00oo(int i) {
        InterfaceC4775oOooooOooo interfaceC4775oOooooOooo = this.f9932oOoOoOoO;
        if (interfaceC4775oOooooOooo != null) {
            interfaceC4775oOooooOooo.executePlayerCommand(i);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float m8256O0O0oO0O0o() {
        return this.f9928O0O0oO0O0o;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m8257O0OOoO0OOo(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !m8266O0oo0O0oo0()) {
                m8263O0oO0O0oO0(3);
                return;
            } else {
                m8255O00ooO00oo(0);
                m8263O0oO0O0oO0(2);
                return;
            }
        }
        if (i == -1) {
            m8255O00ooO00oo(-1);
            m8269oOooooOooo();
        } else if (i == 1) {
            m8263O0oO0O0oO0(1);
            m8255O00ooO00oo(1);
        } else {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AudioFocusManager", "Unknown focus change type: " + i);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m8258O0Oo0O0Oo0() {
        this.f9932oOoOoOoO = null;
        m8269oOooooOooo();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m8259O0OooO0Ooo() {
        if (this.f9926O000oO000o == 1) {
            return 1;
        }
        if ((AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 ? m8261O0o0OO0o0O() : m8260O0o00O0o00()) == 1) {
            m8263O0oO0O0oO0(1);
            return 1;
        }
        m8263O0oO0O0oO0(0);
        return -1;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final int m8260O0o00O0o00() {
        return this.f9933oOooOoOooO.requestAudioFocus(this.f9934oOooooOooo, AbstractC6462OooOoOooOo.m17631o00ooo00oo(((C4810oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9931oOOoooOOoo)).f10319O00ooO00oo), this.f9927O00ooO00oo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final int m8261O0o0OO0o0O() {
        AudioFocusRequest.Builder builderM9494oOooOoOooO;
        AudioFocusRequest audioFocusRequest = this.f9929O0OOoO0OOo;
        if (audioFocusRequest == null || this.f9930O0Oo0O0Oo0) {
            if (audioFocusRequest == null) {
                AbstractC4886oOOoooOOoo.m9452oOooOoOooO();
                builderM9494oOooOoOooO = AbstractC1947oOooOoOooO.m5065oOooOoOooO(this.f9927O00ooO00oo);
            } else {
                AbstractC4886oOOoooOOoo.m9452oOooOoOooO();
                builderM9494oOooOoOooO = AbstractC4893oOoOoOoO.m9494oOooOoOooO(this.f9929O0OOoO0OOo);
            }
            this.f9929O0OOoO0OOo = builderM9494oOooOoOooO.setAudioAttributes(((C4810oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f9931oOOoooOOoo)).m8533oOooooOooo().f10329oOooOoOooO).setWillPauseWhenDucked(m8266O0oo0O0oo0()).setOnAudioFocusChangeListener(this.f9934oOooooOooo).build();
            this.f9930O0Oo0O0Oo0 = false;
        }
        return this.f9933oOooOoOooO.requestAudioFocus(this.f9929O0OOoO0OOo);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m8262O0o0oO0o0o(C4810oOooOoOooO c4810oOooOoOooO) {
        if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f9931oOOoooOOoo, c4810oOooOoOooO)) {
            return;
        }
        this.f9931oOOoooOOoo = c4810oOooOoOooO;
        int iM8253O000oO000o = m8253O000oO000o(c4810oOooOoOooO);
        this.f9927O00ooO00oo = iM8253O000oO000o;
        boolean z = true;
        if (iM8253O000oO000o != 1 && iM8253O000oO000o != 0) {
            z = false;
        }
        AbstractC6466oOooOoOooO.m17702oOooooOooo(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m8263O0oO0O0oO0(int i) {
        if (this.f9926O000oO000o == i) {
            return;
        }
        this.f9926O000oO000o = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.f9928O0O0oO0O0o == f) {
            return;
        }
        this.f9928O0O0oO0O0o = f;
        InterfaceC4775oOooooOooo interfaceC4775oOooooOooo = this.f9932oOoOoOoO;
        if (interfaceC4775oOooooOooo != null) {
            interfaceC4775oOooooOooo.setVolumeMultiplier(f);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean m8264O0oOOO0oOO(int i) {
        return i == 1 || this.f9927O00ooO00oo != 1;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int m8265O0oOoO0oOo(boolean z, int i) {
        if (m8264O0oOOO0oOO(i)) {
            m8269oOooooOooo();
            return z ? 1 : -1;
        }
        if (z) {
            return m8259O0OooO0Ooo();
        }
        return -1;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m8266O0oo0O0oo0() {
        C4810oOooOoOooO c4810oOooOoOooO = this.f9931oOOoooOOoo;
        return c4810oOooOoOooO != null && c4810oOooOoOooO.f10323oOOoooOOoo == 1;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m8267oOoOoOoO() {
        AudioFocusRequest audioFocusRequest = this.f9929O0OOoO0OOo;
        if (audioFocusRequest != null) {
            this.f9933oOooOoOooO.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m8268oOooOoOooO() {
        this.f9933oOooOoOooO.abandonAudioFocus(this.f9934oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m8269oOooooOooo() {
        if (this.f9926O000oO000o == 0) {
            return;
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26) {
            m8267oOoOoOoO();
        } else {
            m8268oOooOoOooO();
        }
        m8263O0oO0O0oO0(0);
    }
}
