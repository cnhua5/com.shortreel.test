package com.kwai.network.a;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/kwai/network/library/datamonitor/ScriptResult;", "", "json", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "getJson", "()Lorg/json/JSONObject;", "Match", "MisMatch", "Lcom/kwai/network/library/datamonitor/ScriptResult$MisMatch;", "Lcom/kwai/network/library/datamonitor/ScriptResult$Match;", "dataMonitor_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public abstract class kb {

    @NotNull
    public final JSONObject a;

    public static final class a extends kb {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull JSONObject json) {
            super(json, null);
            Intrinsics.checkNotNullParameter(json, "json");
        }
    }

    public static final class b extends kb {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull JSONObject json) {
            super(json, null);
            Intrinsics.checkNotNullParameter(json, "json");
        }
    }

    public kb(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public /* synthetic */ kb(JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject);
    }
}
