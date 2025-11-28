package com.ss.ttvideoengine.source;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.SubDesInfoModelProvider;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class DirectUrlSource implements StrategySource {
    public static final int KEY_LITE_EDITION = 1;
    private static final int KEY_PRO_EDITION = 2;
    private final int codecStrategy;
    private final boolean smartUrlEnabled;
    private final int smartUrlVersion;
    private final Integer subtitleId;
    private final SubDesInfoModelProvider subtitleModel;
    private final Object tag;
    private final List<UrlItem> urlItems;

    @NonNull
    private final String vid;

    public static class Builder {
        private int codecStrategy;
        private boolean smartUrlEnabled;
        private Integer subtitleId;
        private SubDesInfoModelProvider subtitleModel;
        private Object tag;

        @Nullable
        private String vid;
        private final List<UrlItem> items = new ArrayList();
        private int smartUrlVersion = 1;

        public Builder addItem(@NonNull UrlItem urlItem) {
            if (urlItem == null) {
                throw new NullPointerException("urlItem = null");
            }
            this.items.add(urlItem);
            return this;
        }

        public DirectUrlSource build() {
            if (this.items.isEmpty()) {
                throw new IllegalArgumentException("items is empty");
            }
            return new DirectUrlSource(this);
        }

        public Builder setCodecStrategy(int i) {
            this.codecStrategy = i;
            return this;
        }

        public Builder setSmartUrlEnabled(boolean z) {
            this.smartUrlEnabled = z;
            return this;
        }

        public Builder setSmartUrlVersion(int i) {
            this.smartUrlVersion = i;
            return this;
        }

        public Builder setSubtitleId(Integer num) {
            this.subtitleId = num;
            return this;
        }

        public Builder setSubtitleModel(SubDesInfoModelProvider subDesInfoModelProvider) {
            this.subtitleModel = subDesInfoModelProvider;
            return this;
        }

        public Builder setTag(Object obj) {
            this.tag = obj;
            return this;
        }

        public Builder setVid(@Nullable String str) {
            this.vid = str;
            return this;
        }
    }

    public static class UrlItem {
        private final int bitrate;

        @Nullable
        private final String cacheKey;

        @Nullable
        private final String encodeType;

        @Nullable
        private final String format;

        @Nullable
        private final String playAuth;
        private final long urlExpiredTime;

        @Nullable
        private final String[] urlExpires;

        @NonNull
        private final String[] urls;

        public int getBitrate() {
            return this.bitrate;
        }

        @Nullable
        public String getCacheKey() {
            return this.cacheKey;
        }

        @Nullable
        public String getEncodeType() {
            return this.encodeType;
        }

        @Nullable
        public String getFormat() {
            return this.format;
        }

        @Nullable
        public String getPlayAuth() {
            return this.playAuth;
        }

        @NonNull
        public String getUrl() {
            return this.urls[0];
        }

        public String getUrlExpire() {
            String[] strArr = this.urlExpires;
            if (strArr != null) {
                return strArr[0];
            }
            return null;
        }

        public long getUrlExpiredTime() {
            return this.urlExpiredTime;
        }

        public String[] getUrlExpires() {
            return this.urlExpires;
        }

        public String[] getUrls() {
            return this.urls;
        }

        public String toString() {
            return "UrlItem{urls=" + Arrays.toString(this.urls) + ", urlExpires=" + Arrays.toString(this.urlExpires) + ", urlExpiredTime=" + this.urlExpiredTime + ", cacheKey='" + this.cacheKey + "', playAuth='" + this.playAuth + "', encodeType='" + this.encodeType + "', format='" + this.format + "', bitrate=" + this.bitrate + AbstractJsonLexerKt.END_OBJ;
        }

        public static class Builder {
            private int bitrate;

            @Nullable
            private String cacheKey;

            @Nullable
            private String encodeType;

            @Nullable
            private String format;

            @Nullable
            private String playAuth;
            private long urlExpiredTime;
            private String[] urlExpires;
            private String[] urls;

            public Builder() {
                this.bitrate = -1;
            }

            private static void checkUrls(String[] strArr) {
                if (strArr == null) {
                    throw new NullPointerException("urls = null");
                }
                if (strArr.length == 0) {
                    throw new IllegalArgumentException("urls is empty");
                }
                if (TextUtils.isEmpty(strArr[0])) {
                    throw new IllegalArgumentException("urls[0] = null");
                }
            }

            public UrlItem build() {
                checkUrls(this.urls);
                return new UrlItem(this);
            }

            public Builder setBitrate(int i) {
                this.bitrate = i;
                return this;
            }

            public Builder setCacheKey(@Nullable String str) {
                this.cacheKey = str;
                return this;
            }

            public Builder setEncodeType(@Nullable String str) {
                this.encodeType = str;
                return this;
            }

            public Builder setFormat(@Nullable String str) {
                this.format = str;
                return this;
            }

            public Builder setPlayAuth(@Nullable String str) {
                this.playAuth = str;
                return this;
            }

            public Builder setUrl(@NonNull String str) {
                if (str == null) {
                    throw new NullPointerException("url = null");
                }
                this.urls = new String[]{str};
                return this;
            }

            public Builder setUrlExpire(@NonNull String str) {
                if (str == null) {
                    throw new NullPointerException("expire = null");
                }
                this.urlExpires = new String[]{str};
                return this;
            }

            public Builder setUrlExpiredTime(long j) {
                this.urlExpiredTime = j;
                return this;
            }

            public Builder setUrlExpires(@Nullable String[] strArr) {
                this.urlExpires = strArr;
                return this;
            }

            public Builder setUrls(@NonNull String[] strArr) {
                checkUrls(strArr);
                this.urls = strArr;
                return this;
            }

            public Builder(UrlItem urlItem) {
                this.bitrate = -1;
                this.urls = urlItem.urls;
                this.urlExpires = urlItem.urlExpires;
                this.urlExpiredTime = urlItem.urlExpiredTime;
                this.cacheKey = urlItem.cacheKey;
                this.playAuth = urlItem.playAuth;
                this.encodeType = urlItem.encodeType;
                this.format = urlItem.format;
                this.bitrate = urlItem.bitrate;
            }
        }

        private UrlItem(Builder builder) {
            String[] unused = builder.urls;
            this.urls = builder.urls;
            this.urlExpires = builder.urlExpires;
            this.urlExpiredTime = builder.urlExpiredTime;
            this.cacheKey = builder.cacheKey;
            this.playAuth = builder.playAuth;
            this.encodeType = builder.encodeType;
            this.format = builder.format;
            this.bitrate = builder.bitrate;
        }
    }

    @NonNull
    public List<UrlItem> allItems() {
        return Collections.unmodifiableList(this.urlItems);
    }

    @Override // com.ss.ttvideoengine.source.Source
    public int codecStrategy() {
        return this.codecStrategy;
    }

    @Nullable
    public UrlItem findItemByEncodeType(String str) {
        for (UrlItem urlItem : this.urlItems) {
            if (TextUtils.equals(urlItem.encodeType, str)) {
                return urlItem;
            }
        }
        return null;
    }

    @Nullable
    public UrlItem firstItem() {
        if (this.urlItems.isEmpty()) {
            return null;
        }
        return this.urlItems.get(0);
    }

    public boolean isEmpty() {
        return this.urlItems.isEmpty();
    }

    public boolean isSmartUrlEnabled() {
        return this.smartUrlEnabled;
    }

    public boolean isSmartUrlValid() {
        if (!this.smartUrlEnabled) {
            return false;
        }
        int i = this.smartUrlVersion;
        return i == 2 || i == 1;
    }

    public int smartUrlVersion() {
        return this.smartUrlVersion;
    }

    public Integer subtitleId() {
        return this.subtitleId;
    }

    @Nullable
    public SubDesInfoModelProvider subtitleModel() {
        return this.subtitleModel;
    }

    @Override // com.ss.ttvideoengine.source.Source
    public Object tag() {
        return this.tag;
    }

    public String toString() {
        return "DirectUrlSource{vid='" + this.vid + "', urlItems=" + this.urlItems + ", codecStrategy=" + this.codecStrategy + ", smartUrlEnabled=" + this.smartUrlEnabled + ", smartUrlVersion=" + this.smartUrlVersion + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.ss.ttvideoengine.source.Source
    public Source.Type type() {
        return Source.Type.DIRECT_URL_SOURCE;
    }

    @Override // com.ss.ttvideoengine.source.Source
    @NonNull
    public String vid() {
        return this.vid;
    }

    private DirectUrlSource(Builder builder) {
        ArrayList arrayList = new ArrayList();
        this.urlItems = arrayList;
        this.vid = builder.vid == null ? UUID.randomUUID().toString() : builder.vid;
        arrayList.addAll(builder.items);
        this.subtitleModel = builder.subtitleModel;
        this.subtitleId = builder.subtitleId;
        this.codecStrategy = builder.codecStrategy;
        this.smartUrlEnabled = builder.smartUrlEnabled;
        this.smartUrlVersion = builder.smartUrlVersion;
        this.tag = builder.tag;
    }
}
