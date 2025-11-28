package com.shortreel.drama.work.play;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.lxj.xpopup.core.BasePopupView;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactPageVideoDetailBinding;
import com.shortreel.drama.work.Info.HomeInfoModel;
import com.shortreel.drama.work.circleview.RewardDialogEvent;
import com.shortreel.drama.work.play.DramaDetailActivityM;
import com.shortreel.drama.work.play.UnlockDramaModel;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import com.thinkup.core.api.TUAdInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p166OoooOooo.oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p220o0o0o0o0.InterfaceC6406O0oO0O0oO0;
import p220o0o0o0o0.O0OOoO0OOo;
import p234o0ooo0oo.InterfaceC6472oOooooOooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import p253oOO00oOO00.AbstractC6509O0oOoO0oOo;
import p264oOOOoOOO.oOooOoOooO;
import p310ooO0ooO0.C6607O0OooO0Ooo;
import p311ooOO0ooOO0.O00ooO00oo;

/* loaded from: classes6.dex */
public class DramaDetailActivityM extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactPageVideoDetailBinding f14642O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ShortPlay f14643O0OOoO0OOo;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public ShortPlayFragment f14645O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public PSSDK.ShortPlayBlockResultListener f14646O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public UnlockDramaModel f14647O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f14648O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public C6607O0OooO0Ooo f14649O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public List f14650O0oOOO0oOO;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String f14652O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public String f14654O0ooO0oo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f14656OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f14657OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public AnimatorSet f14658Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public AnimatorSet f14659Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public AnimatorSet f14660Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public AnimatorSet f14661Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public Runnable f14662Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f14663OoO0OOoO0O;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public int f14665OoO0OoO0;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f14644O0Oo0O0Oo0 = 1;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f14651O0oOoO0oOo = -1;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int f14653O0oooO0ooo = -1;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f14655OOOoOOOo = -1;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public boolean f14664OoO0oOoO0o = false;

    /* renamed from: com.shortreel.drama.work.play.DramaDetailActivityM$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o implements InterfaceC6406O0oO0O0oO0 {
        public O000oO000o() {
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12714oOooooOooo(int i) {
            DramaDetailActivityM.this.report("showExitAd", "onClose", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adState", i + "")}));
            DramaDetailActivityM.this.finish();
        }
    }

    /* renamed from: com.shortreel.drama.work.play.DramaDetailActivityM$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo extends O00ooO00oo {
        public oOOoooOOoo() {
        }

        @Override // p311ooOO0ooOO0.O00ooO00oo, p311ooOO0ooOO0.O0O0oO0O0o
        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public void mo12897O0Oo0O0Oo0(BasePopupView basePopupView) {
            super.mo12897O0Oo0O0Oo0(basePopupView);
            if (DramaDetailActivityM.this.f14642O0O0oO0O0o != null) {
                DramaDetailActivityM.this.f14642O0O0oO0O0o.f14378O000oO000o.setSelected(com.shortreel.drama.work.dramaU.oOOoooOOoo.m12739OOo0OOo0(DramaDetailActivityM.this.f14643O0OOoO0OOo.id));
                if (DramaDetailActivityM.this.f14665OoO0OoO0 == 1) {
                    DramaDetailActivityM.this.m12894o0oo0o0oo0();
                }
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.play.DramaDetailActivityM$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements CommonCallBack {
        public oOoOoOoO() {
        }

        @Override // com.shortreel.base.util.utils.CommonCallBack
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onResult(Integer num) {
            DramaDetailActivityM.this.report(IVideoEventLogger.FEATURE_KEY_SELECT_BITRATE, "playProgress", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O(IVideoEventLogger.FEATURE_KEY_SELECT_BITRATE, num + "", "currentPlayPosition", DramaDetailActivityM.this.f14644O0Oo0O0Oo0 + ""));
            if (num.intValue() - DramaDetailActivityM.this.f14644O0Oo0O0Oo0 > 2) {
                AbstractC6509O0oOoO0oOo.m17989O0Oo0O0Oo0(DramaDetailActivityM.this.getString(R$string.reelact_jumptoo_many));
                if (DramaDetailActivityM.this.f14665OoO0OoO0 == 1) {
                    DramaDetailActivityM.this.m12894o0oo0o0oo0();
                    return;
                }
                return;
            }
            if (num.intValue() - 1 == DramaDetailActivityM.this.f14644O0Oo0O0Oo0) {
                DramaDetailActivityM.this.m12888o0o00o0o00(1);
            } else if (DramaDetailActivityM.this.f14645O0OooO0Ooo != null) {
                DramaDetailActivityM.this.f14645O0OooO0Ooo.startPlayIndex(num.intValue());
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.play.DramaDetailActivityM$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5513oOooOoOooO implements InterfaceC6472oOooooOooo {
        public C5513oOooOoOooO() {
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ void m12900O00ooO00oo(List list) {
            DramaDetailActivityM.this.f14650O0oOOO0oOO = list;
        }

        @Override // p234o0ooo0oo.InterfaceC6472oOooooOooo
        /* renamed from: oOOooşoOOooವş */
        public void mo12795oOOoooOOoo(HomeInfoModel homeInfoModel) {
            if (DramaDetailActivityM.this.f14642O0O0oO0O0o == null || homeInfoModel == null) {
                return;
            }
            if ((DramaDetailActivityM.this.f14650O0oOOO0oOO == null || DramaDetailActivityM.this.f14650O0oOOO0oOO.isEmpty()) && homeInfoModel.showRecommend) {
                com.shortreel.drama.work.dramaU.oOOoooOOoo.m12731O0o0oO0o0o(DramaDetailActivityM.this.f14643O0OOoO0OOo, new CommonCallBack() { // from class: ooO0͐ooO0ࠡ͐.O0Oo0ũO0Oo0ಒũ
                    @Override // com.shortreel.base.util.utils.CommonCallBack
                    public final void onResult(Object obj) {
                        this.f18651oOooOoOooO.m12900O00ooO00oo((List) obj);
                    }
                });
            }
            if (TextUtils.isEmpty(DramaDetailActivityM.this.f14652O0oo0O0oo0)) {
                DramaDetailActivityM.this.f14651O0oOoO0oOo = homeInfoModel.closePageAdType;
                DramaDetailActivityM.this.f14652O0oo0O0oo0 = homeInfoModel.closePageAdCode;
                DramaDetailActivityM.this.m12884o0Oo0o0Oo0();
            }
            if (homeInfoModel.showWithdraw) {
                UiUtils.m12253oOooOoOooO(DramaDetailActivityM.this.f14642O0O0oO0O0o.f14393oOOoooOOoo, PhoneUtils.m12277oOooOoOooO(73.0f));
            } else {
                UiUtils.m12253oOooOoOooO(DramaDetailActivityM.this.f14642O0O0oO0O0o.f14393oOOoooOOoo, PhoneUtils.m12277oOooOoOooO(20.0f));
            }
        }

        @Override // p234o0ooo0oo.InterfaceC6472oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo12671oOooOoOooO(boolean z) {
            if (z || DramaDetailActivityM.this.f14642O0O0oO0O0o == null) {
                return;
            }
            DramaDetailActivityM.this.f14642O0O0oO0O0o.f14388O0oOOO0oOO.setVisibility(0);
        }
    }

    /* renamed from: com.shortreel.drama.work.play.DramaDetailActivityM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5514oOooooOooo implements PSSDK.ShortPlayDetailPageListener {
        public C5514oOooooOooo() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public boolean isNeedBlock(ShortPlay shortPlay, int i) {
            return true;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onEnterImmersiveMode() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onExitImmersiveMode() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onItemSelected(int i, PSSDK.ShortPlayDetailPageListener.ItemType itemType, int i2) {
            DramaDetailActivityM.this.f14655OOOoOOOo = i2;
            BaseLog.m12271oOooooOooo("onItemSelected = " + i2);
            DramaDetailActivityM.this.report("DplayDrama", "onItemSelected", AbstractC5188Oo0OoOo0Oo.m10907O0oOOO0oOO("id", DramaDetailActivityM.this.f14643O0OOoO0OOo.id + "", "index", i2 + "", "lastIndex", DramaDetailActivityM.this.f14644O0Oo0O0Oo0 + "", "currentPlayTimeInSeconds", DramaDetailActivityM.this.f14656OOo0OOo0 + "", "durationInSeconds", DramaDetailActivityM.this.f14657OOoOOOoO + ""));
            if (itemType != PSSDK.ShortPlayDetailPageListener.ItemType.VIDEO || DramaDetailActivityM.this.f14642O0O0oO0O0o == null) {
                return;
            }
            DramaDetailActivityM.this.f14642O0O0oO0O0o.f14385O0o0OO0o0O.setText(String.format(DramaDetailActivityM.this.getString(R$string.reelact_play_title), Integer.valueOf(i2)));
            DramaDetailActivityM.this.f14642O0O0oO0O0o.f14382O0Oo0O0Oo0.m12667OOo0OOo0("onDJXPageChange");
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public List onObtainPlayerControlViews() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onOverScroll(int i) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public boolean onPlayFailed(PSSDK.ErrorInfo errorInfo) {
            DramaDetailActivityM.this.report("DplayDrama", "PlayFailed", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("errorInfo", OOo0OOo0.m10720O000oO000o(errorInfo.toString())));
            if (errorInfo.code != 10011) {
                return false;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(DramaDetailActivityM.this);
            builder.setMessage(DramaDetailActivityM.this.getResources().getString(R$string.reelact_bu_support_play));
            builder.create().show();
            return true;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onProgressChange(ShortPlay shortPlay, int i, int i2, int i3) {
            DramaDetailActivityM.this.f14656OOo0OOo0 = i2;
            DramaDetailActivityM.this.f14657OOoOOOoO = i3;
            if (DramaDetailActivityM.this.f14648O0o0oO0o0o || DramaDetailActivityM.this.f14647O0o0OO0o0O == null || i3 - i2 > DramaDetailActivityM.this.f14647O0o0OO0o0O.preloadTADV || TextUtils.isEmpty(DramaDetailActivityM.this.f14647O0o0OO0o0O.preloadAd)) {
                return;
            }
            DramaDetailActivityM.this.m12882o0OOoo0OOo(i, "onProgressChange");
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onShortPlayPlayed(ShortPlay shortPlay, int i) {
            DramaDetailActivityM.this.f14642O0O0oO0O0o.f14379O00ooO00oo.setVisibility(8);
            DramaDetailActivityM.this.f14642O0O0oO0O0o.f14390O0oo0O0oo0.setVisibility(8);
            BaseLog.m12271oOooooOooo("onShortPlayPlayed index = " + i);
            DramaDetailActivityM.this.report("DplayDrama", "onShortPlayPlayed", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("id", shortPlay.id + "", "index", i + ""));
            DramaDetailActivityM.this.f14644O0Oo0O0Oo0 = i;
            DramaDetailActivityM.this.f14648O0o0oO0o0o = false;
            DramaDetailActivityM.this.m12895o0ooo0oo();
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12742Oo0OOOo0OO(shortPlay, i);
            if (MmKvManager.m12201oOooooOooo("key_has_look_complete")) {
                DramaDetailActivityM.this.m12882o0OOoo0OOo(i, "onShortPlayPlayed");
            }
            DramaDetailActivityM.this.m12894o0oo0o0oo0();
            if (DramaDetailActivityM.this.f14642O0O0oO0O0o != null) {
                DramaDetailActivityM.this.f14642O0O0oO0O0o.f14382O0Oo0O0Oo0.m12669Oo0o0Oo0o0();
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onVideoInfoFetched(ShortPlay shortPlay, int i, PSSDK.VideoPlayInfo videoPlayInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onVideoPlayCompleted(ShortPlay shortPlay, int i) {
            DramaDetailActivityM.this.report("DplayDrama", "onVideoPlayCompleted", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("id", shortPlay.id + "", "index", i + ""));
            DramaDetailActivityM.this.f14649O0oO0O0oO0.m18649O0oooO0ooo(i);
            DramaDetailActivityM.this.m12886o0Oooo0Ooo();
            MmKvManager.m12192O0o00O0o00("key_has_look_complete", true);
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onVideoPlayStateChanged(ShortPlay shortPlay, int i, int i2) {
            DramaDetailActivityM.this.f14665OoO0OoO0 = i2;
            DramaDetailActivityM.this.report("DplayDrama", "onVideoPlayStateChanged", AbstractC5188Oo0OoOo0Oo.m10905O0o0oO0o0o("id", shortPlay.id + "", "index", i + "", "playbackState", i2 + ""));
            if (i2 == 1) {
                DramaDetailActivityM.this.m12894o0oo0o0oo0();
            } else if (i2 == 2) {
                DramaDetailActivityM.this.m12886o0Oooo0Ooo();
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void showAdIfNeed(ShortPlay shortPlay, int i, PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener) {
            BaseLog.m12271oOooooOooo("showAdIfNeed index = " + i + " isUnlockingPosition  = " + DramaDetailActivityM.this.f14653O0oooO0ooo);
            DramaDetailActivityM.this.report("DplayDrama", "showAdIfNeed", AbstractC5188Oo0OoOo0Oo.m10905O0o0oO0o0o("id", shortPlay.id + "", "index", i + "", "isUnlockingPosition", DramaDetailActivityM.this.f14653O0oooO0ooo + ""));
            if (DramaDetailActivityM.this.f14642O0O0oO0O0o != null) {
                DramaDetailActivityM.this.f14642O0O0oO0O0o.f14379O00ooO00oo.setVisibility(0);
                DramaDetailActivityM.this.f14642O0O0oO0O0o.f14390O0oo0O0oo0.setVisibility(0);
            }
            if (DramaDetailActivityM.this.f14653O0oooO0ooo != -1) {
                BaseLog.m12271oOooooOooo("unlocking no");
                return;
            }
            BaseLog.m12271oOooooOooo("unlocking  start");
            DramaDetailActivityM.this.f14653O0oooO0ooo = i;
            DramaDetailActivityM.this.f14646O0o00O0o00 = shortPlayBlockResultListener;
            DramaDetailActivityM.this.f14649O0oO0O0oO0.m18646O0oOOO0oOO(i, shortPlay.title);
            DramaDetailActivityM.this.f14665OoO0OoO0 = 2;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static /* synthetic */ boolean m12837O0o0OO0o0O(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        report(VideoEventOneOutSync.END_TYPE_FINISH, "last", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
        super.finish();
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public final AnimatorSet m12873o00OOo00OO(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y.getName(), view.getTranslationY(), PhoneUtils.m12277oOooOoOooO(70.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, View.ALPHA.getName(), 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final AnimatorSet m12874o00Ooo00Oo(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_X.getName(), view.getTranslationX(), PhoneUtils.m12277oOooOoOooO(100.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, View.ALPHA.getName(), 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public final void m12875o00Oo00O() {
        final float fM12187O000oO000o = MmKvManager.m12187O000oO000o("key_play_drama_speed", 1.0f);
        this.f14642O0O0oO0O0o.f14388O0oOOO0oOO.setText(fM12187O000oO000o + "X");
        report("addVideoContent", "addView", null);
        PSSDK.DetailPageConfig.Builder builder = new PSSDK.DetailPageConfig.Builder();
        builder.displayTextVisibility(2, false).displayTextVisibility(3, false).hideLeftTopCloseAndTitle(true, null).enableImmersiveMode(0L).playSingleItem(false).startPlayIndex(this.f14644O0Oo0O0Oo0).progressBarMarginToBottom(5).displayBottomExtraView(false).enableAutoPlayNext(true).setVideoDisplayMode(2);
        ShortPlayFragment shortPlayFragmentCreateDetailFragment = PSSDK.createDetailFragment(this.f14643O0OOoO0OOo, builder.build(), new C5514oOooooOooo());
        this.f14645O0OooO0Ooo = shortPlayFragmentCreateDetailFragment;
        if (shortPlayFragmentCreateDetailFragment != null) {
            m12207O0OOoO0OOo(shortPlayFragmentCreateDetailFragment, this.f14642O0O0oO0O0o.f14394oOoOoOoO.getId(), "video");
            this.f14642O0O0oO0O0o.f14394oOoOoOoO.post(new Runnable() { // from class: ooO0͐ooO0ࠡ͐.O000oŠO000o͗Š
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18647oOOoooOOoo.m12896oo000oo000(fM12187O000oO000o);
                }
            });
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final AnimatorSet m12876o00o0o00o0(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y.getName(), view.getTranslationY(), -PhoneUtils.m12277oOooOoOooO(50.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, View.ALPHA.getName(), 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final void m12877o00ooo00oo() {
        if (this.f14642O0O0oO0O0o == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.f14659Oo0OOOo0OO = animatorSet;
        animatorSet.playTogether(m12876o00o0o00o0(this.f14642O0O0oO0O0o.f14393oOOoooOOoo), m12876o00o0o00o0(this.f14642O0O0oO0O0o.f14385O0o0OO0o0O));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f14660Oo0OoOo0Oo = animatorSet2;
        animatorSet2.playTogether(m12873o00OOo00OO(this.f14642O0O0oO0O0o.f14384O0o00O0o00));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f14661Oo0o0Oo0o0 = animatorSet3;
        animatorSet3.playTogether(m12874o00Ooo00Oo(this.f14642O0O0oO0O0o.f14381O0OOoO0OOo));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f14658Oo00oOo00o = animatorSet4;
        animatorSet4.playTogether(this.f14659Oo0OOOo0OO, this.f14660Oo0OoOo0Oo, this.f14661Oo0o0Oo0o0);
        this.f14658Oo00oOo00o.setDuration(800L);
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final /* synthetic */ void m12878o0O0Oo0O0O(UnlockDramaModel unlockDramaModel) {
        int i;
        if (unlockDramaModel != null) {
            this.f14647O0o0OO0o0O = unlockDramaModel;
            i = unlockDramaModel.unlockIndex;
        } else {
            i = -1;
        }
        BaseLog.m12271oOooooOooo(" start onShortPlayUnlocked");
        report("DplayDrama", "onShortPlayUnlocked", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("id", this.f14643O0OOoO0OOo.id + "", "unlockIndex", i + ""));
        PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener = this.f14646O0o00O0o00;
        if (shortPlayBlockResultListener != null) {
            shortPlayBlockResultListener.onShortPlayUnlocked();
            if (this.f14645O0OooO0Ooo != null && i != -1 && this.f14655OOOoOOOo != i) {
                BaseLog.m12271oOooooOooo("resetPosition unlockIndex = " + i);
                this.f14645O0OooO0Ooo.startPlayIndex(i);
            }
            this.f14646O0o00O0o00 = null;
        }
        oOooOoOooO.m18079oOooOoOooO(oOooOoOooO.f18159oOoOoOoO);
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        if (reelactPageVideoDetailBinding != null) {
            reelactPageVideoDetailBinding.f14379O00ooO00oo.setVisibility(8);
            this.f14642O0O0oO0O0o.f14390O0oo0O0oo0.setVisibility(8);
        }
        this.f14653O0oooO0ooo = -1;
    }

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public final /* synthetic */ void m12879o0O0oo0O0o(Boolean bool) {
        this.f14653O0oooO0ooo = -1;
    }

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public final /* synthetic */ boolean m12880o0OO0o0OO0(View view, MotionEvent motionEvent) {
        BaseLog.m12271oOooooOooo("viewTouch touch event");
        m12886o0Oooo0Ooo();
        return false;
    }

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public final /* synthetic */ void m12881o0OOOo0OOO(Float f) {
        report(IVideoEventLogger.FEATURE_KEY_SELECT_BITRATE, "playSpeed", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("playSpeed", f + ""));
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        if (reelactPageVideoDetailBinding != null) {
            reelactPageVideoDetailBinding.f14388O0oOOO0oOO.setText(f + "X");
        }
        ShortPlayFragment shortPlayFragment = this.f14645O0OooO0Ooo;
        if (shortPlayFragment != null) {
            shortPlayFragment.setVideoSpeed(f.floatValue());
        }
    }

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public final void m12882o0OOoo0OOo(int i, String str) {
        if (this.f14648O0o0oO0o0o) {
            return;
        }
        if (this.f14647O0o0OO0o0O == null) {
            this.f14648O0o0oO0o0o = true;
            O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
            return;
        }
        BaseLog.m12271oOooooOooo("preloadAd: index " + i + " from = " + str);
        UnlockDramaModel unlockDramaModel = this.f14647O0o0OO0o0O;
        if (unlockDramaModel.preloadTADV <= 0 || TextUtils.isEmpty(unlockDramaModel.preloadAd)) {
            return;
        }
        this.f14648O0o0oO0o0o = true;
        report("preloadAd", "start", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("index", i + ""));
        if (this.f14647O0o0OO0o0O.preloadAdType == 0) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17137Oo0oOOo0oO(this, this.f14647O0o0OO0o0O.preloadAd);
        } else {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17135Oo0OoOo0Oo(this, this.f14647O0o0OO0o0O.preloadAd);
        }
    }

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public final /* synthetic */ void m12883o0OOo0OO(ShortPlay shortPlay) {
        if (shortPlay != null) {
            BaseLog.m12271oOooooOooo("open new drama");
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this, "startPlayDrama", shortPlay);
            finish();
        } else if (this.f14651O0oOoO0oOo >= 0 && !TextUtils.isEmpty(this.f14652O0oo0O0oo0)) {
            m12890o0o0o0o0();
        } else {
            report("RecommendDialog", "closeAndFinish", null);
            finish();
        }
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public final void m12884o0Oo0o0Oo0() {
        if (this.f14651O0oOoO0oOo == -1) {
            return;
        }
        report("preloadCloseAd", "preload", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adType", this.f14651O0oOoO0oOo + "")}));
        int i = this.f14651O0oOoO0oOo;
        if (i == 0) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17137Oo0oOOo0oO(this, this.f14652O0oo0O0oo0);
        } else if (i == 1) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17135Oo0OoOo0Oo(this, this.f14652O0oo0O0oo0);
        }
    }

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public final void m12885o0OoOo0OoO() {
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        if (reelactPageVideoDetailBinding == null) {
            return;
        }
        reelactPageVideoDetailBinding.f14382O0Oo0O0Oo0.m12666O0oooO0ooo(new C5513oOooOoOooO());
    }

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public final void m12886o0Oooo0Ooo() {
        if (this.f14663OoO0OOoO0O || this.f14642O0O0oO0O0o == null) {
            return;
        }
        m12887o0Ooo0Oo();
        AnimatorSet animatorSet = this.f14658Oo00oOo00o;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f14658Oo00oOo00o.cancel();
        }
        this.f14642O0O0oO0O0o.f14393oOOoooOOoo.setAlpha(1.0f);
        this.f14642O0O0oO0O0o.f14393oOOoooOOoo.setTranslationY(0.0f);
        this.f14642O0O0oO0O0o.f14385O0o0OO0o0O.setAlpha(1.0f);
        this.f14642O0O0oO0O0o.f14385O0o0OO0o0O.setTranslationY(0.0f);
        this.f14642O0O0oO0O0o.f14384O0o00O0o00.setAlpha(1.0f);
        this.f14642O0O0oO0O0o.f14384O0o00O0o00.setTranslationY(0.0f);
        this.f14642O0O0oO0O0o.f14381O0OOoO0OOo.setAlpha(1.0f);
        this.f14642O0O0oO0O0o.f14381O0OOoO0OOo.setTranslationX(0.0f);
        this.f14663OoO0OOoO0O = true;
    }

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public final void m12887o0Ooo0Oo() {
        if (this.f14662Oo0oOOo0oO == null) {
            return;
        }
        p113Oo0OOo0O.oOooOoOooO.m2534oOoOoOoO().removeCallbacks(this.f14662Oo0oOOo0oO);
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public final void m12888o0o00o0o00(int i) {
        ShortPlayFragment shortPlayFragment = this.f14645O0OooO0Ooo;
        if (shortPlayFragment != null) {
            if (i == 1) {
                shortPlayFragment.startPlay();
            } else if (i == 2) {
                shortPlayFragment.pausePlay();
            }
        }
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public final void m12889o0o0Oo0o0O() {
        m12888o0o00o0o00(2);
        new oOooOoOooO.C0068oOooOoOooO(this).m4187O0O0oO0O0o(true).m4191oOoOoOoO(new RecommendDramaPopupView(this, this.f14650O0oOOO0oOO, new CommonCallBack() { // from class: ooO0͐ooO0ࠡ͐.O00ooťO00ooӂť
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f18648oOooOoOooO.m12883o0OOo0OO((ShortPlay) obj);
            }
        })).m11988Ooo0oOoo0o();
        m12884o0Oo0o0Oo0();
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public final void m12890o0o0o0o0() {
        O000oO000o o000oO000o = new O000oO000o();
        int i = this.f14651O0oOoO0oOo;
        if (i == 0) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17143OoOooOoOoo(this, this.f14654O0ooO0oo, this.f14652O0oo0O0oo0, o000oO000o);
        } else if (i == 1) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17144OoOoOoOo(this, this.f14654O0ooO0oo, this.f14652O0oo0O0oo0, o000oO000o);
        }
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    public final void m12891o0oO0o0oO0() {
        new oOooOoOooO.C0068oOooOoOooO(this).m4188O0OOoO0OOo(new oOOoooOOoo()).m4187O0O0oO0O0o(true).m4191oOoOoOoO(new PlayProgressPopupView(this, this.f14643O0OOoO0OOo, this.f14644O0Oo0O0Oo0, new oOoOoOoO())).m11988Ooo0oOoo0o();
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public final void m12892o0oOOo0oOO() {
        if (this.f14658Oo00oOo00o == null) {
            m12877o00ooo00oo();
        }
        if (this.f14658Oo00oOo00o.isRunning()) {
            return;
        }
        this.f14658Oo00oOo00o.start();
        this.f14663OoO0OOoO0O = false;
    }

    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public final void m12893o0oOo0oO() {
        new oOooOoOooO.C0068oOooOoOooO(this).m4187O0O0oO0O0o(true).m4191oOoOoOoO(new PlaySpeedPopupView(this, new CommonCallBack() { // from class: ooO0͐ooO0ࠡ͐.O0O0oŦO0O0oࢼŦ
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f18649oOooOoOooO.m12881o0OOOo0OOO((Float) obj);
            }
        })).m11988Ooo0oOoo0o();
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ, reason: contains not printable characters */
    public final void m12894o0oo0o0oo0() {
        if (this.f14662Oo0oOOo0oO == null) {
            this.f14662Oo0oOOo0oO = new Runnable() { // from class: ooO0͐ooO0ࠡ͐.O0OOoŨO0OOoચŨ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18650oOOoooOOoo.m12892o0oOOo0oOO();
                }
            };
        }
        m12887o0Ooo0Oo();
        p113Oo0OOo0O.oOooOoOooO.m2534oOoOoOoO().postDelayed(this.f14662Oo0oOOo0oO, 1500L);
    }

    /* renamed from: o0ooǆo0ooӗǆ, reason: contains not printable characters */
    public final void m12895o0ooo0oo() {
        this.f14642O0O0oO0O0o.f14385O0o0OO0o0O.setText(String.format(getString(R$string.reelact_play_title), Integer.valueOf(this.f14644O0Oo0O0Oo0)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        if (reelactPageVideoDetailBinding == null) {
            return;
        }
        if (view == reelactPageVideoDetailBinding.f14396oOooooOooo) {
            List list = this.f14650O0oOOO0oOO;
            if (list != null && !list.isEmpty()) {
                report("click", "imgBack", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("msg", "showRecommendDialog"), new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
                m12889o0o0Oo0o0O();
                return;
            }
            if (this.f14651O0oOoO0oOo < 0 || TextUtils.isEmpty(this.f14652O0oo0O0oo0)) {
                report("click", "imgBack", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("msg", VideoEventOneOutSync.END_TYPE_FINISH), new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
                finish();
                return;
            }
            report("click", "imgBack", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("msg", "showExitAd"), new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
            m12890o0o0o0o0();
            return;
        }
        if (view == reelactPageVideoDetailBinding.f14381O0OOoO0OOo) {
            report("click", "favorites", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
            boolean zIsSelected = this.f14642O0O0oO0O0o.f14378O000oO000o.isSelected();
            this.f14642O0O0oO0O0o.f14378O000oO000o.setSelected(zIsSelected ^ true);
            if (zIsSelected) {
                com.shortreel.drama.work.dramaU.oOOoooOOoo.m12744Oo0o0Oo0o0(this.f14643O0OOoO0OOo.id);
                return;
            } else {
                com.shortreel.drama.work.dramaU.oOOoooOOoo.m12741Oo00oOo00o(this.f14643O0OOoO0OOo);
                return;
            }
        }
        if (view == reelactPageVideoDetailBinding.f14384O0o00O0o00) {
            report("click", "bottomBt", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
            m12891o0oO0o0oO0();
            return;
        }
        if (view == reelactPageVideoDetailBinding.f14388O0oOOO0oOO) {
            report("click", "tvSpeed", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("playSpeed", MmKvManager.m12187O000oO000o("key_play_drama_speed", 1.0f) + "")}));
            m12893o0oOo0oO();
            return;
        }
        if (view == reelactPageVideoDetailBinding.f14379O00ooO00oo) {
            report("click", "play", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("isUnlockingPosition", this.f14653O0oooO0ooo + "")}));
            m12888o0o00o0o00(1);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        this.f14642O0O0oO0O0o = ReelactPageVideoDetailBinding.m12535oOoOoOoO(getLayoutInflater());
        MmKvManager.m12192O0o00O0o00("hasEnterDetail", true);
        setContentView(this.f14642O0O0oO0O0o.getRoot());
        ShortPlay shortPlay = (ShortPlay) getIntent().getParcelableExtra("shortPlay");
        this.f14643O0OOoO0OOo = shortPlay;
        if (shortPlay == null) {
            finish();
            return;
        }
        if (getIntent().hasExtra("playPosition")) {
            this.f14644O0Oo0O0Oo0 = getIntent().getIntExtra("playPosition", 1);
        } else {
            this.f14644O0Oo0O0Oo0 = com.shortreel.drama.work.dramaU.oOOoooOOoo.m12730O0o0OO0o0O(this.f14643O0OOoO0OOo.id);
        }
        UiUtils.m12254oOooooOooo(this.f14642O0O0oO0O0o.f14392O0ooO0oo);
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        viewClick(reelactPageVideoDetailBinding.f14396oOooooOooo, reelactPageVideoDetailBinding.f14381O0OOoO0OOo, reelactPageVideoDetailBinding.f14384O0o00O0o00, reelactPageVideoDetailBinding.f14388O0oOOO0oOO);
        this.f14654O0ooO0oo = "player";
        this.f14649O0oO0O0oO0 = new C6607O0OooO0Ooo(this, this.f14643O0OOoO0OOo, "player", this.f14642O0O0oO0O0o.f14382O0Oo0O0Oo0, new CommonCallBack() { // from class: ooO0͐ooO0ࠡ͐.oOooOęoOooOၑę
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f18683oOooOoOooO.m12878o0O0Oo0O0O((UnlockDramaModel) obj);
            }
        }, new CommonCallBack() { // from class: ooO0͐ooO0ࠡ͐.oOoooĚoOoooюĚ
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f18684oOooOoOooO.m12879o0O0oo0O0o((Boolean) obj);
            }
        });
        this.f14642O0O0oO0O0o.f14391O0oooO0ooo.setOnTouchListener(new View.OnTouchListener() { // from class: ooO0͐ooO0ࠡ͐.oOoOŞoOoO๓Ş
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f18682oOOoooOOoo.m12880o0OO0o0OO0(view, motionEvent);
            }
        });
        this.f14642O0O0oO0O0o.f14390O0oo0O0oo0.setOnTouchListener(new View.OnTouchListener() { // from class: ooO0͐ooO0ࠡ͐.oOOooşoOOooವş
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DramaDetailActivityM.m12837O0o0OO0o0O(view, motionEvent);
            }
        });
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14642O0O0oO0O0o = null;
        p112Oo0OOo0O.O000oO000o.m2524O0o00O0o00();
        m12887o0Ooo0Oo();
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        report("click", "keycode_back", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("lastIndex", this.f14644O0Oo0O0Oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14656OOo0OOo0 + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14657OOoOOOoO + "")}));
        List list = this.f14650O0oOOO0oOO;
        if (list != null && !list.isEmpty()) {
            m12889o0o0Oo0o0O();
            return true;
        }
        if (this.f14651O0oOoO0oOo < 0 || TextUtils.isEmpty(this.f14652O0oo0O0oo0)) {
            BaseLog.m12271oOooooOooo("no recommend list and no close page ad");
            return super.onKeyUp(i, keyEvent);
        }
        m12890o0o0o0o0();
        return true;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        if (reelactPageVideoDetailBinding != null) {
            reelactPageVideoDetailBinding.f14382O0Oo0O0Oo0.setVisible(false);
        }
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onReelsInitEvent(RewardDialogEvent rewardDialogEvent) {
        int i;
        if (this.f14642O0O0oO0O0o == null || (i = rewardDialogEvent.dialogShow) == 0 || this.f14653O0oooO0ooo != -1) {
            return;
        }
        if (i == 1) {
            m12888o0o00o0o00(2);
        } else {
            m12888o0o00o0o00(1);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onResume();
        if (!this.f14664OoO0oOoO0o) {
            StatusViewUtils.m12320oOOoooOOoo(this, false);
            this.f14664OoO0oOoO0o = true;
            m12895o0ooo0oo();
            this.f14642O0O0oO0O0o.f14383O0OooO0Ooo.setText(String.format(getString(R$string.reelact_tol_number), Integer.valueOf(this.f14643O0OOoO0OOo.total)));
            this.f14642O0O0oO0O0o.f14386O0o0oO0o0o.setText(this.f14643O0OOoO0OOo.title);
            m12875o00Oo00O();
            this.f14642O0O0oO0O0o.f14378O000oO000o.setSelected(com.shortreel.drama.work.dramaU.oOOoooOOoo.m12739OOo0OOo0(this.f14643O0OOoO0OOo.id));
            m12885o0OoOo0OoO();
            p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18158oOOoooOOoo);
        }
        ReelactPageVideoDetailBinding reelactPageVideoDetailBinding = this.f14642O0O0oO0O0o;
        if (reelactPageVideoDetailBinding != null) {
            reelactPageVideoDetailBinding.f14382O0Oo0O0Oo0.setVisible(true);
        }
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public final /* synthetic */ void m12896oo000oo000(float f) {
        ShortPlayFragment shortPlayFragment = this.f14645O0OooO0Ooo;
        if (shortPlayFragment != null) {
            shortPlayFragment.setVideoSpeed(f);
        }
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
