package com.bytedance.sdk.openadsdk.core.rlu.kg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.dx;
import com.bytedance.sdk.openadsdk.core.widget.ud;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes4.dex */
public class hm extends rb {
    private ColorStateList afz;
    private final Rect an;
    private int bfa;
    private final int bgy;
    private ImageView deg;
    private final Rect dpn;
    private TextView ei;
    private float fa;
    private final mve fe;
    private ImageView fqt;
    private TextView fsb;
    private int gaw;
    private final View.OnTouchListener gs;
    private int hb;
    private ColorStateList ibh;
    private final int ig;
    private ImageView kee;
    private TextView kwc;
    private boolean kwn;
    private boolean ln;
    private float lz;
    private final ud mcr;
    private final Rect ncz;
    private TextView np;
    private float oot;
    private View pjf;
    private View ps;
    private View qhf;
    private int qn;
    private float rns;
    private float rrd;
    private ImageView swx;
    private int uws;
    private final Rect uz;
    private final Rect vts;
    private TextView wc;
    private SeekBar xtn;
    private TextView yws;
    private ColorStateList yx;
    private TextView zk;
    private int zz;

    public hm(Context context, ViewGroup viewGroup, boolean z, int i, jz jzVar, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar, boolean z2) {
        super(context, viewGroup, z, i, jzVar, gffVar, z2);
        this.fe = new mve(this);
        this.ln = false;
        this.kwn = false;
        this.hb = 0;
        this.zz = 0;
        this.uws = 0;
        this.qn = 0;
        this.gaw = 0;
        this.vts = new Rect();
        this.ncz = new Rect();
        this.bfa = 0;
        this.gs = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.7
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        };
        this.dpn = new Rect();
        this.uz = new Rect();
        this.an = new Rect();
        this.ke = rmu.fxn().getApplicationContext();
        hm(z2);
        this.gff = viewGroup;
        this.ums = z;
        ud udVar = new ud(this);
        this.mcr = udVar;
        udVar.fxn(this.ums);
        DisplayMetrics displayMetrics = this.ke.getResources().getDisplayMetrics();
        this.bgy = displayMetrics.widthPixels;
        this.ig = displayMetrics.heightPixels;
        this.bx = i;
        this.ci = gffVar;
        this.uhw = jzVar;
        hm(8);
        fxn(context, this.gff);
        hm();
        mvp();
    }

    private void ke() {
        TextView textView = this.kwc;
        if (textView != null) {
            textView.setTextSize(0, this.fa);
            ColorStateList colorStateList = this.ibh;
            if (colorStateList != null) {
                this.kwc.setTextColor(colorStateList);
            }
            this.kwc.setAlpha(this.rrd);
            this.kwc.setShadowLayer(wc.kg(this.ke, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.jz.sg(this.ke, "tt_72000000"));
            TextView textView2 = this.kwc;
            Rect rect = this.dpn;
            wc.fxn(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.fsb;
        if (textView3 != null) {
            textView3.setTextSize(0, this.lz);
            ColorStateList colorStateList2 = this.yx;
            if (colorStateList2 != null) {
                this.fsb.setTextColor(colorStateList2);
            }
            this.fsb.setAlpha(this.oot);
            this.fsb.setShadowLayer(wc.kg(this.ke, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.jz.sg(this.ke, "tt_72000000"));
            TextView textView4 = this.fsb;
            Rect rect2 = this.uz;
            wc.fxn(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.fqt;
        if (imageView != null) {
            Rect rect3 = this.an;
            wc.fxn(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.fqt;
        if (imageView2 != null) {
            imageView2.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this.ke, "tt_enlarge_video"));
        }
        TextView textView5 = this.zk;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.afz;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.zk.setAlpha(this.rns);
            TextView textView6 = this.zk;
            Rect rect4 = this.uz;
            wc.fxn(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.qhf;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.bfa;
            this.qhf.setLayoutParams(layoutParams);
            this.qhf.setBackground(dgx.fxn(this.ke, "tt_video_black_desc_gradient"));
        }
        kg(false, true);
    }

    private void uhw() {
        DisplayMetrics displayMetrics = this.ke.getResources().getDisplayMetrics();
        TextView textView = this.kwc;
        if (textView != null) {
            this.fa = textView.getTextSize();
            this.kwc.setTextSize(2, 14.0f);
            ColorStateList textColors = this.kwc.getTextColors();
            this.ibh = textColors;
            if (textColors != null) {
                this.kwc.setTextColor(-1);
            }
            this.rrd = this.kwc.getAlpha();
            this.kwc.setAlpha(0.85f);
            this.kwc.setShadowLayer(0.0f, wc.kg(this.ke, 0.5f), wc.kg(this.ke, 0.5f), com.bytedance.sdk.component.utils.jz.sg(this.ke, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.kwc.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.dpn.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                wc.fxn(this.kwc, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.dpn.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.dpn.bottom);
            }
        }
        TextView textView2 = this.fsb;
        if (textView2 != null) {
            this.lz = textView2.getTextSize();
            this.fsb.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.fsb.getTextColors();
            this.yx = textColors2;
            if (textColors2 != null) {
                this.fsb.setTextColor(-1);
            }
            this.oot = this.fsb.getAlpha();
            this.fsb.setAlpha(0.85f);
            this.fsb.setShadowLayer(0.0f, wc.kg(this.ke, 0.5f), wc.kg(this.ke, 0.5f), com.bytedance.sdk.component.utils.jz.sg(this.ke, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.fsb.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.uz.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.fsb;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.uz;
                wc.fxn(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.fqt;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.an.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.fqt;
                Rect rect2 = this.an;
                wc.fxn(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.an.bottom);
            }
        }
        ImageView imageView3 = this.fqt;
        if (imageView3 != null) {
            imageView3.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this.ke, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.zk;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.afz = textColors3;
            if (textColors3 != null) {
                this.zk.setTextColor(-1);
            }
            this.rns = this.zk.getAlpha();
            this.zk.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.zk.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.ncz.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.zk;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.uz;
                wc.fxn(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.qhf;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.bfa = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.qhf.setLayoutParams(layoutParams5);
            this.qhf.setBackgroundResource(com.bytedance.sdk.component.utils.jz.hm(this.ke, "tt_shadow_fullscreen_top"));
        }
        kg(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void bh() {
        this.fe.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb, com.bytedance.sdk.openadsdk.core.widget.dx.kg
    public void dgx() {
        fxn(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb, com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void fxn(Object obj, WeakReference weakReference, boolean z) {
        fxn((jz) obj, (WeakReference<Context>) weakReference, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void gff(boolean z) {
        TextView textView = this.wc;
        if (textView != null) {
            wc.fxn((View) textView, (!this.ums && z) ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb, com.bytedance.sdk.openadsdk.core.widget.dx.kg
    public boolean hie() {
        return this.ln;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    @SuppressLint({"ClickableViewAccessibility"})
    public void hm() {
        super.hm();
        this.mcr.fxn(this.gff);
        wc.fxn((View) this.swx, (this.ums || (this.bx & 1) == 1) ? 8 : 0);
        this.swx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (hm.this.xdg()) {
                    hm hmVar = hm.this;
                    hmVar.zn.gff(hmVar, view);
                }
            }
        });
        wc.fxn((View) this.yws, (!this.ums || (this.bx & 2) == 2) ? 0 : 8);
        this.yws.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (hm.this.xdg()) {
                    hm hmVar = hm.this;
                    hmVar.zn.hm(hmVar, view);
                }
            }
        });
        this.kee.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (hm.this.xdg()) {
                    hm hmVar = hm.this;
                    hmVar.zn.rb(hmVar, view);
                }
            }
        });
        this.deg.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                hm.this.kg(false, true);
                hm.this.tw();
                hm.this.sg();
                hm.this.xdg();
            }
        });
        this.fqt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (hm.this.xdg()) {
                    hm hmVar = hm.this;
                    hmVar.zn.kg(hmVar, view);
                }
            }
        });
        this.xtn.setThumbOffset(0);
        this.xtn.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.hm.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (hm.this.xdg()) {
                    hm hmVar = hm.this;
                    hmVar.zn.fxn(hmVar, i, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!hm.this.ln && hm.this.ke != null) {
                    seekBar.setThumb(dgx.fxn(rmu.fxn(), "tt_seek_thumb_press"));
                }
                if (hm.this.xdg()) {
                    seekBar.setThumbOffset(0);
                    hm hmVar = hm.this;
                    hmVar.zn.kg(hmVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!hm.this.ln && hm.this.ke != null) {
                    seekBar.setThumb(dgx.fxn(rmu.fxn(), "tt_seek_thumb_normal"));
                }
                if (hm.this.xdg()) {
                    seekBar.setThumbOffset(0);
                    hm hmVar = hm.this;
                    hmVar.zn.fxn(hmVar, seekBar.getProgress());
                }
            }
        });
        this.xtn.setOnTouchListener(this.gs);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void jq() {
        this.xtn.setProgress(0);
        this.xtn.setSecondaryProgress(0);
        this.fsb.setText(com.bytedance.sdk.component.utils.jz.fxn(this.ke, "tt_00_00"));
        this.kwc.setText(com.bytedance.sdk.component.utils.jz.fxn(this.ke, "tt_00_00"));
        hm(8);
        if (bx()) {
            this.hm.setVisibility(8);
        }
        ImageView imageView = this.tw;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        hm(8);
        wc.fxn(this.pjf, 8);
        wc.fxn(this.hie, 8);
        wc.fxn((View) this.dgx, 8);
        wc.fxn(this.mvp, 8);
        wc.fxn((View) this.rlu, 8);
        wc.fxn((View) this.zu, 8);
        wc.fxn((View) this.ckl, 8);
        dx dxVar = this.mve;
        if (dxVar != null) {
            dxVar.fxn(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void kg(boolean z) {
        int i = hie() ? this.ig : this.rmu;
        int iKg = hie() ? this.bgy : this.je;
        if (this.dx <= 0 || this.ud <= 0 || i <= 0) {
            return;
        }
        if (!ums() && !hie() && (this.bx & 8) != 8) {
            iKg = wc.kg(this.ke, 228.0f);
        }
        int i2 = this.ud;
        int i3 = this.dx;
        int i4 = (int) (i3 * ((i * 1.0f) / i2));
        if (i4 > iKg) {
            i = (int) (i2 * ((iKg * 1.0f) / i3));
        } else {
            iKg = i4;
        }
        if (!z && !hie()) {
            i = this.rmu;
            iKg = this.je;
        }
        this.hm.fxn(i, iKg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void rb() {
        this.fe.removeMessages(1);
        this.fe.sendMessageDelayed(this.fe.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void sg() {
        jz jzVar;
        wc.bh(this.bh);
        wc.bh(this.f20162sg);
        wc.rb(this.ps);
        if (this.tw != null && (jzVar = this.uhw) != null && jzVar.zc() != null && this.uhw.zc().hie() != null) {
            wc.bh(this.tw);
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.uhw.zc().hie(), this.uhw.zc().gff(), this.uhw.zc().kg(), this.tw, this.uhw);
        }
        if (this.rb.getVisibility() == 0) {
            wc.fxn((View) this.rb, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void tw() {
        wc.rb(this.bh);
        wc.rb(this.ps);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(Context context, View view) {
        super.fxn(context, view);
        this.yws = (TextView) view.findViewById(xdg.gq);
        this.swx = (ImageView) view.findViewById(xdg.ib);
        this.qhf = view.findViewById(xdg.rhk);
        this.kee = (ImageView) view.findViewById(xdg.mq);
        this.wc = (TextView) view.findViewById(xdg.nu);
        this.zk = (TextView) view.findViewById(xdg.izz);
        this.ei = (TextView) view.findViewById(xdg.pek);
        this.ps = view.findViewById(xdg.on);
        this.deg = (ImageView) view.findViewById(xdg.gb);
        TextView textView = (TextView) view.findViewById(xdg.iqs);
        this.np = textView;
        textView.setText(com.bytedance.sdk.component.utils.jz.fxn(context, "tt_video_retry_des_txt"));
        this.xtn = (SeekBar) view.findViewById(xdg.ctw);
        this.fsb = (TextView) view.findViewById(xdg.rp);
        this.kwc = (TextView) view.findViewById(xdg.ta);
        this.pjf = view.findViewById(xdg.um);
        this.fqt = (ImageView) view.findViewById(xdg.asy);
        this.jq = view.findViewById(xdg.op);
    }

    private void rb(boolean z) {
        if (z) {
            uhw();
        } else {
            ke();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void kg(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = this.gff) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.ln = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.gff.getLayoutParams();
        marginLayoutParams.width = this.uws;
        marginLayoutParams.height = this.qn;
        marginLayoutParams.leftMargin = this.zz;
        marginLayoutParams.topMargin = this.hb;
        this.gff.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.gaw);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.vts;
            wc.fxn(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        kg(true);
        this.fqt.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this.ke, "tt_enlarge_video"));
        this.xtn.setThumb(dgx.fxn(this.ke, "tt_seek_thumb_normal"));
        this.xtn.setThumbOffset(0);
        com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn((View) this.gff, true);
        rb(this.ln);
        wc.fxn(this.qhf, 8);
        if ((this.bx & 2) == 2) {
            wc.fxn((View) this.yws, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(String str) {
        TextView textView = this.wc;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.zk;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(int i) {
        View view = this.pjf;
        if (view == null || view.getVisibility() != 0) {
            this.xtn.setProgress(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(long j, long j2) {
        this.fsb.setText(com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(j2));
        this.kwc.setText(com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(j));
        this.xtn.setProgress(com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(j, j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb, com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg
    public void fxn() {
        fxn(false, this.ums);
        ud();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(long j) {
        this.kwc.setText(com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(j));
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    @SuppressLint({"ClickableViewAccessibility"})
    public void fxn(jz jzVar, WeakReference<Context> weakReference, boolean z) {
        String strCtw;
        String strFxn;
        jz jzVar2;
        if (jzVar == null) {
            return;
        }
        fxn(this.gff, rmu.fxn());
        fxn(false, this.ums);
        wc.fxn(this.hie, 0);
        wc.fxn((View) this.dgx, 0);
        wc.fxn(this.mvp, 0);
        if (this.dgx != null && (jzVar2 = this.uhw) != null && jzVar2.zc() != null && this.uhw.zc().hie() != null) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.uhw.zc().hie(), this.uhw.zc().gff(), this.uhw.zc().kg(), this.dgx, this.uhw);
        }
        if (!TextUtils.isEmpty(jzVar.qx())) {
            strCtw = jzVar.qx();
        } else if (!TextUtils.isEmpty(jzVar.ta())) {
            strCtw = jzVar.ta();
        } else if (!TextUtils.isEmpty(jzVar.ctw())) {
            strCtw = jzVar.ctw();
        } else {
            strCtw = "";
        }
        jz jzVar3 = this.uhw;
        if (jzVar3 != null && jzVar3.ib() != null && this.uhw.ib().fxn() != null) {
            wc.fxn((View) this.rlu, 0);
            wc.fxn((View) this.zu, 4);
            if (this.rlu != null) {
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.uhw.ib(), this.rlu, jzVar);
                this.rlu.setOnClickListener(this.rz);
                this.rlu.setOnTouchListener(this.rz);
            }
        } else if (!TextUtils.isEmpty(strCtw)) {
            wc.fxn((View) this.rlu, 4);
            wc.fxn((View) this.zu, 0);
            TextView textView = this.zu;
            if (textView != null) {
                textView.setText(strCtw.substring(0, 1));
                this.zu.setOnClickListener(this.rz);
                this.zu.setOnTouchListener(this.rz);
            }
        }
        if (this.ckl != null && !TextUtils.isEmpty(strCtw)) {
            this.ckl.setText(strCtw);
        }
        wc.fxn((View) this.ckl, 0);
        wc.fxn((View) this.xdg, 0);
        int iLu = jzVar.lu();
        if (iLu == 4) {
            strFxn = com.bytedance.sdk.component.utils.jz.fxn(this.ke, "tt_video_download_apk");
        } else if (iLu != 5) {
            strFxn = com.bytedance.sdk.component.utils.jz.fxn(this.ke, "tt_video_mobile_go_detail");
        } else {
            strFxn = com.bytedance.sdk.component.utils.jz.fxn(this.ke, "tt_video_dial_phone");
        }
        TextView textView2 = this.xdg;
        if (textView2 != null) {
            textView2.setText(strFxn);
            this.xdg.setOnClickListener(this.rz);
            this.xdg.setOnTouchListener(this.rz);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public boolean kg(int i) {
        SeekBar seekBar = this.xtn;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.gff.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.ln = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.gff.getLayoutParams();
            this.zz = marginLayoutParams.leftMargin;
            this.hb = marginLayoutParams.topMargin;
            this.uws = marginLayoutParams.width;
            this.qn = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.gff.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.gaw = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.vts.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                wc.fxn(viewGroup, 0, 0, 0, 0);
            }
            kg(true);
            this.fqt.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this.ke, "tt_shrink_video"));
            this.xtn.setThumb(dgx.fxn(this.ke, "tt_seek_thumb_fullscreen_selector"));
            this.xtn.setThumbOffset(0);
            com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn((View) this.gff, false);
            rb(this.ln);
            wc.fxn(this.qhf, 8);
            if (!this.ums) {
                wc.fxn((View) this.swx, 8);
                wc.fxn((View) this.yws, 8);
            } else if ((this.bx & 1) == 1) {
                wc.fxn((View) this.swx, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb, com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        if (message.what != 1) {
            return;
        }
        dgx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(boolean z, boolean z2, boolean z3) {
        wc.fxn(this.pjf, 0);
        if (this.ln) {
            wc.fxn(this.qhf, 0);
            wc.fxn((View) this.zk, 0);
        } else if (z3) {
            wc.fxn(this.qhf, 8);
        }
        wc.fxn((View) this.rb, (!z || this.bh.getVisibility() == 0) ? 8 : 0);
        if (!this.ums && !this.ln) {
            if ((this.bx & 1) != 1 && !z3) {
                wc.fxn((View) this.swx, 0);
            }
            wc.fxn((View) this.yws, z3 ? 8 : 0);
        }
        wc.fxn((View) this.fsb, 0);
        wc.fxn((View) this.kwc, 0);
        wc.fxn((View) this.xtn, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb
    public void fxn(boolean z, boolean z2) {
        wc.fxn(this.pjf, 8);
        wc.fxn(this.qhf, 8);
        wc.fxn((View) this.rb, 8);
        if (!this.ums && !this.ln) {
            wc.fxn((View) this.swx, 8);
            if ((this.bx & 2) != 2) {
                wc.fxn((View) this.yws, 8);
            }
        } else if ((this.bx & 1) == 1) {
            wc.fxn((View) this.swx, 8);
        }
        if (z2) {
            wc.fxn((View) this.swx, 8);
            wc.fxn((View) this.yws, 8);
        }
        gff(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.rb, com.bytedance.sdk.openadsdk.core.widget.ud.fxn
    public void fxn(View view, boolean z) {
        if (hie()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            jz jzVar = this.uhw;
            if (jzVar != null && !TextUtils.isEmpty(jzVar.ta())) {
                fxn(this.uhw.ta());
            }
            this.ei.setText(str);
        } else {
            fxn("");
            this.ei.setText("");
        }
        if (this.ggo) {
            return;
        }
        gff(this.ums && !this.ln);
        if (xdg()) {
            this.zn.fxn(this, view, true, this.bh.getVisibility() != 0);
        }
    }
}
