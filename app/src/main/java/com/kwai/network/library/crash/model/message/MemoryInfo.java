package com.kwai.network.library.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.kwai.network.a.nd;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class MemoryInfo implements a9, Serializable {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public List<String> j = new ArrayList();
    public List<ThreadInfo> k = new ArrayList();
    public List<ThreadInfo> l = new ArrayList();
    public List<ThreadInfo> m = new ArrayList();

    @Keep
    public MemoryInfo() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a = jSONObject.optInt("mTotalMB");
        this.b = jSONObject.optInt("mAvailableMB");
        this.c = jSONObject.optInt("mJavaHeapLimitMB");
        this.d = jSONObject.optInt("mJavaHeapMB");
        this.e = jSONObject.optInt("mVssMB");
        this.f = jSONObject.optInt("mRssMB");
        this.g = jSONObject.optInt("mPssMB");
        this.h = jSONObject.optInt("mThreadsCount");
        this.i = jSONObject.optInt("mFdCount");
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mFds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        this.j.add(strOptString);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("mJavaThreads");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        ThreadInfo threadInfo = new ThreadInfo();
                        threadInfo.parseJson(jSONObjectOptJSONObject);
                        this.k.add(threadInfo);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("mNativeThreads");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(i3);
                    if (jSONObjectOptJSONObject2 != null) {
                        ThreadInfo threadInfo2 = new ThreadInfo();
                        threadInfo2.parseJson(jSONObjectOptJSONObject2);
                        this.l.add(threadInfo2);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("mAllThreads");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                return;
            }
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray4.optJSONObject(i4);
                if (jSONObjectOptJSONObject3 != null) {
                    ThreadInfo threadInfo3 = new ThreadInfo();
                    threadInfo3.parseJson(jSONObjectOptJSONObject3);
                    this.m.add(threadInfo3);
                }
            }
        } catch (Exception e) {
            nd.d(e);
        }
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "mTotalMB", this.a);
        f.a(jSONObject, "mAvailableMB", this.b);
        f.a(jSONObject, "mJavaHeapLimitMB", this.c);
        f.a(jSONObject, "mJavaHeapMB", this.d);
        f.a(jSONObject, "mVssMB", this.e);
        f.a(jSONObject, "mRssMB", this.f);
        f.a(jSONObject, "mPssMB", this.g);
        f.a(jSONObject, "mThreadsCount", this.h);
        f.a(jSONObject, "mFdCount", this.i);
        f.a(jSONObject, "mFds", (List<?>) this.j);
        f.a(jSONObject, "mJavaThreads", (List<?>) this.k);
        f.a(jSONObject, "mNativeThreads", (List<?>) this.l);
        f.a(jSONObject, "mAllThreads", (List<?>) this.m);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\t总RAM容量: ");
        sb.append(this.a);
        sb.append(" (MB)\n");
        sb.append("\t剩余RAM容量: ");
        sb.append(this.b);
        sb.append(" (MB)\n");
        sb.append("\t本进程Java堆上限: ");
        sb.append(this.c);
        sb.append(" (MB)\n");
        sb.append("\t本进程Java堆已使用: ");
        sb.append(this.d);
        sb.append(" (MB)\n");
        sb.append("\t虚拟地址空间已使用Vss: ");
        sb.append(this.e);
        sb.append(" (MB)\n");
        sb.append("\t实际空间使用量(包含共享库) Rss: ");
        sb.append(this.f);
        sb.append(" (MB)\n");
        sb.append("\t实际空间使用量(共享库已经均摊)(高内存杀进程的依据）Pss: ");
        sb.append(this.g);
        sb.append(" (MB)\n");
        sb.append("\t打开文件描述符数: ");
        sb.append(this.i);
        sb.append("\n");
        if (this.j.size() > 0) {
            sb.append("\t文件描述符详情: \n");
            for (String str : this.j) {
                sb.append("\t");
                sb.append(str);
                sb.append("\n");
            }
        }
        sb.append("\t正在运行线程数: ");
        sb.append(this.h);
        sb.append("\tJava: ");
        sb.append(this.k.size());
        sb.append("\tNative: ");
        sb.append(this.h - this.k.size());
        sb.append("\n\n");
        if (this.m.size() > 0) {
            sb.append("\t全部线程名: \n");
            for (ThreadInfo threadInfo : this.m) {
                sb.append("\t");
                sb.append(threadInfo.a);
                sb.append("\n");
            }
        }
        if (this.k.size() > 0) {
            sb.append("Java线程堆栈: \n");
            for (ThreadInfo threadInfo2 : this.k) {
                sb.append(threadInfo2.a);
                sb.append("\n");
                sb.append(threadInfo2.b.replace("#", "\n"));
                sb.append("\n");
            }
        }
        if (this.l.size() > 0) {
            sb.append("\tNative线程堆栈: \n");
            for (ThreadInfo threadInfo3 : this.l) {
                sb.append("\t");
                sb.append(threadInfo3.a);
                sb.append("\t(tid=");
                sb.append(threadInfo3.c);
                sb.append(", index=");
                sb.append(threadInfo3.d);
                sb.append("):\n");
                sb.append(threadInfo3.b);
            }
        }
        return sb.substring(0);
    }

    public MemoryInfo(String str) {
        try {
            if (TextUtils.isEmpty(str) || "Unknown".equals(str)) {
                return;
            }
            parseJson(new JSONObject(str));
        } catch (JSONException e) {
            nd.d(e);
        }
    }
}
