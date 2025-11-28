package sg.bigo.ads.common.aa;

import com.kuaishou.weapon.p0.bi;
import com.thinkup.core.common.n.mo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class a {
    private static boolean a = false;
    private static boolean b = false;
    private static int c = 1;
    private static long d;

    /* renamed from: sg.bigo.ads.common.aa.a$a, reason: collision with other inner class name */
    public final class C0798a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static int a() {
        if (a) {
            return c;
        }
        int iA = sg.bigo.ads.common.x.a.a();
        c = iA;
        if (iA != 0) {
            a = true;
            return iA;
        }
        try {
            c = new File("/sys/devices/system/cpu/").listFiles(new C0798a()).length;
        } catch (Throwable unused) {
        }
        if (c <= 1) {
            c = Runtime.getRuntime().availableProcessors();
        }
        a = true;
        sg.bigo.ads.common.x.a.a(c);
        return c;
    }

    public static long b() throws IOException {
        if (b) {
            long j = d;
            if (j != 0) {
                return j;
            }
        }
        long jB = sg.bigo.ads.common.x.a.b();
        d = jB;
        if (jB != 0) {
            b = true;
            return jB;
        }
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < a(); i3++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i3 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i4 = 0;
                        while (Character.isDigit(bArr[i4]) && i4 < 128) {
                            i4++;
                        }
                        int i5 = Integer.parseInt(new String(bArr, 0, i4));
                        if (i5 > i2) {
                            i2 = i5;
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (Exception unused2) {
            }
        }
        if (i2 == -1) {
            FileReader fileReader = new FileReader(bi.a);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String[] strArrSplit = line.split(":", 2);
                    if ("cpu MHz".equals(strArrSplit[0].replaceAll("[\\t\\n\\r]", ""))) {
                        int i6 = (strArrSplit[1].contains(mo.on0) ? (int) Double.parseDouble(strArrSplit[1]) : Integer.parseInt(strArrSplit[1])) * 1000;
                        if (i6 > i2) {
                            i2 = i6;
                        }
                    }
                } catch (Exception unused3) {
                } catch (Throwable th2) {
                    fileReader.close();
                    bufferedReader.close();
                    throw th2;
                }
            }
            fileReader.close();
            bufferedReader.close();
        }
        i = i2;
        b = true;
        long j2 = i / 1000;
        d = j2;
        sg.bigo.ads.common.x.a.a(j2);
        return d;
    }
}
