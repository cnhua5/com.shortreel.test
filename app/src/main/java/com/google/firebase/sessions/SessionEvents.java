package com.google.firebase.sessions;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.sessions.api.SessionSubscriber;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO;
import p216o0o0Oo0o0O.oOOoooOOoo;
import p256oOO0oOO0.O000oO000o;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/google/firebase/sessions/SessionEvents;", "", "<init>", "()V", "LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "firebaseApp", "Lcom/google/firebase/sessions/SessionDetails;", "sessionDetails", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "sessionsSettings", "", "Lcom/google/firebase/sessions/api/SessionSubscriber$Name;", "Lcom/google/firebase/sessions/api/SessionSubscriber;", "subscribers", "", "firebaseInstallationId", "firebaseAuthenticationToken", "Lcom/google/firebase/sessions/SessionEvent;", "oOooOęoOooOၑę", "(LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;Lcom/google/firebase/sessions/SessionDetails;Lcom/google/firebase/sessions/settings/SessionsSettings;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/sessions/SessionEvent;", "Lcom/google/firebase/sessions/ApplicationInfo;", "oOoooĚoOoooюĚ", "(LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;)Lcom/google/firebase/sessions/ApplicationInfo;", "subscriber", "Lcom/google/firebase/sessions/DataCollectionState;", "oOOooşoOOooವş", "(Lcom/google/firebase/sessions/api/SessionSubscriber;)Lcom/google/firebase/sessions/DataCollectionState;", "Lo0Oooʒo0OooՀʒ/oOooOęoOooOၑę;", "Lo0Oooʒo0OooՀʒ/oOooOęoOooOၑę;", "oOoOŞoOoO๓Ş", "()Lo0Oooʒo0OooՀʒ/oOooOęoOooOၑę;", "SESSION_EVENT_ENCODER", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SessionEvents {

    /* renamed from: oOooOęoOooOၑę */
    public static final SessionEvents f12838oOooOoOooO = new SessionEvents();

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public static final InterfaceC6359oOooOoOooO SESSION_EVENT_ENCODER;

    static {
        InterfaceC6359oOooOoOooO interfaceC6359oOooOoOooOM17066O0Oo0O0Oo0 = new oOOoooOOoo().m17067O0OooO0Ooo(C5284oOooOoOooO.f12892oOooOoOooO).m17068O0o00O0o00(true).m17066O0Oo0O0Oo0();
        Intrinsics.checkNotNullExpressionValue(interfaceC6359oOooOoOooOM17066O0Oo0O0Oo0, "build(...)");
        SESSION_EVENT_ENCODER = interfaceC6359oOooOoOooOM17066O0Oo0O0Oo0;
    }

    private SessionEvents() {
    }

    /* renamed from: oOOooşoOOooವş */
    public final DataCollectionState m11564oOOoooOOoo(SessionSubscriber subscriber) {
        return subscriber == null ? DataCollectionState.f12756O000oO000o : subscriber.mo3772oOooOoOooO() ? DataCollectionState.f12757O00ooO00oo : DataCollectionState.f12758O0O0oO0O0o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final InterfaceC6359oOooOoOooO m11565oOoOoOoO() {
        return SESSION_EVENT_ENCODER;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final SessionEvent m11566oOooOoOooO(O000oO000o firebaseApp, SessionDetails sessionDetails, SessionsSettings sessionsSettings, Map subscribers, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new SessionEvent(EventType.f12768O000oO000o, new SessionInfo(sessionDetails.getSessionId(), sessionDetails.getFirstSessionId(), sessionDetails.getSessionIndex(), sessionDetails.getSessionStartTimestampUs(), new DataCollectionStatus(m11564oOOoooOOoo((SessionSubscriber) subscribers.get(SessionSubscriber.Name.f12884O000oO000o)), m11564oOOoooOOoo((SessionSubscriber) subscribers.get(SessionSubscriber.Name.f12888oOOoooOOoo)), sessionsSettings.m11671oOooOoOooO()), firebaseInstallationId, firebaseAuthenticationToken), m11567oOooooOooo(firebaseApp));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final ApplicationInfo m11567oOooooOooo(O000oO000o firebaseApp) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Context contextM18028O0o0OO0o0O = firebaseApp.m18028O0o0OO0o0O();
        Intrinsics.checkNotNullExpressionValue(contextM18028O0o0OO0o0O, "getApplicationContext(...)");
        String packageName = contextM18028O0o0OO0o0O.getPackageName();
        PackageInfo packageInfo = contextM18028O0o0OO0o0O.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        String strM18044oOoOoOoO = firebaseApp.m18030O0oOoO0oOo().m18044oOoOoOoO();
        Intrinsics.checkNotNullExpressionValue(strM18044oOoOoOoO, "getApplicationId(...)");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        LogEnvironment logEnvironment = LogEnvironment.f12779O0O0oO0O0o;
        Intrinsics.checkNotNull(packageName);
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        ProcessDetailsProvider processDetailsProvider = ProcessDetailsProvider.f12831oOooOoOooO;
        Context contextM18028O0o0OO0o0O2 = firebaseApp.m18028O0o0OO0o0O();
        Intrinsics.checkNotNullExpressionValue(contextM18028O0o0OO0o0O2, "getApplicationContext(...)");
        ProcessDetails processDetailsM11554oOooooOooo = processDetailsProvider.m11554oOooooOooo(contextM18028O0o0OO0o0O2);
        Context contextM18028O0o0OO0o0O3 = firebaseApp.m18028O0o0OO0o0O();
        Intrinsics.checkNotNullExpressionValue(contextM18028O0o0OO0o0O3, "getApplicationContext(...)");
        return new ApplicationInfo(strM18044oOoOoOoO, MODEL, "3.0.0", RELEASE, logEnvironment, new AndroidApplicationInfo(packageName, str2, strValueOf, MANUFACTURER, processDetailsM11554oOooooOooo, processDetailsProvider.m11553oOooOoOooO(contextM18028O0o0OO0o0O3)));
    }
}
