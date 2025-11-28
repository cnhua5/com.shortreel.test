package com.thinkup.expressad.m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.m.n0;
import java.util.concurrent.Semaphore;

/* loaded from: classes7.dex */
public final class mm {
    public static void o(com.thinkup.expressad.m.o.m mVar, com.thinkup.expressad.m.o.o oVar, String str, String str2, Context context, n0.o oVar2, m0 m0Var, Semaphore semaphore) {
        if (!o(mVar.mo()) && !ooo.o.o(mVar.mo()) && 200 == oVar.om && !TextUtils.isEmpty(mVar.om()) && !mVar.om().contains(com.thinkup.expressad.foundation.on.o.momn)) {
            mVar.m(2);
            if (TextUtils.isEmpty(mVar.om())) {
                try {
                    new n0().o(str, str2, context, mVar.mo(), oVar2);
                } catch (Exception unused) {
                }
            } else {
                new n0().o(str, str2, context, mVar.mo(), mVar.om(), oVar2);
            }
            semaphore.acquireUninterruptibly();
            return;
        }
        if (oVar != null) {
            mVar.m(1);
            mVar.m(oVar.m0);
            mVar.o(oVar.om);
            mVar.o(oVar.o());
            mVar.n(oVar.on);
        }
        String strMo = mVar.mo();
        if (ooo.o.o(strMo)) {
            mVar.n(1);
            mVar.oo(strMo);
            mVar.m(true);
        } else if (o(strMo)) {
            mVar.n(3);
            mVar.oo(strMo);
            mVar.m(true);
        } else {
            mVar.n(2);
            mVar.oo(strMo);
        }
        if (m0Var != null) {
            m0Var.o(mVar);
        }
    }

    private static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(".apk") || str.contains(".APK");
    }

    public static boolean o(String str, com.thinkup.expressad.m.o.m mVar) {
        if (ooo.o.o(mVar.mo())) {
            mVar.n(1);
            mVar.oo(str);
            mVar.m(true);
            return true;
        }
        if (o(str)) {
            mVar.n(3);
            mVar.oo(str);
            mVar.m(true);
            return true;
        }
        mVar.n(2);
        mVar.oo(str);
        return false;
    }

    private static String o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
        try {
            return o0Var.oom(str);
        } catch (Exception unused) {
            return str;
        }
    }
}
