package p253oOO00oOO00;

import android.app.Application;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import p257oOO0oOO0.InterfaceC6518oOooOoOooO;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0Oo0O0Oo0 extends Toast implements InterfaceC6518oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public TextView f18041oOooOoOooO;

    public O0Oo0O0Oo0(Application application) {
        super(application);
    }

    @Override // android.widget.Toast, p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
        TextView textView = this.f18041oOooOoOooO;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    @Override // android.widget.Toast, p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setView(View view) {
        super.setView(view);
        if (view == null) {
            this.f18041oOooOoOooO = null;
        } else {
            this.f18041oOooOoOooO = m18056oOooOoOooO(view);
        }
    }
}
