package com.tiktok.appevents;

import android.app.Application;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes7.dex */
class TTAppEventStorage {
    private static final String EVENT_STORAGE_FILE = "events_cache";
    private static final int MAX_PERSIST_EVENTS_NUM = 500;
    private static final String TAG = "com.tiktok.appevents.TTAppEventStorage";
    private static final TTLogger logger = new TTLogger(TTAppEventStorage.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static synchronized void clearAll() {
        TTUtil.checkThread(TAG);
        deleteFile(new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), EVENT_STORAGE_FILE));
        TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
        if (diskStatusListener != null) {
            diskStatusListener.onDiskChange(0, true);
        }
    }

    private static void deleteFile(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    private static void discardOldEvents(TTAppEventPersist tTAppEventPersist, int i) {
        List<TTAppEvent> appEvents;
        int size;
        if (tTAppEventPersist == null || tTAppEventPersist.isEmpty() || (size = (appEvents = tTAppEventPersist.getAppEvents()).size()) <= i) {
            return;
        }
        logger.debug("Way too many events(%d), slim it!", Integer.valueOf(size));
        int i2 = size - i;
        TTAppEventLogger.totalDumped += i2;
        TikTokBusinessSdk.diskListener.onDumped(TTAppEventLogger.totalDumped);
        tTAppEventPersist.setAppEvents(new ArrayList(appEvents.subList(i2, size)));
    }

    public static synchronized void persist(List<TTAppEvent> list) {
        TTUtil.checkThread(TAG);
        TTLogger tTLogger = logger;
        tTLogger.debug("Tried to persist to disk", new Object[0]);
        if (!TikTokBusinessSdk.isSystemActivated()) {
            tTLogger.debug("Quit persisting to disk because global switch is turned off", new Object[0]);
            return;
        }
        List<TTAppEvent> listExportAllEvents = TTAppEventsQueue.exportAllEvents();
        TTAppEventPersist fromDisk = readFromDisk();
        if (listExportAllEvents.isEmpty() && fromDisk.isEmpty() && (list == null || list.isEmpty())) {
            return;
        }
        TTAppEventPersist tTAppEventPersist = new TTAppEventPersist();
        if (list != null) {
            tTAppEventPersist.addEvents(list);
        }
        tTAppEventPersist.addEvents(fromDisk.getAppEvents());
        tTAppEventPersist.addEvents(listExportAllEvents);
        discardOldEvents(tTAppEventPersist, 500);
        saveToDisk(tTAppEventPersist);
    }

    public static synchronized TTAppEventPersist readFromDisk() {
        FileInputStream fileInputStreamOpenFileInput;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTUtil.checkThread(TAG);
        Application applicationContext = TikTokBusinessSdk.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), EVENT_STORAGE_FILE);
        if (!file.exists()) {
            return new TTAppEventPersist();
        }
        TTAppEventPersist tTAppEventPersist = new TTAppEventPersist();
        try {
            fileInputStreamOpenFileInput = applicationContext.openFileInput(EVENT_STORAGE_FILE);
        } catch (Exception e) {
            deleteFile(file);
            TTCrashHandler.handleCrash(TAG, e, 2);
        }
        try {
            tTAppEventPersist = TTSafeReadObjectUtil.safeReadTTAppEventPersist(fileInputStreamOpenFileInput);
            logger.debug("disk read data: %s", tTAppEventPersist);
            deleteFile(file);
            TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
            if (diskStatusListener != null) {
                diskStatusListener.onDiskChange(0, true);
            }
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("file_r", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("size", tTAppEventPersist.getAppEvents().size()), null);
            } catch (Exception unused) {
            }
            return tTAppEventPersist;
        } finally {
        }
    }

    private static boolean saveToDisk(TTAppEventPersist tTAppEventPersist) throws JSONException, IOException {
        ObjectOutputStream objectOutputStream;
        boolean z = false;
        if (tTAppEventPersist.isEmpty()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(TikTokBusinessSdk.getApplicationContext().openFileOutput(EVENT_STORAGE_FILE, 0)));
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
        }
        try {
            objectOutputStream.writeObject(tTAppEventPersist);
            logger.debug("Saving %d events to disk", Integer.valueOf(tTAppEventPersist.getAppEvents().size()));
            TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
            if (diskStatusListener != null) {
                diskStatusListener.onDiskChange(tTAppEventPersist.getAppEvents().size(), false);
            }
            z = true;
            objectOutputStream.close();
            try {
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("file_w", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", z).put("size", tTAppEventPersist.getAppEvents().size()), null);
            } catch (Exception unused) {
            }
            return z;
        } finally {
        }
    }
}
