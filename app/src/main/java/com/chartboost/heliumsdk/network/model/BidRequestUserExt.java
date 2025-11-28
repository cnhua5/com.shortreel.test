package com.chartboost.heliumsdk.network.model;

import com.chartboost.heliumsdk.HeliumSdk;
import com.chartboost.heliumsdk.domain.Keywords;
import com.chartboost.heliumsdk.utils.Environment;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002'(B!\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bBQ\b\u0017\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010B9\b\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011J!\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&HÇ\u0001R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u001c\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0018¨\u0006)"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/BidRequestUserExt;", "", "consentGiven", "", "impressionDepth", "", "keywords", "Lcom/chartboost/heliumsdk/domain/Keywords;", "(Ljava/lang/Boolean;ILcom/chartboost/heliumsdk/domain/Keywords;)V", "seen1", "consent", "", "sessionDuration", "publisherUserId", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;IILjava/lang/String;Lcom/chartboost/heliumsdk/domain/Keywords;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;IILjava/lang/String;Lcom/chartboost/heliumsdk/domain/Keywords;)V", "getConsent$annotations", "()V", "getConsent", "()Ljava/lang/String;", "getImpressionDepth$annotations", "getImpressionDepth", "()I", "getKeywords$annotations", "getKeywords", "()Lcom/chartboost/heliumsdk/domain/Keywords;", "getPublisherUserId$annotations", "getPublisherUserId", "getSessionDuration$annotations", "getSessionDuration", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
@SourceDebugExtension({"SMAP\nBidRequestUser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BidRequestUser.kt\ncom/chartboost/heliumsdk/network/model/BidRequestUserExt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
/* loaded from: classes4.dex */
public final class BidRequestUserExt {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String consent;
    private final int impressionDepth;

    @NotNull
    private final Keywords keywords;

    @Nullable
    private final String publisherUserId;
    private final int sessionDuration;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/chartboost/heliumsdk/network/model/BidRequestUserExt$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/chartboost/heliumsdk/network/model/BidRequestUserExt;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<BidRequestUserExt> serializer() {
            return BidRequestUserExt$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ BidRequestUserExt(int i, @SerialName("consent") String str, @SerialName("impdepth") int i2, @SerialName("sessionduration") int i3, @SerialName("publisher_user_id") String str2, @SerialName("keywords") Keywords keywords, SerializationConstructorMarker serializationConstructorMarker) {
        if (18 != (i & 18)) {
            PluginExceptionsKt.throwMissingFieldException(i, 18, BidRequestUserExt$$serializer.INSTANCE.getDescriptor());
        }
        String str3 = null;
        if ((i & 1) == 0) {
            this.consent = null;
        } else {
            this.consent = str;
        }
        this.impressionDepth = i2;
        if ((i & 4) == 0) {
            this.sessionDuration = Environment.INSTANCE.getSessionTimeSeconds();
        } else {
            this.sessionDuration = i3;
        }
        if ((i & 8) == 0) {
            String userIdentifier = HeliumSdk.INSTANCE.getUserIdentifier();
            if (userIdentifier != null && userIdentifier.length() > 0) {
                str3 = userIdentifier;
            }
            this.publisherUserId = str3;
        } else {
            this.publisherUserId = str2;
        }
        this.keywords = keywords;
    }

    @SerialName("consent")
    public static /* synthetic */ void getConsent$annotations() {
    }

    @SerialName("impdepth")
    public static /* synthetic */ void getImpressionDepth$annotations() {
    }

    @SerialName("keywords")
    public static /* synthetic */ void getKeywords$annotations() {
    }

    @SerialName("publisher_user_id")
    public static /* synthetic */ void getPublisherUserId$annotations() {
    }

    @SerialName("sessionduration")
    public static /* synthetic */ void getSessionDuration$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void write$Self(@org.jetbrains.annotations.NotNull com.chartboost.heliumsdk.network.model.BidRequestUserExt r5, @org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.CompositeEncoder r6, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.SerialDescriptor r7) {
        /*
            java.lang.String r0 = "self"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "output"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "serialDesc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            boolean r1 = r6.shouldEncodeElementDefault(r7, r0)
            if (r1 == 0) goto L17
            goto L1b
        L17:
            java.lang.String r1 = r5.consent
            if (r1 == 0) goto L22
        L1b:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r2 = r5.consent
            r6.encodeNullableSerializableElement(r7, r0, r1, r2)
        L22:
            r0 = 1
            int r1 = r5.impressionDepth
            r6.encodeIntElement(r7, r0, r1)
            r0 = 2
            boolean r1 = r6.shouldEncodeElementDefault(r7, r0)
            if (r1 == 0) goto L30
            goto L3a
        L30:
            int r1 = r5.sessionDuration
            com.chartboost.heliumsdk.utils.Environment r2 = com.chartboost.heliumsdk.utils.Environment.INSTANCE
            int r2 = r2.getSessionTimeSeconds()
            if (r1 == r2) goto L3f
        L3a:
            int r1 = r5.sessionDuration
            r6.encodeIntElement(r7, r0, r1)
        L3f:
            r0 = 3
            boolean r1 = r6.shouldEncodeElementDefault(r7, r0)
            if (r1 == 0) goto L47
            goto L61
        L47:
            java.lang.String r1 = r5.publisherUserId
            com.chartboost.heliumsdk.HeliumSdk$Companion r2 = com.chartboost.heliumsdk.HeliumSdk.INSTANCE
            java.lang.String r2 = r2.getUserIdentifier()
            r3 = 0
            if (r2 == 0) goto L5b
            int r4 = r2.length()
            if (r4 <= 0) goto L59
            goto L5a
        L59:
            r2 = r3
        L5a:
            r3 = r2
        L5b:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L68
        L61:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r2 = r5.publisherUserId
            r6.encodeNullableSerializableElement(r7, r0, r1, r2)
        L68:
            com.chartboost.heliumsdk.domain.serializers.KeywordsSerializer r0 = com.chartboost.heliumsdk.domain.serializers.KeywordsSerializer.INSTANCE
            com.chartboost.heliumsdk.domain.Keywords r5 = r5.keywords
            r1 = 4
            r6.encodeSerializableElement(r7, r1, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.heliumsdk.network.model.BidRequestUserExt.write$Self(com.chartboost.heliumsdk.network.model.BidRequestUserExt, kotlinx.serialization.encoding.CompositeEncoder, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    @Nullable
    public final String getConsent() {
        return this.consent;
    }

    public final int getImpressionDepth() {
        return this.impressionDepth;
    }

    @NotNull
    public final Keywords getKeywords() {
        return this.keywords;
    }

    @Nullable
    public final String getPublisherUserId() {
        return this.publisherUserId;
    }

    public final int getSessionDuration() {
        return this.sessionDuration;
    }

    private BidRequestUserExt(String str, int i, int i2, String str2, Keywords keywords) {
        this.consent = str;
        this.impressionDepth = i;
        this.sessionDuration = i2;
        this.publisherUserId = str2;
        this.keywords = keywords;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BidRequestUserExt(String str, int i, int i2, String str2, Keywords keywords, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i3 & 1) != 0 ? null : str;
        i2 = (i3 & 4) != 0 ? Environment.INSTANCE.getSessionTimeSeconds() : i2;
        if ((i3 & 8) != 0 && ((str2 = HeliumSdk.INSTANCE.getUserIdentifier()) == null || str2.length() <= 0)) {
            str2 = null;
        }
        this(str, i, i2, str2, keywords);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BidRequestUserExt(@Nullable Boolean bool, int i, @NotNull Keywords keywords) {
        this(Intrinsics.areEqual(bool, Boolean.TRUE) ? "1" : null, i, 0, (String) null, keywords, 12, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(keywords, "keywords");
    }
}
