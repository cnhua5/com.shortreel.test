package com.ss.ttvideoengine;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface SubModelProvider {
    String getCacheKey();

    int getLanguageId();

    String getOriginalUrl();

    int getSubId();

    String getUrlString();

    JSONObject toJson();

    String toString();
}
