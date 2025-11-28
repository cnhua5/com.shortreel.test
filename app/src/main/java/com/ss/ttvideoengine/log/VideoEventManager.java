package com.ss.ttvideoengine.log;

import android.content.Context;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ConcurrentModificationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public enum VideoEventManager {
    instance;

    public static final int LOGGER_VERSION_NEW = 2;
    public static final int LOGGER_VERSION_OLD = 1;
    private static final int MAX_LOG_LINE_LENGTH = 3900;
    private static final String TAG = "VideoEventManager";
    private Context mContext;
    private VideoEventEngineUploader mEngineUploader;
    private IVideoEventUploader mUploader;
    private VideoEventListener mListener = null;
    private JSONArray mJsonArray = new JSONArray();
    private JSONArray mJsonArrayV2 = new JSONArray();
    private int mLoggerVersion = 2;

    VideoEventManager() {
    }

    public static void showEvent(JSONObject jSONObject) {
        if (((TTVideoEngineLog.getLogNotifyLevel() >> 1) & 1) == 1 || ((TTVideoEngineLog.getLogTurnOn() >> 1) & 1) == 1) {
            try {
                showLongLog(jSONObject.toString());
            } catch (ConcurrentModificationException e) {
                TTVideoEngineLog.e(TAG, e.toString());
            }
        }
    }

    private static void showLongLog(String str) {
        if (str != null) {
            int length = str.length();
            int iMin = MAX_LOG_LINE_LENGTH;
            if (length > MAX_LOG_LINE_LENGTH) {
                int length2 = str.length();
                int i = 0;
                while (iMin < length2) {
                    TTVideoEngineLog.d(TAG, str.substring(i, iMin));
                    i += MAX_LOG_LINE_LENGTH;
                    iMin = Math.min(iMin + MAX_LOG_LINE_LENGTH, length2);
                }
                TTVideoEngineLog.d(TAG, str.substring(i, iMin));
                return;
            }
        }
        TTVideoEngineLog.d(TAG, str);
    }

    public void addEvent(boolean z, final JSONObject jSONObject) {
        synchronized (VideoEventManager.class) {
            try {
                if (jSONObject == null) {
                    return;
                }
                TTVideoEngineLog.d(TAG, "addEvent  uploadLog = " + z);
                VideoEventEngineUploader videoEventEngineUploader = this.mEngineUploader;
                if (videoEventEngineUploader != null) {
                    videoEventEngineUploader.onEvent("video_playq", jSONObject);
                } else {
                    IVideoEventUploader iVideoEventUploader = this.mUploader;
                    if (iVideoEventUploader == null || !z) {
                        if (this.mListener != null) {
                            this.mJsonArray.put(jSONObject);
                            this.mListener.onEvent();
                        } else {
                            TTVideoEngineLog.e(TAG, "no listener set");
                        }
                        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.O0OOoŨO0OOoચŨ
                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.showEvent(jSONObject);
                            }
                        });
                    } else {
                        iVideoEventUploader.onUplaod("video_playq", jSONObject);
                        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.O0O0oŦO0O0oࢼŦ
                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.showEvent(jSONObject);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addEventV2(boolean z, final JSONObject jSONObject, String str) {
        synchronized (VideoEventManager.class) {
            try {
                if (jSONObject == null) {
                    return;
                }
                TTVideoEngineLog.d(TAG, "addEventV2  uploadLog = " + z + ", listener:" + this.mListener + ", uploader:" + this.mUploader);
                VideoEventEngineUploader videoEventEngineUploader = this.mEngineUploader;
                if (videoEventEngineUploader != null) {
                    videoEventEngineUploader.onEventV2(str, jSONObject);
                } else {
                    IVideoEventUploader iVideoEventUploader = this.mUploader;
                    if (iVideoEventUploader == null || !z) {
                        if (this.mListener != null) {
                            this.mJsonArrayV2.put(jSONObject);
                            this.mListener.onEventV2(str);
                        } else {
                            TTVideoEngineLog.e(TAG, "no listener set");
                        }
                        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.O00ooťO00ooӂť
                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.showEvent(jSONObject);
                            }
                        });
                    } else {
                        iVideoEventUploader.onUplaod(str, jSONObject);
                        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.O000oŠO000o͗Š
                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.showEvent(jSONObject);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getLoggerVersion() {
        TTVideoEngineLog.e(TAG, "getLoggerVersion: " + this.mLoggerVersion);
        return this.mLoggerVersion;
    }

    public synchronized JSONArray popAllEvents() {
        JSONArray jSONArray;
        jSONArray = this.mJsonArray;
        this.mJsonArray = new JSONArray();
        return jSONArray;
    }

    public JSONArray popAllEventsV2() {
        JSONArray jSONArray = this.mJsonArrayV2;
        synchronized (VideoEventManager.class) {
            this.mJsonArrayV2 = new JSONArray();
        }
        return jSONArray;
    }

    public void setContext(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public synchronized void setEngineUploader(VideoEventEngineUploader videoEventEngineUploader) {
        this.mEngineUploader = videoEventEngineUploader;
    }

    public void setListener(VideoEventListener videoEventListener) {
        this.mListener = videoEventListener;
    }

    public void setLoggerVersion(int i) {
        TTVideoEngineLog.e(TAG, "setLoggerVersion: " + i);
        if (i == 1 || i == 2) {
            this.mLoggerVersion = i;
        }
    }

    public void setUploader(IVideoEventUploader iVideoEventUploader) {
        this.mUploader = iVideoEventUploader;
    }
}
