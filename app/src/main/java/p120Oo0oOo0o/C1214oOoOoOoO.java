package p120Oo0oOo0o;

import com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0;

/* renamed from: Oo0oɈOo0oٰɈ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1214oOoOoOoO implements InterfaceC4949O0oo0O0oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC4949O0oo0O0oo0[] f3323oOOoooOOoo;

    public C1214oOoOoOoO(InterfaceC4949O0oo0O0oo0[] interfaceC4949O0oo0O0oo0Arr) {
        this.f3323oOOoooOOoo = interfaceC4949O0oo0O0oo0Arr;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean continueLoading(long j) {
        boolean zContinueLoading;
        boolean z = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return z;
            }
            zContinueLoading = false;
            for (InterfaceC4949O0oo0O0oo0 interfaceC4949O0oo0O0oo0 : this.f3323oOOoooOOoo) {
                long nextLoadPositionUs2 = interfaceC4949O0oo0O0oo0.getNextLoadPositionUs();
                boolean z2 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    zContinueLoading |= interfaceC4949O0oo0O0oo0.continueLoading(j);
                }
            }
            z |= zContinueLoading;
        } while (zContinueLoading);
        return z;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public final long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (InterfaceC4949O0oo0O0oo0 interfaceC4949O0oo0O0oo0 : this.f3323oOOoooOOoo) {
            long bufferedPositionUs = interfaceC4949O0oo0O0oo0.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public final long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (InterfaceC4949O0oo0O0oo0 interfaceC4949O0oo0O0oo0 : this.f3323oOOoooOOoo) {
            long nextLoadPositionUs = interfaceC4949O0oo0O0oo0.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean isLoading() {
        for (InterfaceC4949O0oo0O0oo0 interfaceC4949O0oo0O0oo0 : this.f3323oOOoooOOoo) {
            if (interfaceC4949O0oo0O0oo0.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public final void reevaluateBuffer(long j) {
        for (InterfaceC4949O0oo0O0oo0 interfaceC4949O0oo0O0oo0 : this.f3323oOOoooOOoo) {
            interfaceC4949O0oo0O0oo0.reevaluateBuffer(j);
        }
    }
}
