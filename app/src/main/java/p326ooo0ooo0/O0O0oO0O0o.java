package p326ooo0ooo0;

import android.content.Context;
import android.text.TextUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.drama.work.circleview.RewardDialogEvent;
import com.shortreel.drama.work.tixian.TixianWayDialog;
import com.shortreel.drama.work.tixian.WithdrawOneDialog;
import com.shortreel.drama.work.tixian.WithdrawTwoDialog;
import p166OoooOooo.oOooOoOooO;
import p212o0Ooo0Oo.oOoOoOoO;
import p311ooOO0ooOO0.O00ooO00oo;

/* renamed from: ooo0͓ooo0ӓ͓.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes6.dex */
public abstract class O0O0oO0O0o {

    /* renamed from: ooo0͓ooo0ӓ͓.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę */
    public class oOooOoOooO extends O00ooO00oo {
        @Override // p311ooOO0ooOO0.O00ooO00oo, p311ooOO0ooOO0.O0O0oO0O0o
        /* renamed from: O00ooťO00ooӂť */
        public void mo12616O00ooO00oo(BasePopupView basePopupView) {
            super.mo12616O00ooO00oo(basePopupView);
            oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new RewardDialogEvent(1));
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m19171O000oO000o(final Context context, final String str) {
        WithdrawOneDialog withdrawOneDialog = new WithdrawOneDialog(context, str, new CommonCallBack() { // from class: ooo0͓ooo0ӓ͓.O000oŠO000o͗Š
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                O0O0oO0O0o.m19175oOooOoOooO(context, str, (String) obj);
            }
        });
        oOooOoOooO.C0068oOooOoOooO c0068oOooOoOooOM4187O0O0oO0O0o = new oOooOoOooO.C0068oOooOoOooO(context).m4187O0O0oO0O0o(true);
        Boolean bool = Boolean.FALSE;
        c0068oOooOoOooOM4187O0O0oO0O0o.m4185O000oO000o(bool).m4190oOOoooOOoo(bool).m4191oOoOoOoO(withdrawOneDialog).m11988Ooo0oOoo0o();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m19172O00ooO00oo(final Context context, final String str) {
        WithdrawTwoDialog withdrawTwoDialog = new WithdrawTwoDialog(context, str, new CommonCallBack() { // from class: ooo0͓ooo0ӓ͓.O00ooťO00ooӂť
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                O0O0oO0O0o.m19176oOooooOooo(context, str, (String) obj);
            }
        });
        oOooOoOooO.C0068oOooOoOooO c0068oOooOoOooOM4187O0O0oO0O0o = new oOooOoOooO.C0068oOooOoOooO(context).m4187O0O0oO0O0o(true);
        Boolean bool = Boolean.FALSE;
        c0068oOooOoOooOM4187O0O0oO0O0o.m4190oOOoooOOoo(bool).m4185O000oO000o(bool).m4191oOoOoOoO(withdrawTwoDialog).m11988Ooo0oOoo0o();
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m19173oOOoooOOoo(final Context context, final String str) {
        TixianWayDialog tixianWayDialog = new TixianWayDialog(context, new CommonCallBack() { // from class: ooo0͓ooo0ӓ͓.oOOooşoOOooವş
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                O0O0oO0O0o.m19174oOoOoOoO(context, str, (Boolean) obj);
            }
        });
        oOooOoOooO.C0068oOooOoOooO c0068oOooOoOooOM4187O0O0oO0O0o = new oOooOoOooO.C0068oOooOoOooO(context).m4187O0O0oO0O0o(true);
        Boolean bool = Boolean.FALSE;
        c0068oOooOoOooOM4187O0O0oO0O0o.m4185O000oO000o(bool).m4190oOOoooOOoo(bool).m4188O0OOoO0OOo(new oOooOoOooO()).m4191oOoOoOoO(tixianWayDialog).m11988Ooo0oOoo0o();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ void m19174oOoOoOoO(Context context, String str, Boolean bool) {
        if (bool.booleanValue()) {
            m19171O000oO000o(context, str);
        } else {
            oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new RewardDialogEvent(2));
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m19175oOooOoOooO(Context context, String str, String str2) {
        str2.getClass();
        if (str2.equals("back")) {
            m19173oOOoooOOoo(context, str);
        } else if (str2.equals("close")) {
            oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new RewardDialogEvent(2));
        } else {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            m19172O00ooO00oo(context, str);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static /* synthetic */ void m19176oOooooOooo(Context context, String str, String str2) {
        str2.getClass();
        switch (str2) {
            case "bt":
            case "close":
                oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new RewardDialogEvent(2));
                break;
            case "back":
                m19171O000oO000o(context, str);
                break;
        }
    }
}
