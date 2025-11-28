package com.google.firebase.sessions;

import android.content.Context;
import android.os.Process;
import com.google.firebase.sessions.ProcessDataManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u001a\u0010&\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010 R\u001b\u0010,\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010-¨\u0006/"}, d2 = {"Lcom/google/firebase/sessions/ProcessDataManagerImpl;", "Lcom/google/firebase/sessions/ProcessDataManager;", "Landroid/content/Context;", "appContext", "Lcom/google/firebase/sessions/UuidGenerator;", "uuidGenerator", "<init>", "(Landroid/content/Context;Lcom/google/firebase/sessions/UuidGenerator;)V", "", "", "Lcom/google/firebase/sessions/ProcessData;", "processDataMap", "", "oOoOŞoOoO๓Ş", "(Ljava/util/Map;)Z", "oOoooĚoOoooюĚ", "", "O00ooťO00ooӂť", "()V", "O000oŠO000o͗Š", "(Ljava/util/Map;)Ljava/util/Map;", "", "Lcom/google/firebase/sessions/ProcessDetails;", "O0OooūO0Oooېū", "()Ljava/util/List;", "processDetails", "processData", "O0oO0űO0oO0ƙű", "(Lcom/google/firebase/sessions/ProcessDetails;Lcom/google/firebase/sessions/ProcessData;)Z", "oOooOęoOooOၑę", "Landroid/content/Context;", "Lkotlin/Lazy;", "()Ljava/lang/String;", "myProcessName", "", "I", "O0o00ŬO0o00̹Ŭ", "()I", "myPid", "oOOooşoOOooವş", "O0o0oůO0o0oͻů", "myUuid", "O0o0OŮO0o0OࢎŮ", "()Lcom/google/firebase/sessions/ProcessDetails;", "myProcessDetails", "Z", "hasGeneratedSession", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessDataManager.kt\ncom/google/firebase/sessions/ProcessDataManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1611#2,9:124\n1863#2:133\n1864#2:135\n1620#2:136\n1734#2,3:137\n1#3:134\n1#3:140\n*S KotlinDebug\n*F\n+ 1 ProcessDataManager.kt\ncom/google/firebase/sessions/ProcessDataManagerImpl\n*L\n78#1:124,9\n78#1:133\n78#1:135\n78#1:136\n83#1:137,3\n78#1:134\n*E\n"})
/* loaded from: classes5.dex */
public final class ProcessDataManagerImpl implements ProcessDataManager {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final Lazy myProcessDetails;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public boolean hasGeneratedSession;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final Lazy myUuid;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final int myPid;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Context appContext;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final Lazy myProcessName;

    public ProcessDataManagerImpl(Context appContext, final UuidGenerator uuidGenerator) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.appContext = appContext;
        this.myProcessName = LazyKt.lazy(new Function0() { // from class: com.google.firebase.sessions.O0ooŵO0ooॷŵ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProcessDataManagerImpl.m11541O0oOoO0oOo(this.f12800oOOoooOOoo);
            }
        });
        this.myPid = Process.myPid();
        this.myUuid = LazyKt.lazy(new Function0() { // from class: com.google.firebase.sessions.O0oooŷO0oooـŷ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProcessDataManagerImpl.m11542O0oo0O0oo0(uuidGenerator);
            }
        });
        this.myProcessDetails = LazyKt.lazy(new Function0() { // from class: com.google.firebase.sessions.OOOoźOOOoօź
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProcessDataManagerImpl.m11540O0oOOO0oOO(this.f12801oOOoooOOoo);
            }
        });
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final ProcessDetails m11540O0oOOO0oOO(ProcessDataManagerImpl processDataManagerImpl) {
        return ProcessDetailsProvider.f12831oOooOoOooO.m11554oOooooOooo(processDataManagerImpl.appContext);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final String m11541O0oOoO0oOo(ProcessDataManagerImpl processDataManagerImpl) {
        return processDataManagerImpl.m11545O0o0OO0o0O().getProcessName();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final String m11542O0oo0O0oo0(UuidGenerator uuidGenerator) {
        String string = uuidGenerator.next().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    /* renamed from: O000oŠO000o͗Š */
    public Map mo11530O000oO000o(Map processDataMap) {
        Map mutableMap;
        if (processDataMap != null && (mutableMap = MapsKt.toMutableMap(processDataMap)) != null) {
            mutableMap.put(mo11534oOooOoOooO(), new ProcessData(Process.myPid(), m11546O0o0oO0o0o()));
            Map map = MapsKt.toMap(mutableMap);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.mapOf(TuplesKt.to(mo11534oOooOoOooO(), new ProcessData(Process.myPid(), m11546O0o0oO0o0o())));
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    /* renamed from: O00ooťO00ooӂť */
    public void mo11531O00ooO00oo() {
        this.hasGeneratedSession = true;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final List m11543O0OooO0Ooo() {
        return ProcessDetailsProvider.f12831oOooOoOooO.m11553oOooOoOooO(this.appContext);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from getter */
    public int getMyPid() {
        return this.myPid;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final ProcessDetails m11545O0o0OO0o0O() {
        return (ProcessDetails) this.myProcessDetails.getValue();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public String m11546O0o0oO0o0o() {
        return (String) this.myUuid.getValue();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m11547O0oO0O0oO0(ProcessDetails processDetails, ProcessData processData) {
        return Intrinsics.areEqual(mo11534oOooOoOooO(), processDetails.getProcessName()) ? (processDetails.getPid() == processData.getPid() && Intrinsics.areEqual(m11546O0o0oO0o0o(), processData.getUuid())) ? false : true : processDetails.getPid() != processData.getPid();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    /* renamed from: oOOooşoOOooವş */
    public Map mo11532oOOoooOOoo() {
        return ProcessDataManager.DefaultImpls.m11536oOooOoOooO(this);
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo11533oOoOoOoO(Map processDataMap) {
        Intrinsics.checkNotNullParameter(processDataMap, "processDataMap");
        if (this.hasGeneratedSession) {
            return false;
        }
        List<ProcessDetails> listM11543O0OooO0Ooo = m11543O0OooO0Ooo();
        ArrayList<Pair> arrayList = new ArrayList();
        for (ProcessDetails processDetails : listM11543O0OooO0Ooo) {
            ProcessData processData = (ProcessData) processDataMap.get(processDetails.getProcessName());
            Pair pair = processData != null ? new Pair(processDetails, processData) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        for (Pair pair2 : arrayList) {
            if (!m11547O0oO0O0oO0((ProcessDetails) pair2.component1(), (ProcessData) pair2.component2())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    /* renamed from: oOooOęoOooOၑę */
    public String mo11534oOooOoOooO() {
        return (String) this.myProcessName.getValue();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo11535oOooooOooo(Map processDataMap) {
        Intrinsics.checkNotNullParameter(processDataMap, "processDataMap");
        ProcessData processData = (ProcessData) processDataMap.get(mo11534oOooOoOooO());
        return (processData != null && processData.getPid() == getMyPid() && Intrinsics.areEqual(processData.getUuid(), m11546O0o0oO0o0o())) ? false : true;
    }
}
