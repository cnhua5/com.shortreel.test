package com.shortreel.base.util.Popup;

import com.shortreel.base.util.utils.log.BaseLog;
import java.util.Map;
import kotlin.Metadata;
import p112Oo0OOo0O.O000oO000o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0018\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/shortreel/base/util/Popup/CommonPopupReport;", "", "", "O000oŠO000o͗Š", "()V", "", "event", "action", "oOooOęoOooOၑę", "(Ljava/lang/String;Ljava/lang/String;)V", "", "context", "oOoOŞoOoO๓Ş", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "oOOooşoOOooವş", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface CommonPopupReport {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* renamed from: O000oŠO000o͗Š */
    default void mo12203O000oO000o() {
        BaseLog.m12271oOooooOooo("showReport: " + getClass().getSimpleName());
        O000oO000o.m2522O0Oo0O0Oo0(getClass().getSimpleName(), "", 0L, 0L, "", "onShow", null);
    }

    /* renamed from: oOOooşoOOooವş */
    default void mo12204oOOoooOOoo() {
        O000oO000o.m2522O0Oo0O0Oo0(getClass().getSimpleName(), "", 0L, 0L, "", "onDismiss", null);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    default void mo12205oOoOoOoO(String event, String action, Map context) {
        O000oO000o.m2522O0Oo0O0Oo0(getClass().getSimpleName(), "", 0L, 0L, event, action, context);
    }

    /* renamed from: oOooOęoOooOၑę */
    default void mo12206oOooOoOooO(String event, String action) {
        O000oO000o.m2522O0Oo0O0Oo0(getClass().getSimpleName(), "", 0L, 0L, event, action, null);
    }
}
