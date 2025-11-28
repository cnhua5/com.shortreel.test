package com.chartboost.sdk.impl;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.ma;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0002H\u0012¢\u0006\u0004\b\u0006\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0002H\u0012¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0002H\u0012¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u0007*\u00020\u0002H\u0012¢\u0006\u0004\b\r\u0010\tJ\u0013\u0010\u000e\u001a\u00020\u0007*\u00020\u0002H\u0012¢\u0006\u0004\b\u000e\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0002H\u0012¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0002H\u0012¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\n*\u00020\u0002H\u0012¢\u0006\u0004\b\u0013\u0010\fR\u0016\u0010\u0015\u001a\u00020\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00178\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0\u00178\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001d¨\u0006!"}, d2 = {"Lcom/chartboost/sdk/impl/k4;", "", "Lcom/chartboost/sdk/impl/ka;", "event", "e", "(Lcom/chartboost/sdk/impl/ka;)Lcom/chartboost/sdk/impl/ka;", "f", "", "g", "(Lcom/chartboost/sdk/impl/ka;)V", "", "b", "(Lcom/chartboost/sdk/impl/ka;)J", CmcdData.STREAMING_FORMAT_HLS, "d", "", "i", "(Lcom/chartboost/sdk/impl/ka;)I", "c", "a", "I", "eventLimit", "windowDuration", "", "Lcom/chartboost/sdk/impl/ma;", "Ljava/util/Map;", "eventsLastTimestamp", "eventsCount", "", "Ljava/util/Set;", "disabledEvents", "<init>", "(II)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nEventThrottler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventThrottler.kt\ncom/chartboost/sdk/tracking/EventThrottler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
/* loaded from: classes4.dex */
public class k4 {

    /* renamed from: a, reason: from kotlin metadata */
    public int eventLimit;

    /* renamed from: b, reason: from kotlin metadata */
    public int windowDuration;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<ma, Long> eventsLastTimestamp;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<ma, Integer> eventsCount;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<ma> disabledEvents;

    /* JADX WARN: Illegal instructions before constructor call */
    public k4() {
        int i = 0;
        this(i, i, 3, null);
    }

    public final long a(TrackingEvent trackingEvent) {
        Long l = this.eventsLastTimestamp.get(trackingEvent.getName());
        return l != null ? l.longValue() : trackingEvent.getTimestamp();
    }

    public final long b(TrackingEvent trackingEvent) {
        return (trackingEvent.getTimestamp() - a(trackingEvent)) / 1000;
    }

    public final int c(TrackingEvent trackingEvent) {
        Integer num = this.eventsCount.get(trackingEvent.getName());
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void d(TrackingEvent trackingEvent) {
        if (this.eventsLastTimestamp.containsKey(trackingEvent.getName())) {
            return;
        }
        this.eventsLastTimestamp.put(trackingEvent.getName(), Long.valueOf(trackingEvent.getTimestamp()));
    }

    @Nullable
    public synchronized TrackingEvent e(@Nullable TrackingEvent event) {
        if (event == null) {
            return null;
        }
        try {
            d(event);
            if (b(event) > this.windowDuration) {
                g(event);
            }
            if (this.disabledEvents.contains(event.getName())) {
                return null;
            }
            if (i(event) <= this.eventLimit) {
                return event;
            }
            return f(event);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final TrackingEvent f(TrackingEvent trackingEvent) {
        r6 r6Var = new r6(ma.f.TOO_MANY_EVENTS, trackingEvent.getName().getValue(), null, null, null, null, 60, null);
        this.disabledEvents.add(trackingEvent.getName());
        return r6Var;
    }

    public final void g(TrackingEvent trackingEvent) {
        h(trackingEvent);
        this.eventsCount.remove(trackingEvent.getName());
    }

    public final void h(TrackingEvent trackingEvent) {
        this.eventsLastTimestamp.put(trackingEvent.getName(), Long.valueOf(trackingEvent.getTimestamp()));
    }

    public final int i(TrackingEvent trackingEvent) {
        int iC = c(trackingEvent) + 1;
        this.eventsCount.put(trackingEvent.getName(), Integer.valueOf(iC));
        return iC;
    }

    public k4(int i, int i2) {
        this.eventLimit = i;
        this.windowDuration = i2;
        this.eventsLastTimestamp = new LinkedHashMap();
        this.eventsCount = new LinkedHashMap();
        this.disabledEvents = new LinkedHashSet();
    }

    public /* synthetic */ k4(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 10 : i, (i3 & 2) != 0 ? 30 : i2);
    }
}
