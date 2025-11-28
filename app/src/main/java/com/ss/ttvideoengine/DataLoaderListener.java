package com.ss.ttvideoengine;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.DataLoaderCDNLog;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface DataLoaderListener {
    @Nullable
    @Deprecated
    String apiStringForFetchVideoModel(Map<String, String> map, String str, Resolution resolution);

    @Nullable
    @Deprecated
    String authStringForFetchVideoModel(String str, Resolution resolution);

    void dataLoaderError(String str, int i, Error error);

    @Nullable
    String getCheckSumInfo(String str);

    @Nullable
    HashMap<String, String> getCustomHttpHeaders(String str);

    boolean loadLibrary(String str);

    void onLoadProgress(DataLoaderHelper.DataLoaderTaskLoadProgress dataLoaderTaskLoadProgress);

    void onLogInfo(int i, String str, JSONObject jSONObject);

    void onLogInfoToMonitor(int i, String str, JSONObject jSONObject);

    default void onMultiNetworkSwitch(String str, String str2) {
    }

    void onNotify(int i, long j, long j2, String str);

    void onNotifyCDNLog(DataLoaderCDNLog dataLoaderCDNLog);

    void onNotifyCDNLog(JSONObject jSONObject);

    default void onStartComplete() {
    }

    void onTaskProgress(DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo);
}
