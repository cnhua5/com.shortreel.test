package com.thinkup.expressad.video.dynview.mm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.no;
import com.thinkup.expressad.foundation.m0.m0;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.om.oo;
import com.thinkup.expressad.video.dynview.on.o;
import com.thinkup.expressad.video.dynview.widget.TULevelLayoutView;
import com.thinkup.expressad.videocommon.view.RoundImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o {
    private static boolean mn = false;
    public static final String o = "DataEnergizeWrapper";
    private com.thinkup.expressad.video.dynview.mo.n.m n;
    private Map<String, Bitmap> o0;
    private volatile boolean oo;
    private String om = "#FFFFFFFF";
    private String on = "#60000000";
    private String m0 = "#FF5F5F5F";
    private String mo = "#90ECECEC";
    private volatile long mm = 0;
    private com.thinkup.expressad.video.dynview.mo.n.o n0 = null;
    private boolean no = false;
    private int nm = 0;
    public com.thinkup.expressad.video.dynview.oo.o m = new com.thinkup.expressad.video.dynview.oo.o() { // from class: com.thinkup.expressad.video.dynview.mm.o.1
        @Override // com.thinkup.expressad.video.dynview.oo.o
        public final void m() {
            if (o.this.n != null) {
                o.this.n.n();
                o.this.no = true;
            }
        }

        @Override // com.thinkup.expressad.video.dynview.oo.o
        public final void n() {
            if (o.this.n != null) {
                o.this.n.n();
                o.this.no = true;
            }
        }

        @Override // com.thinkup.expressad.video.dynview.oo.o
        public final void o() {
            if (!o.this.no || o.this.n == null) {
                return;
            }
            o.this.n.o(o.this.nm * 1000, o.this.n0);
            o.this.no = false;
        }
    };

    /* renamed from: com.thinkup.expressad.video.dynview.mm.o$5, reason: invalid class name */
    public class AnonymousClass5 extends com.thinkup.expressad.widget.o {
        final /* synthetic */ Map o;

        public AnonymousClass5(Map map) {
            this.o = map;
        }

        @Override // com.thinkup.expressad.widget.o
        public final void o(View view) {
            if (o.this.oo) {
                return;
            }
            o.om(o.this);
            o.o(o.this, this.o);
        }
    }

    public static /* synthetic */ boolean om(o oVar) {
        oVar.oo = true;
        return true;
    }

    public final void m(com.thinkup.expressad.video.dynview.n nVar, View view, Map map, oo ooVar) {
        if (ooVar == null) {
            return;
        }
        if (nVar == null) {
            ooVar.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            mn = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        mn = false;
        ImageView imageView = (ImageView) view.findViewById(o("thinkup_reward_icon_riv"));
        TextView textView = (TextView) view.findViewById(o("thinkup_reward_title_tv"));
        LinearLayout linearLayout = (LinearLayout) view.findViewById(o("thinkup_reward_stars_mllv"));
        TextView textView2 = (TextView) view.findViewById(o("thinkup_reward_click_tv"));
        ImageView imageView2 = (ImageView) view.findViewById(o("thinkup_videoview_bg"));
        TextView textView3 = (TextView) view.findViewById(o("thinkup_reward_desc_tv"));
        View view2 = (RelativeLayout) view.findViewById(o("thinkup_reward_bottom_layout"));
        List<View> arrayList = new ArrayList<>();
        List<o0> listOn = nVar.on();
        if (listOn == null || listOn.size() <= 0) {
            ooVar.o(com.thinkup.expressad.video.dynview.n.m.CAMPAIGNEX_IS_NULL);
            return;
        }
        o0 o0Var = listOn.get(0);
        if (o0Var == null) {
            ooVar.o(com.thinkup.expressad.video.dynview.n.m.CAMPAIGNEX_IS_NULL);
            return;
        }
        if (imageView != null) {
            ((RoundImageView) imageView).setBorderRadius(10);
            o(o0Var.ono0(), imageView);
        }
        if (textView != null) {
            textView.setText(o0Var.on0m());
        }
        if (textView3 != null) {
            textView3.setText(o0Var.on0n());
        }
        if (linearLayout != null) {
            double dOmnm = o0Var.omnm();
            if (dOmnm <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                dOmnm = 5.0d;
            }
            ((TULevelLayoutView) linearLayout).setRatingAndUser(dOmnm, o0Var.omnn());
        }
        if (textView2 != null) {
            textView2.setText(o0Var.nomm);
        }
        int iMo = nVar.mo();
        if (iMo == 102 || iMo == 202 || iMo == 302) {
            if (textView2 != null) {
                arrayList.add(textView2);
            }
        } else if (iMo == 802) {
            if (imageView != null) {
                arrayList.add(imageView);
            }
            if (textView2 != null) {
                arrayList.add(textView2);
            }
            o(imageView2, o0Var.onoo(), iMo);
        } else if (iMo != 902) {
            if (iMo != 904) {
                if (iMo == 5002010) {
                    if (nVar.mn() && view2 != null && view2.getVisibility() == 0) {
                        arrayList.add(view2);
                    } else {
                        if (imageView != null) {
                            arrayList.add(imageView);
                        }
                        if (textView2 != null) {
                            arrayList.add(textView2);
                        }
                    }
                }
            } else if (nVar.mn()) {
                arrayList.add(view);
            }
        } else if (TextUtils.isEmpty(nVar.nm()) || !nVar.nm().equals("dsp") || !TextUtils.isEmpty(o0Var.nmm())) {
            arrayList.add(view);
        }
        ooVar.o(view, arrayList);
    }

    public final void n(com.thinkup.expressad.video.dynview.n nVar, View view, final Map map, oo ooVar) {
        try {
            if (this.o0 == null) {
                this.o0 = new HashMap();
            }
            final List<o0> listOn = nVar.on();
            if (view.getContext() == null) {
                ooVar.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_CONTEXT);
                return;
            }
            if (map != null && map.containsKey("is_dy_success")) {
                mn = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            mn = false;
            ListView listView = (ListView) view.findViewById(o("thinkup_order_view_lv"));
            GridView gridView = (GridView) view.findViewById(o("thinkup_order_view_h_lv"));
            ImageView imageView = (ImageView) view.findViewById(o("thinkup_order_view_iv_close"));
            com.thinkup.expressad.video.dynview.ordercamp.o.o oVar = new com.thinkup.expressad.video.dynview.ordercamp.o.o(listOn);
            if (nVar.oo() == 1) {
                if (listView != null) {
                    try {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = -1;
                            float fN = (nVar.n() - oom.m(o0n.m().on(), 720.0f)) / 2.0f;
                            int iM = oom.m(o0n.m().on(), 10.0f);
                            int i = (int) fN;
                            layoutParams.setMargins(iM, i, iM, i);
                            listView.setLayoutParams(layoutParams);
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    listView.setAdapter((ListAdapter) oVar);
                    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.thinkup.expressad.video.dynview.mm.o.7
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView<?> adapterView, View view2, int i2, long j) {
                            o.o(o.this, map, listOn, i2);
                        }
                    });
                }
            } else if (gridView != null) {
                int iO0 = (int) nVar.o0();
                int size = iO0 / listOn.size();
                int i2 = size / 9;
                int i3 = i2 / 2;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) gridView.getLayoutParams();
                layoutParams2.width = iO0 - (i2 * 2);
                gridView.setLayoutParams(layoutParams2);
                gridView.setColumnWidth((size - i2) - (i3 / 2));
                gridView.setHorizontalSpacing(i3);
                gridView.setStretchMode(0);
                gridView.setNumColumns(listOn.size());
                gridView.setAdapter((ListAdapter) oVar);
                gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.thinkup.expressad.video.dynview.mm.o.8
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView<?> adapterView, View view2, int i4, long j) {
                        o.o(o.this, map, listOn, i4);
                    }
                });
            }
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.dynview.mm.o.9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        o.m(o.this, map);
                    }
                });
            }
            if (ooVar != null) {
                ooVar.o(view, null);
            }
        } catch (Exception unused) {
            if (ooVar != null) {
                ooVar.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_VIEWOPTION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.expressad.video.dynview.n r33, android.view.View r34, final java.util.Map r35, com.thinkup.expressad.video.dynview.om.oo r36) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.dynview.mm.o.o(com.thinkup.expressad.video.dynview.n, android.view.View, java.util.Map, com.thinkup.expressad.video.dynview.om.oo):void");
    }

    /* renamed from: com.thinkup.expressad.video.dynview.mm.o$10, reason: invalid class name */
    public class AnonymousClass10 implements com.thinkup.expressad.foundation.on.o0.n {
        final /* synthetic */ ImageView m;
        final /* synthetic */ int o;

        public AnonymousClass10(int i, ImageView imageView) {
            this.o = i;
            this.m = imageView;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(final Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                int iO = mn.o(this.m.getContext(), "thinkup_icon_play_bg", mn.n);
                this.m.setBackgroundColor(Color.parseColor(o.this.m0));
                this.m.setImageResource(iO);
                this.m.setScaleType(ImageView.ScaleType.CENTER);
                return;
            }
            int i = this.o;
            if (i != 501 && i != 802) {
                this.m.setImageBitmap(bitmap);
            } else {
                com.thinkup.expressad.foundation.on.mo.o.m().execute(new Runnable() { // from class: com.thinkup.expressad.video.dynview.mm.o.10.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            final Bitmap bitmapO = m0.o(bitmap);
                            AnonymousClass10.this.m.post(new Runnable() { // from class: com.thinkup.expressad.video.dynview.mm.o.10.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass10.this.m.setImageBitmap(bitmapO);
                                }
                            });
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                });
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            try {
                int iO = mn.o(this.m.getContext(), "thinkup_icon_play_bg", mn.n);
                this.m.setBackgroundColor(Color.parseColor(o.this.m0));
                this.m.setImageResource(iO);
                this.m.setScaleType(ImageView.ScaleType.CENTER);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.dynview.mm.o$6, reason: invalid class name */
    public class AnonymousClass6 implements com.thinkup.expressad.video.dynview.mo.n.o {
        final /* synthetic */ Map m;
        final /* synthetic */ TextView o;

        public AnonymousClass6(TextView textView, Map map) {
            this.o = textView;
            this.m = map;
        }

        @Override // com.thinkup.expressad.video.dynview.mo.n.o
        public final void o(long j) {
            String str;
            o.this.nm = (int) (j / 1000);
            long j2 = o.this.nm;
            Context context = this.o.getContext();
            String strOo = no.oo(context);
            if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.mno) || strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.mnm)) {
                str = j2 + " " + context.getString(mn.o(context, "thinkup_cm_video_auto_play_after", "string"));
            } else if (strOo.startsWith("de")) {
                str = com.thinkup.expressad.video.dynview.o.o.m0n + j2 + " Sekunden";
            } else if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n00)) {
                str = j2 + com.thinkup.expressad.video.dynview.o.o.mo0;
            } else if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n0o)) {
                str = com.thinkup.expressad.video.dynview.o.o.moo + j2 + " secondes";
            } else if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n0m)) {
                str = " ثوان" + j2 + com.thinkup.expressad.video.dynview.o.o.mom;
            } else if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n0n)) {
                str = com.thinkup.expressad.video.dynview.o.o.mon + j2 + " секунд";
            } else {
                str = com.thinkup.expressad.video.dynview.o.o.m0m + j2 + " s";
            }
            this.o.setText(str);
            o.this.mm++;
        }

        @Override // com.thinkup.expressad.video.dynview.mo.n.o
        public final void o() {
            o.o(o.this, this.m);
        }
    }

    private void m(Map map) {
        if (map != null) {
            try {
                if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m0o) && (map.get(com.thinkup.expressad.video.dynview.o.o.m0o) instanceof com.thinkup.expressad.video.dynview.om.n)) {
                    ((com.thinkup.expressad.video.dynview.om.n) map.get(com.thinkup.expressad.video.dynview.o.o.m0o)).o();
                    m();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    private static int m(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private static void m(com.thinkup.expressad.video.dynview.n nVar, View view) {
        o.C0595o c0595oO = com.thinkup.expressad.video.dynview.on.o.o();
        c0595oO.o(nVar.oo()).o();
        if (nVar.oo() != 2 || nVar.o0() > nVar.n()) {
            c0595oO.o(nVar.o0()).m(nVar.n());
        } else {
            c0595oO.o(nVar.n()).m(nVar.o0());
        }
        if (view.getBackground() == null) {
            view.setBackgroundDrawable(c0595oO.m());
        }
    }

    private void m() {
        com.thinkup.expressad.video.dynview.mo.o.o.o().m();
        com.thinkup.expressad.video.dynview.mo.n.m mVar = this.n;
        if (mVar != null) {
            mVar.n();
            this.n = null;
        }
        com.thinkup.expressad.video.dynview.m.o.o().o = null;
        if (this.m != null) {
            this.m = null;
        }
        Map<String, Bitmap> map = this.o0;
        if (map != null) {
            if (map.entrySet() != null) {
                try {
                    Iterator<Map.Entry<String, Bitmap>> it = this.o0.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Bitmap> next = it.next();
                        if (next != null && next.getValue() != null && !next.getValue().isRecycled()) {
                            next.getValue().recycle();
                        }
                        it.remove();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.o0.clear();
        }
    }

    public static /* synthetic */ void m(o oVar, Map map) {
        if (map != null) {
            try {
                if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m0o) && (map.get(com.thinkup.expressad.video.dynview.o.o.m0o) instanceof com.thinkup.expressad.video.dynview.om.n)) {
                    ((com.thinkup.expressad.video.dynview.om.n) map.get(com.thinkup.expressad.video.dynview.o.o.m0o)).o();
                    oVar.m();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void o(com.thinkup.expressad.video.dynview.n nVar, View view, oo ooVar) {
        if (ooVar == null) {
            return;
        }
        if (nVar == null) {
            ooVar.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_VIEWOPTION);
            return;
        }
        try {
            ImageView imageView = (ImageView) view.findViewById(o("thinkup_iv_adbanner_bg"));
            if (imageView != null) {
                imageView.setBackgroundColor(Color.parseColor(this.mo));
            }
            ImageView imageView2 = (ImageView) view.findViewById(o("thinkup_iv_adbanner"));
            if (imageView2 != null) {
                imageView2.setBackgroundColor(Color.parseColor(this.mo));
            }
            ooVar.o(view, new ArrayList());
        } catch (Exception e) {
            e.getMessage();
            ooVar.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_VIEWOPTION);
        }
    }

    private void o(String str, Context context, View view, int i, Map map, o0 o0Var) throws IllegalAccessException, InstantiationException, ClassNotFoundException, NumberFormatException {
        FrameLayout.LayoutParams layoutParams;
        String strO = omm.o(str, com.thinkup.expressad.foundation.on.on.o.m.mnm);
        omm.o(str, com.thinkup.expressad.foundation.on.on.o.m.mnn);
        long j = !TextUtils.isEmpty(strO) ? Long.parseLong(strO) : 0L;
        if (j != 0) {
            if (map != null && map.containsKey("is_dy_success")) {
                mn = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            mn = false;
            TextView textView = (TextView) view.findViewById(o("thinkup_choice_one_countdown_tv"));
            if (textView != null) {
                textView.setTextSize(11.0f);
                textView.setTextColor(Color.parseColor(this.om));
                String str2 = this.on;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor(str2));
                gradientDrawable.setCornerRadius(oom.m(textView.getContext(), 12.0f));
                gradientDrawable.setStroke(oom.m(textView.getContext(), 1.0f), Color.parseColor(str2));
                textView.setBackgroundDrawable(gradientDrawable);
                if (i == 2 && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                    int iO0 = oom.o0(context);
                    int iM = oom.m(context, 10.0f);
                    layoutParams.setMargins(iM, iM, iO0, iM);
                }
                textView.setVisibility(0);
                textView.setOnClickListener(new AnonymousClass5(map));
                this.n0 = new AnonymousClass6(textView, map);
                com.thinkup.expressad.video.dynview.mo.n.m mVarO = new com.thinkup.expressad.video.dynview.mo.n.m().o(j * 1000).o().o(this.n0);
                this.n = mVarO;
                mVarO.m();
            }
            ImageView imageView = (ImageView) view.findViewById(o("thinkup_iv_link"));
            if (o0Var == null) {
                return;
            }
            if (o0Var.oon() != null) {
                o0Var.oon().o("");
            }
            if (imageView != null) {
                oom.o(imageView, o0Var, view.getContext(), true);
            }
        }
    }

    private void o(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        o(imageView, str, -1);
    }

    private void o(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        com.thinkup.expressad.foundation.on.o0.m.o(imageView.getContext()).o(str, new AnonymousClass10(i, imageView));
    }

    private void o(final String str, final ImageView imageView, final com.thinkup.expressad.video.dynview.n nVar, final View view) {
        com.thinkup.expressad.foundation.on.o0.m.o(imageView.getContext()).o(str, new com.thinkup.expressad.foundation.on.o0.n() { // from class: com.thinkup.expressad.video.dynview.mm.o.2
            @Override // com.thinkup.expressad.foundation.on.o0.n
            public final void o(String str2, String str3) {
            }

            @Override // com.thinkup.expressad.foundation.on.o0.n
            public final void o(Bitmap bitmap, String str2) {
                ImageView imageView2;
                if (bitmap == null || bitmap.isRecycled() || (imageView2 = imageView) == null) {
                    return;
                }
                imageView2.setImageBitmap(bitmap);
                if (o.this.o0 != null) {
                    o.this.o0.put(com.thinkup.expressad.foundation.m0.o0n.o(str), bitmap);
                    o.o(o.this, nVar, view);
                }
            }
        });
        try {
            Bitmap bitmapO = o();
            if (bitmapO == null || bitmapO.isRecycled()) {
                return;
            }
            m(nVar, view);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static void o(ListView listView, com.thinkup.expressad.video.dynview.n nVar) {
        if (listView == null || nVar == null) {
            return;
        }
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = -1;
            float fN = (nVar.n() - oom.m(o0n.m().on(), 720.0f)) / 2.0f;
            int iM = oom.m(o0n.m().on(), 10.0f);
            int i = (int) fN;
            layoutParams.setMargins(iM, i, iM, i);
            listView.setLayoutParams(layoutParams);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void o(Map map) {
        if (map != null) {
            try {
                if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m00) && (map.get(com.thinkup.expressad.video.dynview.o.o.m00) instanceof com.thinkup.expressad.video.dynview.om.o0)) {
                    ((com.thinkup.expressad.video.dynview.om.o0) map.get(com.thinkup.expressad.video.dynview.o.o.m00)).o();
                    m();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    private void o(Map map, List<o0> list, int i) {
        if (map == null || list == null || list.size() <= 1) {
            return;
        }
        if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m00) && (map.get(com.thinkup.expressad.video.dynview.o.o.m00) instanceof com.thinkup.expressad.video.dynview.om.o0)) {
            com.thinkup.expressad.video.dynview.om.o0 o0Var = (com.thinkup.expressad.video.dynview.om.o0) map.get(com.thinkup.expressad.video.dynview.o.o.m00);
            if (o0Var != null) {
                o0Var.o(list.get(i));
            }
            m();
            return;
        }
        if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m0o) && (map.get(com.thinkup.expressad.video.dynview.o.o.m0o) instanceof com.thinkup.expressad.video.dynview.om.n)) {
            com.thinkup.expressad.video.dynview.om.n nVar = (com.thinkup.expressad.video.dynview.om.n) map.get(com.thinkup.expressad.video.dynview.o.o.m0o);
            if (nVar != null) {
                nVar.o(list.get(i), i);
            }
            m();
        }
    }

    private void o(com.thinkup.expressad.video.dynview.n nVar, View view) {
        Map<String, Bitmap> map = this.o0;
        if (map == null || map.size() <= 1) {
            return;
        }
        new com.thinkup.expressad.video.dynview.m0.m();
        Map<String, Bitmap> map2 = this.o0;
        if (view != null) {
            com.thinkup.expressad.video.dynview.mo.o.o.o().o(map2, nVar, view);
        }
    }

    private static int o(String str) {
        return mn.o(o0n.m().on(), str, "id");
    }

    private Bitmap o() {
        Bitmap bitmapCreateBitmap = null;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
            bitmapCreateBitmap.eraseColor(Color.parseColor(this.mo));
            return bitmapCreateBitmap;
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
            return bitmapCreateBitmap;
        }
    }

    public static /* synthetic */ void o(o oVar, Map map, List list, int i) {
        if (map == null || list == null || list.size() <= 1) {
            return;
        }
        if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m00) && (map.get(com.thinkup.expressad.video.dynview.o.o.m00) instanceof com.thinkup.expressad.video.dynview.om.o0)) {
            com.thinkup.expressad.video.dynview.om.o0 o0Var = (com.thinkup.expressad.video.dynview.om.o0) map.get(com.thinkup.expressad.video.dynview.o.o.m00);
            if (o0Var != null) {
                o0Var.o((o0) list.get(i));
            }
            oVar.m();
            return;
        }
        if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m0o) && (map.get(com.thinkup.expressad.video.dynview.o.o.m0o) instanceof com.thinkup.expressad.video.dynview.om.n)) {
            com.thinkup.expressad.video.dynview.om.n nVar = (com.thinkup.expressad.video.dynview.om.n) map.get(com.thinkup.expressad.video.dynview.o.o.m0o);
            if (nVar != null) {
                nVar.o((o0) list.get(i), i);
            }
            oVar.m();
        }
    }

    public static /* synthetic */ void o(o oVar, Map map) {
        if (map != null) {
            try {
                if (map.containsKey(com.thinkup.expressad.video.dynview.o.o.m00) && (map.get(com.thinkup.expressad.video.dynview.o.o.m00) instanceof com.thinkup.expressad.video.dynview.om.o0)) {
                    ((com.thinkup.expressad.video.dynview.om.o0) map.get(com.thinkup.expressad.video.dynview.o.o.m00)).o();
                    oVar.m();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public static /* synthetic */ void o(o oVar, com.thinkup.expressad.video.dynview.n nVar, View view) {
        Map<String, Bitmap> map = oVar.o0;
        if (map == null || map.size() <= 1) {
            return;
        }
        new com.thinkup.expressad.video.dynview.m0.m();
        Map<String, Bitmap> map2 = oVar.o0;
        if (view != null) {
            com.thinkup.expressad.video.dynview.mo.o.o.o().o(map2, nVar, view);
        }
    }
}
