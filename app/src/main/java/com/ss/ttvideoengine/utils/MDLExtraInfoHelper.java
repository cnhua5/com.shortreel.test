package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.model.VideoInfo;

/* loaded from: classes7.dex */
public class MDLExtraInfoHelper {
    public static void addPCDNFlag(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem, DataLoaderHelper.DataLoaderTaskItem.TrackItem trackItem) {
        int cdnType;
        PreloaderURLItem preloaderURLItem = dataLoaderTaskItem.mURLItem;
        if (preloaderURLItem != null) {
            cdnType = preloaderURLItem.getCdnType();
        } else {
            PreloaderVidItem preloaderVidItem = dataLoaderTaskItem.mVidItem;
            if (preloaderVidItem != null) {
                cdnType = preloaderVidItem.getCdnType();
            } else {
                PreloaderVideoModelItem preloaderVideoModelItem = dataLoaderTaskItem.mVideoModelItem;
                cdnType = preloaderVideoModelItem != null ? preloaderVideoModelItem.getCdnType() : 0;
            }
        }
        trackItem.mExternalInfo = addPCDNFlag(cdnType, trackItem.mExternalInfo);
    }

    public static void addTags(DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem, DataLoaderHelper.DataLoaderTaskItem.TrackItem trackItem) {
        if (dataLoaderTaskItem.mTag != null) {
            if (trackItem.mExternalInfo == null) {
                trackItem.mExternalInfo = "tag=" + TTHelper.encodeUrl(dataLoaderTaskItem.mTag);
            } else {
                trackItem.mExternalInfo += "&tag=" + TTHelper.encodeUrl(dataLoaderTaskItem.mTag);
            }
        }
        if (dataLoaderTaskItem.mSubTag != null) {
            if (trackItem.mExternalInfo == null) {
                trackItem.mExternalInfo = "stag=" + TTHelper.encodeUrl(dataLoaderTaskItem.mSubTag);
                return;
            }
            trackItem.mExternalInfo += "&stag=" + TTHelper.encodeUrl(dataLoaderTaskItem.mSubTag);
        }
    }

    public static String createMDLExtraInfo(VideoInfo videoInfo) {
        StringBuilder sb = new StringBuilder();
        String valueStr = videoInfo.getValueStr(28);
        if (valueStr == null) {
            valueStr = "";
        }
        String valueStr2 = videoInfo.getValueStr(29);
        String str = valueStr2 != null ? valueStr2 : "";
        sb.append("fileId=");
        sb.append(valueStr);
        sb.append("&bitrate=");
        sb.append(videoInfo.getValueInt(44));
        sb.append("&pcrc=");
        sb.append(TTHelper.encodeUrl(str));
        return sb.toString();
    }

    public static String addPCDNFlag(int i, String str) {
        if (i <= 0) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return "fp=1";
        }
        return (str + "&") + "fp=1";
    }

    public static String createMDLExtraInfo(VideoInfo videoInfo, DataLoaderHelper.DataLoaderTaskItem dataLoaderTaskItem) {
        StringBuilder sb = new StringBuilder();
        String valueStr = videoInfo.getValueStr(28);
        if (valueStr == null) {
            valueStr = "";
        }
        String valueStr2 = videoInfo.getValueStr(29);
        String str = valueStr2 != null ? valueStr2 : "";
        int valueInt = videoInfo.getValueInt(44);
        sb.append("fileId=");
        sb.append(valueStr);
        sb.append("&bitrate=");
        sb.append(valueInt);
        sb.append("&pcrc=");
        sb.append(TTHelper.encodeUrl(str));
        sb.append("&tag=");
        sb.append(TTHelper.encodeUrl(dataLoaderTaskItem.mTag));
        if (!TextUtils.isEmpty(dataLoaderTaskItem.mSubTag)) {
            sb.append("&stag=");
            sb.append(TTHelper.encodeUrl(dataLoaderTaskItem.mSubTag));
        }
        return sb.toString();
    }
}
