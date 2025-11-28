package p234o0ooo0oo;

import android.app.Activity;
import androidx.core.content.ContextCompat;
import com.lxj.xpopup.core.BasePopupView;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.drama.R$color;
import com.shortreel.drama.work.circleview.GetRedpacketModel;
import com.shortreel.drama.work.circleview.RewardOpenDialog;
import com.shortreel.drama.work.circleview.TimerApi;
import p166OoooOooo.oOooOoOooO;
import p311ooOO0ooOO0.O00ooO00oo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: o0oo̾o0ooޅ̾.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: o0oo̾o0ooޅ̾.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Callback {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ CommonCallBack f17713oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Activity f17714oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ String f17715oOooooOooo;

        public oOooOoOooO(Activity activity, String str, CommonCallBack commonCallBack) {
            this.f17714oOooOoOooO = activity;
            this.f17715oOooooOooo = str;
            this.f17713oOoOoOoO = commonCallBack;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            CommonCallBack commonCallBack = this.f17713oOoOoOoO;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response.isSuccessful() && response.body() != null && ((GetRedpacketModel) response.body()).state == 0) {
                O0Oo0O0Oo0.m17711oOoOoOoO(this.f17714oOooOoOooO, this.f17715oOooooOooo, (GetRedpacketModel) response.body(), this.f17713oOoOoOoO);
                return;
            }
            CommonCallBack commonCallBack = this.f17713oOoOoOoO;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
        }
    }

    /* renamed from: o0oo̾o0ooޅ̾.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6469oOooooOooo extends O00ooO00oo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ CommonCallBack f17716oOooOoOooO;

        public C6469oOooooOooo(CommonCallBack commonCallBack) {
            this.f17716oOooOoOooO = commonCallBack;
        }

        @Override // p311ooOO0ooOO0.O00ooO00oo, p311ooOO0ooOO0.O0O0oO0O0o
        /* renamed from: O00ooťO00ooӂť */
        public void mo12616O00ooO00oo(BasePopupView basePopupView) {
            super.mo12616O00ooO00oo(basePopupView);
            CommonCallBack commonCallBack = this.f17716oOooOoOooO;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.TRUE);
            }
        }

        @Override // p311ooOO0ooOO0.O00ooO00oo, p311ooOO0ooOO0.O0O0oO0O0o
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo12897O0Oo0O0Oo0(BasePopupView basePopupView) {
            super.mo12897O0Oo0O0Oo0(basePopupView);
            CommonCallBack commonCallBack = this.f17716oOooOoOooO;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m17711oOoOoOoO(Activity activity, String str, GetRedpacketModel getRedpacketModel, CommonCallBack commonCallBack) {
        RewardOpenDialog rewardOpenDialog = new RewardOpenDialog(activity, str, getRedpacketModel);
        oOooOoOooO.C0068oOooOoOooO c0068oOooOoOooOM4186O00ooO00oo = new oOooOoOooO.C0068oOooOoOooO(activity).m4187O0O0oO0O0o(true).m4186O00ooO00oo(Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        c0068oOooOoOooOM4186O00ooO00oo.m4190oOOoooOOoo(bool).m4185O000oO000o(bool).m4188O0OOoO0OOo(new C6469oOooooOooo(commonCallBack)).m4189O0Oo0O0Oo0(ContextCompat.getColor(activity, R$color.black_80_reelact)).m4191oOoOoOoO(rewardOpenDialog).m11988Ooo0oOoo0o();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17713oOooooOooo(Activity activity, String str, CommonCallBack commonCallBack) {
        ((TimerApi) RetrofitManager.m12222oOoOoOoO().create(TimerApi.class)).getRedpacket(str, false, "", "", "").enqueue(new oOooOoOooO(activity, str, commonCallBack));
    }
}
