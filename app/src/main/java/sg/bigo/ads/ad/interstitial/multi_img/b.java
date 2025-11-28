package sg.bigo.ads.ad.interstitial.multi_img;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.common.p.g;
import sg.bigo.ads.common.p.h;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes8.dex */
public final class b {
    public final m a;
    public final d b;
    public final boolean c;
    public final c d;
    public final boolean e;
    List<a> f;
    public int g;

    @NonNull
    final sg.bigo.ads.ad.b.c h;
    private final HashSet<String> i = new HashSet<>();

    public static class a {
        public final String a;
        public int b;

        private a(String str) {
            this.a = str;
            this.b = 0;
        }

        public /* synthetic */ a(String str, byte b) {
            this(str);
        }
    }

    private b(@NonNull sg.bigo.ads.ad.b.c cVar, m mVar, d dVar, int i, c cVar2, boolean z, boolean z2, List<a> list) {
        this.h = cVar;
        this.a = mVar;
        this.b = dVar;
        this.d = cVar2;
        this.c = z;
        this.e = z2;
        this.f = list;
        this.g = i;
    }

    @Nullable
    public static b b(sg.bigo.ads.ad.b.c cVar, @NonNull m mVar) {
        d dVarA;
        c cVarA;
        int iA;
        if (cVar == null || mVar == null) {
            return null;
        }
        int iA2 = mVar.a("video_play_page.multi_img_load");
        switch (mVar.a("video_play_page.ad_component_layout")) {
            case 13:
            case 18:
                dVarA = d.TILE;
                cVarA = c.FILL_MATCH_SELF;
                iA = 1;
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                dVarA = d.a(mVar.a("video_play_page.multi_img"));
                cVarA = c.a(mVar.a("video_play_page.multi_render_way"));
                iA = mVar.a("video_play_page.multi_method");
                break;
            default:
                return null;
        }
        return a(cVar, mVar, iA2, dVarA, cVarA, iA == 1, false);
    }

    public static b c(sg.bigo.ads.ad.b.c cVar, @NonNull m mVar) {
        return a(cVar, mVar, mVar.a("video_play_page.multi_img_load", 1), d.a(mVar.a("video_play_page.multi_img")), c.FILL_MATCH_SELF, true, false);
    }

    @NonNull
    public final List<String> a() {
        ArrayList arrayList = new ArrayList();
        if (!k.a((Collection) this.f)) {
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a);
            }
        }
        return arrayList;
    }

    @Nullable
    public static b a(sg.bigo.ads.ad.b.c cVar, m mVar) {
        if (cVar == null || mVar == null) {
            return null;
        }
        switch (mVar.a("endpage.ad_component_layout")) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return a(cVar, mVar, mVar.a("endpage.multi_img_load"), d.a(mVar.a("endpage.multi_img")), c.a(mVar.a("endpage.multi_render_way")), true, true);
            default:
                return null;
        }
    }

    public final void b() {
        if (k.a((Collection) this.f)) {
            return;
        }
        for (final a aVar : this.f) {
            String str = aVar.a;
            if (!sg.bigo.ads.common.p.e.a(this.h.b.e, str)) {
                if (h.a.a.a(str)) {
                    return;
                }
                sg.bigo.ads.ad.b.c cVar = this.h;
                sg.bigo.ads.common.p.e.a(cVar.b.e, str, ((sg.bigo.ads.core.a.a) cVar.f()).al(), new g() { // from class: sg.bigo.ads.ad.interstitial.multi_img.b.2
                    @Override // sg.bigo.ads.common.p.g
                    public final void a(int i, @NonNull String str2, String str3) {
                        aVar.b = 2;
                    }

                    @Override // sg.bigo.ads.common.p.g
                    public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                        aVar.b = 1;
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c A[PHI: r3
  0x000c: PHI (r3v11 java.util.ArrayList) = (r3v3 java.util.ArrayList), (r3v3 java.util.ArrayList), (r3v0 java.util.ArrayList) binds: [B:40:0x00af, B:42:0x00b3, B:4:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static sg.bigo.ads.ad.interstitial.multi_img.b a(@androidx.annotation.NonNull sg.bigo.ads.ad.b.c r15, @androidx.annotation.NonNull sg.bigo.ads.api.a.m r16, int r17, sg.bigo.ads.ad.interstitial.multi_img.d r18, sg.bigo.ads.ad.interstitial.multi_img.c r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.multi_img.b.a(sg.bigo.ads.ad.b.c, sg.bigo.ads.api.a.m, int, sg.bigo.ads.ad.interstitial.multi_img.d, sg.bigo.ads.ad.interstitial.multi_img.c, boolean, boolean):sg.bigo.ads.ad.interstitial.multi_img.b");
    }

    public final void a(final int i, final int i2) {
        String str = i + "_" + i2;
        if (this.i.contains(str)) {
            return;
        }
        this.i.add(str);
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.multi_img.b.1
            /* JADX WARN: Type inference failed for: r5v0, types: [sg.bigo.ads.api.core.c] */
            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                int i4;
                int i5;
                String[] strArrE;
                int length = 0;
                if (k.a((Collection) b.this.f)) {
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                } else {
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    for (a aVar : b.this.f) {
                        String str2 = aVar.a;
                        if (!sg.bigo.ads.common.p.e.a(b.this.h.b.e, str2)) {
                            if (!h.a.a.a(str2)) {
                                int i9 = aVar.b;
                                if (i9 != 1) {
                                    if (i9 == 2) {
                                        i8++;
                                    }
                                }
                            }
                            i6++;
                        }
                        i7++;
                    }
                    i3 = i6;
                    i4 = i7;
                    i5 = i8;
                }
                ?? F = b.this.h.f();
                int i10 = i;
                int i11 = i2;
                c.d popPage = b.this.h.getPopPage();
                if (popPage != null && (strArrE = popPage.e()) != null) {
                    length = strArrE.length;
                }
                sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) F, i10, i11, length, i3, i4, i5);
            }
        });
    }

    public final void a(String str, int i) {
        if (k.a((Collection) this.f) || q.a((CharSequence) str)) {
            return;
        }
        for (a aVar : this.f) {
            if (str.equalsIgnoreCase(aVar.a)) {
                aVar.b = i;
                return;
            }
        }
    }
}
