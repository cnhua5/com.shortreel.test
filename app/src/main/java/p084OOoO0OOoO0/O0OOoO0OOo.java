package p084OOoO0OOoO0;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo extends p039O0ooOO0ooO.O0OOoO0OOo implements InterfaceC1109O0OooO0Ooo {

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final String f2256O0oO0O0oO0;

    /* renamed from: OOoO0ɊOOoO0ͼɊ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AbstractC1112O0oO0O0oO0 {
        public oOooOoOooO() {
        }

        @Override // p039O0ooOO0ooO.O00ooO00oo
        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public void mo787O0o0OO0o0O() {
            O0OOoO0OOo.this.m799O0oO0O0oO0(this);
        }
    }

    public O0OOoO0OOo(String str) {
        super(new C1111O0o0oO0o0o[2], new AbstractC1112O0oO0O0oO0[2]);
        this.f2256O0oO0O0oO0 = str;
        m802O0oo0O0oo0(1024);
    }

    @Override // p039O0ooOO0ooO.O0OOoO0OOo
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C1111O0o0oO0o0o mo804oOoOoOoO() {
        return new C1111O0o0oO0o0o();
    }

    @Override // p039O0ooOO0ooO.O0OOoO0OOo
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final AbstractC1112O0oO0O0oO0 mo803oOOoooOOoo() {
        return new oOooOoOooO();
    }

    @Override // p039O0ooOO0ooO.O0OOoO0OOo
    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final SubtitleDecoderException mo790O000oO000o(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public abstract O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z);

    @Override // p039O0ooOO0ooO.O0OOoO0OOo
    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final SubtitleDecoderException mo791O00ooO00oo(C1111O0o0oO0o0o c1111O0o0oO0o0o, AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC6466oOooOoOooO.m17693O000oO000o(c1111O0o0oO0o0o.f10333O00ooO00oo);
            abstractC1112O0oO0O0oO0.m1765O0o0oO0o0o(c1111O0o0oO0o0o.f10335O0OOoO0OOo, mo1757OOoOOOoO(byteBuffer.array(), byteBuffer.limit(), z), c1111O0o0oO0o0o.f2270O0o0OO0o0O);
            abstractC1112O0oO0O0oO0.m819oOoOoOoO(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    @Override // p084OOoO0OOoO0.InterfaceC1109O0OooO0Ooo
    public void setPositionUs(long j) {
    }
}
