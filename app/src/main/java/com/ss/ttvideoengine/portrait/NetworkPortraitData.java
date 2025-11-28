package com.ss.ttvideoengine.portrait;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTNetWorkListener;
import com.ss.ttvideoengine.info.networkRTTLevelListener;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes7.dex */
public class NetworkPortraitData {
    private static final int MIN_NETWORK_DATA_MS = 120000;
    private static final String NET_PORTRAIT_DATA = "net-portrait-data";
    private static final String TAG = "NetworkPortraitData";
    private List<Integer> mCatowerRttList;
    private List<Integer> mCatowerRttMsList;
    private Map<Long, Float> mMdlSpeedList;
    private volatile int mNetLevelMaxCount;
    private volatile int mNetMinDataSize;
    private volatile int mNetTimerTaskIntervalMs;
    private networkRTTLevelListener mRTTLevelListener;
    private List<String> mSignalStrengthList;
    private Timer mTimer;
    private TimerTask mTimerTask;

    public class MyTimerTask extends TimerTask {
        private MyTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int networkRTTLevel = NetworkPortraitData.this.getNetworkRTTLevel();
            int networkRTTMS = NetworkPortraitData.this.getNetworkRTTMS();
            String signalStrength = TTNetWorkListener.getInstance().getSignalStrength();
            synchronized (this) {
                try {
                    if (NetworkPortraitData.this.mCatowerRttList.size() >= NetworkPortraitData.this.mNetLevelMaxCount) {
                        NetworkPortraitData.this.mCatowerRttList.remove(0);
                        NetworkPortraitData.this.mCatowerRttMsList.remove(0);
                        NetworkPortraitData.this.mSignalStrengthList.remove(0);
                    }
                    NetworkPortraitData.this.mCatowerRttList.add(Integer.valueOf(networkRTTLevel));
                    NetworkPortraitData.this.mCatowerRttMsList.add(Integer.valueOf(networkRTTMS));
                    NetworkPortraitData.this.mSignalStrengthList.add(signalStrength);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ MyTimerTask(NetworkPortraitData networkPortraitData, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public NetworkPortraitData() {
        List list = Collections.EMPTY_LIST;
        this.mCatowerRttList = list;
        this.mCatowerRttMsList = list;
        this.mSignalStrengthList = list;
        this.mMdlSpeedList = Collections.EMPTY_MAP;
        this.mNetLevelMaxCount = 100;
        this.mNetTimerTaskIntervalMs = 0;
        this.mNetMinDataSize = 120000;
    }

    private <T> List<T> getSubListToMeetMinSize(List<T> list, int i) {
        if (this.mNetTimerTaskIntervalMs == 0) {
            return new ArrayList();
        }
        int i2 = (this.mNetMinDataSize / this.mNetTimerTaskIntervalMs) - i;
        return i2 <= 0 ? new ArrayList() : i2 > list.size() ? new ArrayList(list) : list.subList(list.size() - i2, list.size());
    }

    @Nullable
    public List<Float> getMdlSeepList() {
        Map<Long, Float> map = this.mMdlSpeedList;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new ArrayList(this.mMdlSpeedList.values());
    }

    @NonNull
    public List<Float> getNetSpeedHistoryData(int i) {
        try {
            return getSubListToMeetMinSize(new ArrayList(this.mMdlSpeedList.values()), i);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public int getNetworkRTTLevel() {
        networkRTTLevelListener networkrttlevellistener = this.mRTTLevelListener;
        if (networkrttlevellistener != null) {
            return networkrttlevellistener.onNetworkLog();
        }
        return -1;
    }

    public int getNetworkRTTMS() {
        networkRTTLevelListener networkrttlevellistener = this.mRTTLevelListener;
        if (networkrttlevellistener != null) {
            return networkrttlevellistener.getNetworkRTTMs();
        }
        return -1;
    }

    @NonNull
    public List<Integer> getRttHistoryData(int i) {
        return getSubListToMeetMinSize(this.mCatowerRttList, i);
    }

    @Nullable
    public List<Integer> getRttList() {
        return this.mCatowerRttList;
    }

    @NonNull
    public List<Integer> getRttMsHistoryData(int i) {
        return getSubListToMeetMinSize(this.mCatowerRttMsList, i);
    }

    @Nullable
    public List<String> getSignalStrengthList() {
        return this.mSignalStrengthList;
    }

    public synchronized void schedule(@NonNull TimerTask timerTask, int i) {
        try {
            if (this.mTimer == null) {
                this.mTimer = new Timer(NET_PORTRAIT_DATA);
            }
            Timer timer = this.mTimer;
            if (i <= 0) {
                i = this.mNetTimerTaskIntervalMs;
            }
            timer.schedule(timerTask, 1000L, i);
            if (this.mTimerTask == null) {
                MyTimerTask myTimerTask = new MyTimerTask();
                this.mTimerTask = myTimerTask;
                this.mTimer.schedule(myTimerTask, 1000L, this.mNetTimerTaskIntervalMs);
            }
            TTVideoEngineLog.d(TAG, "network timer task scheduled, interval " + this.mNetTimerTaskIntervalMs);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setMaxCount(int i) {
        if (i < 0) {
            return;
        }
        if (i < 10) {
            i = 10;
        }
        this.mNetLevelMaxCount = i;
    }

    public void setMinDataSize(int i) {
        this.mNetMinDataSize = i;
    }

    public void setNetSpeed(float f) {
        try {
            Map<Long, Float> map = this.mMdlSpeedList;
            if (map != Collections.EMPTY_MAP) {
                if (map.size() > this.mNetLevelMaxCount) {
                    this.mMdlSpeedList.remove(this.mMdlSpeedList.keySet().iterator().next());
                }
                this.mMdlSpeedList.put(Long.valueOf(System.currentTimeMillis()), Float.valueOf(f));
            }
        } catch (Exception e) {
            TTVideoEngineLog.e(TAG, e.getMessage());
        }
    }

    public void setNetworkRTTLevelListener(networkRTTLevelListener networkrttlevellistener) {
        this.mRTTLevelListener = networkrttlevellistener;
    }

    public void setSampleInterval(int i) {
        if (i < 0) {
            return;
        }
        if (i < 500) {
            i = 500;
        }
        this.mNetTimerTaskIntervalMs = i;
    }

    public synchronized void start() {
        if (this.mNetTimerTaskIntervalMs <= 0) {
            TTVideoEngineLog.e(TAG, "invalid parameter");
            return;
        }
        List<Integer> list = this.mCatowerRttList;
        List<Integer> list2 = Collections.EMPTY_LIST;
        if (list == list2) {
            this.mCatowerRttList = new ArrayList();
        }
        if (this.mCatowerRttMsList == list2) {
            this.mCatowerRttMsList = new ArrayList();
        }
        if (this.mSignalStrengthList == list2) {
            this.mSignalStrengthList = new ArrayList();
        }
        if (this.mMdlSpeedList == Collections.EMPTY_MAP) {
            this.mMdlSpeedList = new LinkedHashMap();
        }
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        if (this.mTimer == null) {
            this.mTimer = new Timer(NET_PORTRAIT_DATA);
        }
        MyTimerTask myTimerTask = new MyTimerTask();
        this.mTimerTask = myTimerTask;
        this.mTimer.schedule(myTimerTask, 500L, this.mNetTimerTaskIntervalMs);
        TTVideoEngineLog.d(TAG, "network timer task scheduled, interval " + this.mNetTimerTaskIntervalMs);
    }

    public synchronized void stop() {
        try {
            Timer timer = this.mTimer;
            if (timer != null) {
                timer.cancel();
                this.mTimer = null;
            }
            TimerTask timerTask = this.mTimerTask;
            if (timerTask != null) {
                timerTask.cancel();
                this.mTimerTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
