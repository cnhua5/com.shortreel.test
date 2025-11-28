package com.thinkup.basead.ui.improveclick.ambience;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class o {

    /* renamed from: com.thinkup.basead.ui.improveclick.ambience.o$1 */
    public class AnonymousClass1 implements m.o {
        final /* synthetic */ ImageView o;

        public AnonymousClass1(ImageView imageView) {
            imageView = imageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = imageView;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.ambience.o$2 */
    public class AnonymousClass2 implements m.o {
        final /* synthetic */ ImageView o;

        public AnonymousClass2(ImageView imageView) {
            imageView = imageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = imageView;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.ambience.o$3 */
    public class AnonymousClass3 implements m.o {
        final /* synthetic */ ImageView o;

        public AnonymousClass3(ImageView imageView) {
            imageView = imageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            ImageView imageView = imageView;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    public final void o(View view, int i) {
        if (view != null) {
            Context context = view.getContext();
            if (view.getParent() == null || !(view.getParent() instanceof RelativeLayout)) {
                return;
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.getParent();
            ImageView imageView = new ImageView(context);
            imageView.setBackgroundResource(o0o.o(context, "myoffer_bg_ambience_border", mn.n));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(6, view.getId());
            layoutParams.addRule(7, view.getId());
            layoutParams.addRule(8, view.getId());
            layoutParams.addRule(5, view.getId());
            int i2 = -o0o.o(context, 5.0f);
            layoutParams.topMargin = i2;
            layoutParams.rightMargin = i2;
            layoutParams.bottomMargin = i2;
            layoutParams.leftMargin = i2;
            relativeLayout.addView(imageView, 0, layoutParams);
            if (i == 1) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (no.mm(context) * 0.424d));
                layoutParams2.addRule(2, view.getId());
                layoutParams2.addRule(14);
                layoutParams2.bottomMargin = -o0o.o(context, 24.0f);
                relativeLayout.addView(imageView2, 0, layoutParams2);
                String strO = on.o().o(m.o0.o0o);
                if (TextUtils.isEmpty(strO)) {
                    return;
                }
                com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.improveclick.ambience.o.1
                    final /* synthetic */ ImageView o;

                    public AnonymousClass1(ImageView imageView22) {
                        imageView = imageView22;
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onFail(String str, String str2) {
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onSuccess(String str, Bitmap bitmap) {
                        ImageView imageView3 = imageView;
                        if (imageView3 != null) {
                            imageView3.setImageBitmap(bitmap);
                        }
                    }
                });
                return;
            }
            ImageView imageView3 = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
            imageView3.setScaleType(scaleType);
            imageView3.setImageResource(o0o.o(context, "myoffer_ambience_left", mn.n));
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(o0o.o(context, 140.0f), o0o.o(context, 330.0f));
            layoutParams3.addRule(0, view.getId());
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = -o0o.o(context, 42.0f);
            relativeLayout.addView(imageView3, 0, layoutParams3);
            String strO2 = on.o().o(m.o0.o0m);
            if (!TextUtils.isEmpty(strO2)) {
                com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO2), new m.o() { // from class: com.thinkup.basead.ui.improveclick.ambience.o.2
                    final /* synthetic */ ImageView o;

                    public AnonymousClass2(ImageView imageView32) {
                        imageView = imageView32;
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onFail(String str, String str2) {
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onSuccess(String str, Bitmap bitmap) {
                        ImageView imageView4 = imageView;
                        if (imageView4 != null) {
                            imageView4.setImageBitmap(bitmap);
                        }
                    }
                });
            }
            ImageView imageView4 = new ImageView(context);
            imageView4.setScaleType(scaleType);
            imageView4.setImageResource(o0o.o(context, "myoffer_ambience_right", mn.n));
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(o0o.o(context, 140.0f), o0o.o(context, 330.0f));
            layoutParams4.addRule(1, view.getId());
            layoutParams4.addRule(15);
            layoutParams4.leftMargin = -o0o.o(context, 42.0f);
            relativeLayout.addView(imageView4, 0, layoutParams4);
            String strO3 = on.o().o(m.o0.o0n);
            if (TextUtils.isEmpty(strO3)) {
                return;
            }
            com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO3), new m.o() { // from class: com.thinkup.basead.ui.improveclick.ambience.o.3
                final /* synthetic */ ImageView o;

                public AnonymousClass3(ImageView imageView42) {
                    imageView = imageView42;
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    ImageView imageView5 = imageView;
                    if (imageView5 != null) {
                        imageView5.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }
}
