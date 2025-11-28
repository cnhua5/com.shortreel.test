package com.kwai.network.a;

import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public class m8 {
    static {
        PrintWriter printWriter;
        Throwable th;
        u8 u8Var;
        Throwable th2;
        char c = File.separatorChar;
        u8 u8Var2 = null;
        try {
            u8Var = new u8(4);
            try {
                printWriter = new PrintWriter(u8Var);
            } catch (Exception e) {
                printWriter = null;
                u8Var2 = u8Var;
                e = e;
            } catch (Throwable th3) {
                th2 = th3;
                printWriter = null;
                th = th2;
                f.a(printWriter);
                f.a(u8Var);
                throw th;
            }
            try {
                printWriter.println();
                u8Var.a.getClass();
            } catch (Exception e2) {
                e = e2;
                u8Var2 = u8Var;
                try {
                    e.printStackTrace();
                    u8Var = u8Var2;
                    f.a(printWriter);
                    f.a(u8Var);
                } catch (Throwable th4) {
                    th2 = th4;
                    u8Var = u8Var2;
                    th = th2;
                    f.a(printWriter);
                    f.a(u8Var);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                f.a(printWriter);
                f.a(u8Var);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            printWriter = null;
        } catch (Throwable th6) {
            printWriter = null;
            th = th6;
            u8Var = null;
        }
        f.a(printWriter);
        f.a(u8Var);
    }

    public static long a(File file) {
        try {
            if (!file.exists()) {
                return 0L;
            }
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static String b(File file) {
        return a(new InputStreamReader(new BufferedInputStream(new FileInputStream(file)), j8.b));
    }

    public static long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return a(new File(str));
    }

    public static String b(InputStream inputStream) {
        return a(inputStream, Charset.defaultCharset());
    }

    public static String a(InputStream inputStream) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        try {
            InputStreamReader inputStreamReader3 = new InputStreamReader(inputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader3, 1024);
            } catch (Throwable th2) {
                inputStreamReader = inputStreamReader3;
                th = th2;
                bufferedReader = null;
            }
            try {
                String strA = a(bufferedReader);
                f.a(bufferedReader);
                f.a(inputStreamReader3);
                return strA;
            } catch (Throwable th3) {
                inputStreamReader = inputStreamReader3;
                th = th3;
                inputStreamReader2 = inputStreamReader;
                f.a(bufferedReader);
                f.a(inputStreamReader2);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    public static String a(Reader reader) throws Throwable {
        StringWriter stringWriter;
        StringWriter stringWriter2 = new StringWriter();
        try {
            stringWriter = new StringWriter();
        } catch (Throwable th) {
            th = th;
        }
        try {
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i == -1) {
                    String string = stringWriter.toString();
                    f.a(reader);
                    f.a(stringWriter);
                    return string;
                }
                stringWriter.write(cArr, 0, i);
            }
        } catch (Throwable th2) {
            th = th2;
            stringWriter2 = stringWriter;
            f.a(reader);
            f.a(stringWriter2);
            throw th;
        }
    }

    public static void a(String str, OutputStream outputStream, Charset charset) throws IOException {
        if (str != null) {
            outputStream.write(str.getBytes(j8.a(charset)));
        }
    }

    public static String a(InputStream inputStream, Charset charset) throws IOException {
        u8 u8Var = new u8();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, j8.a(charset));
        char[] cArr = new char[4096];
        while (true) {
            int i = inputStreamReader.read(cArr);
            if (-1 == i) {
                return u8Var.a.toString();
            }
            u8Var.write(cArr, 0, i);
        }
    }
}
