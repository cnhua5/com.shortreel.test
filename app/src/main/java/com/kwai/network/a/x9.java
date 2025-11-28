package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.library.crash.model.message.MemoryInfo;
import com.kwai.network.library.crash.model.message.NativeExceptionMessage;
import com.kwai.network.library.crash.model.message.ThreadInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x9 extends u9 {
    public static final Pattern c = Pattern.compile("(.*)\\s\\(tid=(\\d+), index=(\\d+)*");
    public static final Pattern d = Pattern.compile("\\sd+\\spc");

    public final void a(NativeExceptionMessage nativeExceptionMessage, File file) {
        nativeExceptionMessage.i = fa.b(file.getName());
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (z && line.startsWith("backtrace:")) {
                        z = false;
                        z2 = true;
                    } else if (z2) {
                        if (!line.startsWith("###### ending of java stack trace ######")) {
                            sb.append(line);
                            sb.append('\n');
                        }
                    } else if (z) {
                        a(nativeExceptionMessage, line, sb2);
                    } else if (line.startsWith("*** ***")) {
                        z = true;
                    }
                } catch (IOException e) {
                    this.b += e + "\n";
                }
            } finally {
                f.a(bufferedReader);
            }
        }
        if (sb.length() > 1) {
            nativeExceptionMessage.a = sb.substring(0, sb.length() - 1);
        }
        if (sb2.length() > 1) {
            nativeExceptionMessage.I = sb2.substring(0, sb2.length() - 1);
        }
    }

    public void c(File file, ExceptionMessage exceptionMessage) {
        try {
            MemoryInfo memoryInfo = new MemoryInfo(exceptionMessage.b);
            ArrayList arrayList = new ArrayList();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    ThreadInfo threadInfo = new ThreadInfo();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            memoryInfo.l = arrayList;
                            exceptionMessage.b = memoryInfo.toJson().toString();
                            f.a(bufferedReader);
                            return;
                        }
                        if (line.isEmpty()) {
                            arrayList.add(threadInfo);
                            threadInfo = new ThreadInfo();
                        } else if (d.matcher(line).matches()) {
                            if (threadInfo.b != null) {
                                line = threadInfo.b + line;
                            }
                            threadInfo.b = line;
                            threadInfo.b += "\n";
                        } else {
                            Matcher matcher = c.matcher(line);
                            if (matcher.lookingAt()) {
                                threadInfo.a = matcher.group(1);
                                threadInfo.c = Integer.parseInt(matcher.group(2));
                                threadInfo.d = Integer.parseInt(matcher.group(3));
                            }
                        }
                    }
                } catch (IOException e) {
                    nd.d(e);
                    f.a(bufferedReader);
                }
            } catch (Throwable th) {
                f.a(bufferedReader);
                throw th;
            }
        } catch (Exception e2) {
            nd.d(e2);
        }
    }

    public final void a(NativeExceptionMessage nativeExceptionMessage, String str, StringBuilder sb) {
        if (str.startsWith("Build fingerprint: ")) {
            nativeExceptionMessage.G = str.substring(19);
            return;
        }
        if (str.startsWith("Revision: ")) {
            nativeExceptionMessage.H = str.substring(10);
            return;
        }
        if (str.startsWith("ABI: ")) {
            nativeExceptionMessage.D = str.substring(5);
            return;
        }
        if (str.startsWith("Current UTC: ")) {
            nativeExceptionMessage.p = Long.parseLong(str.substring(13));
            return;
        }
        if (str.startsWith("Abort message: ")) {
            nativeExceptionMessage.N = str.substring(15);
            return;
        }
        if (str.startsWith("    r") || str.startsWith("    ip") || str.startsWith("    x") || str.startsWith("    sp")) {
            sb.append(str);
            sb.append('\n');
            return;
        }
        if (!str.startsWith("pid: ")) {
            if (str.startsWith("signal ")) {
                String[] strArrSplit = str.split("\\s+");
                if (strArrSplit.length >= 9) {
                    nativeExceptionMessage.J = fa.a(strArrSplit[2]);
                    nativeExceptionMessage.K = fa.a(strArrSplit[5]);
                    nativeExceptionMessage.M = strArrSplit[strArrSplit.length - 1];
                    nativeExceptionMessage.L = "--------".equals(strArrSplit[strArrSplit.length + (-1)]) ? "True" : "False";
                    return;
                }
                return;
            }
            return;
        }
        String[] strArrSplit2 = str.split("\\s+");
        if (strArrSplit2.length < 9) {
            return;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < strArrSplit2.length; i4++) {
            if ("name:".equals(strArrSplit2[i4])) {
                i = i4;
            } else if (">>>".equals(strArrSplit2[i4])) {
                i2 = i4;
            } else if ("<<<".equals(strArrSplit2[i4])) {
                i3 = i4;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        int i5 = i + 1;
        String str2 = strArrSplit2[i5];
        while (true) {
            sb2.append(str2);
            i5++;
            if (i5 >= i2) {
                break;
            }
            sb2.append(" ");
            str2 = strArrSplit2[i5];
        }
        nativeExceptionMessage.g = sb2.toString();
        sb2.setLength(0);
        int i6 = i2 + 1;
        String str3 = strArrSplit2[i6];
        while (true) {
            sb2.append(str3);
            i6++;
            if (i6 >= i3) {
                nativeExceptionMessage.d = sb2.toString();
                return;
            } else {
                sb2.append(" ");
                str3 = strArrSplit2[i6];
            }
        }
    }

    @Override // com.kwai.network.a.u9
    public ExceptionMessage a(@NonNull File file, File file2, File file3, String str) throws Throwable {
        String strG;
        v9 v9Var;
        File file4 = new File(str + ".jtrace");
        try {
            strG = l8.g(file2);
        } catch (IOException e) {
            this.b += e + "\n";
            strG = null;
        }
        NativeExceptionMessage nativeExceptionMessage = new NativeExceptionMessage();
        if (strG != null) {
            try {
                nativeExceptionMessage.parseJson(new JSONObject(strG));
            } catch (Exception e2) {
                this.b += e2 + "\n";
            }
        }
        l8.b(file2);
        try {
            a(nativeExceptionMessage, file);
            b(file3, nativeExceptionMessage);
            a(file4, nativeExceptionMessage);
            c(new File(str + ".ntrace"), nativeExceptionMessage);
            fa.a(file, nativeExceptionMessage.toString(), Charset.defaultCharset(), true);
            fa.a(file3, file);
            file.renameTo(file3);
            v9Var = this.a;
            nativeExceptionMessage.toString();
        } catch (Exception e3) {
            nd.d(e3);
            this.b += e3 + "\n";
        }
        if (((t9) v9Var) == null) {
            throw null;
        }
        nativeExceptionMessage.E = l8.g(new File(str + ".minfo"));
        if (!TextUtils.isEmpty(this.b)) {
            nativeExceptionMessage.o += this.b;
        }
        return nativeExceptionMessage;
    }
}
