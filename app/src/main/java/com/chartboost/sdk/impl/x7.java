package com.chartboost.sdk.impl;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.InfoIcon;
import com.chartboost.sdk.impl.u;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0004\u0007\u0010\u0015\u0019B\u000f\u0012\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0007\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u000eJ\u0013\u0010\u0007\u001a\u00020\n*\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0007\u001a\u00020\u0012*\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0007\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0010\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002¢\u0006\u0004\b\u0010\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0007\u0010\u001bJ\u0017\u0010\u0007\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u001eJ\u001f\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0007\u0010\u001fJ3\u0010\u0007\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0007\u0010\"J\u0017\u0010\u0015\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010%J\u0017\u0010\u0010\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*¨\u0006."}, d2 = {"Lcom/chartboost/sdk/impl/x7;", "", "Lcom/chartboost/sdk/impl/u;", "adType", "Lorg/json/JSONObject;", "response", "Lcom/chartboost/sdk/impl/v;", "a", "(Lcom/chartboost/sdk/impl/u;Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/v;", "", "", "Lcom/chartboost/sdk/impl/x7$a;", "bid", "", "(Ljava/util/Map;Lcom/chartboost/sdk/impl/x7$a;Lcom/chartboost/sdk/impl/u;)V", "(Lcom/chartboost/sdk/impl/u;)Ljava/lang/String;", "b", "", "Lcom/chartboost/sdk/impl/c1;", "(Ljava/util/List;)Lcom/chartboost/sdk/impl/c1;", "Lcom/chartboost/sdk/impl/x7$d;", "c", "(Ljava/util/List;)Lcom/chartboost/sdk/impl/x7$d;", "(Ljava/util/List;)Lcom/chartboost/sdk/impl/x7$a;", "Lcom/chartboost/sdk/impl/x7$c;", "d", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/x7$c;", "(Ljava/lang/String;)Lcom/chartboost/sdk/impl/c1;", "ext", "Lcom/chartboost/sdk/impl/x7$b;", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/x7$b;", "(Lorg/json/JSONObject;Lcom/chartboost/sdk/impl/x7$b;)Lcom/chartboost/sdk/impl/x7$a;", "seatbid", "assets", "(Lorg/json/JSONObject;Ljava/util/List;Ljava/util/List;)Lcom/chartboost/sdk/impl/x7$c;", "sizedouble", "Lcom/chartboost/sdk/impl/s6$a;", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/s6$a;", "infoIcon", "Lcom/chartboost/sdk/impl/s6;", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/s6;", "Lcom/chartboost/sdk/impl/n1;", "Lcom/chartboost/sdk/impl/n1;", "base64Wrapper", "<init>", "(Lcom/chartboost/sdk/impl/n1;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nOpenRTBAdUnitParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenRTBAdUnitParser.kt\ncom/chartboost/sdk/internal/AdUnitManager/parsers/OpenRTBAdUnitParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,275:1\n1#2:276\n1855#3:277\n1855#3,2:278\n1856#3:280\n*S KotlinDebug\n*F\n+ 1 OpenRTBAdUnitParser.kt\ncom/chartboost/sdk/internal/AdUnitManager/parsers/OpenRTBAdUnitParser\n*L\n125#1:277\n128#1:278,2\n125#1:280\n*E\n"})
/* loaded from: classes4.dex */
public final class x7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final n1 base64Wrapper;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010#\u001a\u00020\u0005\u0012\b\b\u0002\u0010(\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0004R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010#\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0010\u0010'¨\u0006+"}, d2 = {"Lcom/chartboost/sdk/impl/x7$a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "id", "b", "getImpid", "impid", "", "c", "D", "getPrice", "()D", "price", "d", "getBurl", "burl", "e", "getCrid", com.thinkup.expressad.foundation.on.on.o.m.no, "f", "adm", "g", "I", GearStrategyConsts.EV_MEDIA_TYPE, "Lcom/chartboost/sdk/impl/x7$b;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/chartboost/sdk/impl/x7$b;", "()Lcom/chartboost/sdk/impl/x7$b;", "ext", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/chartboost/sdk/impl/x7$b;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.x7$a, reason: from toString */
    public static final /* data */ class BidModel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String impid;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final double price;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String burl;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String crid;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String adm;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int mtype;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExtensionModel ext;

        public BidModel() {
            this(null, null, AudioStats.AUDIO_AMPLITUDE_NONE, null, null, null, 0, null, 255, null);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAdm() {
            return this.adm;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ExtensionModel getExt() {
            return this.ext;
        }

        /* renamed from: c, reason: from getter */
        public final int getMtype() {
            return this.mtype;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BidModel)) {
                return false;
            }
            BidModel bidModel = (BidModel) other;
            return Intrinsics.areEqual(this.id, bidModel.id) && Intrinsics.areEqual(this.impid, bidModel.impid) && Double.compare(this.price, bidModel.price) == 0 && Intrinsics.areEqual(this.burl, bidModel.burl) && Intrinsics.areEqual(this.crid, bidModel.crid) && Intrinsics.areEqual(this.adm, bidModel.adm) && this.mtype == bidModel.mtype && Intrinsics.areEqual(this.ext, bidModel.ext);
        }

        public int hashCode() {
            return (((((((((((((this.id.hashCode() * 31) + this.impid.hashCode()) * 31) + Double.hashCode(this.price)) * 31) + this.burl.hashCode()) * 31) + this.crid.hashCode()) * 31) + this.adm.hashCode()) * 31) + Integer.hashCode(this.mtype)) * 31) + this.ext.hashCode();
        }

        @NotNull
        public String toString() {
            return "BidModel(id=" + this.id + ", impid=" + this.impid + ", price=" + this.price + ", burl=" + this.burl + ", crid=" + this.crid + ", adm=" + this.adm + ", mtype=" + this.mtype + ", ext=" + this.ext + ')';
        }

        public BidModel(@NotNull String id, @NotNull String impid, double d, @NotNull String burl, @NotNull String crid, @NotNull String adm, int i, @NotNull ExtensionModel ext) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(impid, "impid");
            Intrinsics.checkNotNullParameter(burl, "burl");
            Intrinsics.checkNotNullParameter(crid, "crid");
            Intrinsics.checkNotNullParameter(adm, "adm");
            Intrinsics.checkNotNullParameter(ext, "ext");
            this.id = id;
            this.impid = impid;
            this.price = d;
            this.burl = burl;
            this.crid = crid;
            this.adm = adm;
            this.mtype = i;
            this.ext = ext;
        }

        public /* synthetic */ BidModel(String str, String str2, double d, String str3, String str4, String str5, int i, ExtensionModel extensionModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) == 0 ? str5 : "", (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? new ExtensionModel(null, null, null, null, null, null, null, null, 0, null, null, null, null, 8191, null) : extensionModel);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0005\u0012\b\b\u0002\u0010&\u001a\u00020\u0002\u0012\b\b\u0002\u0010+\u001a\u00020'\u0012\b\b\u0002\u0010/\u001a\u00020,\u0012\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b¢\u0006\u0004\b1\u00102J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0017\u0010\u0004R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u0004R\u0017\u0010$\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010+\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b \u0010*R\u0017\u0010/\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b%\u0010.R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b(\u0010\u001e¨\u00063"}, d2 = {"Lcom/chartboost/sdk/impl/x7$b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "impressionid", "b", "e", "crtype", "c", "adId", "d", "cgn", "l", "template", "m", "videoUrl", "", "g", "Ljava/util/List;", "()Ljava/util/List;", "imptrackers", CmcdData.STREAMING_FORMAT_HLS, "i", "params", "I", "clkp", "j", "baseUrl", "Lcom/chartboost/sdk/impl/s6;", "k", "Lcom/chartboost/sdk/impl/s6;", "()Lcom/chartboost/sdk/impl/s6;", "infoIcon", "Lcom/chartboost/sdk/impl/b9;", "Lcom/chartboost/sdk/impl/b9;", "()Lcom/chartboost/sdk/impl/b9;", "renderEngine", "scripts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;Lcom/chartboost/sdk/impl/s6;Lcom/chartboost/sdk/impl/b9;Ljava/util/List;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.x7$b, reason: from toString */
    public static final /* data */ class ExtensionModel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String impressionid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String crtype;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String adId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String cgn;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String template;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String videoUrl;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> imptrackers;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String params;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int clkp;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final String baseUrl;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final InfoIcon infoIcon;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final b9 renderEngine;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> scripts;

        public ExtensionModel() {
            this(null, null, null, null, null, null, null, null, 0, null, null, null, null, 8191, null);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAdId() {
            return this.adId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getCgn() {
            return this.cgn;
        }

        /* renamed from: d, reason: from getter */
        public final int getClkp() {
            return this.clkp;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getCrtype() {
            return this.crtype;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtensionModel)) {
                return false;
            }
            ExtensionModel extensionModel = (ExtensionModel) other;
            return Intrinsics.areEqual(this.impressionid, extensionModel.impressionid) && Intrinsics.areEqual(this.crtype, extensionModel.crtype) && Intrinsics.areEqual(this.adId, extensionModel.adId) && Intrinsics.areEqual(this.cgn, extensionModel.cgn) && Intrinsics.areEqual(this.template, extensionModel.template) && Intrinsics.areEqual(this.videoUrl, extensionModel.videoUrl) && Intrinsics.areEqual(this.imptrackers, extensionModel.imptrackers) && Intrinsics.areEqual(this.params, extensionModel.params) && this.clkp == extensionModel.clkp && Intrinsics.areEqual(this.baseUrl, extensionModel.baseUrl) && Intrinsics.areEqual(this.infoIcon, extensionModel.infoIcon) && this.renderEngine == extensionModel.renderEngine && Intrinsics.areEqual(this.scripts, extensionModel.scripts);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getImpressionid() {
            return this.impressionid;
        }

        @NotNull
        public final List<String> g() {
            return this.imptrackers;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final InfoIcon getInfoIcon() {
            return this.infoIcon;
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.impressionid.hashCode() * 31) + this.crtype.hashCode()) * 31) + this.adId.hashCode()) * 31) + this.cgn.hashCode()) * 31) + this.template.hashCode()) * 31) + this.videoUrl.hashCode()) * 31) + this.imptrackers.hashCode()) * 31) + this.params.hashCode()) * 31) + Integer.hashCode(this.clkp)) * 31) + this.baseUrl.hashCode()) * 31) + this.infoIcon.hashCode()) * 31) + this.renderEngine.hashCode()) * 31) + this.scripts.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getParams() {
            return this.params;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final b9 getRenderEngine() {
            return this.renderEngine;
        }

        @NotNull
        public final List<String> k() {
            return this.scripts;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final String getTemplate() {
            return this.template;
        }

        @NotNull
        /* renamed from: m, reason: from getter */
        public final String getVideoUrl() {
            return this.videoUrl;
        }

        @NotNull
        public String toString() {
            return "ExtensionModel(impressionid=" + this.impressionid + ", crtype=" + this.crtype + ", adId=" + this.adId + ", cgn=" + this.cgn + ", template=" + this.template + ", videoUrl=" + this.videoUrl + ", imptrackers=" + this.imptrackers + ", params=" + this.params + ", clkp=" + this.clkp + ", baseUrl=" + this.baseUrl + ", infoIcon=" + this.infoIcon + ", renderEngine=" + this.renderEngine + ", scripts=" + this.scripts + ')';
        }

        public ExtensionModel(@NotNull String impressionid, @NotNull String crtype, @NotNull String adId, @NotNull String cgn, @NotNull String template, @NotNull String videoUrl, @NotNull List<String> imptrackers, @NotNull String params, int i, @NotNull String baseUrl, @NotNull InfoIcon infoIcon, @NotNull b9 renderEngine, @NotNull List<String> scripts) {
            Intrinsics.checkNotNullParameter(impressionid, "impressionid");
            Intrinsics.checkNotNullParameter(crtype, "crtype");
            Intrinsics.checkNotNullParameter(adId, "adId");
            Intrinsics.checkNotNullParameter(cgn, "cgn");
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            Intrinsics.checkNotNullParameter(imptrackers, "imptrackers");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(infoIcon, "infoIcon");
            Intrinsics.checkNotNullParameter(renderEngine, "renderEngine");
            Intrinsics.checkNotNullParameter(scripts, "scripts");
            this.impressionid = impressionid;
            this.crtype = crtype;
            this.adId = adId;
            this.cgn = cgn;
            this.template = template;
            this.videoUrl = videoUrl;
            this.imptrackers = imptrackers;
            this.params = params;
            this.clkp = i;
            this.baseUrl = baseUrl;
            this.infoIcon = infoIcon;
            this.renderEngine = renderEngine;
            this.scripts = scripts;
        }

        public /* synthetic */ ExtensionModel(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, int i, String str8, InfoIcon infoIcon, b9 b9Var, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list, (i2 & 128) == 0 ? str7 : "", (i2 & 256) != 0 ? b3.CLICK_PREFERENCE_EMBEDDED.getValue() : i, (i2 & 512) != 0 ? "https://live.chartboost.com" : str8, (i2 & 1024) != 0 ? new InfoIcon(null, null, null, null, null, null, 63, null) : infoIcon, (i2 & 2048) != 0 ? b9.UNKNOWN : b9Var, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u001e¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0004\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004\"\u0004\b\u0018\u0010\u0010R\"\u0010\u001d\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0010R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"\"\u0004\b#\u0010$R(\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b\f\u0010\"\"\u0004\b(\u0010$R\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020&0*8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010+¨\u0006/"}, d2 = {"Lcom/chartboost/sdk/impl/x7$c;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "id", "b", "getNbr", "setNbr", "nbr", "c", "getCurrency", "setCurrency", "currency", "d", "getBidId", "setBidId", "bidId", "", "Lcom/chartboost/sdk/impl/x7$d;", "e", "Ljava/util/List;", "()Ljava/util/List;", "setSeatbidList", "(Ljava/util/List;)V", "seatbidList", "Lcom/chartboost/sdk/impl/c1;", "f", "setAssets", "assets", "", "()Ljava/util/Map;", "assetsAsMap", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nOpenRTBAdUnitParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenRTBAdUnitParser.kt\ncom/chartboost/sdk/internal/AdUnitManager/parsers/OpenRTBAdUnitParser$OpenRTBModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,275:1\n1194#2,2:276\n1222#2,4:278\n*S KotlinDebug\n*F\n+ 1 OpenRTBAdUnitParser.kt\ncom/chartboost/sdk/internal/AdUnitManager/parsers/OpenRTBAdUnitParser$OpenRTBModel\n*L\n240#1:276,2\n240#1:278,4\n*E\n"})
    /* renamed from: com.chartboost.sdk.impl.x7$c, reason: from toString */
    public static final /* data */ class OpenRTBModel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public String nbr;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public String currency;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public String bidId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public List<SeatbidModel> seatbidList;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public List<? extends c1> assets;

        public OpenRTBModel() {
            this(null, null, null, null, null, null, 63, null);
        }

        @NotNull
        public final List<c1> a() {
            return this.assets;
        }

        @NotNull
        public final Map<String, c1> b() {
            List<? extends c1> list = this.assets;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((c1) obj).b, obj);
            }
            return MapsKt.toMutableMap(linkedHashMap);
        }

        @NotNull
        public final List<SeatbidModel> c() {
            return this.seatbidList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenRTBModel)) {
                return false;
            }
            OpenRTBModel openRTBModel = (OpenRTBModel) other;
            return Intrinsics.areEqual(this.id, openRTBModel.id) && Intrinsics.areEqual(this.nbr, openRTBModel.nbr) && Intrinsics.areEqual(this.currency, openRTBModel.currency) && Intrinsics.areEqual(this.bidId, openRTBModel.bidId) && Intrinsics.areEqual(this.seatbidList, openRTBModel.seatbidList) && Intrinsics.areEqual(this.assets, openRTBModel.assets);
        }

        public int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.nbr.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.bidId.hashCode()) * 31) + this.seatbidList.hashCode()) * 31) + this.assets.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenRTBModel(id=" + this.id + ", nbr=" + this.nbr + ", currency=" + this.currency + ", bidId=" + this.bidId + ", seatbidList=" + this.seatbidList + ", assets=" + this.assets + ')';
        }

        public OpenRTBModel(@NotNull String id, @NotNull String nbr, @NotNull String currency, @NotNull String bidId, @NotNull List<SeatbidModel> seatbidList, @NotNull List<? extends c1> assets) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nbr, "nbr");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(bidId, "bidId");
            Intrinsics.checkNotNullParameter(seatbidList, "seatbidList");
            Intrinsics.checkNotNullParameter(assets, "assets");
            this.id = id;
            this.nbr = nbr;
            this.currency = currency;
            this.bidId = bidId;
            this.seatbidList = seatbidList;
            this.assets = assets;
        }

        public /* synthetic */ OpenRTBModel(String str, String str2, String str3, String str4, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "USD" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/chartboost/sdk/impl/x7$d;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSeat", "seat", "", "Lcom/chartboost/sdk/impl/x7$a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "bidList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    /* renamed from: com.chartboost.sdk.impl.x7$d, reason: from toString */
    public static final /* data */ class SeatbidModel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String seat;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<BidModel> bidList;

        public SeatbidModel() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        public final List<BidModel> a() {
            return this.bidList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatbidModel)) {
                return false;
            }
            SeatbidModel seatbidModel = (SeatbidModel) other;
            return Intrinsics.areEqual(this.seat, seatbidModel.seat) && Intrinsics.areEqual(this.bidList, seatbidModel.bidList);
        }

        public int hashCode() {
            return (this.seat.hashCode() * 31) + this.bidList.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatbidModel(seat=" + this.seat + ", bidList=" + this.bidList + ')';
        }

        public SeatbidModel(@NotNull String seat, @NotNull List<BidModel> bidList) {
            Intrinsics.checkNotNullParameter(seat, "seat");
            Intrinsics.checkNotNullParameter(bidList, "bidList");
            this.seat = seat;
            this.bidList = bidList;
        }

        public /* synthetic */ SeatbidModel(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    public x7(@NotNull n1 base64Wrapper) {
        Intrinsics.checkNotNullParameter(base64Wrapper, "base64Wrapper");
        this.base64Wrapper = base64Wrapper;
    }

    public final String a(u uVar) {
        if (Intrinsics.areEqual(uVar, u.b.g)) {
            return "true";
        }
        if (Intrinsics.areEqual(uVar, u.c.g) || Intrinsics.areEqual(uVar, u.a.g)) {
            return "false";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final InfoIcon b(JSONObject infoIcon) throws JSONException {
        InfoIcon.DoubleSize doubleSizeC;
        InfoIcon.DoubleSize doubleSizeC2;
        InfoIcon.DoubleSize doubleSizeC3;
        String strOptString = infoIcon.optString("imageurl");
        Intrinsics.checkNotNullExpressionValue(strOptString, "infoIcon.optString(\"imageurl\")");
        String strOptString2 = infoIcon.optString("clickthroughurl");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "infoIcon.optString(\"clickthroughurl\")");
        InfoIcon.b bVarA = InfoIcon.b.INSTANCE.a(infoIcon.optInt(com.thinkup.expressad.foundation.on.on.o.m.nom));
        JSONObject jSONObjectOptJSONObject = infoIcon.optJSONObject("margin");
        InfoIcon.DoubleSize doubleSize = (jSONObjectOptJSONObject == null || (doubleSizeC3 = c(jSONObjectOptJSONObject)) == null) ? new InfoIcon.DoubleSize(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 3, null) : doubleSizeC3;
        JSONObject jSONObjectOptJSONObject2 = infoIcon.optJSONObject("padding");
        InfoIcon.DoubleSize doubleSize2 = (jSONObjectOptJSONObject2 == null || (doubleSizeC2 = c(jSONObjectOptJSONObject2)) == null) ? new InfoIcon.DoubleSize(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 3, null) : doubleSizeC2;
        JSONObject jSONObjectOptJSONObject3 = infoIcon.optJSONObject("size");
        return new InfoIcon(strOptString, strOptString2, bVarA, doubleSize, doubleSize2, (jSONObjectOptJSONObject3 == null || (doubleSizeC = c(jSONObjectOptJSONObject3)) == null) ? new InfoIcon.DoubleSize(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 3, null) : doubleSizeC);
    }

    public final SeatbidModel c(List<SeatbidModel> list) {
        SeatbidModel seatbidModel = (SeatbidModel) CollectionsKt.firstOrNull((List) list);
        if (seatbidModel != null) {
            return seatbidModel;
        }
        return new SeatbidModel(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final OpenRTBModel d(JSONObject response) throws JSONException {
        List<JSONObject> listAsList;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = response.optJSONArray("seatbid");
        ExtensionModel extensionModel = new ExtensionModel(null, null, null, null, null, null, null, null, 0, null, null, null, null, 8191, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (jSONArrayOptJSONArray != null && (listAsList = b5.asList(jSONArrayOptJSONArray)) != null) {
            for (JSONObject jSONObject : listAsList) {
                String seat = jSONObject.optString("seat");
                JSONArray bidArray = jSONObject.optJSONArray("bid");
                if (bidArray != null) {
                    Intrinsics.checkNotNullExpressionValue(bidArray, "bidArray");
                    List<JSONObject> listAsList2 = b5.asList(bidArray);
                    if (listAsList2 != null) {
                        for (JSONObject jSONObject2 : listAsList2) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("ext");
                            if (jSONObjectOptJSONObject != null) {
                                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(\"ext\")");
                                extensionModel = a(jSONObjectOptJSONObject);
                                c1 c1VarA = a(extensionModel.getTemplate());
                                if (c1VarA != null) {
                                    arrayList.add(c1VarA);
                                }
                            }
                            arrayList2.add(a(jSONObject2, extensionModel));
                        }
                    }
                }
                Intrinsics.checkNotNullExpressionValue(seat, "seat");
                arrayList3.add(new SeatbidModel(seat, arrayList2));
            }
        }
        return a(response, arrayList3, arrayList);
    }

    public final InfoIcon.DoubleSize c(JSONObject sizedouble) throws JSONException {
        return new InfoIcon.DoubleSize(sizedouble.optDouble(SRStrategy.MEDIAINFO_KEY_WIDTH), sizedouble.optDouble(CmcdData.STREAMING_FORMAT_HLS));
    }

    public final void a(Map<String, String> map, BidModel bidModel, u uVar) {
        map.put("{% encoding %}", TTVideoEngineInterface.PLAY_API_KEY_BASE64);
        map.put("{% adm %}", bidModel.getAdm());
        map.put("{{ ad_type }}", b(uVar));
        map.put("{{ show_close_button }}", a(uVar));
        map.put("{{ preroll_popup }}", "false");
        map.put("{{ post_video_reward_toaster_enabled }}", "false");
        if (Intrinsics.areEqual(uVar, u.a.g)) {
            map.put("{% is_banner %}", "true");
        }
    }

    public final String b(u adType) {
        if (Intrinsics.areEqual(adType, u.a.g)) {
            return "10";
        }
        if (Intrinsics.areEqual(adType, u.b.g)) {
            return "8";
        }
        if (Intrinsics.areEqual(adType, u.c.g)) {
            return "9";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ExtensionModel a(JSONObject ext) throws JSONException {
        List listEmptyList;
        List listEmptyList2;
        InfoIcon infoIconB;
        String strOptString = ext.optString("impressionid");
        Intrinsics.checkNotNullExpressionValue(strOptString, "ext.optString(\"impressionid\")");
        String strOptString2 = ext.optString("crtype");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "ext.optString(\"crtype\")");
        String strOptString3 = ext.optString("adId");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "ext.optString(\"adId\")");
        String strOptString4 = ext.optString("cgn");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "ext.optString(\"cgn\")");
        String string = ext.getString("template");
        Intrinsics.checkNotNullExpressionValue(string, "ext.getString(\"template\")");
        String strOptString5 = ext.optString("videoUrl");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "ext.optString(\"videoUrl\")");
        JSONArray jSONArrayOptJSONArray = ext.optJSONArray("imptrackers");
        if (jSONArrayOptJSONArray == null || (listEmptyList = b5.asList(jSONArrayOptJSONArray)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        String strOptString6 = ext.optString("params");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "ext.optString(\"params\")");
        int iOptInt = ext.optInt("clkp");
        String strOptString7 = ext.optString("baseurl");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "ext.optString(BASE_URL_JSON_FIELD)");
        JSONObject jSONObjectOptJSONObject = ext.optJSONObject("infoicon");
        InfoIcon infoIcon = (jSONObjectOptJSONObject == null || (infoIconB = b(jSONObjectOptJSONObject)) == null) ? new InfoIcon(null, null, null, null, null, null, 63, null) : infoIconB;
        b9 b9VarA = b9.INSTANCE.a(ext.optString("renderingengine"));
        JSONArray jSONArrayOptJSONArray2 = ext.optJSONArray("scripts");
        if (jSONArrayOptJSONArray2 == null || (listEmptyList2 = b5.asList(jSONArrayOptJSONArray2)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return new ExtensionModel(strOptString, strOptString2, strOptString3, strOptString4, string, strOptString5, list, strOptString6, iOptInt, strOptString7, infoIcon, b9VarA, listEmptyList2);
    }

    public final BidModel b(List<BidModel> list) {
        BidModel bidModel = (BidModel) CollectionsKt.firstOrNull((List) list);
        if (bidModel != null) {
            return bidModel;
        }
        return new BidModel(null, null, AudioStats.AUDIO_AMPLITUDE_NONE, null, null, null, 0, null, 255, null);
    }

    public final c1 a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strSubstring = str.substring(StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return new c1("html", strSubstring, str);
    }

    public final c1 a(List<? extends c1> list) {
        c1 c1Var = (c1) CollectionsKt.firstOrNull((List) list);
        return c1Var == null ? new c1("", "", "") : c1Var;
    }

    @NotNull
    public final AdUnit a(@NotNull u adType, @Nullable JSONObject response) throws JSONException {
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (response != null) {
            OpenRTBModel openRTBModelD = d(response);
            BidModel bidModelB = b(c(openRTBModelD.c()).a());
            ExtensionModel ext = bidModelB.getExt();
            c1 c1VarA = a(openRTBModelD.a());
            Map<String, c1> mapB = openRTBModelD.b();
            mapB.put("body", c1VarA);
            String videoUrl = ext.getVideoUrl();
            String strA = f0.a(videoUrl);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("imptrackers", ext.g());
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            a(linkedHashMap2, bidModelB, adType);
            return new AdUnit("", ext.getAdId(), ext.getBaseUrl(), ext.getImpressionid(), ext.getInfoIcon(), ext.getCgn(), "", ext.getCrtype(), mapB, videoUrl, strA, "", "", "", 0, "", "dummy_template", c1VarA, linkedHashMap2, ext.getRenderEngine(), ext.k(), linkedHashMap, bidModelB.getAdm(), ext.getParams(), f0.a(bidModelB.getMtype()), b3.INSTANCE.a(ext.getClkp()), this.base64Wrapper.b(bidModelB.getAdm()));
        }
        throw new JSONException("Missing response");
    }

    public final BidModel a(JSONObject bid, ExtensionModel ext) throws JSONException {
        String string = bid.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "bid.getString(\"id\")");
        String string2 = bid.getString("impid");
        Intrinsics.checkNotNullExpressionValue(string2, "bid.getString(\"impid\")");
        double d = bid.getDouble("price");
        String strOptString = bid.optString("burl");
        Intrinsics.checkNotNullExpressionValue(strOptString, "bid.optString(\"burl\")");
        String strOptString2 = bid.optString(com.thinkup.expressad.foundation.on.on.o.m.no);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "bid.optString(\"crid\")");
        String strOptString3 = bid.optString("adm");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "bid.optString(\"adm\")");
        return new BidModel(string, string2, d, strOptString, strOptString2, strOptString3, bid.optInt(GearStrategyConsts.EV_MEDIA_TYPE), ext);
    }

    public final OpenRTBModel a(JSONObject response, List<SeatbidModel> seatbid, List<? extends c1> assets) throws JSONException {
        String string = response.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "response.getString(\"id\")");
        String strOptString = response.optString("nbr");
        Intrinsics.checkNotNullExpressionValue(strOptString, "response.optString(\"nbr\")");
        String strOptString2 = response.optString(BidResponsed.KEY_CUR, "USD");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "response.optString(\"cur\", \"USD\")");
        String strOptString3 = response.optString("bidid");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "response.optString(\"bidid\")");
        return new OpenRTBModel(string, strOptString, strOptString2, strOptString3, seatbid, assets);
    }
}
