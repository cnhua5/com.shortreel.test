package sg.bigo.ads.ad.interstitial.b;

import androidx.annotation.CallSuper;
import sg.bigo.ads.ad.interstitial.x;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.common.utils.n;

/* loaded from: classes8.dex */
public final class a {
    public sg.bigo.ads.ad.b.c a;
    public x b;
    public n f;
    public InterfaceC0767a g;
    public boolean d = false;
    boolean e = false;
    public boolean h = true;
    public int c = 1;

    /* renamed from: sg.bigo.ads.ad.interstitial.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0767a {
        void a(boolean z, boolean z2);

        void ah();

        void ai();

        void b(long j);
    }

    public static class b implements VideoController.d {
        private final VideoController.d a;

        private b(VideoController.d dVar) {
            this.a = dVar;
        }

        @Override // sg.bigo.ads.api.VideoController.d
        @CallSuper
        public void a(int i, int i2) {
            VideoController.d dVar = this.a;
            if (dVar != null) {
                dVar.a(i, i2);
            }
        }

        public /* synthetic */ b(VideoController.d dVar, byte b) {
            this(dVar);
        }
    }

    public static class c implements VideoController.b {
        private final VideoController.b a;

        private c(VideoController.b bVar) {
            this.a = bVar;
        }

        @Override // sg.bigo.ads.api.VideoController.b
        @CallSuper
        public final void a() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // sg.bigo.ads.api.VideoController.b
        @CallSuper
        public final void b() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
        }

        @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
        @CallSuper
        public void onMuteChange(boolean z) {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onMuteChange(z);
            }
        }

        @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
        @CallSuper
        public void onVideoEnd() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoEnd();
            }
        }

        @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
        @CallSuper
        public void onVideoPause() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoPause();
            }
        }

        @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
        @CallSuper
        public void onVideoPlay() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoPlay();
            }
        }

        @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
        @CallSuper
        public void onVideoStart() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoStart();
            }
        }

        public /* synthetic */ c(VideoController.b bVar, byte b) {
            this(bVar);
        }
    }

    public static /* synthetic */ void a(a aVar) {
        if (!aVar.a()) {
            if (aVar.d) {
                aVar.b();
                return;
            }
            sg.bigo.ads.common.t.a.a(0, "CountdownHelper", "invalid status, isCountdownIgnoreVideoProgress=" + aVar.a() + ", mVideoEnd=" + aVar.d);
            return;
        }
        if (aVar.e) {
            aVar.b();
            return;
        }
        sg.bigo.ads.ad.b.c cVar = aVar.a;
        VideoController videoController = cVar != null ? cVar.getVideoController() : null;
        if (videoController == null || videoController.isPlaying()) {
            return;
        }
        videoController.play();
    }

    private void b() {
        InterfaceC0767a interfaceC0767a = this.g;
        if (interfaceC0767a != null) {
            interfaceC0767a.a(a(), this.d);
        }
    }

    public final void a(boolean z) {
        if (z && !a()) {
            InterfaceC0767a interfaceC0767a = this.g;
            if (interfaceC0767a != null) {
                interfaceC0767a.ah();
                return;
            }
            return;
        }
        if (z || !a()) {
            return;
        }
        n nVar = this.f;
        if (nVar != null && nVar.e()) {
            this.f.c();
        }
        InterfaceC0767a interfaceC0767a2 = this.g;
        if (interfaceC0767a2 != null) {
            interfaceC0767a2.ah();
        }
    }

    public final void b(boolean z) {
        if (z && !a()) {
            InterfaceC0767a interfaceC0767a = this.g;
            if (interfaceC0767a != null) {
                interfaceC0767a.ai();
                return;
            }
            return;
        }
        if (z || !a()) {
            return;
        }
        n nVar = this.f;
        if (nVar != null) {
            nVar.d();
        }
        InterfaceC0767a interfaceC0767a2 = this.g;
        if (interfaceC0767a2 != null) {
            interfaceC0767a2.ai();
        }
    }

    public final boolean a() {
        return this.c == 2;
    }
}
