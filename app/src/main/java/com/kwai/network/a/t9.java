package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.h9;
import com.kwai.network.library.crash.CrashUploadRateConfig;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public abstract class t9 implements v9 {
    public ArrayList<a> a = new ArrayList<>();

    public static class a {
        public ExceptionMessage a;
        public int b;

        public a(ExceptionMessage exceptionMessage, int i) {
            this.a = exceptionMessage;
            this.b = i;
        }
    }

    public final void a(ExceptionMessage exceptionMessage, int i, @Nullable CountDownLatch countDownLatch) {
        if (exceptionMessage != null) {
            try {
                h9 h9Var = h9.a.a;
                f9 f9Var = h9Var.b;
                if (f9Var != null && f9Var.a.d != 2) {
                    List<CrashUploadRateConfig> list = f9Var.l;
                    double d = f9Var.m;
                    String str = f9Var.b.a;
                    String strA = h9Var.a();
                    for (CrashUploadRateConfig crashUploadRateConfig : list) {
                        if (crashUploadRateConfig != null && (f.a(crashUploadRateConfig.f13300oOOoooOOoo) || crashUploadRateConfig.f13300oOOoooOOoo.contains(str))) {
                            if (f.a(crashUploadRateConfig.f13297O000oO000o) || crashUploadRateConfig.f13297O000oO000o.contains(strA)) {
                                if (!f.a(crashUploadRateConfig.f13298O00ooO00oo)) {
                                    String str2 = exceptionMessage.a;
                                    Iterator it = crashUploadRateConfig.f13298O00ooO00oo.iterator();
                                    while (it.hasNext()) {
                                        if (str2.contains((String) it.next())) {
                                        }
                                    }
                                }
                                d = crashUploadRateConfig.f13299O0O0oO0O0o;
                                break;
                            }
                        }
                    }
                    if (Math.random() >= d) {
                        return;
                    }
                }
            } catch (Exception e) {
                nd.a("BaseExceptionUploader", e);
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(f.a(exceptionMessage));
            f.a(arrayList, countDownLatch);
        }
    }
}
