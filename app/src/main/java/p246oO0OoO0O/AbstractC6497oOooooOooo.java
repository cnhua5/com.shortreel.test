package p246oO0OoO0O;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.activityManager.PageUtil;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.work.bxm.SplashShowActivity;
import com.shortreel.drama.work.collection.CollectionBrowserActivity;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import com.shortreel.drama.work.fankui.FanKuiActivity;
import com.shortreel.drama.work.historyRecord.PlaybackHistoryActivity;
import com.shortreel.drama.work.information.AppInfoDisplayActivity;
import com.shortreel.drama.work.language.LanguageSwitchActivityM;
import com.shortreel.drama.work.mainP.HistoryBarEvent;
import com.shortreel.drama.work.play.DramaDetailActivityM;
import com.shortreel.drama.work.searchDrama.SearchDramaActivityM;
import com.shortreel.drama.work.tixian.TixianActivity;
import com.shortreel.drama.work.webview.SimpleWebActivityM;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.expressad.foundation.on.o.om;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p112Oo0OOo0O.O000oO000o;
import p220o0o0o0o0.InterfaceC6406O0oO0O0oO0;
import p220o0o0o0o0.O0OOoO0OOo;
import p234o0ooo0oo.O0Oo0O0Oo0;

/* renamed from: oO0O͂oO0Oӗ͂.oOoooĚoOoooюĚ */
/* loaded from: classes6.dex */
public abstract class AbstractC6497oOooooOooo {
    /* renamed from: O000oŠO000o͗Š */
    public static void m17934O000oO000o(Activity activity, List list) {
        oOOoooOOoo.m12749OoOO0OoOO0(list, new oOooOoOooO(activity));
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m17935O00ooO00oo(Activity activity, Object... objArr) {
        String str = (objArr == null || objArr.length <= 3) ? "" : (String) objArr[3];
        if (objArr != null && objArr.length > 2) {
        }
        m17937oOOoooOOoo("DialogAd", "startShow", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("from", "", "action", "intstAd"));
        if (activity == null) {
            activity = PageManager.INSTANCE.m12267oOooOoOooO().m12259O0O0oO0O0o();
        }
        String str2 = (objArr == null || objArr.length <= 0) ? "" : (String) objArr[0];
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        O0OOoO0OOo.m17119O0oOoO0oOo().m17144OoOoOoOo(activity, str, str2, new C0702oOooooOooo(""));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static void m17936O0O0oO0O0o(Activity activity, Object... objArr) {
        String str = (objArr == null || objArr.length <= 3) ? "" : (String) objArr[3];
        if (objArr != null && objArr.length > 2) {
        }
        m17937oOOoooOOoo("rewardAd", "startShow", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("from", "", "action", "intstAd"));
        if (activity == null) {
            activity = PageManager.INSTANCE.m12267oOooOoOooO().m12259O0O0oO0O0o();
        }
        String str2 = (objArr == null || objArr.length <= 0) ? "" : (String) objArr[0];
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        O0OOoO0OOo.m17119O0oOoO0oOo().m17143OoOooOoOoo(activity, str, str2, new oOoOoOoO(""));
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m17937oOOoooOOoo(String str, String str2, Map map) {
        O000oO000o.m2522O0Oo0O0Oo0("ActionManager", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), str, str2, map);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m17938oOoOoOoO(final Activity activity, String str, Object... objArr) {
        BaseLog.m12271oOooooOooo("doAction " + str);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1902518381:
                if (str.equals("playDrama")) {
                    c = 0;
                    break;
                }
                break;
            case -1785238953:
                if (str.equals("favorites")) {
                    c = 1;
                    break;
                }
                break;
            case -1613589672:
                if (str.equals("language")) {
                    c = 2;
                    break;
                }
                break;
            case -1600335318:
                if (str.equals("withdrawHistory")) {
                    c = 3;
                    break;
                }
                break;
            case -1194688757:
                if (str.equals("aboutUs")) {
                    c = 4;
                    break;
                }
                break;
            case -940242166:
                if (str.equals("withdraw")) {
                    c = 5;
                    break;
                }
                break;
            case -906336856:
                if (str.equals(AppLovinEventTypes.USER_EXECUTED_SEARCH)) {
                    c = 6;
                    break;
                }
                break;
            case -895866265:
                if (str.equals(om.om)) {
                    c = 7;
                    break;
                }
                break;
            case -239581262:
                if (str.equals("rewardAd")) {
                    c = '\b';
                    break;
                }
                break;
            case -192454747:
                if (str.equals("feedBack")) {
                    c = '\t';
                    break;
                }
                break;
            case 117588:
                if (str.equals("web")) {
                    c = '\n';
                    break;
                }
                break;
            case 926934164:
                if (str.equals("history")) {
                    c = 11;
                    break;
                }
                break;
            case 1893962841:
                if (str.equals("redpacket")) {
                    c = '\f';
                    break;
                }
                break;
            case 1958480595:
                if (str.equals("intstAd")) {
                    c = '\r';
                    break;
                }
                break;
            case 2038106449:
                if (str.equals("startPlayDrama")) {
                    c = 14;
                    break;
                }
                break;
        }
        Intent intent = null;
        switch (c) {
            case 0:
                if (objArr != null && objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        try {
                            String string = new JSONObject((String) obj).getString("id");
                            if (!TextUtils.isEmpty(string)) {
                                m17934O000oO000o(activity, Collections.singletonList(Long.valueOf(Long.parseLong(string))));
                                break;
                            } else {
                                break;
                            }
                        } catch (JSONException unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                activity.startActivity(new Intent(activity, (Class<?>) CollectionBrowserActivity.class));
                break;
            case 2:
                activity.startActivity(new Intent(activity, (Class<?>) LanguageSwitchActivityM.class));
                break;
            case 3:
                break;
            case 4:
                activity.startActivity(new Intent(activity, (Class<?>) AppInfoDisplayActivity.class));
                break;
            case 5:
                activity.startActivity(new Intent(activity, (Class<?>) TixianActivity.class));
                break;
            case 6:
                activity.startActivity(new Intent(activity, (Class<?>) SearchDramaActivityM.class));
                break;
            case 7:
                p113Oo0OOo0O.oOooOoOooO.m2534oOoOoOoO().postDelayed(new Runnable() { // from class: oO0O͂oO0Oӗ͂.oOooOęoOooOၑę
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC6497oOooooOooo.m17939oOooOoOooO(activity);
                    }
                }, 50L);
                break;
            case '\b':
                m17936O0O0oO0O0o(activity, objArr);
                break;
            case '\t':
                activity.startActivity(new Intent(activity, (Class<?>) FanKuiActivity.class));
                break;
            case '\n':
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                    Intent intent2 = new Intent(activity, (Class<?>) SimpleWebActivityM.class);
                    intent2.putExtra("url", (String) objArr[0]);
                    activity.startActivity(intent2);
                    break;
                }
                break;
            case 11:
                activity.startActivity(new Intent(activity, (Class<?>) PlaybackHistoryActivity.class));
                break;
            case '\f':
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        O0Oo0O0Oo0.m17713oOooooOooo(activity, (String) obj2, null);
                        break;
                    }
                }
                break;
            case '\r':
                m17935O00ooO00oo(activity, objArr);
                break;
            case 14:
                p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new HistoryBarEvent(false));
                if (objArr != null && objArr.length > 0) {
                    Object obj3 = objArr[0];
                    if (obj3 instanceof ShortPlay) {
                        intent = new Intent(activity, (Class<?>) DramaDetailActivityM.class);
                        intent.putExtra("shortPlay", (ShortPlay) obj3);
                    }
                    if (intent != null && objArr.length > 1) {
                        Object obj4 = objArr[1];
                        if (obj4 instanceof Integer) {
                            intent.putExtra("playPosition", (Integer) obj4);
                        }
                    }
                    if (intent != null) {
                        activity.startActivity(intent);
                        break;
                    }
                }
                break;
            default:
                p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new p246oO0OoO0O.oOoOoOoO(str, objArr));
                break;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m17939oOooOoOooO(Activity activity) {
        if (PageUtil.m12268oOooOoOooO(activity)) {
            Intent intent = new Intent(activity, (Class<?>) SplashShowActivity.class);
            intent.putExtra("from_main", true);
            activity.startActivity(intent);
        }
    }

