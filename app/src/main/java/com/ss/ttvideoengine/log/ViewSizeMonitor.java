package com.ss.ttvideoengine.log;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
class ViewSizeMonitor {
    private int currentHeight;
    private int currentWidth;
    private final ArrayList<String> historyList = new ArrayList<>();
    private int lastValidHeight;
    private int lastValidWidth;

    private void maybeAddToHistory(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SRStrategy.MEDIAINFO_KEY_WIDTH, Integer.valueOf(i));
        map.put(CmcdData.STREAMING_FORMAT_HLS, Integer.valueOf(i2));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        try {
            TTVideoEngineUtils.addToList(this.historyList, new JSONObject(map).toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.currentWidth = 0;
        this.currentHeight = 0;
    }

    public ArrayList<String> getHistory() {
        return new ArrayList<>(this.historyList);
    }

    public void reset() {
        this.currentWidth = 0;
        this.currentHeight = 0;
        this.historyList.clear();
    }

    public void setSize(int i, int i2) {
        if (i > 0) {
            this.currentWidth = i;
            this.lastValidWidth = i;
        }
        if (i2 > 0) {
            this.currentHeight = i2;
            this.lastValidHeight = i2;
        }
        maybeAddToHistory(this.currentWidth, this.currentHeight);
    }

    public void tryAddLastSizeToHistory() {
        if (this.currentWidth > 0 || this.currentHeight > 0) {
            return;
        }
        maybeAddToHistory(this.lastValidWidth, this.lastValidHeight);
    }
}
