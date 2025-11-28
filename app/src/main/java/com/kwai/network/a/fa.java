package com.kwai.network.a;

import android.content.Context;
import android.os.Debug;
import android.os.ParcelFileDescriptor;
import com.kwai.network.a.h9;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class fa {
    public static final File a = new File("/proc/self/fd");
    public static final File b = new File("/proc/self/task");

    public static double a(long j) {
        return BigDecimal.valueOf((j >> 20) / 1024.0f).setScale(2, 4).floatValue();
    }

    public static String b(String str) {
        return str.contains(com.thinkup.core.common.n.mo.on0) ? str.substring(0, str.lastIndexOf(46)) : str;
    }

    public static void c(File file) throws FileNotFoundException {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            Object objA = n8.a(n8.a("android.app.ActivityThread", "currentActivityThread", new Object[0]), "mAppThread");
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 1006632960);
            FileDescriptor fileDescriptor = parcelFileDescriptorOpen;
            if (!w8.a(26)) {
                fileDescriptor = parcelFileDescriptorOpen.getFileDescriptor();
            }
            if (w8.a(24)) {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
                n8.a(objA, "dumpMemInfo", fileDescriptor, memoryInfo, bool, bool2, bool2, bool, bool, new String[0]);
            } else if (w8.a(23)) {
                Boolean bool3 = Boolean.FALSE;
                Boolean bool4 = Boolean.TRUE;
                n8.a(objA, "dumpMemInfo", fileDescriptor, memoryInfo, bool3, bool4, bool4, bool3, new String[0]);
            } else if (w8.a(19)) {
                Boolean bool5 = Boolean.FALSE;
                Boolean bool6 = Boolean.TRUE;
                n8.a(objA, "dumpMemInfo", fileDescriptor, memoryInfo, bool5, bool6, bool6, new String[0]);
            }
            ParcelFileDescriptor parcelFileDescriptorOpen2 = ParcelFileDescriptor.open(file, 973078528);
            FileDescriptor fileDescriptor2 = parcelFileDescriptorOpen2;
            if (!w8.a(26)) {
                fileDescriptor2 = parcelFileDescriptorOpen2.getFileDescriptor();
            }
            n8.a(objA, "dumpGfxInfo", fileDescriptor2, new String[]{s8.a(h9.a.a.b.i)});
        } catch (Exception e) {
            nd.d(e);
        }
    }

    public static void d(File file) throws Throwable {
        try {
            f.a(w8.a(21) ? new String[]{"logcat", "-v", "threadtime", "-b", "main", "-b", "system", "-b", "events", "-b", "crash", "-d", "-f", file.getPath()} : new String[]{"logcat", "-v", "threadtime", "-b", "main", "-b", "system", "-b", "events", "-d", "-f", file.getPath()}, 0);
        } catch (IOException e) {
            nd.d(e);
        }
    }

    public static String a(String str) {
        return (str.contains("(") && str.contains(")")) ? str.substring(str.lastIndexOf(40) + 1, str.lastIndexOf(41)) : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    public static void b(File file) throws Throwable {
        BufferedWriter bufferedWriter;
        try {
            l8.d(file);
            ?? HasNext = 0;
            HasNext = 0;
            HasNext = 0;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, true));
                } catch (FileNotFoundException e) {
                    e = e;
                } catch (IOException e2) {
                    e = e2;
                }
                try {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
                    while (true) {
                        HasNext = it.hasNext();
                        if (HasNext == 0) {
                            break;
                        }
                        Map.Entry<Thread, StackTraceElement[]> next = it.next();
                        String strA = a(next.getValue());
                        if (strA.isEmpty()) {
                            strA = "(no managed stack frames)\n";
                        }
                        bufferedWriter.write(next.getKey().getName());
                        bufferedWriter.newLine();
                        bufferedWriter.write(strA);
                        bufferedWriter.newLine();
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                    HasNext = bufferedWriter;
                    nd.d(e);
                    bufferedWriter = HasNext;
                    f.a(bufferedWriter);
                } catch (IOException e4) {
                    e = e4;
                    HasNext = bufferedWriter;
                    nd.d(e);
                    bufferedWriter = HasNext;
                    f.a(bufferedWriter);
                } catch (Throwable th) {
                    th = th;
                    HasNext = bufferedWriter;
                    f.a((Closeable) HasNext);
                    throw th;
                }
                f.a(bufferedWriter);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            nd.d(e5);
        }
    }

    public static void a(v9 v9Var, String str, File file) throws Throwable {
        BufferedReader bufferedReader;
        String line;
        try {
            l8.d(file);
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    if (v9Var != null) {
                        do {
                            try {
                                line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                            } catch (FileNotFoundException e) {
                                e = e;
                                bufferedReader2 = bufferedReader;
                                nd.d(e);
                                bufferedReader = bufferedReader2;
                                f.a(bufferedReader);
                            } catch (IOException e2) {
                                e = e2;
                                bufferedReader2 = bufferedReader;
                                nd.d(e);
                                bufferedReader = bufferedReader2;
                                f.a(bufferedReader);
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                f.a(bufferedReader2);
                                throw th;
                            }
                        } while (!line.isEmpty());
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                } catch (IOException e4) {
                    e = e4;
                }
                f.a(bufferedReader);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            nd.d(e5);
        }
    }

    public static void a(File file) {
        if (file == null) {
            return;
        }
        try {
            l8.a(file);
        } catch (Exception e) {
            nd.d(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static void a(File file, File file2) throws Throwable {
        Throwable th;
        Closeable closeable;
        IOException e;
        BufferedReader bufferedReader;
        ?? bufferedWriter;
        try {
            l8.d(file);
            l8.d(file2);
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (FileNotFoundException e2) {
                e = e2;
                bufferedReader = null;
            } catch (IOException e3) {
                e = e3;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                f.a(closeable);
                f.a(bufferedReader2);
                throw th;
            }
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file2, true));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        bufferedWriter.write(line);
                        bufferedWriter.newLine();
                    } catch (FileNotFoundException e4) {
                        e = e4;
                        bufferedReader2 = bufferedWriter;
                        try {
                            nd.d(e);
                            bufferedWriter = bufferedReader2;
                            f.a((Closeable) bufferedWriter);
                            f.a(bufferedReader);
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = bufferedReader2;
                            bufferedReader2 = bufferedReader;
                            closeable = bufferedWriter;
                            f.a(closeable);
                            f.a(bufferedReader2);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        bufferedReader2 = bufferedWriter;
                        nd.d(e);
                        bufferedWriter = bufferedReader2;
                        f.a((Closeable) bufferedWriter);
                        f.a(bufferedReader);
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader2 = bufferedReader;
                        closeable = bufferedWriter;
                        f.a(closeable);
                        f.a(bufferedReader2);
                        throw th;
                    }
                }
            } catch (FileNotFoundException e6) {
                e = e6;
            } catch (IOException e7) {
                e = e7;
            } catch (Throwable th5) {
                th = th5;
                bufferedWriter = bufferedReader2;
                bufferedReader2 = bufferedReader;
                closeable = bufferedWriter;
                f.a(closeable);
                f.a(bufferedReader2);
                throw th;
            }
            f.a((Closeable) bufferedWriter);
            f.a(bufferedReader);
        } catch (IOException e8) {
            nd.d(e8);
        }
    }

    public static void a(File file, CharSequence charSequence) throws Throwable {
        a(file, charSequence, Charset.defaultCharset(), false);
    }

    public static void a(ExceptionMessage exceptionMessage, int i) {
        j9 j9Var = h9.a.a.b.c;
        if (j9Var == null) {
            nd.a(ITTVideoEngineEventSource.KEY_TAG, "getter is null!");
            return;
        }
        r9 r9VarA = j9Var.a(i);
        if (r9VarA != null) {
            exceptionMessage.k = r9VarA.a.toString();
        }
    }

    public static String a(Context context) {
        File file;
        StringBuilder sb = new StringBuilder();
        ClassLoader classLoader = context.getClassLoader();
        if (classLoader != null) {
            String string = classLoader.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ClassLoader ");
            int i = 0;
            sb2.append(0);
            sb2.append(" : ");
            sb2.append(string);
            while (true) {
                sb.append(sb2.toString());
                if (classLoader.getParent() == null) {
                    break;
                }
                classLoader = classLoader.getParent();
                i++;
                sb2 = new StringBuilder();
                sb2.append("\nClassLoader ");
                sb2.append(i);
                sb2.append(" : ");
                sb2.append(classLoader.toString());
            }
            if (string != null) {
                String[] strArrSplit = string.split("\"");
                if (strArrSplit.length >= 2) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("\n====path: ");
                    sb3.append(strArrSplit[1]);
                    sb3.append(", length: ");
                    try {
                        file = new File(strArrSplit[1]);
                    } catch (Exception unused) {
                    }
                    long length = file.exists() ? file.length() : -1L;
                    sb3.append(length);
                    sb.append(sb3.toString());
                }
            }
        }
        return sb.toString();
    }

    public static String a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append("at ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        return sb.substring(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a(Throwable th) throws Throwable {
        PrintWriter printWriter;
        String string = th.toString();
        PrintWriter printWriter2 = null;
        try {
            try {
                StringWriter stringWriter = new StringWriter();
                try {
                    printWriter2 = new PrintWriter(stringWriter);
                    aa.a(th, new da(printWriter2));
                    string = stringWriter.toString();
                    printWriter = stringWriter;
                } catch (Exception e) {
                    e = e;
                    printWriter2 = stringWriter;
                    nd.d(e);
                    printWriter = printWriter2;
                    f.a(printWriter);
                    return string;
                } catch (Throwable th2) {
                    th = th2;
                    printWriter2 = stringWriter;
                    f.a(printWriter2);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            f.a(printWriter);
            return string;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:366:0x0217 A[Catch: all -> 0x023b, IOException -> 0x026f, TryCatch #19 {IOException -> 0x026f, all -> 0x023b, blocks: (B:364:0x0211, B:366:0x0217, B:369:0x021e, B:372:0x0226, B:374:0x022c, B:376:0x0232, B:379:0x023d, B:381:0x0243, B:383:0x0249, B:385:0x024f, B:386:0x0258, B:388:0x025e, B:390:0x0264), top: B:526:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x02a9 A[Catch: all -> 0x02c8, Exception -> 0x02cb, TryCatch #21 {Exception -> 0x02cb, all -> 0x02c8, blocks: (B:403:0x02a3, B:405:0x02a9, B:407:0x02b1), top: B:524:0x02a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0429 A[Catch: Exception -> 0x044c, TryCatch #0 {Exception -> 0x044c, blocks: (B:466:0x040b, B:468:0x041f, B:470:0x0429, B:472:0x042f, B:476:0x0445, B:475:0x043c), top: B:508:0x040b }] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x043c A[Catch: Exception -> 0x044c, TryCatch #0 {Exception -> 0x044c, blocks: (B:466:0x040b, B:468:0x041f, B:470:0x0429, B:472:0x042f, B:476:0x0445, B:475:0x043c), top: B:508:0x040b }] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x026f A[EDGE_INSN: B:536:0x026f->B:393:0x026f BREAK  A[LOOP:2: B:526:0x0211->B:549:0x0211], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x02cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(@androidx.annotation.Nullable java.lang.Throwable r23, @androidx.annotation.NonNull com.kwai.network.library.crash.model.message.ExceptionMessage r24, @androidx.annotation.Nullable android.content.Context r25) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.fa.a(java.lang.Throwable, com.kwai.network.library.crash.model.message.ExceptionMessage, android.content.Context):void");
    }

    public static void a(File file, CharSequence charSequence, Charset charset, boolean z) throws Throwable {
        FileOutputStream fileOutputStream = null;
        String string = charSequence == null ? null : charSequence.toString();
        try {
            try {
                l8.d(file);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
                try {
                    m8.a(string, fileOutputStream2, charset);
                    try {
                        fileOutputStream2.getFD().sync();
                    } catch (IOException e) {
                        nd.d(e);
                    }
                    f.a(fileOutputStream2);
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    nd.d(e);
                    f.a(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    f.a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
