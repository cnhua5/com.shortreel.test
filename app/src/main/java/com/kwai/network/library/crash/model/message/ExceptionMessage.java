package com.kwai.network.library.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.android.gms.stats.CodePackage;
import com.kwai.network.a.a9;
import com.kwai.network.a.aa;
import com.kwai.network.a.f;
import com.kwai.network.a.ga;
import com.kwai.network.a.nd;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class ExceptionMessage implements a9, Serializable {
    public long p;
    public long q;
    public int r;
    public int s;
    public String a = "Unknown";
    public String b = "Unknown";
    public String c = "Unknown";
    public String d = "Unknown";
    public int e = 0;
    public String f = m11896oOooOoOooO();
    public String g = "Unknown";
    public String h = "Unknown";
    public String i = "Unknown";
    public String j = "Unknown";
    public String k = "Unknown";
    public String l = "Unknown";
    public String m = "Unknown";
    public String n = "Unknown";
    public String o = "";
    public String t = "Unknown";
    public boolean u = false;
    public String v = "Unknown";
    public String w = "";
    public String x = "";
    public String y = "";
    public String z = "";
    public String A = "";
    public String B = "";
    public String C = "";
    public String D = "Unknown";
    public String E = "";
    public int F = 0;

    @Keep
    public ExceptionMessage() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String m11896oOooOoOooO() {
        return mo11895oOooooOooo() + CodePackage.COMMON;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract String mo11895oOooooOooo();

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a = jSONObject.optString("mCrashDetail");
        this.b = jSONObject.optString("mMemoryInfo");
        this.c = jSONObject.optString("mDiskInfo");
        this.d = jSONObject.optString("mProcessName");
        this.f = jSONObject.optString("mCrashType");
        this.g = jSONObject.optString("mThreadName");
        this.h = jSONObject.optString("mIsAppOnForeground");
        this.i = jSONObject.optString("mLogUUID");
        this.j = jSONObject.optString("mVirtualApp");
        this.k = jSONObject.optString("mCustomMsg");
        this.l = jSONObject.optString("mThreadOverflow");
        this.m = jSONObject.optString("mFdOverflow");
        this.n = jSONObject.optString("mTaskId");
        this.o = jSONObject.optString("mErrorMessage");
        this.p = jSONObject.optLong("mCurrentTimeStamp");
        this.q = jSONObject.optLong("mUsageTimeMills");
        this.r = jSONObject.optInt("mPid");
        this.s = jSONObject.optInt("mTid");
        this.t = jSONObject.optString("mVersionCode");
        this.u = jSONObject.optBoolean("mVersionConflict");
        this.v = jSONObject.optString("mAppVersionBeforeLastUpload");
        this.w = jSONObject.optString("mJNIError");
        this.x = jSONObject.optString("mGCInfo");
        this.y = jSONObject.optString("mLockInfo");
        this.z = jSONObject.optString("mMonitorInfo");
        this.A = jSONObject.optString("mSlowLooper");
        this.B = jSONObject.optString("mSlowOperation");
        this.C = jSONObject.optString("mBuildConfigInfo");
        this.D = jSONObject.optString("mAbi");
        this.E = jSONObject.optString("mDumpsys");
        this.F = jSONObject.optInt("mCrashSource");
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, "mCrashDetail", this.a);
        f.b(jSONObject, "mMemoryInfo", this.b);
        f.b(jSONObject, "mDiskInfo", this.c);
        f.b(jSONObject, "mProcessName", this.d);
        f.b(jSONObject, "mCrashType", this.f);
        f.b(jSONObject, "mThreadName", this.g);
        f.b(jSONObject, "mIsAppOnForeground", this.h);
        f.b(jSONObject, "mLogUUID", this.i);
        f.b(jSONObject, "mVirtualApp", this.j);
        f.b(jSONObject, "mCustomMsg", this.k);
        f.b(jSONObject, "mThreadOverflow", this.l);
        f.b(jSONObject, "mFdOverflow", this.m);
        f.b(jSONObject, "mTaskId", this.n);
        f.b(jSONObject, "mErrorMessage", this.o);
        f.a(jSONObject, "mCurrentTimeStamp", this.p);
        f.a(jSONObject, "mUsageTimeMills", this.q);
        f.a(jSONObject, "mPid", this.r);
        f.a(jSONObject, "mTid", this.s);
        f.b(jSONObject, "mVersionCode", this.t);
        f.a(jSONObject, "mVersionConflict", this.u);
        f.b(jSONObject, "mAppVersionBeforeLastUpload", this.v);
        f.b(jSONObject, "mJNIError", this.w);
        f.b(jSONObject, "mGCInfo", this.x);
        f.b(jSONObject, "mLockInfo", this.y);
        f.b(jSONObject, "mMonitorInfo", this.z);
        f.b(jSONObject, "mSlowLooper", this.A);
        f.b(jSONObject, "mSlowOperation", this.B);
        f.b(jSONObject, "mBuildConfigInfo", this.C);
        f.b(jSONObject, "mAbi", this.D);
        f.b(jSONObject, "mDumpsys", this.E);
        f.a(jSONObject, "mCrashSource", this.F);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("异常状态汇总:\n");
            sb.append("UUID: ");
            sb.append(this.i);
            sb.append("\n");
            sb.append("CPU架构: ");
            sb.append(this.D);
            sb.append("\n");
            sb.append("异常进程: ");
            sb.append(this.d);
            sb.append(" (");
            sb.append(this.r);
            sb.append(")");
            sb.append("\n");
            sb.append("异常线程: ");
            sb.append(this.g);
            sb.append(" (");
            sb.append(this.s);
            sb.append(")");
            sb.append("\n");
            sb.append("异常类型: ");
            sb.append(this.f);
            sb.append("\n");
            sb.append("应用多开环境: ");
            sb.append(this.j);
            sb.append("\n");
            sb.append("TaskId: ");
            sb.append(this.n);
            sb.append("\n");
            sb.append("mTid: ");
            sb.append(this.s);
            sb.append("\n");
            sb.append("自定义信息: ");
            sb.append(this.k);
            sb.append("\n");
            sb.append("前后台状态: ");
            sb.append(this.h);
            sb.append("\n");
            sb.append("异常发生时间: ");
            sb.append(ga.a(this.p));
            sb.append("\n");
            sb.append("版本号: ");
            sb.append(this.t);
            sb.append("\n");
            sb.append("升级前版本号: ");
            sb.append(this.v);
            sb.append("\n");
            sb.append("使用时长: ");
            sb.append(aa.a(this.q));
            sb.append("\n");
            sb.append("异常详情: \n");
            sb.append(this instanceof JavaExceptionMessage ? this.a.replace("##", "\n\t").replace("#", "\n") : this.a);
            sb.append("\n");
            sb.append("磁盘详情: \n");
            sb.append(this.c);
            sb.append("\n");
            if (!TextUtils.isEmpty(this.o)) {
                sb.append("异常上报Debug: \n");
                sb.append(this.o);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.C)) {
                sb.append("BuildConfig信息: \n");
                sb.append(this.C);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.w)) {
                sb.append("JNI异常: \n");
                sb.append(this.w);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.x)) {
                sb.append("GC耗时: \n");
                sb.append(this.x);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.y)) {
                sb.append("锁耗时(dvm_lock_sample): \n");
                sb.append(this.y);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.z)) {
                sb.append("锁耗时(monitor): \n");
                sb.append(this.z);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.A)) {
                sb.append("Looper耗时: \n");
                sb.append(this.A);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.B)) {
                sb.append("AMS调度耗时: \n");
                sb.append(this.B);
                sb.append("\n");
            }
            sb.append("内存详情: \n");
            sb.append(this.b);
            sb.append("\n");
        } catch (Throwable th) {
            nd.d(th);
        }
        return sb.substring(0);
    }
}
