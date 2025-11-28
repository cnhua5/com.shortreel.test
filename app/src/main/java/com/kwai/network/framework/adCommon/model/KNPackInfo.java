package com.kwai.network.framework.adCommon.model;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import java.io.Serializable;

@Keep
/* loaded from: classes6.dex */
public class KNPackInfo extends z8 implements Serializable {
    public static final long serialVersionUID = -4336698654774135796L;
    public String riaidBase64Str;
    public VideoInfo videoInfo;

    @Keep
    public static class VideoInfo extends z8 implements Serializable {
        public static final long serialVersionUID = 5614930815874288316L;
        public CDN cdn;
        public int height;
        public int width;

        @Keep
        public static class CDN extends z8 implements Serializable {
            public static final long serialVersionUID = -9178387808468487468L;
            public String url;

            @Keep
            public CDN() {
            }
        }

        @Keep
        public VideoInfo() {
        }
    }

    @Keep
    public KNPackInfo() {
    }
}
