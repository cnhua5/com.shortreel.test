package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.hardware.SensorEvent;
import android.view.View;
import com.thinkup.basead.handler.DuplicateShakeSensorChangeHandler;
import com.thinkup.basead.handler.IShackSensorChangeHandler;
import com.thinkup.basead.handler.ShakeSensorSetting;
import com.thinkup.basead.handler.SimpleShakeSensorChangeHandler;
import com.thinkup.basead.handler.TUShackSensorListener;
import com.thinkup.basead.ui.BaseShakeView;
import com.thinkup.basead.ui.improveclick.m0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class ShakeNativeBorderThumbView extends ShakeBorderThumbView {
    o nm;
    m0.m nn;
    IShackSensorChangeHandler no;
    private final String o00;
    private om.m o0o;

    /* renamed from: com.thinkup.basead.ui.ShakeNativeBorderThumbView$1 */
    public class AnonymousClass1 implements o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.ShakeNativeBorderThumbView.o
        public final boolean o(SensorEvent sensorEvent) {
            IShackSensorChangeHandler iShackSensorChangeHandler;
            if (ShakeNativeBorderThumbView.this.getParent() == null || !ShakeNativeBorderThumbView.this.o0o.o((View) ShakeNativeBorderThumbView.this.getParent(), ShakeNativeBorderThumbView.this, 80, 0) || (iShackSensorChangeHandler = ShakeNativeBorderThumbView.this.no) == null) {
                return false;
            }
            return iShackSensorChangeHandler.handleSensorData(sensorEvent);
        }
    }

    /* renamed from: com.thinkup.basead.ui.ShakeNativeBorderThumbView$2 */
    public class AnonymousClass2 implements m0.m {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.improveclick.m0.m
        public final o m() {
            return ShakeNativeBorderThumbView.this.nm;
        }

        @Override // com.thinkup.basead.ui.improveclick.m0.m
        public final int o() {
            int[] iArr = new int[2];
            ShakeNativeBorderThumbView.this.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = i + (ShakeNativeBorderThumbView.this.getWidth() / 2);
            int height = i2 + (ShakeNativeBorderThumbView.this.getHeight() / 2);
            return (int) Math.sqrt(Math.pow(width - (m0.o().n() / 2), 2.0d) + Math.pow(height - (m0.o().o0() / 2), 2.0d));
        }
    }

    /* renamed from: com.thinkup.basead.ui.ShakeNativeBorderThumbView$3 */
    public class AnonymousClass3 implements TUShackSensorListener {
        final /* synthetic */ BaseShakeView.o o;

        public AnonymousClass3(BaseShakeView.o oVar) {
            oVar = oVar;
        }

        @Override // com.thinkup.basead.handler.TUShackSensorListener
        public final boolean onShakeTrigger() {
            String unused = ShakeNativeBorderThumbView.this.o00;
            BaseShakeView.o oVar = oVar;
            if (oVar != null) {
                return oVar.o();
            }
            return false;
        }
    }

    public interface o {
        boolean o(SensorEvent sensorEvent);
    }

    public ShakeNativeBorderThumbView(Context context) {
        super(context);
        this.o00 = ShakeNativeBorderThumbView.class.getSimpleName();
        this.nm = new o() { // from class: com.thinkup.basead.ui.ShakeNativeBorderThumbView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.ui.ShakeNativeBorderThumbView.o
            public final boolean o(SensorEvent sensorEvent) {
                IShackSensorChangeHandler iShackSensorChangeHandler;
                if (ShakeNativeBorderThumbView.this.getParent() == null || !ShakeNativeBorderThumbView.this.o0o.o((View) ShakeNativeBorderThumbView.this.getParent(), ShakeNativeBorderThumbView.this, 80, 0) || (iShackSensorChangeHandler = ShakeNativeBorderThumbView.this.no) == null) {
                    return false;
                }
                return iShackSensorChangeHandler.handleSensorData(sensorEvent);
            }
        };
        this.nn = new m0.m() { // from class: com.thinkup.basead.ui.ShakeNativeBorderThumbView.2
            public AnonymousClass2() {
            }

            @Override // com.thinkup.basead.ui.improveclick.m0.m
            public final o m() {
                return ShakeNativeBorderThumbView.this.nm;
            }

            @Override // com.thinkup.basead.ui.improveclick.m0.m
            public final int o() {
                int[] iArr = new int[2];
                ShakeNativeBorderThumbView.this.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                int width = i + (ShakeNativeBorderThumbView.this.getWidth() / 2);
                int height = i2 + (ShakeNativeBorderThumbView.this.getHeight() / 2);
                return (int) Math.sqrt(Math.pow(width - (m0.o().n() / 2), 2.0d) + Math.pow(height - (m0.o().o0() / 2), 2.0d));
            }
        };
        this.o0o = new om.m(1);
    }

    public void changeBackground() {
        int iO = o0o.o(getContext(), 10.0f);
        int iO2 = o0o.o(getContext(), 10.0f);
        int iO3 = o0o.o(getContext(), 6.0f);
        setPadding(iO, iO3, iO2, iO3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1725553114);
        gradientDrawable.setCornerRadius(o0o.o(getContext(), 20.0f));
        setBackground(gradientDrawable);
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public final void n() {
        m0.o().m(this.nn);
    }

    @Override // com.thinkup.basead.ui.ShakeBorderThumbView
    public final int o0() {
        return o0o.o(getContext(), "myoffer_shake_native_border_thumb", "layout");
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public void setOnShakeListener(BaseShakeView.o oVar, oon oonVar) {
        if (oonVar != null) {
            this.o0o = new om.m(oonVar.m0nn());
        }
        ShakeSensorSetting shakeSensorSetting = new ShakeSensorSetting(oonVar);
        if (shakeSensorSetting.getShakeWay() != 1 || shakeSensorSetting.getShakeStrengthList() == null || shakeSensorSetting.getShakeStrengthList().size() <= 0) {
            this.no = new SimpleShakeSensorChangeHandler();
        } else {
            this.no = new DuplicateShakeSensorChangeHandler();
        }
        shakeSensorSetting.toString();
        this.no.getClass();
        this.no.initSetting(new ShakeSensorSetting(oonVar));
        this.no.setListener(new TUShackSensorListener() { // from class: com.thinkup.basead.ui.ShakeNativeBorderThumbView.3
            final /* synthetic */ BaseShakeView.o o;

            public AnonymousClass3(BaseShakeView.o oVar2) {
                oVar = oVar2;
            }

            @Override // com.thinkup.basead.handler.TUShackSensorListener
            public final boolean onShakeTrigger() {
                String unused = ShakeNativeBorderThumbView.this.o00;
                BaseShakeView.o oVar2 = oVar;
                if (oVar2 != null) {
                    return oVar2.o();
                }
                return false;
            }
        });
        this.mn = oVar2;
    }

    @Override // com.thinkup.basead.ui.BaseShakeView
    public final void m() {
        m0.o().o(this.nn);
    }

    @Override // com.thinkup.basead.ui.ShakeBorderThumbView, com.thinkup.basead.ui.BaseShakeView
    public final void o() {
        super.o();
        setBackgroundResource(o0o.o(o0n.m().on(), "myoffer_bg_shake_native_border_thumb", mn.n));
    }
}
