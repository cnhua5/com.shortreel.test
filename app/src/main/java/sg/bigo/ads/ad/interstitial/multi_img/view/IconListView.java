package sg.bigo.ads.ad.interstitial.multi_img.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.f;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes8.dex */
public class IconListView extends LinearLayout {
    private boolean a;
    private List<a> b;

    public static class a {
        public final Context a;
        public final View b;
        public boolean c;
        public final LinearLayout d;
        public final TextView e;
        public final ImageView f;
        public final LinearLayout g;
        public final TextView h;
        public final ImageView i;
        public final f.a j;
        public final String k;

        public a(Context context, f.a aVar, String str, boolean z) {
            this.a = context;
            View viewA = sg.bigo.ads.common.utils.a.a(context, R.layout.bigo_ad_layout_ic_item, null, false);
            this.b = viewA;
            this.c = z;
            LinearLayout linearLayout = (LinearLayout) viewA.findViewById(R.id.bigo_ad_ic_title_layout);
            this.d = linearLayout;
            this.e = (TextView) viewA.findViewById(R.id.bigo_ad_ic_title_txt);
            this.f = (ImageView) viewA.findViewById(R.id.bigo_ad_ic_title_iv);
            linearLayout.setTag(26);
            LinearLayout linearLayout2 = (LinearLayout) viewA.findViewById(R.id.bigo_ad_ic_desc_layout);
            this.g = linearLayout2;
            this.h = (TextView) viewA.findViewById(R.id.bigo_ad_ic_desc_txt);
            this.i = (ImageView) viewA.findViewById(R.id.bigo_ad_ic_desc_iv);
            linearLayout2.setTag(26);
            this.j = aVar;
            this.k = str;
            a();
        }

        public void a() {
            if (this.j.r == 0) {
                this.e.setVisibility(8);
            } else {
                this.e.setVisibility(0);
                this.e.setText(this.j.r);
                if (this.c) {
                    this.e.setTextColor(-1);
                }
            }
            if (this.j.s == 0) {
                this.f.setVisibility(8);
            } else {
                this.f.setVisibility(0);
                this.f.setImageResource(this.j.s);
            }
            if (this.j.t == 0) {
                this.h.setVisibility(8);
            } else {
                this.h.setVisibility(0);
                this.h.setText(this.j.t);
                if (this.c) {
                    this.h.setTextColor(q.b("#9AFFFFFF", -1));
                }
            }
            if (this.j.u == 0) {
                this.i.setVisibility(8);
            } else {
                this.i.setVisibility(0);
                this.i.setImageResource(this.j.u);
            }
        }
    }

    public static class b extends a {
        public b(Context context, f.a aVar, String str, boolean z) {
            super(context, aVar, str, z);
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.IconListView.a
        public final void a() {
            this.e.setVisibility(0);
            this.e.setText(sg.bigo.ads.common.utils.a.a(this.a, this.j.r, sg.bigo.ads.ad.b.f.a(this.k)));
            if (this.c) {
                this.e.setTextColor(-1);
            }
            this.f.setVisibility(8);
            this.h.setVisibility(0);
            this.h.setText(this.j.t);
            if (this.c) {
                this.h.setTextColor(q.b("#9AFFFFFF", -1));
            }
            this.i.setVisibility(8);
        }
    }

    public static class c extends a {
        public c(Context context, f.a aVar, String str, boolean z) {
            super(context, aVar, str, z);
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.IconListView.a
        public final void a() {
            this.e.setVisibility(8);
            this.f.setVisibility(0);
            this.f.setImageResource(this.j.s);
            this.h.setVisibility(0);
            this.h.setText(this.j.t);
            if (this.c) {
                this.h.setTextColor(q.b("#9AFFFFFF", -1));
            }
            this.i.setVisibility(0);
            this.i.setImageResource(this.j.u);
        }
    }

    public static class d extends a {
        public d(Context context, f.a aVar, String str, boolean z) {
            super(context, aVar, str, z);
        }

        @Override // sg.bigo.ads.ad.interstitial.multi_img.view.IconListView.a
        public final void a() {
            this.e.setVisibility(0);
            this.e.setText(sg.bigo.ads.common.utils.a.a(this.a, this.j.r, sg.bigo.ads.ad.b.f.c(this.k)));
            if (this.c) {
                this.e.setTextColor(-1);
            }
            this.f.setVisibility(0);
            this.f.setImageResource(this.j.s);
            this.h.setVisibility(0);
            this.h.setText(sg.bigo.ads.ad.b.f.b(this.k) + " " + sg.bigo.ads.common.utils.a.a(this.a, this.j.t, new Object[0]));
            if (this.c) {
                this.h.setTextColor(q.b("#9AFFFFFF", -1));
            }
            this.i.setVisibility(8);
        }
    }

