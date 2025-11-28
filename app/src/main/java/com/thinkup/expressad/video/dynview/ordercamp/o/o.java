package com.thinkup.expressad.video.dynview.ordercamp.o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o0.n;
import com.thinkup.expressad.video.dynview.m0.m;
import com.thinkup.expressad.video.dynview.widget.TUImageView;
import com.thinkup.expressad.video.dynview.widget.TULevelLayoutView;
import com.thinkup.expressad.video.dynview.widget.TURotationView;
import com.thinkup.expressad.video.dynview.widget.TUTextView;
import com.thinkup.expressad.videocommon.view.RoundImageView;
import java.util.List;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class o extends BaseAdapter {
    private static final String m = "OrderCampAdapter";
    private static final String m0 = "thinkup_lv_icon_iv";
    private static final String mm = "thinkup_lv_tv_install";
    private static final String mn = "thinkup_lv_sv_starlevel";
    private static final String mo = "thinkup_lv_title_tv";
    private static final String n0 = "thinkup_lv_sv_heat_level";
    private static final String nm = "thinkup_lv_desc_tv";
    private static final String nn = "thinkup_iv_flag";
    private static final String no = "thinkup_lv_ration";
    public static final String o = "template_config.json";
    private static final String o00 = "thinkup_order_viewed_tv";
    private static final String o0m = "thinkup_lv_iv_burl";
    private static final String o0n = "501";
    private static final String o0o = "thinkup_order_layout_item";
    private static final String om = "thinkup_lv_item_rl";
    private static final String on = "thinkup_lv_iv";
    private static final String oo0 = "\\.xml";
    private static final String oom = "_item.xml";
    private static final String ooo = "\\/xml";
    private boolean n = false;
    private C0596o o0;
    private List<o0> oo;

    /* renamed from: com.thinkup.expressad.video.dynview.ordercamp.o.o$2 */
    public class AnonymousClass2 implements n {
        final /* synthetic */ Context o;

        public AnonymousClass2(Context context) {
            this.o = context;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            try {
                int iM = oom.m(this.o, 12.0f);
                o.this.o0.mm.getLayoutParams().height = iM;
                o.this.o0.mm.getLayoutParams().width = (int) (iM * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()));
                o.this.o0.mm.setImageBitmap(bitmap);
                o.this.o0.mm.setBackgroundColor(1426063360);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.dynview.ordercamp.o.o$o */
    public static class C0596o {
        TURotationView m;
        TextView m0;
        ImageView mm;
        TULevelLayoutView mo;
        TUImageView n;
        RelativeLayout o;
        RoundImageView o0;
        TextView om;
        TextView on;
        TextView oo;
    }

    public o(List<o0> list) {
        this.oo = list;
    }

    private View m() {
        View viewInflate = LayoutInflater.from(o0n.m().on()).inflate(mn.o(o0n.m().on().getApplicationContext(), o0o, "layout"), (ViewGroup) null);
        C0596o c0596o = new C0596o();
        this.o0 = c0596o;
        c0596o.n = (TUImageView) viewInflate.findViewById(m(on));
        this.o0.o0 = (RoundImageView) viewInflate.findViewById(m(m0));
        this.o0.mo = (TULevelLayoutView) viewInflate.findViewById(m(mn));
        this.o0.m = (TURotationView) viewInflate.findViewById(m(no));
        viewInflate.setTag(this.o0);
        return viewInflate;
    }

    private static int n(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private int o0(String str) {
        return this.n ? n(str) : m(str);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<o0> list = this.oo;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.oo.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        List<o0> list = this.oo;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        try {
            if (view == null) {
                View viewInflate = LayoutInflater.from(o0n.m().on()).inflate(mn.o(o0n.m().on().getApplicationContext(), o0o, "layout"), (ViewGroup) null);
                C0596o c0596o = new C0596o();
                this.o0 = c0596o;
                c0596o.n = (TUImageView) viewInflate.findViewById(m(on));
                this.o0.o0 = (RoundImageView) viewInflate.findViewById(m(m0));
                this.o0.mo = (TULevelLayoutView) viewInflate.findViewById(m(mn));
                this.o0.m = (TURotationView) viewInflate.findViewById(m(no));
                viewInflate.setTag(this.o0);
                view = viewInflate;
            } else {
                this.o0 = (C0596o) view.getTag();
            }
            this.o0.o = (RelativeLayout) view.findViewById(o0(om));
            this.o0.oo = (TextView) view.findViewById(o0(mo));
            this.o0.on = (TextView) view.findViewById(o0(mm));
            this.o0.om = (TextView) view.findViewById(o0(nm));
            this.o0.mm = (ImageView) view.findViewById(o0(nn));
            this.o0.m0 = (TextView) view.findViewById(o0(o00));
            List<o0> list = this.oo;
            if (list != null && this.o0 != null && list.size() != 0) {
                TUImageView tUImageView = this.o0.n;
                if (tUImageView != null) {
                    o(tUImageView, this.oo.get(i).onoo(), false);
                }
                RoundImageView roundImageView = this.o0.o0;
                if (roundImageView != null) {
                    roundImageView.setBorderRadius(25);
                    o(this.o0.o0, this.oo.get(i).ono0(), true);
                }
                double dOmnm = this.oo.get(i).omnm();
                if (dOmnm <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                    dOmnm = 5.0d;
                }
                TULevelLayoutView tULevelLayoutView = this.o0.mo;
                if (tULevelLayoutView != null) {
                    tULevelLayoutView.setRatingAndUser(dOmnm, this.oo.get(i).omnn());
                    this.o0.mo.setOrientation(0);
                }
                TURotationView tURotationView = this.o0.m;
                if (tURotationView != null) {
                    tURotationView.setWidthRatio(1.0f);
                    this.o0.m.setHeightRatio(1.0f);
                    this.o0.m.setAutoscroll(false);
                }
                TUImageView tUImageView2 = this.o0.n;
                if (tUImageView2 != null) {
                    tUImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                }
            }
            if (this.o0 != null) {
                o0 o0Var = this.oo.get(i);
                if (this.o0.oo != null) {
                    this.o0.oo.setText(o0Var.on0m());
                }
                if (this.o0.om != null) {
                    this.o0.om.setText(o0Var.on0n());
                }
                TextView textView = this.o0.on;
                if (textView != null) {
                    String str = o0Var.nomm;
                    if (textView instanceof TUTextView) {
                        new m();
                        ((TUTextView) this.o0.on).setObjectAnimator(m.n(this.o0.on));
                    }
                    this.o0.on.setText(str);
                }
                if (this.o0.mm != null) {
                    try {
                        Locale.getDefault().getLanguage();
                        Context contextOn = o0n.m().on();
                        oom.o(this.o0.mm, o0Var, o0n.m().on(), false);
                        com.thinkup.expressad.foundation.on.o0.m.o(contextOn).o(o0Var.ooom(), new AnonymousClass2(contextOn));
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
                if (this.o0.m0 != null) {
                    try {
                        this.o0.m0.setText(o0n.m().on().getResources().getString(mn.o(o0n.m().on(), "thinkup_reward_viewed_text_str", "string")));
                        this.o0.m0.setVisibility(0);
                    } catch (Exception e2) {
                        e2.getMessage();
                    }
                }
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
        return view;
    }

    private void o(int i) throws Resources.NotFoundException {
        List<o0> list = this.oo;
        if (list == null || this.o0 == null || list.size() == 0) {
            return;
        }
        TUImageView tUImageView = this.o0.n;
        if (tUImageView != null) {
            o(tUImageView, this.oo.get(i).onoo(), false);
        }
        RoundImageView roundImageView = this.o0.o0;
        if (roundImageView != null) {
            roundImageView.setBorderRadius(25);
            o(this.o0.o0, this.oo.get(i).ono0(), true);
        }
        double dOmnm = this.oo.get(i).omnm();
        if (dOmnm <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            dOmnm = 5.0d;
        }
        TULevelLayoutView tULevelLayoutView = this.o0.mo;
        if (tULevelLayoutView != null) {
            tULevelLayoutView.setRatingAndUser(dOmnm, this.oo.get(i).omnn());
            this.o0.mo.setOrientation(0);
        }
        TURotationView tURotationView = this.o0.m;
        if (tURotationView != null) {
            tURotationView.setWidthRatio(1.0f);
            this.o0.m.setHeightRatio(1.0f);
            this.o0.m.setAutoscroll(false);
        }
        TUImageView tUImageView2 = this.o0.n;
        if (tUImageView2 != null) {
            tUImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
        }
    }

    /* renamed from: com.thinkup.expressad.video.dynview.ordercamp.o.o$1 */
    public class AnonymousClass1 implements n {
        final /* synthetic */ boolean m;
        final /* synthetic */ ImageView o;

        public AnonymousClass1(ImageView imageView, boolean z) {
            imageView = imageView;
            z = z;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            } catch (Throwable th) {
                th.getMessage();
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            if (z) {
                imageView.setVisibility(8);
            }
        }
    }

    private static int m(String str) {
        return mn.o(o0n.m().on().getApplicationContext(), str, "id");
    }

    private void m(int i) {
        if (this.o0 != null) {
            o0 o0Var = this.oo.get(i);
            if (this.o0.oo != null) {
                this.o0.oo.setText(o0Var.on0m());
            }
            if (this.o0.om != null) {
                this.o0.om.setText(o0Var.on0n());
            }
            TextView textView = this.o0.on;
            if (textView != null) {
                String str = o0Var.nomm;
                if (textView instanceof TUTextView) {
                    new m();
                    ((TUTextView) this.o0.on).setObjectAnimator(m.n(this.o0.on));
                }
                this.o0.on.setText(str);
            }
            if (this.o0.mm != null) {
                try {
                    Locale.getDefault().getLanguage();
                    Context contextOn = o0n.m().on();
                    oom.o(this.o0.mm, o0Var, o0n.m().on(), false);
                    com.thinkup.expressad.foundation.on.o0.m.o(contextOn).o(o0Var.ooom(), new AnonymousClass2(contextOn));
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            if (this.o0.m0 != null) {
                try {
                    this.o0.m0.setText(o0n.m().on().getResources().getString(mn.o(o0n.m().on(), "thinkup_reward_viewed_text_str", "string")));
                    this.o0.m0.setVisibility(0);
                } catch (Exception e2) {
                    e2.getMessage();
                }
            }
        }
    }

    private void o(View view) {
        this.o0.o = (RelativeLayout) view.findViewById(o0(om));
        this.o0.oo = (TextView) view.findViewById(o0(mo));
        this.o0.on = (TextView) view.findViewById(o0(mm));
        this.o0.om = (TextView) view.findViewById(o0(nm));
        this.o0.mm = (ImageView) view.findViewById(o0(nn));
        this.o0.m0 = (TextView) view.findViewById(o0(o00));
    }

    private void o(ImageView imageView, String str, boolean z) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.thinkup.expressad.foundation.on.o0.m.o(imageView.getContext()).o(str, new n() { // from class: com.thinkup.expressad.video.dynview.ordercamp.o.o.1
                final /* synthetic */ boolean m;
                final /* synthetic */ ImageView o;

                public AnonymousClass1(ImageView imageView2, boolean z2) {
                    imageView = imageView2;
                    z = z2;
                }

                @Override // com.thinkup.expressad.foundation.on.o0.n
                public final void o(Bitmap bitmap, String str2) {
                    try {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        imageView.setImageBitmap(bitmap);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }

                @Override // com.thinkup.expressad.foundation.on.o0.n
                public final void o(String str2, String str22) {
                    if (z) {
                        imageView.setVisibility(8);
                    }
                }
            });
        } else if (z2) {
            imageView2.setVisibility(8);
        }
    }

    private static int o(String str) {
        return mn.o(o0n.m().on().getApplicationContext(), str, "layout");
    }

    private View o() {
        View viewInflate = LayoutInflater.from(o0n.m().on()).inflate(mn.o(o0n.m().on().getApplicationContext(), o0o, "layout"), (ViewGroup) null);
        C0596o c0596o = new C0596o();
        this.o0 = c0596o;
        c0596o.n = (TUImageView) viewInflate.findViewById(m(on));
        this.o0.o0 = (RoundImageView) viewInflate.findViewById(m(m0));
        this.o0.mo = (TULevelLayoutView) viewInflate.findViewById(m(mn));
        this.o0.m = (TURotationView) viewInflate.findViewById(m(no));
        viewInflate.setTag(this.o0);
        return viewInflate;
    }
}
