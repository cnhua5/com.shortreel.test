package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0002\u000e\u0010Bg\u0012\f\b\u0002\u0010\u0012\u001a\u00060\fj\u0002`\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\f\b\u0002\u0010\u001a\u001a\u00060\fj\u0002`\u0018\u0012\f\b\u0002\u0010\u001c\u001a\u00060\fj\u0002`\u0018\u0012\b\b\u0002\u0010\u001e\u001a\u00020\f\u0012\f\b\u0002\u0010 \u001a\u00060\u0005j\u0002`\u001f\u0012\b\b\u0002\u0010%\u001a\u00020!¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0012\u001a\u00060\fj\u0002`\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0007R\u001b\u0010\u001a\u001a\u00060\fj\u0002`\u00188\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u001b\u0010\u001c\u001a\u00060\fj\u0002`\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u001e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001d\u0010\u0011R\u001b\u0010 \u001a\u00060\u0005j\u0002`\u001f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006)"}, d2 = {"Lcom/chartboost/sdk/impl/lb;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Lcom/chartboost/sdk/internal/Model/Bytes;", "a", "J", "b", "()J", "maxBytes", "I", "c", "maxUnitsPerTimeWindow", "d", "maxUnitsPerTimeWindowCellular", "Lcom/chartboost/sdk/internal/Model/Seconds;", "e", "timeWindow", "f", "timeWindowCellular", "g", "ttl", "Lcom/chartboost/sdk/internal/Model/Percentage;", "bufferSize", "Lcom/chartboost/sdk/impl/lb$b;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/chartboost/sdk/impl/lb$b;", "()Lcom/chartboost/sdk/impl/lb$b;", "videoPlayer", "<init>", "(JIIJJJILcom/chartboost/sdk/impl/lb$b;)V", "i", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.lb, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class VideoPreCachingModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long maxBytes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxUnitsPerTimeWindow;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int maxUnitsPerTimeWindowCellular;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long timeWindow;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long timeWindowCellular;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long ttl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int bufferSize;

    /* renamed from: h, reason: from toString */
    @NotNull
    public final b videoPlayer;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/chartboost/sdk/impl/lb$a;", "", "Lorg/json/JSONObject;", com.thinkup.expressad.foundation.on.on.o.m.nno, "Lcom/chartboost/sdk/impl/lb;", "a", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/lb;", "<init>", "()V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nVideoPreCachingModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPreCachingModel.kt\ncom/chartboost/sdk/internal/Model/VideoPreCachingModel$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    /* renamed from: com.chartboost.sdk.impl.lb$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @NotNull
        public final VideoPreCachingModel a(@NotNull JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "config");
            long jOptLong = jSONObject.optLong("maxBytes", 52428800L);
            int iOptInt = jSONObject.optInt("maxUnitsPerTimeWindow", 10);
            int iOptInt2 = jSONObject.optInt("maxUnitsPerTimeWindowCellular", 10);
            long jOptLong2 = jSONObject.optLong("timeWindow", 18000L);
            long jOptLong3 = jSONObject.optLong("timeWindowCellular", 18000L);
            long jOptLong4 = jSONObject.optLong("ttl", 604800L);
            int iOptInt3 = jSONObject.optInt("bufferSize", 3);
            String it = jSONObject.optString("videoPlayer", mb.a);
            b.Companion companion = b.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            return new VideoPreCachingModel(jOptLong, iOptInt, iOptInt2, jOptLong2, jOptLong3, jOptLong4, iOptInt3, companion.a(it));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/chartboost/sdk/impl/lb$b;", "", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "c", "a", "d", "e", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.lb$b */
    public enum b {
        EXO_PLAYER("exoplayer"),
        MEDIA_PLAYER("mediaplayer");


        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String value;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/chartboost/sdk/impl/lb$b$a;", "", "", "value", "Lcom/chartboost/sdk/impl/lb$b;", "a", "(Ljava/lang/String;)Lcom/chartboost/sdk/impl/lb$b;", "<init>", "()V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nVideoPreCachingModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPreCachingModel.kt\ncom/chartboost/sdk/internal/Model/VideoPreCachingModel$VideoPlayerType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,75:1\n1282#2,2:76\n*S KotlinDebug\n*F\n+ 1 VideoPreCachingModel.kt\ncom/chartboost/sdk/internal/Model/VideoPreCachingModel$VideoPlayerType$Companion\n*L\n71#1:76,2\n*E\n"})
        /* renamed from: com.chartboost.sdk.impl.lb$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final b a(@NotNull String value) {
                b bVar;
                Intrinsics.checkNotNullParameter(value, "value");
                b[] bVarArrValues = b.values();
                int length = bVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        bVar = null;
                        break;
                    }
                    bVar = bVarArrValues[i];
                    if (Intrinsics.areEqual(bVar.getValue(), value)) {
                        break;
                    }
                    i++;
                }
                return bVar == null ? b.EXO_PLAYER : bVar;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        b(String str) {
            this.value = str;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    public VideoPreCachingModel() {
        this(0L, 0, 0, 0L, 0L, 0L, 0, null, 255, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getBufferSize() {
        return this.bufferSize;
    }

    /* renamed from: b, reason: from getter */
    public final long getMaxBytes() {
        return this.maxBytes;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxUnitsPerTimeWindow() {
        return this.maxUnitsPerTimeWindow;
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxUnitsPerTimeWindowCellular() {
        return this.maxUnitsPerTimeWindowCellular;
    }

    /* renamed from: e, reason: from getter */
    public final long getTimeWindow() {
        return this.timeWindow;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPreCachingModel)) {
            return false;
        }
        VideoPreCachingModel videoPreCachingModel = (VideoPreCachingModel) other;
        return this.maxBytes == videoPreCachingModel.maxBytes && this.maxUnitsPerTimeWindow == videoPreCachingModel.maxUnitsPerTimeWindow && this.maxUnitsPerTimeWindowCellular == videoPreCachingModel.maxUnitsPerTimeWindowCellular && this.timeWindow == videoPreCachingModel.timeWindow && this.timeWindowCellular == videoPreCachingModel.timeWindowCellular && this.ttl == videoPreCachingModel.ttl && this.bufferSize == videoPreCachingModel.bufferSize && this.videoPlayer == videoPreCachingModel.videoPlayer;
    }

    /* renamed from: f, reason: from getter */
    public final long getTimeWindowCellular() {
        return this.timeWindowCellular;
    }

    /* renamed from: g, reason: from getter */
    public final long getTtl() {
        return this.ttl;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final b getVideoPlayer() {
        return this.videoPlayer;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.maxBytes) * 31) + Integer.hashCode(this.maxUnitsPerTimeWindow)) * 31) + Integer.hashCode(this.maxUnitsPerTimeWindowCellular)) * 31) + Long.hashCode(this.timeWindow)) * 31) + Long.hashCode(this.timeWindowCellular)) * 31) + Long.hashCode(this.ttl)) * 31) + Integer.hashCode(this.bufferSize)) * 31) + this.videoPlayer.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoPreCachingModel(maxBytes=" + this.maxBytes + ", maxUnitsPerTimeWindow=" + this.maxUnitsPerTimeWindow + ", maxUnitsPerTimeWindowCellular=" + this.maxUnitsPerTimeWindowCellular + ", timeWindow=" + this.timeWindow + ", timeWindowCellular=" + this.timeWindowCellular + ", ttl=" + this.ttl + ", bufferSize=" + this.bufferSize + ", videoPlayer=" + this.videoPlayer + ')';
    }

    public VideoPreCachingModel(long j, int i, int i2, long j2, long j3, long j4, int i3, @NotNull b videoPlayer) {
        Intrinsics.checkNotNullParameter(videoPlayer, "videoPlayer");
        this.maxBytes = j;
        this.maxUnitsPerTimeWindow = i;
        this.maxUnitsPerTimeWindowCellular = i2;
        this.timeWindow = j2;
        this.timeWindowCellular = j3;
        this.ttl = j4;
        this.bufferSize = i3;
        this.videoPlayer = videoPlayer;
    }

    @JvmStatic
    @NotNull
    public static final VideoPreCachingModel a(@NotNull JSONObject jSONObject) {
        return INSTANCE.a(jSONObject);
    }

    public /* synthetic */ VideoPreCachingModel(long j, int i, int i2, long j2, long j3, long j4, int i3, b bVar, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 52428800L : j, (i4 & 2) != 0 ? 10 : i, (i4 & 4) == 0 ? i2 : 10, (i4 & 8) != 0 ? 18000L : j2, (i4 & 16) == 0 ? j3 : 18000L, (i4 & 32) != 0 ? 604800L : j4, (i4 & 64) != 0 ? 3 : i3, (i4 & 128) != 0 ? b.EXO_PLAYER : bVar);
    }
}
