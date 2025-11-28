package com.shortreel.drama.work.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.work.bxm.SplashShowActivity;
import com.shortreel.drama.work.mainP.MainPageActivityM;
import java.util.Map;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p123Oo0oOo0o.oOooOoOooO;
import p212o0Ooo0Oo.oOoOoOoO;

/* loaded from: classes6.dex */
public class DkActivity extends Activity implements InterfaceC1184oOooOoOooO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m12722oOooOoOooO(String str) {
        Uri uri;
        BaseLog.m12269oOoOoOoO("xxq", "handle: uriString = " + str);
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("path");
        String queryParameter2 = uri.getQueryParameter("action");
        String queryParameter3 = uri.getQueryParameter("param0");
        String queryParameter4 = uri.getQueryParameter("param1");
        String queryParameter5 = uri.getQueryParameter("param2");
        String queryParameter6 = uri.getQueryParameter("from");
        BaseLog.m12271oOooooOooo("handle: page = " + queryParameter + " action = " + queryParameter2);
        DkEvent dkEvent = new DkEvent(queryParameter, queryParameter2);
        dkEvent.param0 = queryParameter3;
        dkEvent.param1 = queryParameter4;
        dkEvent.param2 = queryParameter5;
        dkEvent.from = queryParameter6;
        PageManager.Companion companion = PageManager.INSTANCE;
        boolean z = companion.m12267oOooOoOooO().m12258O00ooO00oo().size() <= 1 && !companion.m12267oOooOoOooO().m12266oOoOoOoO(MainPageActivityM.class);
        BaseLog.m12271oOooooOooo("handle: from = " + queryParameter6 + "  page = " + queryParameter + "  action = " + queryParameter2 + "  param0 = " + queryParameter3 + "  param1 = " + queryParameter4 + "  param2 = " + queryParameter5 + " isColdStar = " + z);
        String strM2781O0o00O0o00 = oOooOoOooO.m2781O0o00O0o00();
        String strM10720O000oO000o = OOo0OOo0.m10720O000oO000o(queryParameter);
        String strM10720O000oO000o2 = OOo0OOo0.m10720O000oO000o(queryParameter2);
        String strM10720O000oO000o3 = OOo0OOo0.m10720O000oO000o(queryParameter3);
        String strM10720O000oO000o4 = OOo0OOo0.m10720O000oO000o(queryParameter4);
        String strM10720O000oO000o5 = OOo0OOo0.m10720O000oO000o(queryParameter5);
        String strM10720O000oO000o6 = OOo0OOo0.m10720O000oO000o(queryParameter6);
        String strM10720O000oO000o7 = OOo0OOo0.m10720O000oO000o(strM2781O0o00O0o00);
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        sb.append("");
        report("deepLink", "handle", AbstractC5188Oo0OoOo0Oo.m10909O0oo0O0oo0("page", strM10720O000oO000o, "action", strM10720O000oO000o2, "param0", strM10720O000oO000o3, "param1", strM10720O000oO000o4, "param2", strM10720O000oO000o5, "from", strM10720O000oO000o6, "eventId", strM10720O000oO000o7, "isColdStar", sb.toString()));
        if (companion.m12267oOooOoOooO().m12266oOoOoOoO(MainPageActivityM.class)) {
            BaseLog.m12271oOooooOooo("handle: 发送普通事件");
            oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(dkEvent);
        } else {
            BaseLog.m12271oOooooOooo("handle: 发送粘连事件");
            oOoOoOoO.m16989oOoOoOoO().m17000O0oOOO0oOO(dkEvent);
            startActivity(new Intent(this, (Class<?>) SplashShowActivity.class));
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = (getIntent() == null || getIntent().getData() == null) ? null : getIntent().getData().toString();
        report("deepLink", "onCreate", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("uriString", OOo0OOo0.m10720O000oO000o(string)));
        m12722oOooOoOooO(string);
        finish();
    }

    @Override // p112Oo0OOo0O.InterfaceC1184oOooOoOooO
    public /* bridge */ /* synthetic */ void report(String str, String str2) {
        super.report(str, str2);
    }

    @Override // p112Oo0OOo0O.InterfaceC1184oOooOoOooO
    public /* bridge */ /* synthetic */ void report(String str, String str2, String str3, Map map) {
        super.report(str, str2, str3, map);
    }

    @Override // p112Oo0OOo0O.InterfaceC1184oOooOoOooO
    public /* bridge */ /* synthetic */ void report(String str, String str2, Map map) {
        super.report(str, str2, map);
    }
}
