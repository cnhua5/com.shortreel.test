package p110Oo0OOo0O;

import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import p120Oo0oOo0o.OoOoOOoOoO;
import p211o0Ooo0Oo.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;

/* renamed from: Oo0OɗOo0Oકɗ.O0ooŵO0ooॷŵ */
/* loaded from: classes4.dex */
public interface O0ooO0oo extends OOo0OOo0 {

    /* renamed from: Oo0OɗOo0Oકɗ.O0ooŵO0ooॷŵ$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int f2978oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final OoOoOOoOoO f2979oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final int[] f2980oOooooOooo;

        public oOooOoOooO(OoOoOOoOoO ooOoOOoOoO, int... iArr) {
            this(ooOoOOoOoO, iArr, 0);
        }

        public oOooOoOooO(OoOoOOoOoO ooOoOOoOoO, int[] iArr, int i) {
            if (iArr.length == 0) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f2979oOooOoOooO = ooOoOOoOoO;
            this.f2980oOooooOooo = iArr;
            this.f2978oOoOoOoO = i;
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ */
    public interface InterfaceC1175oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        O0ooO0oo[] mo2430oOooOoOooO(oOooOoOooO[] ooooooooooArr, oOOoooOOoo oooooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo);
    }

    void disable();

    void enable();

    C4857o0o0o0o0 getSelectedFormat();

    int getSelectedIndex();

    void onPlaybackSpeed(float f);

    default void onDiscontinuity() {
    }

    default void onRebuffer() {
    }

    default void onPlayWhenReadyChanged(boolean z) {
    }
}
