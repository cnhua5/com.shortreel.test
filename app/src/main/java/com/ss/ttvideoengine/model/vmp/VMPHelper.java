package com.ss.ttvideoengine.model.vmp;

import android.content.Context;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class VMPHelper {
    private static final String TAG = "VMPHelper";

    public static JSONObject decryptCacheInfo(Context context, JSONObject jSONObject) {
        String str = TAG;
        TTVideoEngineLog.d(str, "video model process do dec.");
        String strDecrypt = new VideoModelProcessor(context).decrypt(jSONObject);
        if (TextUtils.isEmpty(strDecrypt)) {
            TTVideoEngineLog.w(str, "video model process dec fail.");
            return null;
        }
        try {
            return new JSONObject(strDecrypt);
        } catch (JSONException e) {
            TTVideoEngineLog.w(TAG, e.toString());
            return null;
        }
    }

    public static boolean decryptDownloadTaskJson(Context context, JSONObject jSONObject) throws JSONException {
        boolean zIsVidVideoModel = isVidVideoModel(jSONObject);
        boolean zIsDirectVideoModel = zIsVidVideoModel ? false : isDirectVideoModel(jSONObject);
        if (!zIsVidVideoModel && !zIsDirectVideoModel) {
            return true;
        }
        String str = TAG;
        TTVideoEngineLog.d(str, "video model process do dec.");
        try {
        } catch (JSONException e) {
            TTVideoEngineLog.w(TAG, e.toString());
        }
        if (zIsVidVideoModel) {
            String strDecrypt = new VideoModelProcessor(context).decrypt(jSONObject.getJSONObject("video_model"));
            if (TextUtils.isEmpty(strDecrypt)) {
                TTVideoEngineLog.d(str, "video model process dec fail.");
                return false;
            }
            jSONObject.put("video_model", new JSONObject(strDecrypt));
            return true;
        }
        if (zIsDirectVideoModel) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("base_json");
            JSONObject jSONObject3 = new JSONObject(jSONObject2.getString("des"));
            String strDecrypt2 = new VideoModelProcessor(context).decrypt(new JSONObject(jSONObject3.getString("jsonModel")));
            if (TextUtils.isEmpty(strDecrypt2)) {
                TTVideoEngineLog.d(str, "video model process dec fail.");
                return false;
            }
            jSONObject3.put("jsonModel", new JSONObject(strDecrypt2).toString());
            jSONObject2.put("des", jSONObject3.toString());
            return true;
        }
        return false;
    }

    public static String encryptDownloadTaskJson(Context context, String str) {
        if (TTVideoEngine.sEnableCacheModelEncrypt) {
            String str2 = TAG;
            TTVideoEngineLog.d(str2, "video model process do enc.");
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean zIsVidVideoModel = isVidVideoModel(jSONObject);
                boolean zIsDirectVideoModel = zIsVidVideoModel ? false : isDirectVideoModel(jSONObject);
                if (zIsVidVideoModel || zIsDirectVideoModel) {
                    if (zIsVidVideoModel) {
                        String strEncryptVM = encryptVM(context, jSONObject.getJSONObject("video_model"));
                        if (TextUtils.isEmpty(strEncryptVM)) {
                            TTVideoEngineLog.w(str2, "video model process enc fail.");
                            return str;
                        }
                        jSONObject.put("video_model", new JSONObject(strEncryptVM));
                        return jSONObject.toString();
                    }
                    if (zIsDirectVideoModel) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("base_json");
                        JSONObject jSONObject3 = new JSONObject(jSONObject2.getString("des"));
                        String strEncryptVM2 = encryptVM(context, new JSONObject(jSONObject3.getString("jsonModel")));
                        if (TextUtils.isEmpty(strEncryptVM2)) {
                            TTVideoEngineLog.w(str2, "video model process enc fail.");
                            return str;
                        }
                        jSONObject3.put("jsonModel", new JSONObject(strEncryptVM2).toString());
                        jSONObject2.put("des", jSONObject3.toString());
                        return jSONObject.toString();
                    }
                }
            } catch (Throwable th) {
                TTVideoEngineLog.w(TAG, th.toString());
                return str;
            }
        }
        return str;
    }

    public static JSONObject encryptFetchInfo(Context context, int i, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (TTVideoEngine.sEnableCacheModelEncrypt) {
            TTVideoEngineLog.d(TAG, "video model process do enc.");
            try {
                jSONObject2 = new JSONObject(jSONObject.toString());
            } catch (JSONException e) {
                TTVideoEngineLog.w(TAG, e.toString());
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                if (i == 4) {
                    try {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("Result");
                        VideoModel videoModel = new VideoModel();
                        videoModel.extractFields(jSONObject3);
                        if (!TextUtils.isEmpty(videoModel.getSpadea())) {
                            String strEncrypt = new VideoModelProcessor(context).encrypt(jSONObject3);
                            if (TextUtils.isEmpty(strEncrypt)) {
                                TTVideoEngineLog.w(TAG, "video model process enc fail.");
                            } else {
                                try {
                                    jSONObject2.put("Result", new JSONObject(strEncrypt));
                                } catch (JSONException e2) {
                                    TTVideoEngineLog.w(TAG, e2.toString());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        TTVideoEngineLog.w(TAG, th.toString());
                    }
                }
                return jSONObject2;
            }
        }
        return jSONObject;
    }

    private static String encryptVM(Context context, JSONObject jSONObject) throws Throwable {
        VideoModel videoModel = new VideoModel();
        videoModel.initWithJson(jSONObject);
        if (TextUtils.isEmpty(videoModel.getSpadea())) {
            return null;
        }
        String strEncrypt = new VideoModelProcessor(context).encrypt(jSONObject);
        if (!TextUtils.isEmpty(strEncrypt)) {
            return strEncrypt;
        }
        TTVideoEngineLog.w(TAG, "video model process enc fail.");
        return null;
    }

    private static boolean isDirectVideoModel(JSONObject jSONObject) throws JSONException {
        try {
            if (!jSONObject.has("base_json")) {
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("base_json");
            if (jSONObject2.has("des")) {
                return new JSONObject(jSONObject2.getString("des")).has("jsonModel");
            }
            return false;
        } catch (JSONException e) {
            TTVideoEngineLog.w(TAG, e.toString());
            return false;
        }
    }

    private static boolean isVidVideoModel(JSONObject jSONObject) {
        return jSONObject.has("video_model");
    }
}