    /* renamed from: oO0O͂oO0Oӗ͂.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements InterfaceC6406O0oO0O0oO0 {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ String f18022oOooOoOooO;

        public oOoOoOoO(String str) {
            this.f18022oOooOoOooO = str;
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
            AbstractC6497oOooooOooo.m17937oOOoooOOoo("rewardAd", "onShow", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("from", "" + this.f18022oOooOoOooO, "action", "intstAd"));
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12714oOooooOooo(int i) {
        }
    }

    /* renamed from: oO0O͂oO0Oӗ͂.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public class oOooOoOooO implements PSSDK.FeedListResultListener {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ Activity f18023oOooOoOooO;

        public oOooOoOooO(Activity activity) {
            this.f18023oOooOoOooO = activity;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this.f18023oOooOoOooO, "startPlayDrama", feedListLoadResult.dataList.get(0));
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }
    }

    /* renamed from: oO0O͂oO0Oӗ͂.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ */
    public class C0702oOooooOooo implements InterfaceC6406O0oO0O0oO0 {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ String f18024oOooOoOooO;

        public C0702oOooooOooo(String str) {
            this.f18024oOooOoOooO = str;
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
            AbstractC6497oOooooOooo.m17937oOOoooOOoo("DialogAd", "onShow", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("from", "" + this.f18024oOooOoOooO, "action", "intstAd"));
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12714oOooooOooo(int i) {
        }
    }
}
