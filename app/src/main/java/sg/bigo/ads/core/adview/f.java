package sg.bigo.ads.core.adview;

import android.view.View;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.player.d;

/* loaded from: classes7.dex */
public final class f extends c implements MediaView.a {
    public sg.bigo.ads.core.player.b.f b;
    public AdImageView c;
    public Boolean d;
    public Boolean e;

    @Nullable
    public VideoController f;
    public boolean g;
    private boolean h;

    public static class a implements VideoController {

        @NonNull
        private final sg.bigo.ads.core.player.b.f a;

        @Nullable
        private VideoController.VideoLifeCallback b;

        @Nullable
        private VideoController.d c;

        @Nullable
        private VideoController.c d;

        @Nullable
        private VideoController.a e;

        public a(@NonNull sg.bigo.ads.core.player.b.f fVar) {
            this.a = fVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.a getBackupLoadCallback() {
            return this.e;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.c getLoadHTMLCallback() {
            return this.d;
        }

        @Override // sg.bigo.ads.api.VideoController
        @Nullable
        public final VideoController.d getProgressChangeListener() {
            return this.c;
        }

        @Override // sg.bigo.ads.api.VideoController
        @Nullable
        public final VideoController.VideoLifeCallback getVideoLifeCallback() {
            return this.b;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isMuted() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            return this.a.c();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPaused() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            return this.a.getPlayStatus() == 3;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPlaying() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            return this.a.t();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void mute(boolean z) {
            sg.bigo.ads.core.player.d unused = d.a.a;
            this.a.setMute(z);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyBackupResourceReady() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            sg.bigo.ads.core.player.b.f fVar = this.a;
            if (fVar instanceof sg.bigo.ads.core.player.b.e) {
                ((sg.bigo.ads.core.player.b.e) fVar).l();
            }
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyPlayViewRegister() {
            d.a.a.a(this.a);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyResourceReady() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            sg.bigo.ads.core.player.b.f fVar = this.a;
            if (fVar instanceof sg.bigo.ads.core.player.b.e) {
                ((sg.bigo.ads.core.player.b.e) fVar).m();
            }
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void pause() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            this.a.u();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void play() {
            sg.bigo.ads.core.player.d unused = d.a.a;
            this.a.e(true);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setBackupLoadCallback(VideoController.a aVar) {
            this.e = aVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setLoadHTMLCallback(VideoController.c cVar) {
            this.d = cVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setProgressChangeListener(VideoController.d dVar) {
            this.c = dVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setVideoLifeCallback(VideoController.VideoLifeCallback videoLifeCallback) {
            this.b = videoLifeCallback;
        }
    }

    public f(@NonNull sg.bigo.ads.api.a<?> aVar) {
        super(aVar);
        this.b = null;
        this.c = null;
        Boolean bool = Boolean.TRUE;
        this.d = bool;
        this.e = bool;
        this.h = true;
        this.g = true;
    }

    @Override // sg.bigo.ads.core.adview.c
    public final void a(View view) {
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        }
        u.a(view, this.a, null, -1);
    }

    @Override // sg.bigo.ads.api.MediaView.a
    public final void b() {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar != null) {
            fVar.performClick();
        }
    }

    public final int c() {
        AdImageView adImageView = this.c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.c.getDrawable().getIntrinsicHeight();
    }

    public final int d() {
        AdImageView adImageView = this.c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.c.getDrawable().getIntrinsicWidth();
    }

    private boolean b(int i, int i2) {
        AdImageView adImageView = this.c;
        if (adImageView != null) {
            return u.a(i, i2, adImageView);
        }
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar != null) {
            return u.a(i, i2, fVar);
        }
        return false;
    }

    public final void a(String str) {
        sg.bigo.ads.core.player.b.e eVar = new sg.bigo.ads.core.player.b.e(this.a.getContext(), 0, 0, sg.bigo.ads.api.c.b.b(1), null);
        eVar.setClickable(this.h);
        a(eVar);
        eVar.setPlayInfo$505cff1c(str);
        this.f = new a(eVar);
        this.b = eVar;
    }

    public final void a(@NonNull o oVar, @Nullable sg.bigo.ads.common.p.g gVar) {
        AdImageView adImageView;
        ImageView.ScaleType scaleType;
        AdImageView adImageView2;
        FrameLayout.LayoutParams layoutParams;
        sg.bigo.ads.api.c.b bVarB = sg.bigo.ads.api.c.b.b(oVar.x());
        if (this.c == null) {
            this.c = new AdImageView(this.a.getContext());
        }
        int i = bVarB.a;
        if (i == 1) {
            adImageView = this.c;
            scaleType = ImageView.ScaleType.FIT_CENTER;
            adImageView.setScaleType(scaleType);
        } else if (i != 2) {
            if (i == 3) {
                adImageView2 = this.c;
                layoutParams = new FrameLayout.LayoutParams(-1, -2, 17);
            } else if (i == 4) {
                adImageView2 = this.c;
                layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
            }
            adImageView2.setLayoutParams(layoutParams);
            adImageView = this.c;
            scaleType = ImageView.ScaleType.FIT_CENTER;
            adImageView.setScaleType(scaleType);
        } else {
            adImageView = this.c;
            scaleType = ImageView.ScaleType.CENTER_CROP;
            adImageView.setScaleType(scaleType);
        }
        String strAT = oVar.aT();
        a(this.c);
        this.c.setBlurBorder(this.g);
        this.c.a(gVar);
        if (i.a.n().a(9) && URLUtil.isHttpUrl(strAT) && gVar != null) {
            gVar.a(1305, "Invalid http url", "");
        } else {
            this.c.a(strAT, oVar.al());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[PHI: r1
  0x0026: PHI (r1v1 int) = (r1v0 int), (r1v0 int), (r1v4 int) binds: [B:3:0x0010, B:5:0x0018, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(@androidx.annotation.NonNull sg.bigo.ads.core.a.a r9, @androidx.annotation.NonNull sg.bigo.ads.core.f.a.p r10, sg.bigo.ads.core.g.c r11) {
        /*
            r8 = this;
            int r0 = r9.x()
            sg.bigo.ads.api.c.b r5 = sg.bigo.ads.api.c.b.b(r0)
            sg.bigo.ads.api.core.n r0 = r9.aV()
            int r1 = r10.x
            int r10 = r10.w
            if (r0 == 0) goto L26
            long r2 = r0.c
            r6 = 0
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto L26
            int r2 = r0.a
            if (r2 <= 0) goto L1f
            r1 = r2
        L1f:
            int r0 = r0.b
            if (r0 <= 0) goto L26
            r4 = r0
        L24:
            r3 = r1
            goto L28
        L26:
            r4 = r10
            goto L24
        L28:
            sg.bigo.ads.core.player.b.e r1 = new sg.bigo.ads.core.player.b.e
            sg.bigo.ads.api.a<?> r10 = r8.a
            android.content.Context r2 = r10.getContext()
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            boolean r9 = r8.h
            r1.setClickable(r9)
            r8.a(r1)
            sg.bigo.ads.api.a<?> r9 = r8.a
            android.content.Context r9 = r9.getContext()
            java.lang.String r9 = r6.c(r9)
            r1.setPlayInfo$505cff1c(r9)
            r1.setOnEventListener(r11)
            sg.bigo.ads.core.adview.f$a r9 = new sg.bigo.ads.core.adview.f$a
            r9.<init>(r1)
            r8.f = r9
            r8.b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.adview.f.a(sg.bigo.ads.core.a.a, sg.bigo.ads.core.f.a.p, sg.bigo.ads.core.g.c):void");
    }

    @Override // sg.bigo.ads.api.MediaView.a
    public final void a(sg.bigo.ads.core.player.b.b bVar) {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar instanceof sg.bigo.ads.core.player.b.e) {
            ((sg.bigo.ads.core.player.b.e) fVar).setIVideoPlayerViewListener(bVar);
        }
    }

    public final void a(@NonNull sg.bigo.ads.core.player.b.d dVar) {
        dVar.setVPAIDClickable(this.h);
        a((View) dVar);
        this.f = new a(dVar);
        this.b = dVar;
    }

    @Override // sg.bigo.ads.api.MediaView.a
    public final void a(boolean z) {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar != null) {
            fVar.setClickable(z);
        } else {
            this.h = z;
        }
    }

    @Override // sg.bigo.ads.api.MediaView.a
    public final boolean a() {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        return fVar != null ? fVar.isClickable() : this.h;
    }

    @Override // sg.bigo.ads.core.adview.c
    public final boolean a(int i, int i2) {
        int i3;
        boolean zB = b(i, i2);
        if ((super.a(i, i2) && (b(i, i2) ^ true)) && this.d.booleanValue()) {
            i3 = 9;
        } else {
            if (!zB || !this.e.booleanValue()) {
                return false;
            }
            i3 = 5;
        }
        a(i3);
        return true;
    }
}
