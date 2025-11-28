package com.ss.ttvideoengine.log;

import android.content.Context;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.FileUtils;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class EventSaver {
    private static final String DIR_NAME = "saved_events";
    private static final String TAG = "EventSaver";
    private static boolean checkedOnce;
    private static volatile EventSaver sInstance;
    private final File mDirectory;
    private final Set<String> mEventIdList = new HashSet();

    private EventSaver(Context context) {
        this.mDirectory = new File(context.getCacheDir(), DIR_NAME);
    }

    public static EventSaver getInstance(Context context) {
        if (sInstance == null) {
            synchronized (EventSaver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new EventSaver(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m13204oOooOoOooO(EventSaver eventSaver, String str) {
        eventSaver.getClass();
        try {
            new File(eventSaver.mDirectory, str).delete();
            TTVideoEngineLog.i(TAG, "saved event deleted: " + str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void uploadFile(File file, boolean z) throws IOException {
        try {
            VideoEventManager.instance.addEvent(z, new JSONObject(FileUtils.readString(file)));
            TTVideoEngineLog.i(TAG, "saved event uploaded: " + file.getName());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        file.delete();
    }

    public synchronized void remove(final String str) {
        if (this.mEventIdList.contains(str)) {
            this.mEventIdList.remove(str);
            EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.oOoooĚoOoooюĚ
                @Override // java.lang.Runnable
                public final void run() {
                    EventSaver.m13204oOooOoOooO(this.f14968oOOoooOOoo, str);
                }
            });
        }
    }

    public synchronized void save(VideoEventOnePlay videoEventOnePlay, VideoEventBase videoEventBase) {
        FileOutputStream fileOutputStream;
        if (videoEventOnePlay == null || videoEventBase == null) {
            return;
        }
        String str = videoEventOnePlay.mSessionID;
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.w(TAG, "invalid sessionId");
            return;
        }
        this.mEventIdList.add(str);
        FileUtils.checkAndMkdir(this.mDirectory);
        try {
            fileOutputStream = new FileOutputStream(new File(this.mDirectory, str));
        } catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        try {
            JSONObject jsonObject = videoEventOnePlay.toJsonObject(videoEventBase);
            jsonObject.put("manual_save", 1);
            fileOutputStream.write(jsonObject.toString().getBytes());
            TTVideoEngineLog.d(TAG, "save event with name: " + str);
            fileOutputStream.close();
        } finally {
        }
    }

    public void saveAllPlayEvent() {
        Iterator<Map.Entry<Integer, WeakReference<TTVideoEngine>>> it = EngineInstanceHolder.getInstance().get().entrySet().iterator();
        while (it.hasNext()) {
            TTVideoEngine tTVideoEngine = it.next().getValue().get();
            if (tTVideoEngine != null) {
                tTVideoEngine.saveEvent();
            }
        }
    }

    public void uploadIfExits(boolean z) {
        if (checkedOnce) {
            return;
        }
        checkedOnce = true;
        if (!this.mDirectory.exists()) {
            TTVideoEngineLog.w(TAG, "dir does not exist");
            return;
        }
        File[] fileArrListFiles = this.mDirectory.listFiles();
        if (fileArrListFiles == null) {
            TTVideoEngineLog.i(TAG, "no file in directory");
            return;
        }
        for (File file : fileArrListFiles) {
            if (file != null && !file.isDirectory()) {
                uploadFile(file, z);
            }
        }
    }
}
