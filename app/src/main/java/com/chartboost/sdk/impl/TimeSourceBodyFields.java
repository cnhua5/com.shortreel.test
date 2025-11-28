package com.chartboost.sdk.impl;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/chartboost/sdk/impl/ca;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "J", "()J", "currentTimeMillis", "b", "getNanoTime", "nanoTime", "c", "getUptimeMillis", "uptimeMillis", "<init>", "(JJJ)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.ca, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class TimeSourceBodyFields {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long currentTimeMillis;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long nanoTime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long uptimeMillis;

    public TimeSourceBodyFields(long j, long j2, long j3) {
        this.currentTimeMillis = j;
        this.nanoTime = j2;
        this.uptimeMillis = j3;
    }

    /* renamed from: a, reason: from getter */
    public final long getCurrentTimeMillis() {
        return this.currentTimeMillis;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSourceBodyFields)) {
            return false;
        }
        TimeSourceBodyFields timeSourceBodyFields = (TimeSourceBodyFields) other;
        return this.currentTimeMillis == timeSourceBodyFields.currentTimeMillis && this.nanoTime == timeSourceBodyFields.nanoTime && this.uptimeMillis == timeSourceBodyFields.uptimeMillis;
    }

    public int hashCode() {
        return (((Long.hashCode(this.currentTimeMillis) * 31) + Long.hashCode(this.nanoTime)) * 31) + Long.hashCode(this.uptimeMillis);
    }

    @NotNull
    public String toString() {
        return "TimeSourceBodyFields(currentTimeMillis=" + this.currentTimeMillis + ", nanoTime=" + this.nanoTime + ", uptimeMillis=" + this.uptimeMillis + ')';
    }
}
