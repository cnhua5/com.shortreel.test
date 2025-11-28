package com.shortreel.drama.work.fankui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.view.shap.MultiShapeHelper;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactActivityFeedBackBinding;
import com.shortreel.drama.work.fankui.FanKuiActivity;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p253oOO00oOO00.AbstractC6509O0oOoO0oOo;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/shortreel/drama/work/fankui/FanKuiActivity;", "Lcom/shortreel/base/util/basic/MCommonActivity;", "LOo00̥Oo00ழ̥/O0OooūO0Oooېū;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "O0o00ŬO0o00̹Ŭ", "Lcom/shortreel/drama/databinding/ReelactActivityFeedBackBinding;", "O0O0oŦO0O0oࢼŦ", "Lcom/shortreel/drama/databinding/ReelactActivityFeedBackBinding;", "viewBinding", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FanKuiActivity extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public ReelactActivityFeedBackBinding viewBinding;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final void m12766O0o0OO0o0O(FanKuiActivity fanKuiActivity) {
        fanKuiActivity.finish();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m12767O0o00O0o00() {
        MultiShapeHelper multiShapeHelperM12430O0OOoO0OOo;
        MultiShapeHelper multiShapeHelperM12430O0OOoO0OOo2;
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding);
        Editable text = reelactActivityFeedBackBinding.f14174oOOoooOOoo.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            ReelactActivityFeedBackBinding reelactActivityFeedBackBinding2 = this.viewBinding;
            Intrinsics.checkNotNull(reelactActivityFeedBackBinding2);
            Editable text2 = reelactActivityFeedBackBinding2.f14175oOoOoOoO.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            if (text2.length() > 0) {
                ReelactActivityFeedBackBinding reelactActivityFeedBackBinding3 = this.viewBinding;
                Intrinsics.checkNotNull(reelactActivityFeedBackBinding3);
                reelactActivityFeedBackBinding3.f14171O0O0oO0O0o.setEnabled(true);
                ReelactActivityFeedBackBinding reelactActivityFeedBackBinding4 = this.viewBinding;
                Intrinsics.checkNotNull(reelactActivityFeedBackBinding4);
                MultiShapeHelper helper = reelactActivityFeedBackBinding4.f14171O0O0oO0O0o.getHelper();
                if (helper == null || (multiShapeHelperM12430O0OOoO0OOo2 = helper.m12430O0OOoO0OOo(R$color.color_4E7CF4_reelact, R$color.color_7FB1F8_reelact)) == null) {
                    return;
                }
                multiShapeHelperM12430O0OOoO0OOo2.m12437oOoOoOoO();
                return;
            }
        }
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding5 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding5);
        reelactActivityFeedBackBinding5.f14171O0O0oO0O0o.setEnabled(false);
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding6 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding6);
        MultiShapeHelper helper2 = reelactActivityFeedBackBinding6.f14171O0O0oO0O0o.getHelper();
        if (helper2 == null || (multiShapeHelperM12430O0OOoO0OOo = helper2.m12430O0OOoO0OOo(R$color.gray_reelact)) == null) {
            return;
        }
        multiShapeHelperM12430O0OOoO0OOo.m12437oOoOoOoO();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding = this.viewBinding;
        if (reelactActivityFeedBackBinding == null) {
            return;
        }
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding);
        if (Intrinsics.areEqual(v, reelactActivityFeedBackBinding.f14177oOooooOooo)) {
            report("click", VideoEventOneOutSync.END_TYPE_FINISH);
            finish();
            return;
        }
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding2 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding2);
        if (Intrinsics.areEqual(v, reelactActivityFeedBackBinding2.f14171O0O0oO0O0o)) {
            ReelactActivityFeedBackBinding reelactActivityFeedBackBinding3 = this.viewBinding;
            Intrinsics.checkNotNull(reelactActivityFeedBackBinding3);
            String string = reelactActivityFeedBackBinding3.f14174oOOoooOOoo.getText().toString();
            ReelactActivityFeedBackBinding reelactActivityFeedBackBinding4 = this.viewBinding;
            Intrinsics.checkNotNull(reelactActivityFeedBackBinding4);
            report("feedbackContent", "click", MapsKt.mapOf(TuplesKt.to("content", string), TuplesKt.to("email", reelactActivityFeedBackBinding4.f14175oOoOoOoO.getText().toString())));
            AbstractC6509O0oOoO0oOo.m17989O0Oo0O0Oo0(getString(R$string.reelact_feedback_success));
            ReelactActivityFeedBackBinding reelactActivityFeedBackBinding5 = this.viewBinding;
            Intrinsics.checkNotNull(reelactActivityFeedBackBinding5);
            reelactActivityFeedBackBinding5.f14174oOOoooOOoo.postDelayed(new Runnable() { // from class: OoOoͅOoOoȴͅ.oOooOęoOooOၑę
                @Override // java.lang.Runnable
                public final void run() {
                    FanKuiActivity.m12766O0o0OO0o0O(this.f4238oOOoooOOoo);
                }
            }, 1200L);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(savedInstanceState);
        ReelactActivityFeedBackBinding reelactActivityFeedBackBindingM12458oOoOoOoO = ReelactActivityFeedBackBinding.m12458oOoOoOoO(getLayoutInflater());
        this.viewBinding = reelactActivityFeedBackBindingM12458oOoOoOoO;
        setContentView(reelactActivityFeedBackBindingM12458oOoOoOoO != null ? reelactActivityFeedBackBindingM12458oOoOoOoO.getRoot() : null);
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding);
        View viewStatus = reelactActivityFeedBackBinding.f14173O0Oo0O0Oo0;
        Intrinsics.checkNotNullExpressionValue(viewStatus, "viewStatus");
        UiUtils.m12254oOooooOooo(viewStatus);
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding2 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding2);
        ImageView imageView = reelactActivityFeedBackBinding2.f14177oOooooOooo;
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding3 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding3);
        viewClick(imageView, reelactActivityFeedBackBinding3.f14171O0O0oO0O0o);
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding4 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding4);
        reelactActivityFeedBackBinding4.f14174oOOoooOOoo.addTextChangedListener(new TextWatcher() { // from class: com.shortreel.drama.work.fankui.FanKuiActivity.onCreate.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                FanKuiActivity.this.m12767O0o00O0o00();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        ReelactActivityFeedBackBinding reelactActivityFeedBackBinding5 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityFeedBackBinding5);
        reelactActivityFeedBackBinding5.f14175oOoOoOoO.addTextChangedListener(new TextWatcher() { // from class: com.shortreel.drama.work.fankui.FanKuiActivity.onCreate.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                FanKuiActivity.this.m12767O0o00O0o00();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        m12767O0o00O0o00();
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.viewBinding = null;
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
