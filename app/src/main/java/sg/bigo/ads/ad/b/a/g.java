package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import com.ss.ttm.player.MediaPlayer;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.b.d;

/* loaded from: classes8.dex */
public final class g extends sg.bigo.ads.ad.b.d {
    public g(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c
    public final void a(@NonNull d.a<NativeAd> aVar, int i) {
        if (this.e || this.f) {
            return;
        }
        super.a(aVar, i);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [sg.bigo.ads.api.core.c] */
    @Override // sg.bigo.ads.ad.b.d, sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.d, sg.bigo.ads.ad.c
    public final void destroyInMainThread() {
        super.destroyInMainThread();
        if (this.q) {
            return;
        }
        this.q = true;
        sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) f(), SystemClock.elapsedRealtime() - this.k);
    }

    @Override // sg.bigo.ads.ad.b.d
    public final void a(@NonNull d.a<NativeAd> aVar, @NonNull sg.bigo.ads.api.core.c cVar, int i, boolean z) {
        String strA = this.b.a.N().a();
        if (!URLUtil.isNetworkUrl(strA)) {
            strA = null;
        }
        if (strA != null) {
            aVar.a(this);
        } else {
            aVar.a(this, 1005, MediaPlayer.MEDIA_PLAYER_OPTION_FORBID_BUFFERING_VDEC_NOT_FINISHED, "Illegal Land Url");
        }
    }
}
