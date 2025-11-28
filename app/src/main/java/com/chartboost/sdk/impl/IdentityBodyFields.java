package com.chartboost.sdk.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\r\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006 "}, d2 = {"Lcom/chartboost/sdk/impl/r5;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/chartboost/sdk/impl/qa;", "a", "Lcom/chartboost/sdk/impl/qa;", "e", "()Lcom/chartboost/sdk/impl/qa;", "trackingState", "b", "Ljava/lang/String;", "identifiers", "c", "f", "uuid", "d", "gaid", "setId", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setIdScope", "<init>", "(Lcom/chartboost/sdk/impl/qa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.r5, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class IdentityBodyFields {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final qa trackingState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String identifiers;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String uuid;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String gaid;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String setId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer setIdScope;

    public IdentityBodyFields() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getGaid() {
        return this.gaid;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getIdentifiers() {
        return this.identifiers;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getSetId() {
        return this.setId;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Integer getSetIdScope() {
        return this.setIdScope;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final qa getTrackingState() {
        return this.trackingState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityBodyFields)) {
            return false;
        }
        IdentityBodyFields identityBodyFields = (IdentityBodyFields) other;
        return this.trackingState == identityBodyFields.trackingState && Intrinsics.areEqual(this.identifiers, identityBodyFields.identifiers) && Intrinsics.areEqual(this.uuid, identityBodyFields.uuid) && Intrinsics.areEqual(this.gaid, identityBodyFields.gaid) && Intrinsics.areEqual(this.setId, identityBodyFields.setId) && Intrinsics.areEqual(this.setIdScope, identityBodyFields.setIdScope);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = this.trackingState.hashCode() * 31;
        String str = this.identifiers;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uuid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gaid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.setId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.setIdScope;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityBodyFields(trackingState=" + this.trackingState + ", identifiers=" + this.identifiers + ", uuid=" + this.uuid + ", gaid=" + this.gaid + ", setId=" + this.setId + ", setIdScope=" + this.setIdScope + ')';
    }

    public IdentityBodyFields(@NotNull qa trackingState, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(trackingState, "trackingState");
        this.trackingState = trackingState;
        this.identifiers = str;
        this.uuid = str2;
        this.gaid = str3;
        this.setId = str4;
        this.setIdScope = num;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ IdentityBodyFields(com.chartboost.sdk.impl.qa r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Integer r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L6
            com.chartboost.sdk.impl.qa r2 = com.chartboost.sdk.impl.qa.TRACKING_UNKNOWN
        L6:
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto Lc
            r3 = r0
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L11
            r4 = r0
        L11:
            r9 = r8 & 8
            if (r9 == 0) goto L16
            r5 = r0
        L16:
            r9 = r8 & 16
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.IdentityBodyFields.<init>(com.chartboost.sdk.impl.qa, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
