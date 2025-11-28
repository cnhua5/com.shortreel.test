package com.ss.ttvideoengine.net;

import android.annotation.SuppressLint;
import com.ss.ttvideoengine.utils.TTHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class ChannelSelect {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile ChannelSelect sInstance;
    private final Map<String, Channel> mChannelMap = new LinkedHashMap();
    private Channel mChannelSelected;

    public static class Channel {
        private final int mApiVersion;
        private final String mHost;

        public Channel(int i, String str) {
            this.mApiVersion = i;
            this.mHost = str;
        }
    }

    private ChannelSelect() {
    }

    public static ChannelSelect getInstance() {
        if (sInstance == null) {
            synchronized (ChannelSelect.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ChannelSelect();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public List<Channel> groupByApiVersionLocked(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (ChannelSelect.class) {
            try {
                for (Map.Entry<String, Channel> entry : this.mChannelMap.entrySet()) {
                    Channel value = entry.getValue();
                    if (value != null && value.mApiVersion == i) {
                        arrayList.add(entry.getValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public String selectNext(int i, String str) {
        synchronized (ChannelSelect.class) {
            try {
                List<Channel> listGroupByApiVersionLocked = groupByApiVersionLocked(i);
                if (listGroupByApiVersionLocked.isEmpty()) {
                    return null;
                }
                int i2 = 0;
                if (this.mChannelSelected == null) {
                    this.mChannelSelected = listGroupByApiVersionLocked.get(0);
                }
                if (str == null) {
                    return this.mChannelSelected.mHost;
                }
                String str2 = listGroupByApiVersionLocked.get(listGroupByApiVersionLocked.size() + (-1)).mHost.equals(str) ? listGroupByApiVersionLocked.get(0).mHost : null;
                if (str2 == null) {
                    while (true) {
                        if (i2 >= listGroupByApiVersionLocked.size() - 1) {
                            break;
                        }
                        if (listGroupByApiVersionLocked.get(i2).mHost.equals(str)) {
                            str2 = listGroupByApiVersionLocked.get(i2 + 1).mHost;
                            break;
                        }
                        i2++;
                    }
                }
                if (str2 == null) {
                    str2 = this.mChannelSelected.mHost;
                }
                return str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setChannelSelected(int i, String str) {
        synchronized (ChannelSelect.class) {
            try {
                if (str == null) {
                    return;
                }
                Channel channel = this.mChannelSelected;
                if (channel == null) {
                    return;
                }
                if (str.equals(channel.mHost)) {
                    return;
                }
                Iterator<Channel> it = groupByApiVersionLocked(i).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Channel next = it.next();
                    if (next.mHost.equals(str)) {
                        this.mChannelSelected = next;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setHostList(int i, JSONArray jSONArray) {
        if (TTHelper.isEmpty(jSONArray)) {
            return;
        }
        synchronized (ChannelSelect.class) {
            try {
                this.mChannelMap.clear();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String strOptString = jSONArray.optString(i2);
                    this.mChannelMap.put(strOptString, new Channel(i, strOptString));
                }
                Channel channel = this.mChannelSelected;
                if (channel != null && this.mChannelMap.get(channel.mHost) == null) {
                    this.mChannelSelected = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
