package com.thinkup.core.common.n;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.m00;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mm implements Thread.UncaughtExceptionHandler {
    private static final String mm = "1";
    private static final int mn = 4;
    private static final String mo = "0";
    private static volatile boolean n0 = false;
    private static volatile mm o0;
    private Thread.UncaughtExceptionHandler m;
    private Context n;
    private final String oo = "crash_type";
    private final String om = "crash_msg";
    private final String on = om.n;
    private final String m0 = "crash_sdk_type";
    String o = "com.thinkup";

    private mm(Context context) {
        this.n = context;
    }

    private String m() {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            HashMap map = new HashMap(4);
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Thread key = it.next().getKey();
                if (key.getName().startsWith("thinkup")) {
                    String str = key.getName() + "-" + key.getState();
                    if (map.containsKey(str)) {
                        map.put(str, Integer.valueOf(((Integer) map.get(str)).intValue() + 1));
                    } else {
                        map.put(str, 1);
                    }
                    i++;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(map);
                jSONObject.put("thinkup_thread_count", i);
                try {
                    ActivityManager activityManager = (ActivityManager) this.n.getSystemService("activity");
                    Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
                    if (processMemoryInfo.length > 0) {
                        jSONObject.put("app_memory", (processMemoryInfo[0].getTotalPss() / 1024) + "MB");
                    }
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    jSONObject.put("sys_total_memory", (memoryInfo.totalMem / 1048576) + "MB");
                    jSONObject.put("sys_avail_memory", (memoryInfo.availMem / 1048576) + "MB");
                } catch (Throwable unused) {
                }
                return jSONObject.toString();
            } catch (Throwable th) {
                return th.getMessage();
            }
        } catch (Throwable th2) {
            return th2.getMessage();
        }
    }

    private void n() {
        Map<String, ?> mapM = m00.m(this.n, oo0.m.oo);
        Iterator<?> it = mapM.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String string = next != null ? next.toString() : "";
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    com.thinkup.core.common.oo0.oo.m(jSONObject.optString("crash_type"), jSONObject.optString("crash_msg"), jSONObject.optString(om.n), jSONObject.optString("crash_sdk_type"));
                } catch (Exception unused) {
                }
            }
        }
        if (mapM.size() > 0) {
            m00.o(this.n, oo0.m.oo);
        }
    }

    public static mm o(Context context) {
        if (o0 == null) {
            synchronized (mm.class) {
                try {
                    if (o0 == null) {
                        o0 = new mm(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            try {
                if (n0) {
                    return;
                }
                n0 = true;
                try {
                    String strM = m(th);
                    if (o(strM)) {
                        String strM2 = m(strM);
                        String strN = n(strM);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("crash_type", URLEncoder.encode(strM2));
                        jSONObject.put("crash_msg", URLEncoder.encode(m() + "\n" + strM));
                        jSONObject.put(om.n, o0n.m().o0m());
                        jSONObject.put("crash_sdk_type", strN);
                        m00.o(this.n, oo0.m.oo, System.currentTimeMillis() + "_crash", jSONObject.toString());
                    }
                } catch (Throwable unused) {
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.m;
                if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || (uncaughtExceptionHandler instanceof mm)) {
                    return;
                }
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.n).m(o0n.m().o00());
        if (mVarM == null || mVarM.mo0() != 0) {
            try {
                Map<String, ?> mapM = m00.m(this.n, oo0.m.oo);
                Iterator<?> it = mapM.values().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String string = next != null ? next.toString() : "";
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            com.thinkup.core.common.oo0.oo.m(jSONObject.optString("crash_type"), jSONObject.optString("crash_msg"), jSONObject.optString(om.n), jSONObject.optString("crash_sdk_type"));
                        } catch (Exception unused) {
                        }
                    }
                }
                if (mapM.size() > 0) {
                    m00.o(this.n, oo0.m.oo);
                }
                if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof mm)) {
                    this.m = Thread.getDefaultUncaughtExceptionHandler();
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
            } catch (Exception unused2) {
            }
        }
    }

    private String n(String str) {
        String str2 = this.o;
        if (!TextUtils.isEmpty(str) && str.contains(str2)) {
            try {
                for (String str3 : str.split("Caused by:")) {
                    if (str3.contains(str2)) {
                        String[] strArrSplit = str3.split("\\n");
                        for (int i = 0; i < strArrSplit.length; i++) {
                            if (strArrSplit[i].contains(str2) && i <= 4) {
                                return "1";
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return "0";
    }

    private void o(Throwable th) {
        try {
            String strM = m(th);
            if (o(strM)) {
                String strM2 = m(strM);
                String strN = n(strM);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("crash_type", URLEncoder.encode(strM2));
                jSONObject.put("crash_msg", URLEncoder.encode(m() + "\n" + strM));
                jSONObject.put(om.n, o0n.m().o0m());
                jSONObject.put("crash_sdk_type", strN);
                m00.o(this.n, oo0.m.oo, System.currentTimeMillis() + "_crash", jSONObject.toString());
            }
        } catch (Throwable unused) {
        }
    }

    private static String m(Throwable th) throws Throwable {
        PrintWriter printWriter;
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = null;
        try {
            for (Throwable th2 = new Throwable(com.thinkup.core.common.ooo.o00.o(), th); th2 != null; th2 = th2.getCause()) {
                if (th2 instanceof UnknownHostException) {
                    return "";
                }
            }
            StringWriter stringWriter2 = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter2);
                try {
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    printWriter.close();
                    stringWriter2.close();
                    String string = stringWriter2.toString();
                    try {
                        stringWriter2.close();
                        stringWriter2.close();
                    } catch (Throwable unused) {
                    }
                    return string;
                } catch (Exception unused2) {
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused3) {
                            return "";
                        }
                    }
                    if (printWriter != null) {
                        stringWriter.close();
                    }
                    return "";
                } catch (Throwable th3) {
                    th = th3;
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused4) {
                            throw th;
                        }
                    }
                    if (printWriter != null) {
                        stringWriter.close();
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                printWriter = null;
            } catch (Throwable th4) {
                th = th4;
                printWriter = null;
            }
        } catch (Exception unused6) {
            printWriter = null;
        } catch (Throwable th5) {
            th = th5;
            printWriter = null;
        }
    }

    private boolean o(String str) {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.n).m(o0n.m().o00());
        if (mVarM != null) {
            if (mVarM.mo0() == 0) {
                return false;
            }
            String strMom = mVarM.mom();
            try {
                if (TextUtils.isEmpty(strMom)) {
                    return true;
                }
                JSONArray jSONArray = new JSONArray(strMom);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (str.contains(jSONArray.optString(i))) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        } else if (str.contains(this.o)) {
            return true;
        }
        return false;
    }

    private static String m(String str) {
        String strGroup;
        try {
            Matcher matcher = Pattern.compile(".*?(Exception|Error|Death)", 2).matcher(str);
            if (!matcher.find()) {
                strGroup = "";
            } else {
                strGroup = matcher.group(0);
            }
            try {
                return !TextUtils.isEmpty(strGroup) ? strGroup.replaceAll("Caused by:", "").replaceAll(" ", "") : strGroup;
            } catch (Exception unused) {
                return strGroup;
            }
        } catch (Exception unused2) {
            return "";
        }
    }
}
