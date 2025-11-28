package com.google.firebase.sessions;

import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.thinkup.expressad.videocommon.oo.m;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import p218o0o0o0o0.InterfaceC6398oOooooOooo;
import p218o0o0o0o0.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5284oOooOoOooO implements oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOooOoOooO f12892oOooOoOooO = new C5284oOooOoOooO();

    /* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements p209o0Oooo0Ooo.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final O000oO000o f12895oOooOoOooO = new O000oO000o();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12896oOooooOooo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("eventType");

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12894oOoOoOoO = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("sessionData");

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12893oOOoooOOoo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("applicationInfo");

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11630oOooOoOooO(SessionEvent sessionEvent, p209o0Oooo0Ooo.O000oO000o o000oO000o) {
            o000oO000o.mo16884oOoOoOoO(f12896oOooooOooo, sessionEvent.getEventType());
            o000oO000o.mo16884oOoOoOoO(f12894oOoOoOoO, sessionEvent.getSessionData());
            o000oO000o.mo16884oOoOoOoO(f12893oOOoooOOoo, sessionEvent.getApplicationInfo());
        }
    }

    /* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę$O00ooťO00ooӂť, reason: invalid class name */
    public static final class O00ooO00oo implements p209o0Oooo0Ooo.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final O00ooO00oo f12903oOooOoOooO = new O00ooO00oo();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12904oOooooOooo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo(JsonStorageKeyNames.SESSION_ID_KEY);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12902oOoOoOoO = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("firstSessionId");

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12901oOOoooOOoo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("sessionIndex");

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12897O000oO000o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("eventTimestampUs");

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12898O00ooO00oo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("dataCollectionStatus");

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12899O0O0oO0O0o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("firebaseInstallationId");

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12900O0OOoO0OOo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("firebaseAuthenticationToken");

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11630oOooOoOooO(SessionInfo sessionInfo, p209o0Oooo0Ooo.O000oO000o o000oO000o) {
            o000oO000o.mo16884oOoOoOoO(f12904oOooooOooo, sessionInfo.getSessionId());
            o000oO000o.mo16884oOoOoOoO(f12902oOoOoOoO, sessionInfo.getFirstSessionId());
            o000oO000o.mo16882O00ooO00oo(f12901oOOoooOOoo, sessionInfo.getSessionIndex());
            o000oO000o.mo16881O000oO000o(f12897O000oO000o, sessionInfo.getEventTimestampUs());
            o000oO000o.mo16884oOoOoOoO(f12898O00ooO00oo, sessionInfo.getDataCollectionStatus());
            o000oO000o.mo16884oOoOoOoO(f12899O0O0oO0O0o, sessionInfo.getFirebaseInstallationId());
            o000oO000o.mo16884oOoOoOoO(f12900O0OOoO0OOo, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    /* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements p209o0Oooo0Ooo.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final oOOoooOOoo f12908oOooOoOooO = new oOOoooOOoo();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12909oOooooOooo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PROCESSNAME);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12907oOoOoOoO = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("pid");

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12906oOOoooOOoo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("importance");

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12905O000oO000o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("defaultProcess");

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11630oOooOoOooO(ProcessDetails processDetails, p209o0Oooo0Ooo.O000oO000o o000oO000o) {
            o000oO000o.mo16884oOoOoOoO(f12909oOooooOooo, processDetails.getProcessName());
            o000oO000o.mo16882O00ooO00oo(f12907oOoOoOoO, processDetails.getPid());
            o000oO000o.mo16882O00ooO00oo(f12906oOOoooOOoo, processDetails.getImportance());
            o000oO000o.mo16885oOooOoOooO(f12905O000oO000o, processDetails.getIsDefaultProcess());
        }
    }

    /* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements p209o0Oooo0Ooo.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final oOoOoOoO f12912oOooOoOooO = new oOoOoOoO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12913oOooooOooo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("performance");

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12911oOoOoOoO = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("crashlytics");

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12910oOOoooOOoo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("sessionSamplingRate");

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11630oOooOoOooO(DataCollectionStatus dataCollectionStatus, p209o0Oooo0Ooo.O000oO000o o000oO000o) {
            o000oO000o.mo16884oOoOoOoO(f12913oOooooOooo, dataCollectionStatus.getPerformance());
            o000oO000o.mo16884oOoOoOoO(f12911oOoOoOoO, dataCollectionStatus.getCrashlytics());
            o000oO000o.mo16883oOOoooOOoo(f12910oOOoooOOoo, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    /* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0301oOooOoOooO implements p209o0Oooo0Ooo.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final C0301oOooOoOooO f12919oOooOoOooO = new C0301oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12920oOooooOooo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12918oOoOoOoO = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("versionName");

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12917oOOoooOOoo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("appBuildVersion");

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12914O000oO000o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("deviceManufacturer");

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12915O00ooO00oo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("currentProcessDetails");

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12916O0O0oO0O0o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("appProcessDetails");

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11630oOooOoOooO(AndroidApplicationInfo androidApplicationInfo, p209o0Oooo0Ooo.O000oO000o o000oO000o) {
            o000oO000o.mo16884oOoOoOoO(f12920oOooooOooo, androidApplicationInfo.getPackageName());
            o000oO000o.mo16884oOoOoOoO(f12918oOoOoOoO, androidApplicationInfo.getVersionName());
            o000oO000o.mo16884oOoOoOoO(f12917oOOoooOOoo, androidApplicationInfo.getAppBuildVersion());
            o000oO000o.mo16884oOoOoOoO(f12914O000oO000o, androidApplicationInfo.getDeviceManufacturer());
            o000oO000o.mo16884oOoOoOoO(f12915O00ooO00oo, androidApplicationInfo.getCurrentProcessDetails());
            o000oO000o.mo16884oOoOoOoO(f12916O0O0oO0O0o, androidApplicationInfo.getAppProcessDetails());
        }
    }

    /* renamed from: com.google.firebase.sessions.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5285oOooooOooo implements p209o0Oooo0Ooo.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final C5285oOooooOooo f12926oOooOoOooO = new C5285oOooooOooo();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12927oOooooOooo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo(m.ooo);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12925oOoOoOoO = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("deviceModel");

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12924oOOoooOOoo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("sessionSdkVersion");

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12921O000oO000o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12922O00ooO00oo = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("logEnvironment");

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final p209o0Oooo0Ooo.oOoOoOoO f12923O0O0oO0O0o = p209o0Oooo0Ooo.oOoOoOoO.m16888oOOoooOOoo("androidAppInfo");

        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11630oOooOoOooO(ApplicationInfo applicationInfo, p209o0Oooo0Ooo.O000oO000o o000oO000o) {
            o000oO000o.mo16884oOoOoOoO(f12927oOooooOooo, applicationInfo.getAppId());
            o000oO000o.mo16884oOoOoOoO(f12925oOoOoOoO, applicationInfo.getDeviceModel());
            o000oO000o.mo16884oOoOoOoO(f12924oOOoooOOoo, applicationInfo.getSessionSdkVersion());
            o000oO000o.mo16884oOoOoOoO(f12921O000oO000o, applicationInfo.getOsVersion());
            o000oO000o.mo16884oOoOoOoO(f12922O00ooO00oo, applicationInfo.getLogEnvironment());
            o000oO000o.mo16884oOoOoOoO(f12923O0O0oO0O0o, applicationInfo.getAndroidAppInfo());
        }
    }

    @Override // p218o0o0o0o0.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo11629oOooOoOooO(InterfaceC6398oOooooOooo interfaceC6398oOooooOooo) {
        interfaceC6398oOooooOooo.mo17071oOooOoOooO(SessionEvent.class, O000oO000o.f12895oOooOoOooO);
        interfaceC6398oOooooOooo.mo17071oOooOoOooO(SessionInfo.class, O00ooO00oo.f12903oOooOoOooO);
        interfaceC6398oOooooOooo.mo17071oOooOoOooO(DataCollectionStatus.class, oOoOoOoO.f12912oOooOoOooO);
        interfaceC6398oOooooOooo.mo17071oOooOoOooO(ApplicationInfo.class, C5285oOooooOooo.f12926oOooOoOooO);
        interfaceC6398oOooooOooo.mo17071oOooOoOooO(AndroidApplicationInfo.class, C0301oOooOoOooO.f12919oOooOoOooO);
        interfaceC6398oOooooOooo.mo17071oOooOoOooO(ProcessDetails.class, oOOoooOOoo.f12908oOooOoOooO);
    }
}
