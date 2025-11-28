package p189o00oo00o;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.nio.charset.Charset;
import p153OooOOOooOO.AbstractC1400OoO0OoO0;
import p153OooOOOooOO.C1410OoooOooo;
import p176o000o000.C6147O0OooO0Ooo;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p313ooOOoooOOo.OOo0OOo0;
import p314ooOOooOO.C6661oOooOoOooO;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.O0O0oO0O0o;
import p317ooOo0ooOo0.O0Oo0O0Oo0;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: o00oʁo00oıʁ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6329oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f17020oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0O0oO0O0o f17021oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final C6147O0OooO0Ooo f17019oOoOoOoO = new C6147O0OooO0Ooo();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String f17018oOOoooOOoo = m16804oOOoooOOoo("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final String f17016O000oO000o = m16804oOOoooOOoo("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O0O0oO0O0o f17017O00ooO00oo = new O0O0oO0O0o() { // from class: o00oʁo00oıʁ.oOooOęoOooOၑę
        @Override // p317ooOo0ooOo0.O0O0oO0O0o
        public final Object apply(Object obj) {
            return C6329oOooooOooo.f17019oOoOoOoO.m16063Oooo0Oooo0((AbstractC6781OoOoOoOo) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    public C6329oOooooOooo(O000oO000o o000oO000o, O0O0oO0O0o o0O0oO0O0o) {
        this.f17020oOooOoOooO = o000oO000o;
        this.f17021oOooooOooo = o0O0oO0O0o;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m16804oOOoooOOoo(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6329oOooooOooo m16806oOooooOooo(Context context, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, C1410OoooOooo c1410OoooOooo) {
        OOo0OOo0.m18854O00ooO00oo(context);
        O0Oo0O0Oo0 o0Oo0O0Oo0M18858O0O0oO0O0o = OOo0OOo0.m18856oOoOoOoO().m18858O0O0oO0O0o(new C6661oOooOoOooO(f17018oOOoooOOoo, f17016O000oO000o));
        C6673oOooooOooo c6673oOooooOoooM18980oOooooOooo = C6673oOooooOooo.m18980oOooooOooo("json");
        O0O0oO0O0o o0O0oO0O0o = f17017O00ooO00oo;
        return new C6329oOooooOooo(new O000oO000o(o0Oo0O0Oo0M18858O0O0oO0O0o.mo18848oOooOoOooO("FIREBASE_CRASHLYTICS_REPORT", AbstractC6781OoOoOoOo.class, c6673oOooooOoooM18980oOooooOooo, o0O0oO0O0o), interfaceC6335O0OooO0Ooo.mo16841oOooOoOooO(), c1410OoooOooo), o0O0oO0O0o);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Task m16807oOoOoOoO(AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0, boolean z) {
        return this.f17020oOooOoOooO.m16797O0Oo0O0Oo0(abstractC1400OoO0OoO0, z).getTask();
    }
}
