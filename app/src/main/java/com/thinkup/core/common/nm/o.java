package com.thinkup.core.common.nm;

import android.os.Process;
import android.os.SystemClock;
import com.thinkup.core.common.ooo.mn;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* loaded from: classes7.dex */
public final class o {
    private static long m = 0;
    private static final int o = 100;
    private static long n = SystemClock.uptimeMillis();
    private static final File o0 = new File(mn.m("L3Byb2Mv") + Process.myPid() + mn.m("L3N0YXQ="));

    public static int o() {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(o0);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                } catch (Throwable th2) {
                    bufferedReader = null;
                    th = th2;
                }
                try {
                    String[] strArrSplit = bufferedReader.readLine().split(" ");
                    long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]);
                    long j2 = j - m;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    float f = ((jUptimeMillis - n) / 1000.0f) * 100.0f;
                    m = j;
                    n = jUptimeMillis;
                    int iAvailableProcessors = (int) (((j2 / f) * 100.0f) / Runtime.getRuntime().availableProcessors());
                    try {
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                    } catch (Throwable unused) {
                    }
                    return iAvailableProcessors;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        th.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                                return 0;
                            }
                        }
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                    }
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            fileInputStream = null;
        }
    }
}
