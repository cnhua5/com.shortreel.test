package com.tiktok.appevents;

import androidx.annotation.NonNull;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TTCrashHandler {
    private static final String CRASH_REPORT_FILE = "tt_crash_log";
    private static final int MONITOR_BATCH_MAX = 5;
    private static final int MONITOR_RETRY_LIMIT = 2;
    private static final String TAG = "com.tiktok.appevents.TTCrashHandler";
    private static final TTLogger ttLogger = new TTLogger(TTCrashHandler.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());
    static TTCrashReport crashReport = new TTCrashReport();

    public static class TTCrashReport implements Serializable {
        List<Monitor> reports = new ArrayList();

        public static class Monitor implements Serializable {
            public int attempt;
            public final String monitor;
            public long ts;

            public Monitor(String str, long j, int i) {
                this.monitor = str;
                this.ts = j;
                this.attempt = i;
            }
        }

        public void addReport(String str, long j, int i) {
            if (i < 2) {
                this.reports.add(new Monitor(str, j, i));
            }
        }
    }

    private static String getStackTrace(Throwable th) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void handleCrash(String str, Throwable th, int i) throws JSONException {
        ttLogger.error(th, "Error caused by sdk at " + str + "\n" + th.getMessage() + "\n" + getStackTrace(th), new Object[0]);
        persistException(th, i);
    }

    public static void initCrashReporter() throws JSONException, IOException {
        TTCrashReport fromFile = readFromFile();
        if (fromFile != null) {
            crashReport.reports.addAll(fromFile.reports);
            try {
                File file = new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), CRASH_REPORT_FILE);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
        }
        TTCrashReport tTCrashReportReportMonitor = reportMonitor(crashReport);
        crashReport = tTCrashReportReportMonitor;
        saveToFile(tTCrashReportReportMonitor);
        crashReport = new TTCrashReport();
    }

    public static boolean isTTSDKRelatedException(Throwable th) {
        if (th == null) {
            return false;
        }
        Throwable th2 = null;
        while (th != null && th != th2) {
            if (isTTSDKRelatedException(th.getStackTrace())) {
                return true;
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    private static void persistException(Throwable th, int i) throws JSONException {
        JSONObject jSONObject = null;
        try {
            JSONObject healthMonitorBase = TTRequestBuilder.getHealthMonitorBase();
            try {
                healthMonitorBase.put("monitor", TTUtil.getMonitorException(th, null, i));
                crashReport.addReport(healthMonitorBase.toString(), System.currentTimeMillis(), 0);
                saveToFile(crashReport);
                crashReport = new TTCrashReport();
            } catch (Exception unused) {
                jSONObject = healthMonitorBase;
                if (jSONObject != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(jSONObject);
                    JSONObject basePayloadWithTs = TTRequestBuilder.getBasePayloadWithTs();
                    try {
                        basePayloadWithTs.put("batch", new JSONArray((Collection) arrayList));
                    } catch (Exception unused2) {
                    }
                    TTRequest.reportMonitorEvent(basePayloadWithTs);
                }
            }
        } catch (Exception unused3) {
        }
    }

    public static void persistToFile() throws JSONException {
        Iterator<TTCrashReport.Monitor> it = crashReport.reports.iterator();
        while (it.hasNext()) {
            ttLogger.info("persistToFile %s", it.next().monitor);
        }
        saveToFile(crashReport);
        crashReport = new TTCrashReport();
    }

    private static TTCrashReport readFromFile() throws IOException {
        TTCrashReport tTCrashReport = new TTCrashReport();
        try {
            FileInputStream fileInputStreamOpenFileInput = TikTokBusinessSdk.getApplicationContext().openFileInput(CRASH_REPORT_FILE);
            tTCrashReport = TTSafeReadObjectUtil.safeReadTTCrashHandler(fileInputStreamOpenFileInput);
            fileInputStreamOpenFileInput.close();
            return tTCrashReport;
        } catch (Exception unused) {
            return tTCrashReport;
        }
    }

    private static TTCrashReport reportMonitor(@NonNull TTCrashReport tTCrashReport) throws JSONException {
        if (tTCrashReport.reports.size() == 0) {
            return tTCrashReport;
        }
        TTCrashReport tTCrashReport2 = new TTCrashReport();
        int i = 0;
        while (i < tTCrashReport.reports.size()) {
            int i2 = i + 5;
            List<TTCrashReport.Monitor> listSubList = tTCrashReport.reports.subList(i, i2 > tTCrashReport.reports.size() ? tTCrashReport.reports.size() : i2);
            ArrayList arrayList = new ArrayList();
            Iterator<TTCrashReport.Monitor> it = listSubList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(new JSONObject(it.next().monitor));
                } catch (Exception unused) {
                }
            }
            JSONObject basePayloadWithTs = TTRequestBuilder.getBasePayloadWithTs();
            try {
                basePayloadWithTs.put("batch", new JSONArray((Collection) arrayList));
            } catch (Exception unused2) {
            }
            if (HttpRequestUtil.getCodeFromApi(TTRequest.reportMonitorEvent(basePayloadWithTs)) != 0) {
                for (TTCrashReport.Monitor monitor : listSubList) {
                    tTCrashReport2.addReport(monitor.monitor, System.currentTimeMillis(), monitor.attempt + 1);
                }
            }
            i = i2;
        }
        return tTCrashReport2;
    }

    public static void retryLater(JSONObject jSONObject) {
        crashReport.addReport(jSONObject.toString(), System.currentTimeMillis(), 0);
    }

    private static void saveToFile(TTCrashReport tTCrashReport) throws JSONException {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = TikTokBusinessSdk.getApplicationContext().openFileOutput(CRASH_REPORT_FILE, 0);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
            objectOutputStream.writeObject(tTCrashReport);
            objectOutputStream.close();
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable unused) {
            reportMonitor(tTCrashReport);
        }
    }

    public static boolean isTTSDKRelatedException(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return false;
        }
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement.getClassName().startsWith("com.tiktok")) {
                return true;
            }
        }
        return false;
    }
}
