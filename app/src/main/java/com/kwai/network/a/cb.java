package com.kwai.network.a;

import com.kwai.network.a.hb;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class cb extends ni {
    public final /* synthetic */ hb.a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(String str, int i, hb.a aVar) {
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
        String string = obj2 != null ? obj2.toString() : null;
        if (string == null) {
            string = "";
        }
        hb hbVar = hb.this;
        Object objA = hbVar.a(string, false);
        String string2 = objA != null ? objA.toString() : null;
        hbVar.a.put(str, string2 != null ? string2 : "");
        return "key: " + str + " value: " + string;
    }
}
