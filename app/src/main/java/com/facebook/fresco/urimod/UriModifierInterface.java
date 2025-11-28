package com.facebook.fresco.urimod;

import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface;", "", "ModificationResult", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface UriModifierInterface {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "", "", "toString", "()Ljava/lang/String;", "oOooOęoOooOၑę", "Ljava/lang/String;", IStrategyStateSupplier.KEY_INFO_COMMENT, "Disabled", "Modified", "FallbackToOriginalUrl", "Unmodified", "FallbackToMbpMemoryCache", "FallbackToMbpDiskCache", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Disabled;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpDiskCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpMemoryCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToOriginalUrl;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Unmodified;", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ModificationResult {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
        public final String comment;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Disabled;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Disabled extends ModificationResult {
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpDiskCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "oOoooĚoOoooюĚ", "Z", "isBestSize", "()Z", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class FallbackToMbpDiskCache extends ModificationResult {

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata and from toString */
            public final boolean isBestSize;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FallbackToMbpDiskCache) && this.isBestSize == ((FallbackToMbpDiskCache) other).isBestSize;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isBestSize);
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* renamed from: toString */
            public String getComment() {
                return "FallbackToMbpDiskCache(isBestSize=" + this.isBestSize + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpMemoryCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "oOoooĚoOoooюĚ", "Ljava/lang/String;", "isBestSize", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class FallbackToMbpMemoryCache extends ModificationResult {

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata and from toString */
            public final String isBestSize;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FallbackToMbpMemoryCache) && Intrinsics.areEqual(this.isBestSize, ((FallbackToMbpMemoryCache) other).isBestSize);
            }

            public int hashCode() {
                return this.isBestSize.hashCode();
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* renamed from: toString */
            public String getComment() {
                return "FallbackToMbpMemoryCache(isBestSize=" + this.isBestSize + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToOriginalUrl;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "oOoooĚoOoooюĚ", "Ljava/lang/Integer;", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "bestAllowlistedSize", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class FallbackToOriginalUrl extends ModificationResult {

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata and from toString */
            public final Integer bestAllowlistedSize;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FallbackToOriginalUrl) && Intrinsics.areEqual(this.bestAllowlistedSize, ((FallbackToOriginalUrl) other).bestAllowlistedSize);
            }

            public int hashCode() {
                Integer num = this.bestAllowlistedSize;
                if (num == null) {
                    return 0;
                }
                return num.hashCode();
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* renamed from: toString */
            public String getComment() {
                return "FallbackToOriginalUrl(bestAllowlistedSize=" + this.bestAllowlistedSize + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "ModifiedToAllowlistedSize", "ModifiedToMaxDimens", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToAllowlistedSize;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToMaxDimens;", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class Modified extends ModificationResult {

            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToAllowlistedSize;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class ModifiedToAllowlistedSize extends Modified {
            }

            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToMaxDimens;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class ModifiedToMaxDimens extends Modified {
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Unmodified;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "oOoooĚoOoooюĚ", "Ljava/lang/String;", "getReason", "reason", "oOoOŞoOoO๓Ş", "Ljava/lang/Integer;", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "bestAllowlistedSize", "urimod_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Unmodified extends ModificationResult {

            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata and from toString */
            public final Integer bestAllowlistedSize;

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata and from toString */
            public final String reason;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unmodified)) {
                    return false;
                }
                Unmodified unmodified = (Unmodified) other;
                return Intrinsics.areEqual(this.reason, unmodified.reason) && Intrinsics.areEqual(this.bestAllowlistedSize, unmodified.bestAllowlistedSize);
            }

            public int hashCode() {
                int iHashCode = this.reason.hashCode() * 31;
                Integer num = this.bestAllowlistedSize;
                return iHashCode + (num == null ? 0 : num.hashCode());
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* renamed from: toString */
            public String getComment() {
                return "Unmodified(reason=" + this.reason + ", bestAllowlistedSize=" + this.bestAllowlistedSize + ")";
            }
        }

        /* renamed from: toString, reason: from getter */
        public String getComment() {
            return this.comment;
        }
    }
}
