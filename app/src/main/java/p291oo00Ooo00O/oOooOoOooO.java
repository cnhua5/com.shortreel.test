package p291oo00Ooo00O;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.lxj.xpopup.R$style;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPermission;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p305oo0oo0.O000oO000o;

/* renamed from: oo00Oˌoo00Oൄˌ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOooOoOooO extends Dialog {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public BasePopupView f18469oOOoooOOoo;

    public oOooOoOooO(Context context) {
        super(context, R$style._XPopup_TransparentDialog);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m18539O000oO000o() {
        if (!this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18486OOo0OOo0.booleanValue()) {
            m18543oOoOoOoO();
        }
        int i = this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18488Oo00oOo00o;
        if (i == 0) {
            i = p166OoooOooo.oOooOoOooO.f4779O0O0oO0O0o;
        }
        if (Build.VERSION.SDK_INT < 26 || i == 0) {
            return;
        }
        View decorView = getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(i > 0 ? systemUiVisibility | 16 : systemUiVisibility & (-17));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m18540O00ooO00oo() {
        if (!this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18485OOOoOOOo.booleanValue()) {
            getWindow().getDecorView().setSystemUiVisibility(((ViewGroup) getWindow().getDecorView()).getSystemUiVisibility() | 1284);
            return;
        }
        int i = this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18489Oo0OOOo0OO;
        if (i == 0) {
            i = p166OoooOooo.oOooOoOooO.f4778O00ooO00oo;
        }
        if (i != 0) {
            View decorView = getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(i > 0 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            getWindow().setStatusBarColor(this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18505OoooOOoooO);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m18541O0O0oO0O0o(int i, boolean z) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (z) {
            attributes.flags = i | attributes.flags;
        } else {
            attributes.flags = (~i) & attributes.flags;
        }
        getWindow().setAttributes(attributes);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO m18542oOOoooOOoo(BasePopupView basePopupView) {
        if (basePopupView.getParent() != null) {
            ((ViewGroup) basePopupView.getParent()).removeView(basePopupView);
        }
        this.f18469oOOoooOOoo = basePopupView;
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m18543oOoOoOoO() {
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (id != -1 && "navigationBarBackground".equals(m18545oOooooOooo(id))) {
                childAt.setVisibility(4);
            }
        }
        viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() | 4610);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int m18544oOooOoOooO() {
        int i = this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18487OOoOOOoO;
        return i == 0 ? p166OoooOooo.oOooOoOooO.m4184oOooooOooo() : i;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m18545oOooooOooo(int i) {
        try {
            return getContext().getResources().getResourceEntryName(i);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        BasePopupView basePopupView;
        C6585oOooooOooo c6585oOooooOooo;
        super.onCreate(bundle);
        if (getWindow() == null || (basePopupView = this.f18469oOOoooOOoo) == null || (c6585oOooooOooo = basePopupView.f13418oOOoooOOoo) == null) {
            return;
        }
        if (c6585oOooooOooo.f18498OoOooOoOoo && XPermission.m12094O0o0oO0o0o(getContext(), new String[0]).m12105O0ooO0oo()) {
            if (Build.VERSION.SDK_INT >= 26) {
                getWindow().setType(2038);
            } else {
                getWindow().setType(2003);
            }
        }
        if (this.f18469oOOoooOOoo.f13418oOOoooOOoo.f18504Oooo0Oooo0) {
            getWindow().addFlags(128);
        }
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getWindow().getAttributes().format = -2;
        getWindow().setFlags(16777216, 16777216);
        getWindow().setSoftInputMode(16);
        getWindow().setLayout(-1, -1);
        getWindow().getDecorView().setSystemUiVisibility(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER);
        getWindow().setBackgroundDrawable(null);
        m18541O0O0oO0O0o(201326592, false);
        getWindow().setStatusBarColor(0);
        int iM18544oOooOoOooO = m18544oOooOoOooO();
        if (iM18544oOooOoOooO != 0) {
            getWindow().setNavigationBarColor(iM18544oOooOoOooO);
        }
        getWindow().addFlags(Integer.MIN_VALUE);
        C6585oOooooOooo c6585oOooooOooo2 = this.f18469oOOoooOOoo.f13418oOOoooOOoo;
        if (!c6585oOooooOooo2.f18494OoO0oOoO0o) {
            m18541O0O0oO0O0o(c6585oOooooOooo2.f18509o000Oo000O.booleanValue() ? 131080 : 8, true);
        } else if (c6585oOooooOooo2.f18509o000Oo000O.booleanValue()) {
            m18541O0O0oO0O0o(131072, true);
        }
        m18540O00ooO00oo();
        m18539O000oO000o();
        setContentView(this.f18469oOOoooOOoo);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        BasePopupView basePopupView;
        super.onWindowFocusChanged(z);
        m18540O00ooO00oo();
        m18539O000oO000o();
        if (z && (basePopupView = this.f18469oOOoooOOoo) != null && basePopupView.f13407O0o0oO0o0o && basePopupView.f13403O0Oo0O0Oo0 == O000oO000o.Show) {
            basePopupView.m11976Oo0OOOo0OO();
            KeyboardUtils.m12050O00ooO00oo(this.f18469oOOoooOOoo);
        }
    }
}
