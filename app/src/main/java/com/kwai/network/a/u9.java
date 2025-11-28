package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.MemoryInfo;
import com.kwai.network.library.crash.model.message.ThreadInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public abstract class u9 {
    public v9 a;
    public String b = "";

    public class a implements FileFilter {
        public a(u9 u9Var) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".dump");
        }
    }

    public abstract ExceptionMessage a(@NonNull File file, File file2, File file3, String str);

    @SuppressLint({"CheckResult"})
    public void a(File file) {
        nd.a("AdExceptionCollector", "reportException dir =" + file);
        File[] fileArrListFiles = file.listFiles(new a(this));
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                a(file2, (CountDownLatch) null);
            }
        }
    }

    public void b(File file, ExceptionMessage exceptionMessage) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        StringBuilder sb5;
        StringBuilder sb6;
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z = false;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            f.a(bufferedReader2);
                            return;
                        }
                        if (!z && line.contains("JNI DETECTED ERROR IN APPLICATION")) {
                            exceptionMessage.w = line.substring(line.indexOf("JNI DETECTED ERROR IN APPLICATION"));
                            z = true;
                        } else if (line.contains("Waiting for a blocking GC ") || line.contains("WaitForGcToComplete")) {
                            if (TextUtils.isEmpty(exceptionMessage.x)) {
                                sb2 = new StringBuilder();
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append(exceptionMessage.x);
                            }
                            sb2.append(line);
                            sb2.append("\n");
                            exceptionMessage.x = sb2.toString();
                        } else if (line.contains("dvm_lock_sample")) {
                            if (TextUtils.isEmpty(exceptionMessage.y)) {
                                sb3 = new StringBuilder();
                            } else {
                                sb3 = new StringBuilder();
                                sb3.append(exceptionMessage.y);
                            }
                            sb3.append(line);
                            sb3.append("\n");
                            exceptionMessage.y = sb3.toString();
                        } else if (line.contains("Long monitor")) {
                            if (TextUtils.isEmpty(exceptionMessage.z)) {
                                sb4 = new StringBuilder();
                            } else {
                                sb4 = new StringBuilder();
                                sb4.append(exceptionMessage.z);
                            }
                            sb4.append(line);
                            sb4.append("\n");
                            exceptionMessage.z = sb4.toString();
                        } else if (line.contains("Slow Looper")) {
                            if (TextUtils.isEmpty(exceptionMessage.A)) {
                                sb5 = new StringBuilder();
                            } else {
                                sb5 = new StringBuilder();
                                sb5.append(exceptionMessage.A);
                            }
                            sb5.append(line);
                            sb5.append("\n");
                            exceptionMessage.A = sb5.toString();
                        } else if (line.contains("Slow Operation")) {
                            if (TextUtils.isEmpty(exceptionMessage.B)) {
                                sb6 = new StringBuilder();
                            } else {
                                sb6 = new StringBuilder();
                                sb6.append(exceptionMessage.B);
                            }
                            sb6.append(line);
                            sb6.append("\n");
                            exceptionMessage.B = sb6.toString();
                        }
                    } catch (FileNotFoundException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        sb = new StringBuilder();
                        sb.append(this.b);
                        sb.append(e);
                        sb.append("\n");
                        this.b = sb.toString();
                        f.a(bufferedReader);
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        sb = new StringBuilder();
                        sb.append(this.b);
                        sb.append(e);
                        sb.append("\n");
                        this.b = sb.toString();
                        f.a(bufferedReader);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        f.a(bufferedReader);
                        throw th;
                    }
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void a(File file, ExceptionMessage exceptionMessage) throws Throwable {
        try {
            MemoryInfo memoryInfo = new MemoryInfo(exceptionMessage.b);
            ArrayList arrayList = new ArrayList();
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    try {
                        ThreadInfo threadInfo = new ThreadInfo();
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                memoryInfo.k = arrayList;
                                exceptionMessage.b = memoryInfo.toJson().toString();
                                f.a(bufferedReader2);
                                return;
                            }
                            if (line.isEmpty()) {
                                arrayList.add(threadInfo);
                                threadInfo = new ThreadInfo();
                            } else if (line.startsWith("at ") || line.startsWith("(no ")) {
                                if (threadInfo.b != null) {
                                    line = threadInfo.b + line;
                                }
                                threadInfo.b = line;
                                threadInfo.b += "#";
                            } else {
                                threadInfo.a = line;
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        nd.d(e);
                        f.a(bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        f.a(bufferedReader);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            nd.d(e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:233:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x02c0 A[Catch: all -> 0x02a8, TRY_ENTER, TryCatch #5 {all -> 0x02a8, blocks: (B:254:0x02c0, B:255:0x02ee, B:257:0x02f4, B:258:0x0302, B:243:0x0266, B:244:0x0294, B:246:0x029a, B:249:0x02aa), top: B:284:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x024a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.io.File r21, @androidx.annotation.Nullable java.util.concurrent.CountDownLatch r22) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.u9.a(java.io.File, java.util.concurrent.CountDownLatch):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.kwai.network.library.crash.model.message.ExceptionMessage r10, @androidx.annotation.NonNull java.util.List<java.io.File> r11, @androidx.annotation.Nullable java.util.concurrent.CountDownLatch r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.u9.a(com.kwai.network.library.crash.model.message.ExceptionMessage, java.util.List, java.util.concurrent.CountDownLatch):void");
    }
}
