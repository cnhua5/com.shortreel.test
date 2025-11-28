package com.ss.ttvideoengine;

/* loaded from: classes7.dex */
public class SubCacheInfo {
    final String subCacheKey;
    final long subCacheSize;
    final int subId;
    final String subProxyUrl;
    final String subUrl;
    final String videoId;

    public SubCacheInfo(String str, int i, String str2, String str3, String str4, long j) {
        this.videoId = str;
        this.subId = i;
        this.subUrl = str2;
        this.subProxyUrl = str3;
        this.subCacheKey = str4;
        this.subCacheSize = j;
    }
}
