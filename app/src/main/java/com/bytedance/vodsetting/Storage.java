package com.bytedance.vodsetting;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class Storage {
    public static final int FILE = 2;
    private static final int LoadLocalInit = 0;
    private static final int LoadLocalLoadEnd = 2;
    private static final int LoadLocalLoading = 1;
    public static final int MEMORY = 1;
    private static final String TAG = "Storage";
    private final String mName;
    private final int mType;
    private final ReentrantReadWriteLock mJsonLock = new ReentrantReadWriteLock();
    public JSONObject mSettingJson = null;
    public Context mContext = null;
    private int mLoadLocaling = 0;
    private SharedPreferences mSP = null;

    public Storage(String str, int i) {
        this.mName = str;
        this.mType = i;
    }

    private String _storeJsonKey() {
        return this.mName + "_whole";
    }

    public int getInt(String str, int i) {
        int iOptInt;
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        tryToLoadLocal(this.mContext);
        int length = 0;
        if ((this.mType & 1) > 0) {
            this.mJsonLock.readLock().lock();
            JSONObject jSONObject = this.mSettingJson;
            if (jSONObject == null || jSONObject.isNull(str)) {
                iOptInt = i;
            } else {
                iOptInt = this.mSettingJson.optInt(str);
                length = this.mSettingJson.length();
            }
            this.mJsonLock.readLock().unlock();
        } else {
            iOptInt = i;
        }
        if (length != 0 || (this.mType & 2) <= 0 || iOptInt != i || (sharedPreferences = this.mSP) == null) {
            return iOptInt;
        }
        int i2 = sharedPreferences.getInt(str, i);
        Log.v(TAG, "get int from SP, key = " + str + ", retValue = " + i2);
        return i2;
    }

    public JSONArray getJsonArray(String str) {
        JSONArray jSONArrayOptJSONArray;
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.readLock().lock();
            JSONObject jSONObject = this.mSettingJson;
            jSONArrayOptJSONArray = (jSONObject == null || jSONObject.isNull(str)) ? null : this.mSettingJson.optJSONArray(str);
            this.mJsonLock.readLock().unlock();
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray == null && (this.mType & 2) > 0 && (sharedPreferences = this.mSP) != null) {
            String string = sharedPreferences.getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONArray jSONArray = new JSONArray(string);
                    Log.v(TAG, "get JSONArray from SP, key= " + str + ", retValue = " + jSONArray);
                    return jSONArray;
                } catch (JSONException e) {
                    Log.e(TAG, e.toString());
                    return null;
                }
            }
        }
        return jSONArrayOptJSONArray;
    }

    public JSONObject getJsonObject() {
        tryToLoadLocal(this.mContext);
        this.mJsonLock.readLock().lock();
        JSONObject jSONObject = null;
        try {
            try {
                if (this.mSettingJson != null) {
                    jSONObject = new JSONObject(this.mSettingJson.toString());
                }
            } catch (JSONException e) {
                Log.e(TAG, e.toString());
            }
            return jSONObject;
        } finally {
            this.mJsonLock.readLock().unlock();
        }
    }

    public long getLong(String str, long j) {
        int length;
        long jOptLong;
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.readLock().lock();
            JSONObject jSONObject = this.mSettingJson;
            if (jSONObject == null || jSONObject.isNull(str)) {
                length = 0;
                jOptLong = j;
            } else {
                jOptLong = this.mSettingJson.optLong(str);
                length = this.mSettingJson.length();
            }
            this.mJsonLock.readLock().unlock();
        } else {
            length = 0;
            jOptLong = j;
        }
        if (length != 0 || jOptLong != j || (this.mType & 2) <= 0 || (sharedPreferences = this.mSP) == null) {
            return jOptLong;
        }
        long j2 = sharedPreferences.getLong(str, j);
        Log.v(TAG, "get long from SP, key = " + str + ", retValue = " + j2);
        return j2;
    }

    public String getString(String str, String str2) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        tryToLoadLocal(this.mContext);
        String strOptString = null;
        int length = 0;
        if ((this.mType & 1) > 0) {
            this.mJsonLock.readLock().lock();
            JSONObject jSONObject = this.mSettingJson;
            if (jSONObject != null && !jSONObject.isNull(str)) {
                strOptString = this.mSettingJson.optString(str);
                length = this.mSettingJson.length();
            }
            this.mJsonLock.readLock().unlock();
        }
        if (length != 0 || strOptString != null || (this.mType & 2) <= 0 || (sharedPreferences = this.mSP) == null) {
            return strOptString;
        }
        String string = sharedPreferences.getString(str, str2);
        Log.v(TAG, "get string from SP, key = " + str + ", retValue = " + string);
        return string;
    }

    public void putInt(String str, int i) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.writeLock().lock();
            try {
                try {
                    JSONObject jSONObject = this.mSettingJson;
                    if (jSONObject != null) {
                        jSONObject.put(str, i);
                    }
                } catch (JSONException e) {
                    Log.e(TAG, e.toString());
                }
            } finally {
                this.mJsonLock.writeLock().unlock();
            }
        }
        if ((this.mType & 2) <= 0 || (sharedPreferences = this.mSP) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public void putJsonObject(String str, JSONObject jSONObject) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.writeLock().lock();
            try {
                try {
                    JSONObject jSONObject2 = this.mSettingJson;
                    if (jSONObject2 != null) {
                        jSONObject2.put(str, jSONObject);
                    }
                } catch (JSONException e) {
                    Log.e(TAG, e.toString());
                }
            } finally {
                this.mJsonLock.writeLock().unlock();
            }
        }
        if ((this.mType & 2) <= 0 || (sharedPreferences = this.mSP) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, jSONObject.toString());
        editorEdit.apply();
    }

    public void putLong(String str, long j) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.writeLock().lock();
            try {
                try {
                    JSONObject jSONObject = this.mSettingJson;
                    if (jSONObject != null) {
                        jSONObject.put(str, j);
                    }
                } catch (JSONException e) {
                    Log.e(TAG, e.toString());
                }
            } finally {
                this.mJsonLock.writeLock().unlock();
            }
        }
        if ((this.mType & 2) <= 0 || (sharedPreferences = this.mSP) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public void putString(String str, String str2) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.writeLock().lock();
            try {
                try {
                    JSONObject jSONObject = this.mSettingJson;
                    if (jSONObject != null) {
                        jSONObject.put(str, str2);
                    }
                } catch (JSONException e) {
                    Log.e(TAG, e.toString());
                }
            } finally {
                this.mJsonLock.writeLock().unlock();
            }
        }
        if ((this.mType & 2) <= 0 || (sharedPreferences = this.mSP) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public void removeAllCache() {
        SharedPreferences sharedPreferences;
        this.mJsonLock.writeLock().lock();
        if (this.mSettingJson != null) {
            this.mSettingJson = new JSONObject();
        }
        if ((this.mType & 2) > 0 && (sharedPreferences = this.mSP) != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
        }
        this.mJsonLock.writeLock().unlock();
    }

    public void storeJsonObject(JSONObject jSONObject, boolean z) {
        SharedPreferences sharedPreferences;
        if (jSONObject == null) {
            return;
        }
        tryToLoadLocal(this.mContext);
        this.mJsonLock.writeLock().lock();
        try {
            try {
                if (this.mSettingJson == null || !z) {
                    this.mSettingJson = jSONObject;
                } else {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.mSettingJson.putOpt(next, jSONObject.opt(next));
                        Log.v(TAG, "update json, key = " + next + ", value = " + jSONObject.opt(next));
                    }
                }
                if ((this.mType & 2) > 0 && (sharedPreferences = this.mSP) != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(_storeJsonKey(), this.mSettingJson.toString());
                    editorEdit.apply();
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Log.e(TAG, e.toString());
            }
            this.mJsonLock.writeLock().unlock();
        } catch (Throwable th) {
            this.mJsonLock.writeLock().unlock();
            throw th;
        }
    }

    public synchronized boolean tryToLoadLocal(Context context) {
        if (this.mLoadLocaling == 2) {
            return true;
        }
        this.mContext = context;
        if (context == null) {
            Log.e(TAG, "try to load local. Context is null");
            return false;
        }
        this.mLoadLocaling = 1;
        Log.v(TAG, "loading local settings, name = " + this.mName);
        if ((this.mType & 2) > 0) {
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("com.bd.vod.ST.settings." + this.mName, 0);
            this.mSP = sharedPreferences;
            if ((this.mType & 1) <= 0 || sharedPreferences == null) {
                this.mJsonLock.writeLock().lock();
                if (this.mSettingJson == null) {
                    this.mSettingJson = new JSONObject();
                }
                this.mJsonLock.writeLock().unlock();
            } else {
                String string = sharedPreferences.getString(_storeJsonKey(), "");
                if (!TextUtils.isEmpty(string)) {
                    this.mJsonLock.writeLock().lock();
                    try {
                        this.mSettingJson = new JSONObject(string);
                        this.mJsonLock.writeLock().unlock();
                    } catch (JSONException e) {
                        Log.e(TAG, e.toString());
                        this.mLoadLocaling = 0;
                        return false;
                    } finally {
                        this.mJsonLock.writeLock().unlock();
                    }
                }
            }
        } else {
            this.mJsonLock.writeLock().lock();
            if (this.mSettingJson == null) {
                this.mSettingJson = new JSONObject();
            }
        }
        this.mLoadLocaling = 2;
        Log.v(TAG, "load local settings, name = " + this.mName);
        return true;
    }

    public JSONObject getJsonObject(String str) {
        JSONObject jSONObjectOptJSONObject;
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tryToLoadLocal(this.mContext);
        if ((this.mType & 1) > 0) {
            this.mJsonLock.readLock().lock();
            JSONObject jSONObject = this.mSettingJson;
            jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(str) : null;
            this.mJsonLock.readLock().unlock();
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject == null) {
            try {
                if ((this.mType & 2) > 0 && (sharedPreferences = this.mSP) != null) {
                    String string = sharedPreferences.getString(str, "");
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject2 = new JSONObject(string);
                        Log.v(TAG, "get jsonObject from SP, key = " + str + ", retValue = " + jSONObject2);
                        return jSONObject2;
                    }
                }
            } catch (JSONException e) {
                Log.e(TAG, e.toString());
                return null;
            }
        }
        return jSONObjectOptJSONObject;
    }
}
