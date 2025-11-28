package com.google.firebase.sessions;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b`\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\t\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/google/firebase/sessions/ProcessDataManager;", "", "", "", "Lcom/google/firebase/sessions/ProcessData;", "processDataMap", "", "oOoOŞoOoO๓Ş", "(Ljava/util/Map;)Z", "oOoooĚoOoooюĚ", "", "O00ooťO00ooӂť", "()V", "O000oŠO000o͗Š", "(Ljava/util/Map;)Ljava/util/Map;", "oOOooşoOOooವş", "()Ljava/util/Map;", "oOooOęoOooOၑę", "()Ljava/lang/String;", "myProcessName", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ProcessDataManager {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* renamed from: oOooOęoOooOၑę */
        public static Map m11536oOooOoOooO(ProcessDataManager processDataManager) {
            return processDataManager.mo11530O000oO000o(MapsKt.emptyMap());
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    Map mo11530O000oO000o(Map processDataMap);

    /* renamed from: O00ooťO00ooӂť */
    void mo11531O00ooO00oo();

    /* renamed from: oOOooşoOOooವş */
    Map mo11532oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş */
    boolean mo11533oOoOoOoO(Map processDataMap);

    /* renamed from: oOooOęoOooOၑę */
    String mo11534oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ */
    boolean mo11535oOooooOooo(Map processDataMap);
}
