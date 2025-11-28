package com.bytedance.vodsetting;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.vodsetting.Module;
import com.thinkup.expressad.om.o.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SettingsManager {
    private static final String LOCAL_CACHE_EXPIRE = "local_cache_expire";
    private static final String TAG = "Manager";

    @SuppressLint({"StaticFieldLeak"})
    private static SettingsManager instance;
    private boolean mAppBackGround;
    private final HashMap<String, Storage> mStorages;
    private final ReentrantReadWriteLock mListenerLock = new ReentrantReadWriteLock();
    private final ArrayList<SettingsListener> mListeners = new ArrayList<>();
    private Context mContext = null;
    private Fetcher mFetcher = null;
    private boolean mUseCache = true;
    private long mExpire = 0;
    private int mFetchInterval = 600;
    private long mVersion = 0;
    private int mMaxFetchTimes = 100;
    private Timer mSchedule = null;
    private TimerTask mTask = null;
    private final long mLocalCacheExpire = 0;
    private final ModuleItem[] cModuleItems = {ModuleItem.VOD, ModuleItem.MDL, ModuleItem.UPLOAD, ModuleItem.BIZ_PORTRAIT};

    public enum ModuleItem {
        VOD(1, "vod"),
        MDL(2, Module.MDL),
        UPLOAD(4, Module.UPLOAD),
        BIZ_PORTRAIT(16, Module.BIZ_PORTRAIT);

        int intValue;
        String stringValue;

        ModuleItem(int i, String str) {
            this.intValue = i;
            this.stringValue = str;
        }
    }

    public class MyFetcherListener implements FetcherListener {
        private final WeakReference<SettingsManager> mManager;

        public MyFetcherListener(SettingsManager settingsManager) {
            this.mManager = new WeakReference<>(settingsManager);
        }

        @Override // com.bytedance.vodsetting.FetcherListener
        public void onResult(int i, String str, JSONObject jSONObject) {
            onResult(i, str, jSONObject, null, null);
        }

        @Override // com.bytedance.vodsetting.FetcherListener
        public void onResult(int i, String str, JSONObject jSONObject, String str2, String str3) {
            SettingsManager settingsManager = this.mManager.get();
            if (settingsManager == null) {
                return;
            }
            Log.v(SettingsManager.TAG, "refresh settings: code " + i + ", message = " + str);
            if (i != 0) {
                Log.e(SettingsManager.TAG, "refresh data fail. code = " + i);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Module.GeneralSettings);
            if (jSONObjectOptJSONObject != null) {
                long jOptLong = jSONObjectOptJSONObject.optLong(Module.CommonKey.ConfigVersion);
                settingsManager.mFetcher.setConfigVersion(jOptLong);
                Storage storage = (Storage) SettingsManager.this.mStorages.get("common");
                storage.putLong(Module.CommonKey.ConfigVersion, jOptLong);
                int iOptInt = jSONObjectOptJSONObject.optInt(Module.CommonKey.MaxFetchTimes, -1);
                if (iOptInt > 0) {
                    storage.putInt(Module.CommonKey.MaxFetchTimes, iOptInt);
                    settingsManager.mFetcher.setMaxFetchTimes(iOptInt);
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt(Module.CommonKey.FetchInterval);
                if (iOptInt2 > 0 && iOptInt2 != storage.getInt(Module.CommonKey.FetchInterval, -1)) {
                    storage.putInt(Module.CommonKey.FetchInterval, iOptInt2);
                    settingsManager.mFetcher.setFetchInterval(iOptInt2);
                    SettingsManager.this._smartScheduleEvent(iOptInt2);
                }
                long jOptLong2 = jSONObjectOptJSONObject.optLong("local_cache_expire");
                if (jOptLong2 > 0) {
                    storage.putLong("local_cache_expire", System.currentTimeMillis() + (jOptLong2 * 1000));
                }
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean(Module.CommonKey.UseLocalCache);
                storage.putInt(Module.CommonKey.UseLocalCache, zOptBoolean ? 1 : 0);
                if (!zOptBoolean) {
                    for (int i2 = 0; i2 < SettingsManager.this.cModuleItems.length; i2++) {
                        ((Storage) SettingsManager.this.mStorages.get(SettingsManager.this.cModuleItems[i2].stringValue)).removeAllCache();
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(Module.CustomSettings);
            if (jSONObjectOptJSONObject2 != null) {
                if (str2 != null && !str2.equals("all")) {
                    SettingsManager.this._storeSettingsInfo(str2, str3, jSONObjectOptJSONObject2.optJSONObject(str2));
                    return;
                }
                for (int i3 = 0; i3 < SettingsManager.this.cModuleItems.length; i3++) {
                    SettingsManager settingsManager2 = SettingsManager.this;
                    settingsManager2._storeSettingsInfo(settingsManager2.cModuleItems[i3].stringValue, str3, jSONObjectOptJSONObject2.optJSONObject(SettingsManager.this.cModuleItems[i3].stringValue));
                }
            }
        }
    }

    private SettingsManager() {
        HashMap<String, Storage> map = new HashMap<>();
        this.mStorages = map;
        map.put("common", new Storage("common", 2));
        int i = 0;
        while (true) {
            ModuleItem[] moduleItemArr = this.cModuleItems;
            if (i >= moduleItemArr.length) {
                return;
            }
            HashMap<String, Storage> map2 = this.mStorages;
            String str = moduleItemArr[i].stringValue;
            map2.put(str, new Storage(str, 3));
            i++;
        }
    }

    private synchronized void _cancelScheduleEvent() {
        if (this.mTask != null) {
            Log.v(TAG, "cancel schedule");
            this.mTask.cancel();
            this.mTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _loadLocalData(String str) {
        Storage storage = this.mStorages.get(str);
        if (storage.tryToLoadLocal(this.mContext.getApplicationContext())) {
            if (this.mUseCache) {
                _notifyListener(str, 1000);
            } else {
                storage.removeAllCache();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void _loadLocalSettings(String str, boolean z) {
        try {
            if (this.mExpire < 1) {
                Storage storage = this.mStorages.get("common");
                storage.tryToLoadLocal(this.mContext.getApplicationContext());
                int i = 0;
                try {
                    this.mFetchInterval = storage.getInt(Module.CommonKey.FetchInterval, 0);
                    this.mVersion = storage.getLong(Module.CommonKey.ConfigVersion, 0L);
                    this.mExpire = storage.getLong("local_cache_expire", 0L);
                    boolean z2 = true;
                    if (storage.getInt(Module.CommonKey.UseLocalCache, 1) <= 0) {
                        z2 = false;
                    }
                    this.mUseCache = z2;
                    this.mMaxFetchTimes = storage.getInt(Module.CommonKey.MaxFetchTimes, this.mMaxFetchTimes);
                } catch (Throwable th) {
                    Log.e(TAG, th.toString());
                }
                while (true) {
                    ModuleItem[] moduleItemArr = this.cModuleItems;
                    if (i >= moduleItemArr.length) {
                        break;
                    }
                    _loadLocalData(moduleItemArr[i].stringValue);
                    i++;
                }
            }
            Fetcher fetcher = this.mFetcher;
            if (fetcher != null) {
                fetcher.setFetchInterval(this.mFetchInterval);
                this.mFetcher.setMaxFetchTimes(this.mMaxFetchTimes);
                this.mFetcher.setConfigVersion(this.mVersion);
            }
            if (z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Log.v(TAG, "use cache: " + this.mUseCache + ", expire = " + this.mExpire + ", curTimeMs = " + jCurrentTimeMillis);
                if (!this.mUseCache || this.mExpire <= jCurrentTimeMillis) {
                    refresh(str);
                }
            }
            _smartScheduleEvent(this.mFetchInterval);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void _notifyListener(String str, int i) {
        this.mListenerLock.readLock().lock();
        Iterator<SettingsListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onNotify(str, i);
        }
        this.mListenerLock.readLock().unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void _smartScheduleEvent(long j) {
        try {
            Log.v(TAG, "smart schedule mAppBackGround:" + this.mAppBackGround + ", interval:" + j);
            if (this.mAppBackGround) {
                _cancelScheduleEvent();
            } else {
                _startScheduleEvent(j);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void _startScheduleEvent(long j) {
        try {
            TimerTask timerTask = this.mTask;
            if (timerTask != null) {
                timerTask.cancel();
            }
            this.mTask = new TimerTask() { // from class: com.bytedance.vodsetting.SettingsManager.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    SettingsManager.this.refresh("all");
                }
            };
            Timer timer = this.mSchedule;
            if (timer != null) {
                timer.purge();
            } else {
                this.mSchedule = new Timer(true);
            }
            if (j * 1000 < 1000) {
                j = m.om0m;
            }
            Log.v(TAG, "start schedule");
            try {
                long j2 = j * 1000;
                this.mSchedule.schedule(this.mTask, j2, j2);
            } catch (Throwable th) {
                Log.e(TAG, "reset schedule fail. " + th.toString());
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _storeSettingsInfo(String str, String str2, JSONObject jSONObject) {
        if (jSONObject != null) {
            Storage storage = this.mStorages.get(str);
            JSONObject jsonObject = storage.getJsonObject();
            if (jsonObject == null || !jsonObject.toString().equals(jSONObject.toString())) {
                storage.storeJsonObject(jSONObject, str2 != null);
                _notifyListener(str, 1000);
            }
        }
    }

    public static synchronized SettingsManager shareSettings() {
        try {
            if (instance == null) {
                instance = new SettingsManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void addListener(SettingsListener settingsListener) {
        if (settingsListener == null) {
            return;
        }
        this.mListenerLock.writeLock().lock();
        this.mListeners.add(settingsListener);
        this.mListenerLock.writeLock().unlock();
    }

    public int getCommonInt(String str, int i) {
        return getInt("common", str, i);
    }

    public long getCommonLong(String str, long j) {
        return getLong("common", str, j);
    }

    public String getCommonString(String str, String str2) {
        return getString("common", str, str2);
    }

    public int getInt(String str, String str2, int i) {
        return this.mStorages.get(str).getInt(str2, i);
    }

    public JSONArray getJsonArray(String str, String str2) {
        return this.mStorages.get(str).getJsonArray(str2);
    }

    public JSONObject getJsonObject(String str, String str2) {
        return this.mStorages.get(str).getJsonObject(str2);
    }

    public long getLong(String str, String str2, long j) {
        return this.mStorages.get(str).getLong(str2, j);
    }

    public int getMDLInt(String str, int i) {
        return getInt(Module.MDL, str, i);
    }

    public JSONArray getMDLJsonArray(String str) {
        return getJsonArray(Module.MDL, str);
    }

    public JSONObject getMDLJsonObject(String str) {
        return getJsonObject(Module.MDL, str);
    }

    public long getMDLLong(String str, long j) {
        return getLong(Module.MDL, str, j);
    }

    public String getMDLString(String str, String str2) {
        return getString(Module.MDL, str, str2);
    }

    public String getString(String str, String str2, String str3) {
        return this.mStorages.get(str).getString(str2, str3);
    }

    public int getUploadInt(String str, int i) {
        return getInt(Module.UPLOAD, str, i);
    }

    public JSONArray getUploadJsonArray(String str) {
        return getJsonArray(Module.UPLOAD, str);
    }

    public JSONObject getUploadJsonObject(String str) {
        return getJsonObject(Module.UPLOAD, str);
    }

    public long getUploadLong(String str, long j) {
        return getLong(Module.UPLOAD, str, j);
    }

    public String getUploadString(String str, String str2) {
        return getString(Module.UPLOAD, str, str2);
    }

    public int getVodInt(String str, int i) {
        return getInt("vod", str, i);
    }

    public JSONArray getVodJsonArray(String str) {
        return getJsonArray("vod", str);
    }

    public JSONObject getVodJsonObject(String str) {
        return getJsonObject("vod", str);
    }

    public long getVodLong(String str, long j) {
        return getLong("vod", str, j);
    }

    public String getVodString(String str, String str2) {
        return getString("vod", str, str2);
    }

    public synchronized boolean isAppBackGround() {
        return this.mAppBackGround;
    }

    public void loadLocal(final int i) {
        new Thread(new Runnable() { // from class: com.bytedance.vodsetting.SettingsManager.1
            @Override // java.lang.Runnable
            public void run() {
                if ((i & 8) > 0) {
                    SettingsManager.this._loadLocalData("common");
                }
                for (int i2 = 0; i2 < SettingsManager.this.cModuleItems.length; i2++) {
                    if ((i & SettingsManager.this.cModuleItems[i2].intValue) > 0) {
                        SettingsManager settingsManager = SettingsManager.this;
                        settingsManager._loadLocalData(settingsManager.cModuleItems[i2].stringValue);
                    }
                }
            }
        }).start();
    }

    public void loadLocalAndRefresh(final String str, boolean z) {
        if (z) {
            new Thread(new Runnable() { // from class: com.bytedance.vodsetting.SettingsManager.2
                @Override // java.lang.Runnable
                public void run() {
                    SettingsManager.this._loadLocalSettings(str, true);
                }
            }).start();
        } else {
            _loadLocalSettings(str, true);
        }
    }

    public void putCommonInt(String str, int i) {
        this.mStorages.get("common").putInt(str, i);
    }

    public void putCommonLong(String str, long j) {
        this.mStorages.get("common").putLong(str, j);
    }

    public void putCommonString(String str, String str2) {
        this.mStorages.get("common").putString(str, str2);
    }

    public void refresh() {
        Fetcher fetcher = this.mFetcher;
        if (fetcher != null) {
            fetcher.fetch("all", null, true);
        }
    }

    public void refreshIfNeed(String str) {
        Fetcher fetcher = this.mFetcher;
        if (fetcher != null) {
            fetcher.fetch(str, null, false);
        }
    }

    public void removeListener(SettingsListener settingsListener) {
        if (settingsListener == null) {
            return;
        }
        this.mListenerLock.writeLock().lock();
        this.mListeners.remove(settingsListener);
        this.mListenerLock.writeLock().unlock();
    }

    public synchronized void setAppBackground(boolean z) {
        if (this.mAppBackGround != z) {
            Log.v(TAG, "setAppBackground:" + z);
            this.mAppBackGround = z;
            _smartScheduleEvent((long) this.mFetchInterval);
        }
    }

    public SettingsManager setContext(Context context) {
        if (this.mContext == null) {
            this.mContext = context;
            Iterator<Storage> it = this.mStorages.values().iterator();
            while (it.hasNext()) {
                it.next().mContext = context;
            }
            this.mFetcher = new Fetcher(context.getApplicationContext(), new MyFetcherListener(this));
        }
        return this;
    }

    public SettingsManager setDebug(boolean z) {
        this.mFetcher.setDebug(z);
        Log.setDebugSwitch(z);
        return this;
    }

    public SettingsManager setFetchInterval(int i) {
        this.mFetcher.setFetchInterval(i);
        return this;
    }

    public SettingsManager setMaxFetchTimes(int i) {
        this.mMaxFetchTimes = i;
        return this;
    }

    public SettingsManager setMaxRetryTimes(int i) {
        this.mFetcher.setMaxRetryTimes(i);
        return this;
    }

    public SettingsManager setNet(NetInterface netInterface) {
        this.mFetcher.setNet(netInterface);
        return this;
    }

    public JSONObject getJsonObject(String str) {
        return this.mStorages.get(str).getJsonObject();
    }

    public void refresh(String str) {
        Fetcher fetcher = this.mFetcher;
        if (fetcher != null) {
            fetcher.fetch(str, null, true);
        }
    }

    public void refresh(String str, String str2) {
        Fetcher fetcher = this.mFetcher;
        if (fetcher != null) {
            fetcher.fetch(str, str2, true);
        }
    }
}