    public IconListView(Context context) {
        this(context, null);
    }

    private List<a> a(Context context, int i, String str) {
        d dVar;
        c cVar;
        ArrayList arrayList = new ArrayList();
        if (i == 1 || i == 2 || i == 4 || i == 8) {
            List<f.a> listA = f.a.a(i);
            Random random = new Random();
            while (!listA.isEmpty()) {
                arrayList.add(new a(context, listA.remove(random.nextInt(listA.size())), str, this.a));
            }
            return arrayList;
        }
        boolean z = this.a;
        if (z) {
            dVar = new d(context, f.a.STAR_WHITE, str, z);
            arrayList.add(dVar);
            arrayList.add(new b(context, f.a.DOWNLOAD_NUM_WHITE, str, this.a));
            cVar = new c(context, f.a.Everyone_WHITE, str, this.a);
        } else {
            dVar = new d(context, f.a.STAR, str, z);
            arrayList.add(dVar);
            arrayList.add(new b(context, f.a.DOWNLOAD_NUM, str, this.a));
            cVar = new c(context, f.a.Everyone, str, this.a);
        }
        arrayList.add(cVar);
        return arrayList;
    }

    public List<a> getItems() {
        return this.b;
    }

    public void setThemeWhite(boolean z) {
        this.a = z;
    }

    public IconListView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(sg.bigo.ads.ad.interstitial.f r9) {
        /*
            r8 = this;
            r8.removeAllViews()
            if (r9 != 0) goto L7
            goto L9c
        L7:
            android.content.Context r0 = r8.getContext()
            int r1 = r9.a
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L59
            r4 = 4
            r5 = 2
            if (r1 == r5) goto L49
            r6 = 3
            r7 = 8
            if (r1 == r6) goto L30
            if (r1 == r4) goto L1e
            goto L9c
        L1e:
            boolean r1 = r9.d
            if (r1 == 0) goto L9c
            boolean r1 = r8.a
            if (r1 == 0) goto L27
            r5 = r7
        L27:
            java.lang.String r9 = r9.c
            java.util.List r9 = r8.a(r0, r5, r9)
        L2d:
            r8.b = r9
            goto L5e
        L30:
            boolean r1 = r9.d
            if (r1 == 0) goto L3c
            boolean r1 = r8.a
            if (r1 == 0) goto L3a
            r4 = r7
            goto L42
        L3a:
            r4 = r5
            goto L42
        L3c:
            boolean r1 = r8.a
            if (r1 == 0) goto L41
            goto L42
        L41:
            r4 = r3
        L42:
            java.lang.String r9 = r9.c
            java.util.List r9 = r8.a(r0, r4, r9)
            goto L2d
        L49:
            boolean r1 = r9.d
            if (r1 == 0) goto L54
        L4d:
            java.lang.String r9 = r9.c
            java.util.List r9 = r8.a(r0, r2, r9)
            goto L2d
        L54:
            boolean r1 = r8.a
            if (r1 == 0) goto L41
            goto L42
        L59:
            boolean r1 = r9.d
            if (r1 == 0) goto L9c
            goto L4d
        L5e:
            java.util.List<sg.bigo.ads.ad.interstitial.multi_img.view.IconListView$a> r9 = r8.b
            boolean r9 = sg.bigo.ads.common.utils.k.a(r9)
            if (r9 == 0) goto L67
            goto L9c
        L67:
            r9 = r2
        L68:
            java.util.List<sg.bigo.ads.ad.interstitial.multi_img.view.IconListView$a> r0 = r8.b
            int r0 = r0.size()
            if (r9 >= r0) goto L9c
            if (r9 <= 0) goto L82
            android.content.Context r0 = r8.getContext()
            boolean r1 = r8.a
            if (r1 == 0) goto L7d
            int r1 = sg.bigo.ads.R.layout.bigo_ad_layout_space
            goto L7f
        L7d:
            int r1 = sg.bigo.ads.R.layout.bigo_ad_layout_space_black
        L7f:
            sg.bigo.ads.common.utils.a.a(r0, r1, r8, r3)
        L82:
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r1 = -2
            r0.<init>(r2, r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.weight = r1
            java.util.List<sg.bigo.ads.ad.interstitial.multi_img.view.IconListView$a> r1 = r8.b
            java.lang.Object r1 = r1.get(r9)
            sg.bigo.ads.ad.interstitial.multi_img.view.IconListView$a r1 = (sg.bigo.ads.ad.interstitial.multi_img.view.IconListView.a) r1
            android.view.View r1 = r1.b
            r8.addView(r1, r0)
            int r9 = r9 + 1
            goto L68
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.multi_img.view.IconListView.a(sg.bigo.ads.ad.interstitial.f):void");
    }

    public IconListView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = false;
        setOrientation(0);
        setGravity(17);
    }
}
