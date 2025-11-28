package kotlinx.android.extensions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlinx/android/extensions/CacheImplementation;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "kotlin-android-extensions-runtime"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CacheImplementation {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final CacheImplementation f15792O000oO000o = new CacheImplementation("SPARSE_ARRAY", 0);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final CacheImplementation f15793O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final CacheImplementation f15794O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ CacheImplementation[] f15795O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f15796O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final CacheImplementation f15797oOOoooOOoo;

    static {
        CacheImplementation cacheImplementation = new CacheImplementation("HASH_MAP", 1);
        f15793O00ooO00oo = cacheImplementation;
        f15794O0O0oO0O0o = new CacheImplementation("NO_CACHE", 2);
        CacheImplementation[] cacheImplementationArrM15583oOooOoOooO = m15583oOooOoOooO();
        f15795O0OOoO0OOo = cacheImplementationArrM15583oOooOoOooO;
        f15796O0Oo0O0Oo0 = EnumEntriesKt.enumEntries(cacheImplementationArrM15583oOooOoOooO);
        INSTANCE = new Companion(null);
        f15797oOOoooOOoo = cacheImplementation;
    }

    public CacheImplementation(String str, int i) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ CacheImplementation[] m15583oOooOoOooO() {
        return new CacheImplementation[]{f15792O000oO000o, f15793O00ooO00oo, f15794O0O0oO0O0o};
    }

    public static CacheImplementation valueOf(String str) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, str);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) f15795O0OOoO0OOo.clone();
    }
}
