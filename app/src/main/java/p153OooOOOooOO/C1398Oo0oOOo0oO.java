package p153OooOOOooOO;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p213o0Oo0O.O000oO000o;
import p213o0Oo0O.oOOoooOOoo;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: OooOOɲOooOOҍɲ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1398Oo0oOOo0oO {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Map f4529O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f4530O0OOoO0OOo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC6335O0OooO0Ooo f4531O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ProcessDetailsProvider f4532O00ooO00oo = ProcessDetailsProvider.f12693oOooOoOooO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOOoooOOoo f4533oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C1415oOooOoOooO f4534oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f4535oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Ooo00Ooo00 f4536oOooooOooo;

    static {
        HashMap map = new HashMap();
        f4529O0O0oO0O0o = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f4530O0OOoO0OOo = String.format(Locale.US, "Crashlytics Android SDK/%s", "20.0.0");
    }

    public C1398Oo0oOOo0oO(Context context, Ooo00Ooo00 ooo00Ooo00, C1415oOooOoOooO c1415oOooOoOooO, oOOoooOOoo oooooooooo, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) {
        this.f4535oOooOoOooO = context;
        this.f4536oOooooOooo = ooo00Ooo00;
        this.f4534oOoOoOoO = c1415oOooOoOooO;
        this.f4533oOOoooOOoo = oooooooooo;
        this.f4531O000oO000o = interfaceC6335O0OooO0Ooo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static long m3856O00ooO00oo(long j) {
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m3857O0O0oO0O0o() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f4529O0O0oO0O0o.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public AbstractC6781OoOoOoOo m3858O000oO000o(String str, long j) {
        return m3882oOooooOooo().mo19677O0o0oO0o0o(m3871OOOoOOOo(str, j)).mo19680oOooOoOooO();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO m3859O0OOoO0OOo() {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.m19632oOooOoOooO().mo19474oOooooOooo(0L).mo19471oOOoooOOoo(0L).mo19472oOoOoOoO(this.f4534oOoOoOoO.f4594O000oO000o).mo19470O000oO000o(this.f4534oOoOoOoO.f4601oOooooOooo).mo19473oOooOoOooO();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final List m3860O0Oo0O0Oo0() {
        return Collections.singletonList(m3859O0OOoO0OOo());
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO m3861O0OooO0Ooo(int i, O000oO000o o000oO000o, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO ooooooooM11354O000oO000o = this.f4532O00ooO00oo.m11354O000oO000o(this.f4535oOooOoOooO);
        if (ooooooooM11354O000oO000o.mo19514oOooooOooo() > 0) {
            boolValueOf = Boolean.valueOf(ooooooooM11354O000oO000o.mo19514oOooooOooo() != 100);
        } else {
            boolValueOf = null;
        }
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.m19625oOooOoOooO().mo19452oOoOoOoO(boolValueOf).mo19451oOOoooOOoo(ooooooooM11354O000oO000o).mo19454oOooooOooo(this.f4532O00ooO00oo.m11356oOOoooOOoo(this.f4535oOooOoOooO)).mo19450O0OOoO0OOo(i).mo19448O00ooO00oo(m3866O0oOOO0oOO(o000oO000o, thread, i2, i3, z)).mo19453oOooOoOooO();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO m3862O0o00O0o00(int i, AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.m19625oOooOoOooO().mo19452oOoOoOoO(Boolean.valueOf(abstractC6787oOooOoOooO.mo19649oOoOoOoO() != 100)).mo19451oOOoooOOoo(m3878Oo0oOOo0oO(abstractC6787oOooOoOooO)).mo19450O0OOoO0OOo(i).mo19448O00ooO00oo(m3867O0oOoO0oOo(abstractC6787oOooOoOooO)).mo19453oOooOoOooO();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOoOoOoO m3863O0o0OO0o0O(int i) {
        O000oO000o o000oO000oM3716oOooOoOooO = O000oO000o.m3716oOooOoOooO(this.f4535oOooOoOooO);
        Float fM3718oOooooOooo = o000oO000oM3716oOooOoOooO.m3718oOooooOooo();
        Double dValueOf = fM3718oOooooOooo != null ? Double.valueOf(fM3718oOooooOooo.doubleValue()) : null;
        int iM3717oOoOoOoO = o000oO000oM3716oOooOoOooO.m3717oOoOoOoO();
        boolean zM3741O0oO0O0oO0 = O0Oo0O0Oo0.m3741O0oO0O0oO0(this.f4535oOooOoOooO);
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOoOoOoO.m19624oOooOoOooO().mo19532oOooooOooo(dValueOf).mo19530oOoOoOoO(iM3717oOoOoOoO).mo19527O00ooO00oo(zM3741O0oO0O0oO0).mo19526O000oO000o(i).mo19528O0O0oO0O0o(m3856O00ooO00oo(O0Oo0O0Oo0.m3759oOooooOooo(this.f4535oOooOoOooO) - O0Oo0O0Oo0.m3758oOooOoOooO(this.f4535oOooOoOooO))).mo19529oOOoooOOoo(O0Oo0O0Oo0.m3757oOoOoOoO(Environment.getDataDirectory().getPath())).mo19531oOooOoOooO();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO m3864O0o0oO0o0o(O000oO000o o000oO000o, int i, int i2) {
        return m3865O0oO0O0oO0(o000oO000o, i, i2, 0);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO m3865O0oO0O0oO0(O000oO000o o000oO000o, int i, int i2, int i3) {
        String str = o000oO000o.f17333oOooooOooo;
        String str2 = o000oO000o.f17332oOooOoOooO;
        StackTraceElement[] stackTraceElementArr = o000oO000o.f17331oOoOoOoO;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        O000oO000o o000oO000o2 = o000oO000o.f17330oOOoooOOoo;
        if (i3 >= i2) {
            O000oO000o o000oO000o3 = o000oO000o2;
            while (o000oO000o3 != null) {
                o000oO000o3 = o000oO000o3.f17330oOOoooOOoo;
                i4++;
            }
        }
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO.AbstractC0734oOooOoOooO abstractC0734oOooOoOooOMo19482oOOoooOOoo = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO.m19631oOooOoOooO().mo19481O00ooO00oo(str).mo19480O000oO000o(str2).mo19483oOoOoOoO(m3870O0ooO0oo(stackTraceElementArr, i)).mo19482oOOoooOOoo(i4);
        if (o000oO000o2 != null && i4 == 0) {
            abstractC0734oOooOoOooOMo19482oOOoooOOoo.mo19485oOooooOooo(m3865O0oO0O0oO0(o000oO000o2, i, i2, i3 + 1));
        }
        return abstractC0734oOooOoOooOMo19482oOOoooOOoo.mo19484oOooOoOooO();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo m3866O0oOOO0oOO(O000oO000o o000oO000o, Thread thread, int i, int i2, boolean z) {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.m19627oOooOoOooO().mo19461O00ooO00oo(m3877Oo0o0Oo0o0(o000oO000o, thread, i, z)).mo19462oOOoooOOoo(m3864O0o0oO0o0o(o000oO000o, i, i2)).mo19460O000oO000o(m3874Oo00oOo00o()).mo19463oOoOoOoO(m3860O0Oo0O0Oo0()).mo19464oOooOoOooO();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo m3867O0oOoO0oOo(AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.m19627oOooOoOooO().mo19465oOooooOooo(abstractC6787oOooOoOooO).mo19460O000oO000o(m3874Oo00oOo00o()).mo19463oOoOoOoO(m3860O0Oo0O0Oo0()).mo19464oOooOoOooO();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0730oOooooOooo m3868O0oo0O0oo0(StackTraceElement stackTraceElement, AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0730oOooooOooo.AbstractC0731oOooOoOooO abstractC0731oOooOoOooO) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + mo.on0 + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0731oOooOoOooO.mo19498O000oO000o(jMax).mo19499O00ooO00oo(str).mo19503oOooooOooo(fileName).mo19500oOOoooOOoo(lineNumber).mo19502oOooOoOooO();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.AbstractC6784oOooOoOooO m3869O0oooO0ooo() {
        return AbstractC6781OoOoOoOo.O000oO000o.AbstractC6784oOooOoOooO.m19636oOooOoOooO().mo19399O000oO000o(this.f4536oOooooOooo.m3912O00ooO00oo()).mo19401O0O0oO0O0o(this.f4534oOoOoOoO.f4595O00ooO00oo).mo19402oOOoooOOoo(this.f4534oOoOoOoO.f4596O0O0oO0O0o).mo19400O00ooO00oo(this.f4536oOooooOooo.mo3921oOooOoOooO().mo3927oOoOoOoO()).mo19405oOooooOooo(this.f4534oOoOoOoO.f4597O0OOoO0OOo.m18589oOOoooOOoo()).mo19403oOoOoOoO(this.f4534oOoOoOoO.f4597O0OOoO0OOo.m18587O000oO000o()).mo19404oOooOoOooO();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final List m3870O0ooO0oo(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m3868O0oo0O0oo0(stackTraceElement, AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0730oOooooOooo.m19629oOooOoOooO().mo19501oOoOoOoO(i)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o m3871OOOoOOOo(String str, long j) {
        return AbstractC6781OoOoOoOo.O000oO000o.m19612oOooOoOooO().mo19386O0o0oO0o0o(j).mo19384O0OooO0Ooo(str).mo19382O0OOoO0OOo(f4530O0OOoO0OOo).mo19391oOooooOooo(m3869O0oooO0ooo()).mo19385O0o0OO0o0O(m3873OOoOOOoO()).mo19379O000oO000o(m3872OOo0OOo0()).mo19383O0Oo0O0Oo0(3).mo19390oOooOoOooO();
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOoOoOoO m3872OOo0OOo0() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iM3857O0O0oO0O0o = m3857O0O0oO0O0o();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM3759oOooooOooo = O0Oo0O0Oo0.m3759oOooooOooo(this.f4535oOooOoOooO);
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean zM3751Oo0OOOo0OO = O0Oo0O0Oo0.m3751Oo0OOOo0OO();
        int iM3739O0o0OO0o0O = O0Oo0O0Oo0.m3739O0o0OO0o0O();
        return AbstractC6781OoOoOoOo.O000oO000o.oOoOoOoO.m19635oOooOoOooO().mo19424oOooooOooo(iM3857O0O0oO0O0o).mo19416O00ooO00oo(Build.MODEL).mo19422oOoOoOoO(iAvailableProcessors).mo19418O0OOoO0OOo(jM3759oOooooOooo).mo19421oOOoooOOoo(blockCount).mo19419O0Oo0O0Oo0(zM3751Oo0OOOo0OO).mo19420O0OooO0Ooo(iM3739O0o0OO0o0O).mo19415O000oO000o(Build.MANUFACTURER).mo19417O0O0oO0O0o(Build.PRODUCT).mo19423oOooOoOooO();
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o m3873OOoOOOoO() {
        return AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.m19617oOooOoOooO().mo19558oOOoooOOoo(3).mo19557O000oO000o(Build.VERSION.RELEASE).mo19561oOooooOooo(Build.VERSION.CODENAME).mo19559oOoOoOoO(O0Oo0O0Oo0.m3752Oo0OoOo0Oo()).mo19560oOooOoOooO();
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo m3874Oo00oOo00o() {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.m19630oOooOoOooO().mo19489oOOoooOOoo("0").mo19490oOoOoOoO("0").mo19492oOooooOooo(0L).mo19491oOooOoOooO();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o m3875Oo0OOOo0OO(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m3876Oo0OoOo0Oo(thread, stackTraceElementArr, 0);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o m3876Oo0OoOo0Oo(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.m19628oOooOoOooO().mo19507oOOoooOOoo(thread.getName()).mo19508oOoOoOoO(i).mo19510oOooooOooo(m3870O0ooO0oo(stackTraceElementArr, i)).mo19509oOooOoOooO();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final List m3877Oo0o0Oo0o0(O000oO000o o000oO000o, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m3876Oo0OoOo0Oo(thread, o000oO000o.f17331oOoOoOoO, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(m3875Oo0OOOo0OO(key, this.f4533oOOoooOOoo.mo17012oOooOoOooO(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO m3878Oo0oOOo0oO(AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        return this.f4532O00ooO00oo.m11357oOooOoOooO(abstractC6787oOooOoOooO.mo19642O000oO000o(), abstractC6787oOooOoOooO.mo19648oOOoooOOoo(), abstractC6787oOooOoOooO.mo19649oOoOoOoO());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m3879oOOoooOOoo(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.f4535oOooOoOooO.getResources().getConfiguration().orientation;
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.m19619oOooOoOooO().mo19434O0O0oO0O0o(str).mo19433O00ooO00oo(j).mo19438oOooooOooo(m3861O0OooO0Ooo(i3, O000oO000o.m17011oOooOoOooO(th, this.f4533oOOoooOOoo), thread, i, i2, z)).mo19436oOoOoOoO(m3863O0o0OO0o0O(i3)).mo19437oOooOoOooO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m3880oOoOoOoO(AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        int i = this.f4535oOooOoOooO.getResources().getConfiguration().orientation;
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.m19619oOooOoOooO().mo19434O0O0oO0O0o("anr").mo19433O00ooO00oo(abstractC6787oOooOoOooO.mo19646O0Oo0O0Oo0()).mo19438oOooooOooo(m3862O0o00O0o00(i, m3881oOooOoOooO(abstractC6787oOooOoOooO))).mo19436oOoOoOoO(m3863O0o0OO0o0O(i)).mo19437oOooOoOooO();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO m3881oOooOoOooO(AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        List listUnmodifiableList;
        if (!this.f4531O000oO000o.mo16841oOooOoOooO().f17071oOooooOooo.f17072oOoOoOoO || this.f4534oOoOoOoO.f4599oOoOoOoO.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (O00ooO00oo o00ooO00oo : this.f4534oOoOoOoO.f4599oOoOoOoO) {
                arrayList.add(AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.m19651oOooOoOooO().mo19655oOOoooOOoo(o00ooO00oo.m3719oOoOoOoO()).mo19658oOooooOooo(o00ooO00oo.m3720oOooOoOooO()).mo19656oOoOoOoO(o00ooO00oo.m3721oOooooOooo()).mo19657oOooOoOooO());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.m19641oOooOoOooO().mo19666oOoOoOoO(abstractC6787oOooOoOooO.mo19649oOoOoOoO()).mo19659O000oO000o(abstractC6787oOooOoOooO.mo19642O000oO000o()).mo19661O0O0oO0O0o(abstractC6787oOooOoOooO.mo19644O0O0oO0O0o()).mo19663O0Oo0O0Oo0(abstractC6787oOooOoOooO.mo19646O0Oo0O0Oo0()).mo19665oOOoooOOoo(abstractC6787oOooOoOooO.mo19648oOOoooOOoo()).mo19660O00ooO00oo(abstractC6787oOooOoOooO.mo19643O00ooO00oo()).mo19662O0OOoO0OOo(abstractC6787oOooOoOooO.mo19645O0OOoO0OOo()).mo19664O0OooO0Ooo(abstractC6787oOooOoOooO.mo19647O0OooO0Ooo()).mo19668oOooooOooo(listUnmodifiableList).mo19667oOooOoOooO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.AbstractC6788oOooooOooo m3882oOooooOooo() {
        return AbstractC6781OoOoOoOo.m19591oOooooOooo().mo19676O0o0OO0o0O("20.0.0").mo19672O0OOoO0OOo(this.f4534oOoOoOoO.f4600oOooOoOooO).mo19673O0Oo0O0Oo0(this.f4536oOooooOooo.mo3921oOooOoOooO().mo3927oOoOoOoO()).mo19671O0O0oO0O0o(this.f4536oOooooOooo.mo3921oOooOoOooO().mo3925O000oO000o()).mo19670O00ooO00oo(this.f4536oOooooOooo.mo3921oOooOoOooO().mo3926oOOoooOOoo()).mo19678oOOoooOOoo(this.f4534oOoOoOoO.f4595O00ooO00oo).mo19669O000oO000o(this.f4534oOoOoOoO.f4596O0O0oO0O0o).mo19675O0o00O0o00(4);
    }
}
