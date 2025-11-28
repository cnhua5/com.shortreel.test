package com.chartboost.heliumsdk.utils;

import android.net.Uri;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/chartboost/heliumsdk/utils/MacroHelper;", "", "timestamp", "", "customData", "", "adRevenue", "", "cpmPrice", "networkName", "(JLjava/lang/String;DDLjava/lang/String;)V", "prettyPrintDouble", "value", "useNullValues", "", "replaceMacros", "data", "urlEncode", "Companion", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MacroHelper {

    @NotNull
    private static final String AD_REVENUE_MACRO = "%%AD_REVENUE%%";

    @NotNull
    private static final String CPM_PRICE_MACRO = "%%CPM_PRICE%%";

    @NotNull
    private static final String CUSTOM_DATA_MACRO = "%%CUSTOM_DATA%%";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String NETWORK_NAME_MACRO = "%%NETWORK_NAME%%";

    @NotNull
    private static final String SDK_TIMESTAMP_MACRO = "%%SDK_TIMESTAMP%%";
    private final double adRevenue;
    private final double cpmPrice;

    @Nullable
    private final String customData;

    @NotNull
    private final String networkName;
    private final long timestamp;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/chartboost/heliumsdk/utils/MacroHelper$Companion;", "", "()V", "AD_REVENUE_MACRO", "", "CPM_PRICE_MACRO", "CUSTOM_DATA_MACRO", "NETWORK_NAME_MACRO", "SDK_TIMESTAMP_MACRO", "scrubNulls", "", "json", "Lorg/json/JSONObject;", "scrubNullsJsonArray", "array", "Lorg/json/JSONArray;", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void scrubNullsJsonArray(JSONArray array) {
            int i = 0;
            while (i < array.length()) {
                Object objOpt = array.opt(i);
                if (objOpt == null || JSONObject.NULL.equals(objOpt)) {
                    array.remove(i);
                } else {
                    if (objOpt instanceof JSONObject) {
                        scrubNulls((JSONObject) objOpt);
                    } else if (objOpt instanceof JSONArray) {
                        scrubNullsJsonArray((JSONArray) objOpt);
                    }
                    i++;
                }
            }
        }

        public final void scrubNulls(@NotNull JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Iterator<String> itKeys = json.keys();
            while (itKeys.hasNext()) {
                Object objOpt = json.opt(itKeys.next());
                if (objOpt == null || JSONObject.NULL.equals(objOpt)) {
                    itKeys.remove();
                } else if (objOpt instanceof JSONObject) {
                    scrubNulls((JSONObject) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    scrubNullsJsonArray((JSONArray) objOpt);
                }
            }
        }

        private Companion() {
        }
    }

    public MacroHelper(long j, @Nullable String str, double d, double d2, @NotNull String networkName) {
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        this.timestamp = j;
        this.customData = str;
        this.adRevenue = d;
        this.cpmPrice = d2;
        this.networkName = networkName;
    }

    private final String prettyPrintDouble(double value, boolean useNullValues) {
        return (Double.isNaN(value) || Double.isInfinite(value)) ? useNullValues ? AbstractJsonLexerKt.NULL : "" : String.valueOf(value);
    }

    public static /* synthetic */ String replaceMacros$default(MacroHelper macroHelper, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return macroHelper.replaceMacros(str, z);
    }

    @NotNull
    public final String replaceMacros(@NotNull String data, boolean urlEncode) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strReplace$default = StringsKt.replace$default(data, SDK_TIMESTAMP_MACRO, String.valueOf(this.timestamp), false, 4, (Object) null);
        String strEncode = this.customData;
        if (urlEncode) {
            strEncode = Uri.encode(strEncode);
        }
        String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strReplace$default, CUSTOM_DATA_MACRO, strEncode == null ? "" : strEncode, false, 4, (Object) null), AD_REVENUE_MACRO, prettyPrintDouble(this.adRevenue, !urlEncode), false, 4, (Object) null), CPM_PRICE_MACRO, prettyPrintDouble(this.cpmPrice, !urlEncode), false, 4, (Object) null);
        String strEncode2 = this.networkName;
        if (urlEncode) {
            strEncode2 = Uri.encode(strEncode2);
        }
        return StringsKt.replace$default(strReplace$default2, NETWORK_NAME_MACRO, strEncode2 == null ? "" : strEncode2, false, 4, (Object) null);
    }
}
