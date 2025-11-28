package com.kwai.network.a;

import com.kwai.network.a.hb;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ab extends ni {
    public final /* synthetic */ hb.a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(String str, int i, hb.a aVar) {
        super(str, i, 0, 4);
        this.g0 = aVar;
    }

    @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
    @NotNull
    public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) throws JSONException {
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (str2 == null) {
            str2 = "";
        }
        hb hbVar = hb.this;
        hbVar.getClass();
        nd.a("ConditionScript", str + " find value is start");
        Object obj3 = hbVar.c;
        Object objB = obj3 != null ? aa.b(obj3, str) : null;
        String string = objB != null ? objB.toString() : null;
        JSONObject jSONObject = hbVar.a;
        if (string == null) {
            string = "";
        }
        jSONObject.put(str2, string);
        nd.a("ConditionScript", str + " find value is " + objB);
        return objB != null ? objB : "";
    }
}
