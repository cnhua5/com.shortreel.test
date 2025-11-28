package sg.bigo.ads.ad;

import android.content.Context;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.core.g;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: sg.bigo.ads.ad.a$a, reason: collision with other inner class name */
    public static class C0745a implements AdBid {
        private final g a;
        private final sg.bigo.ads.api.core.c b;
        private final sg.bigo.ads.core.e.a.b c;
        private boolean d = false;
        private boolean e = false;

        public C0745a(g gVar, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.core.e.a.b bVar) {
            this.a = gVar;
            this.b = cVar;
            this.c = bVar;
        }

        @Override // sg.bigo.ads.api.AdBid
        public final double getPrice() {
            return this.b.ai();
        }

        @Override // sg.bigo.ads.api.AdBid
        public final void notifyLoss(Double d, String str, int i) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (d != null) {
                this.c.b("first_price", String.valueOf(d));
            }
            if (str != null) {
                this.c.b("first_bidder", str);
            }
            this.c.b("loss_reason", String.valueOf(i));
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.4
                final /* synthetic */ Context a;
                final /* synthetic */ boolean b = false;

                public AnonymousClass4(Context context) {
                    context = context;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.e(context, this.b);
                }
            });
            sg.bigo.ads.api.core.c cVar = this.b;
            sg.bigo.ads.core.d.b.a(cVar, cVar.aj(), d, str, i);
        }

        @Override // sg.bigo.ads.api.AdBid
        public final void notifyWin(Double d, String str) {
            if (this.d) {
                return;
            }
            this.d = true;
            if (d != null) {
                this.c.b("sec_price", String.valueOf(d));
            }
            if (str != null) {
                this.c.b("sec_bidder", str);
            }
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.3
                final /* synthetic */ Context a;
                final /* synthetic */ boolean b = false;

                public AnonymousClass3(Context context) {
                    context = context;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.d(context, this.b);
                }
            });
            sg.bigo.ads.api.core.c cVar = this.b;
            sg.bigo.ads.core.d.b.a(cVar, cVar.aj(), d, str);
            g gVar = this.a;
            sg.bigo.ads.core.b.b.a().a("win", sg.bigo.ads.core.b.a.a("win", gVar.b, gVar.c, gVar.a, Integer.valueOf(this.b.aj()), d == null ? null : String.valueOf(d), str, null));
        }
    }
}
