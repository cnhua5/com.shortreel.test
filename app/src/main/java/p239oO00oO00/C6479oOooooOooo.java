package p239oO00oO00;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.O0OOoO0OOo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: oO00ɟoO00ගɟ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6479oOooooOooo extends O0OOoO0OOo {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final DecoderInputBuffer f17840O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public long f17841O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f17842O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public InterfaceC6478oOooOoOooO f17843OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public long f17844OOo0OOo0;

    public C6479oOooooOooo() {
        super(6);
        this.f17840O0oo0O0oo0 = new DecoderInputBuffer(1);
        this.f17842O0ooO0oo = new C6454Oo0oOOo0oO();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo1767O0oO0O0oO0() {
        m17822Oo0OoOo0Oo();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOoųO0oOoৈų */
    public void mo1768O0oOoO0oOo(long j, boolean z) {
        this.f17844OOo0OOo0 = Long.MIN_VALUE;
        m17822Oo0OoOo0Oo();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: OOOoźOOOoօź */
    public void mo1769OOOoOOOo(C4857o0o0o0o0[] c4857o0o0o0o0Arr, long j, long j2) {
        this.f17841O0oooO0ooo = j2;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final float[] m17821Oo0OOOo0OO(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f17842O0ooO0oo.m17525o000Oo000O(byteBuffer.array(), byteBuffer.limit());
        this.f17842O0ooO0oo.m17528o00O0o00O0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.f17842O0ooO0oo.m17502OOo0OOo0());
        }
        return fArr;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m17822Oo0OoOo0Oo() {
        InterfaceC6478oOooOoOooO interfaceC6478oOooOoOooO = this.f17843OOOoOOOo;
        if (interfaceC6478oOooOoOooO != null) {
            interfaceC6478oOooOoOooO.onCameraMotionReset();
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo, com.google.android.exoplayer2.C4912oo0o0oo0o0.InterfaceC4913oOooooOooo
    public void handleMessage(int i, Object obj) {
        if (i == 8) {
            this.f17843OOOoOOOo = (InterfaceC6478oOooOoOooO) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    /* renamed from: oOooOęoOooOၑę */
    public int mo1781oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
        return "application/x-camera-motion".equals(c4857o0o0o0o0.f10920O0oOOO0oOO) ? InterfaceC4922ooOo0ooOo0.create(4) : InterfaceC4922ooOo0ooOo0.create(0);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public void render(long j, long j2) {
        while (!hasReadStreamToEnd() && this.f17844OOo0OOo0 < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + j) {
            this.f17840O0oo0O0oo0.mo821oOooooOooo();
            if (m8290OOo0OOo0(m8281O0Oo0O0Oo0(), this.f17840O0oo0O0oo0, 0) != -4 || this.f17840O0oo0O0oo0.m813O0O0oO0O0o()) {
                return;
            }
            DecoderInputBuffer decoderInputBuffer = this.f17840O0oo0O0oo0;
            this.f17844OOo0OOo0 = decoderInputBuffer.f10335O0OOoO0OOo;
            if (this.f17843OOOoOOOo != null && !decoderInputBuffer.m812O00ooO00oo()) {
                this.f17840O0oo0O0oo0.m8569O0oO0O0oO0();
                float[] fArrM17821Oo0OOOo0OO = m17821Oo0OOOo0OO((ByteBuffer) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f17840O0oo0O0oo0.f10333O00ooO00oo));
                if (fArrM17821Oo0OOOo0OO != null) {
                    ((InterfaceC6478oOooOoOooO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f17843OOOoOOOo)).onCameraMotion(this.f17844OOo0OOo0 - this.f17841O0oooO0ooo, fArrM17821Oo0OOOo0OO);
                }
            }
        }
    }
}
