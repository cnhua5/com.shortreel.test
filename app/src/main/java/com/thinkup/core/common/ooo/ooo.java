package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.on.o0mm;
import java.lang.reflect.Constructor;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class ooo {
    protected static ooo o = new ooo();
    protected static final String m = mn.m(com.thinkup.core.common.n.mo.omm);
    protected static final String n = m0m.o(com.thinkup.core.common.n.mo.omn);

    /* renamed from: com.thinkup.core.common.ooo.ooo$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.mm.o0 {
        final /* synthetic */ o0mm m;
        final /* synthetic */ CountDownLatch n;
        final /* synthetic */ com.thinkup.core.common.on.nm[] o;

        public AnonymousClass1(com.thinkup.core.common.on.nm[] nmVarArr, o0mm o0mmVar, CountDownLatch countDownLatch) {
            nmVarArr = nmVarArr;
            o0mmVar = o0mmVar;
            countDownLatch = countDownLatch;
        }

        @Override // com.thinkup.core.common.mm.o0
        public final void o() {
            nmVarArr[0] = ooo.n(o0mmVar);
            countDownLatch.countDown();
        }
    }

    public static com.thinkup.core.common.on.nm n(o0mm o0mmVar) {
        TUBaseAdAdapter tUBaseAdAdapterO;
        try {
            String strM = 6 == o0mmVar.n0() ? m(o0mmVar.o0m()) : "";
            if (TextUtils.isEmpty(strM)) {
                tUBaseAdAdapterO = null;
            } else {
                try {
                    tUBaseAdAdapterO = o(strM);
                } catch (Throwable unused) {
                }
            }
            if (tUBaseAdAdapterO == null) {
                tUBaseAdAdapterO = o(o0mmVar.o0m());
            }
            try {
                no.o(o0mmVar.n0(), tUBaseAdAdapterO.getInternalNetworkSDKVersion());
            } catch (Throwable unused2) {
            }
            return new com.thinkup.core.common.on.nm(tUBaseAdAdapterO);
        } catch (Throwable th) {
            return new com.thinkup.core.common.on.nm(th);
        }
    }

    private static boolean o(int i) {
        return 6 == i;
    }

    private static com.thinkup.core.common.on.nm o0(o0mm o0mmVar) {
        com.thinkup.core.common.on.nm[] nmVarArr = new com.thinkup.core.common.on.nm[1];
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
            if (o0mVarN != null) {
                o0mVarN.addPlLoadStateListener(new com.thinkup.core.common.mm.o0() { // from class: com.thinkup.core.common.ooo.ooo.1
                    final /* synthetic */ o0mm m;
                    final /* synthetic */ CountDownLatch n;
                    final /* synthetic */ com.thinkup.core.common.on.nm[] o;

                    public AnonymousClass1(com.thinkup.core.common.on.nm[] nmVarArr2, o0mm o0mmVar2, CountDownLatch countDownLatch2) {
                        nmVarArr = nmVarArr2;
                        o0mmVar = o0mmVar2;
                        countDownLatch = countDownLatch2;
                    }

                    @Override // com.thinkup.core.common.mm.o0
                    public final void o() {
                        nmVarArr[0] = ooo.n(o0mmVar);
                        countDownLatch.countDown();
                    }
                });
            }
            try {
                countDownLatch2.await(2000L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                e.printStackTrace();
            }
            th = null;
        } catch (Throwable th) {
            th = th;
            th.printStackTrace();
        }
        com.thinkup.core.common.on.nm nmVar = nmVarArr2[0];
        return nmVar == null ? new com.thinkup.core.common.on.nm(th) : nmVar;
    }

    private static String m(String str) {
        try {
            String strO = o();
            String[] strArrSplit = str.replace(strO + com.thinkup.core.common.n.mo.on0, "").split("\\.");
            if (strArrSplit != null && strArrSplit.length > 1) {
                String str2 = strArrSplit[strArrSplit.length - 1];
                String str3 = n;
                String str4 = m;
                Locale locale = Locale.ENGLISH;
                return strO + com.thinkup.core.common.n.mo.on0 + strArrSplit[0] + com.thinkup.core.common.n.mo.on0 + str4.toLowerCase(locale) + com.thinkup.core.common.n.mo.on0 + str2.replace(str3, str4.toUpperCase(locale));
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static TUBaseAdAdapter o(String str) throws NoSuchMethodException, SecurityException {
        if (str == null) {
            return null;
        }
        Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(TUBaseAdAdapter.class);
        if (clsAsSubclass == 0) {
            Log.w(com.thinkup.core.common.n.mo.o0n, "can not find adapter");
        }
        Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return (TUBaseAdAdapter) declaredConstructor.newInstance(null);
    }

    private static TUBaseAdAdapter o(Class<? extends com.thinkup.core.common.n.ooo> cls) throws NoSuchMethodException, SecurityException {
        if (cls == null) {
            Log.w(com.thinkup.core.common.n.mo.o0n, "can not find adapter");
        }
        Constructor<? extends com.thinkup.core.common.n.ooo> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return (TUBaseAdAdapter) declaredConstructor.newInstance(null);
    }

    public static com.thinkup.core.common.on.nm o(o0mm o0mmVar) {
        com.thinkup.core.common.on.nm nmVarN;
        com.thinkup.core.common.n.o0m o0mVarN;
        if (TUSDK.isCnSDK()) {
            int iN0 = o0mmVar.n0();
            if (iN0 == 46) {
                return o0(o0mmVar);
            }
            if (iN0 > 100000) {
                String strO0m = o0mmVar.o0m();
                if (!TextUtils.isEmpty(strO0m) && (o0mVarN = com.thinkup.core.common.n.o0n.m().n()) != null && o0mVarN.isContainsPlStr(strO0m)) {
                    return o0(o0mmVar);
                }
                nmVarN = null;
            } else {
                nmVarN = n(o0mmVar);
            }
        } else {
            nmVarN = n(o0mmVar);
        }
        return nmVarN == null ? n(o0mmVar) : nmVarN;
    }

    private static void o(o0mm o0mmVar, TUBaseAdAdapter tUBaseAdAdapter) {
        try {
            no.o(o0mmVar.n0(), tUBaseAdAdapter.getInternalNetworkSDKVersion());
        } catch (Throwable unused) {
        }
    }

    private static String o(int i, String str) {
        if (6 == i) {
            return m(str);
        }
        return "";
    }

    private static String o() {
        String[] strArrSplit = ooo.class.getPackage().getName().split("\\.");
        if (strArrSplit != null) {
            try {
                if (strArrSplit.length > 1) {
                    return strArrSplit[0] + com.thinkup.core.common.n.mo.on0 + strArrSplit[1];
                }
                return "";
            } catch (Throwable unused) {
                return "";
            }
        }
        return "";
    }
}
