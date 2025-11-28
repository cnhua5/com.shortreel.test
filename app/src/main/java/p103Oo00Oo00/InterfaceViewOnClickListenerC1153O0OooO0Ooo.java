package p103Oo00Oo00;

import android.view.View;

/* renamed from: Oo00̥Oo00ழ̥.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceViewOnClickListenerC1153O0OooO0Ooo extends View.OnClickListener {
    default void viewClick(View... viewArr) {
        for (View view : viewArr) {
            view.setOnClickListener(this);
        }
    }
}
