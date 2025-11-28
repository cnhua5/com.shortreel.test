package p226o0oOoo0oOo;

import android.content.Context;
import android.os.Build;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.google.android.gms.measurement.internal.AbstractC4975oOooooOooo;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.datastorage.JavaDataStorageKt;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: o0oOoʚo0oOoຯʚ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6430O0oOOO0oOO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final JavaDataStorage f17536oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Preferences.Key f17535oOooooOooo = PreferencesKeys.longKey("fire-global");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Preferences.Key f17534oOoOoOoO = PreferencesKeys.longKey("fire-count");

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Preferences.Key f17533oOOoooOOoo = PreferencesKeys.stringKey("last-used-date");

    public C6430O0oOOO0oOO(Context context, String str) {
        this.f17536oOooOoOooO = new JavaDataStorage(context, "FirebaseHeartBeat" + str);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ Unit m17301oOoOoOoO(C6430O0oOOO0oOO c6430O0oOOO0oOO, MutablePreferences mutablePreferences) {
        c6430O0oOOO0oOO.getClass();
        long j = 0;
        for (Map.Entry<Preferences.Key<?>, Object> entry : mutablePreferences.asMap().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Preferences.Key<?> key = entry.getKey();
                Set set = (Set) entry.getValue();
                String strM17306O0O0oO0O0o = c6430O0oOOO0oOO.m17306O0O0oO0O0o(System.currentTimeMillis());
                if (set.contains(strM17306O0O0oO0O0o)) {
                    mutablePreferences.set(key, AbstractC4975oOooooOooo.m10410oOooOoOooO(new Object[]{strM17306O0O0oO0O0o}));
                    j++;
                } else {
                    mutablePreferences.remove(key);
                }
            }
        }
        if (j == 0) {
            mutablePreferences.remove(f17534oOoOoOoO);
            return null;
        }
        mutablePreferences.set(f17534oOoOoOoO, Long.valueOf(j));
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Unit m17302oOooOoOooO(long j, MutablePreferences mutablePreferences) {
        mutablePreferences.set(f17535oOooooOooo, Long.valueOf(j));
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ Unit m17303oOooooOooo(C6430O0oOOO0oOO c6430O0oOOO0oOO, String str, String str2, Preferences.Key key, MutablePreferences mutablePreferences) {
        c6430O0oOOO0oOO.getClass();
        Preferences.Key key2 = f17533oOOoooOOoo;
        if (((String) JavaDataStorageKt.getOrDefault(mutablePreferences, key2, "")).equals(str)) {
            Preferences.Key keyM17307O0OOoO0OOo = c6430O0oOOO0oOO.m17307O0OOoO0OOo(mutablePreferences, str);
            if (keyM17307O0OOoO0OOo == null || keyM17307O0OOoO0OOo.getName().equals(str2)) {
                return null;
            }
            c6430O0oOOO0oOO.m17311O0o0OO0o0O(mutablePreferences, key, str);
            return null;
        }
        Preferences.Key key3 = f17534oOoOoOoO;
        long jLongValue = ((Long) JavaDataStorageKt.getOrDefault(mutablePreferences, key3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = c6430O0oOOO0oOO.m17312oOOoooOOoo(mutablePreferences);
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(mutablePreferences, key, new HashSet()));
        hashSet.add(str);
        mutablePreferences.set(key, hashSet);
        mutablePreferences.set(key3, Long.valueOf(jLongValue + 1));
        mutablePreferences.set(key2, str);
        return null;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized void m17304O000oO000o() {
        this.f17536oOooOoOooO.m11398O000oO000o(new Function1() { // from class: o0oOoʚo0oOoຯʚ.O0o0oůO0o0oͻů
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6430O0oOOO0oOO.m17301oOoOoOoO(this.f17531oOOoooOOoo, (MutablePreferences) obj);
            }
        });
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized List m17305O00ooO00oo() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String strM17306O0O0oO0O0o = m17306O0O0oO0O0o(System.currentTimeMillis());
            for (Map.Entry entry : this.f17536oOooOoOooO.m11399O00ooO00oo().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strM17306O0O0oO0O0o);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(AbstractC6431O0oOoO0oOo.m17313oOooOoOooO(((Preferences.Key) entry.getKey()).getName(), new ArrayList(hashSet)));
                    }
                }
            }
            m17310O0o00O0o00(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final synchronized String m17306O0O0oO0O0o(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final synchronized Preferences.Key m17307O0OOoO0OOo(MutablePreferences mutablePreferences, String str) {
        for (Map.Entry<Preferences.Key<?>, Object> entry : mutablePreferences.asMap().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return PreferencesKeys.stringSetKey(entry.getKey().getName());
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final synchronized void m17308O0Oo0O0Oo0(MutablePreferences mutablePreferences, String str) {
        try {
            Preferences.Key keyM17307O0OOoO0OOo = m17307O0OOoO0OOo(mutablePreferences, str);
            if (keyM17307O0OOoO0OOo == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(mutablePreferences, keyM17307O0OOoO0OOo, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                mutablePreferences.remove(keyM17307O0OOoO0OOo);
            } else {
                mutablePreferences.set(keyM17307O0OOoO0OOo, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized void m17309O0OooO0Ooo(long j, final String str) {
        final String strM17306O0O0oO0O0o = m17306O0O0oO0O0o(j);
        final Preferences.Key<Set<String>> keyStringSetKey = PreferencesKeys.stringSetKey(str);
        this.f17536oOooOoOooO.m11398O000oO000o(new Function1() { // from class: o0oOoʚo0oOoຯʚ.O0o0OŮO0o0OࢎŮ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6430O0oOOO0oOO.m17303oOooooOooo(this.f17530oOOoooOOoo, strM17306O0O0oO0O0o, str, keyStringSetKey, (MutablePreferences) obj);
            }
        });
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public synchronized void m17310O0o00O0o00(final long j) {
        this.f17536oOooOoOooO.m11398O000oO000o(new Function1() { // from class: o0oOoʚo0oOoຯʚ.O0oO0űO0oO0ƙű
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6430O0oOOO0oOO.m17302oOooOoOooO(j, (MutablePreferences) obj);
            }
        });
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final synchronized void m17311O0o0OO0o0O(MutablePreferences mutablePreferences, Preferences.Key key, String str) {
        m17308O0Oo0O0Oo0(mutablePreferences, str);
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(mutablePreferences, key, new HashSet()));
        hashSet.add(str);
        mutablePreferences.set(key, hashSet);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final synchronized long m17312oOOoooOOoo(MutablePreferences mutablePreferences) {
        long j;
        try {
            long jLongValue = ((Long) JavaDataStorageKt.getOrDefault(mutablePreferences, f17534oOoOoOoO, 0L)).longValue();
            String name = "";
            Set hashSet = new HashSet();
            String str = null;
            for (Map.Entry<Preferences.Key<?>, Object> entry : mutablePreferences.asMap().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str2 : set) {
                        if (str == null || str.compareTo(str2) > 0) {
                            name = entry.getKey().getName();
                            hashSet = set;
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str);
            mutablePreferences.set(PreferencesKeys.stringSetKey(name), hashSet2);
            j = jLongValue - 1;
            mutablePreferences.set(f17534oOoOoOoO, Long.valueOf(j));
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }
}
