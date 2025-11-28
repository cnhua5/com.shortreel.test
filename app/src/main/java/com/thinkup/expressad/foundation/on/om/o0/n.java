package com.thinkup.expressad.foundation.on.om.o0;

import com.thinkup.expressad.foundation.on.om.n0;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class n extends oo<JSONArray> {
    private static final String n = "n";

    public n(int i, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<JSONArray> ooVar) {
        super(i, str, str2, ooVar);
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final n0<JSONArray> o(com.thinkup.expressad.foundation.on.om.om.n nVar) {
        try {
            return n0.o(new JSONArray(new String(nVar.m, com.thinkup.expressad.foundation.on.om.on.o0.o(nVar.o0))), nVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return n0.o(new com.thinkup.expressad.foundation.on.om.o.o(8, nVar));
        } catch (JSONException e2) {
            e2.getMessage();
            return n0.o(new com.thinkup.expressad.foundation.on.om.o.o(8, nVar));
        }
    }
}
