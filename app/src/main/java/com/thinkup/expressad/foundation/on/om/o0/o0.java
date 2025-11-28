package com.thinkup.expressad.foundation.on.om.o0;

import com.thinkup.expressad.foundation.on.om.n0;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0 extends oo<JSONObject> {
    private static final String n = "o0";

    public o0(int i, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<JSONObject> ooVar) {
        super(i, str, str2, ooVar);
    }

    @Override // com.thinkup.expressad.foundation.on.om.mm
    public final n0<JSONObject> o(com.thinkup.expressad.foundation.on.om.om.n nVar) {
        try {
            return nVar.o == 204 ? n0.o(new JSONObject(), nVar) : n0.o(new JSONObject(new String(nVar.m, com.thinkup.expressad.foundation.on.om.on.o0.o(nVar.o0))), nVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return n0.o(new com.thinkup.expressad.foundation.on.om.o.o(8, nVar));
        } catch (JSONException e2) {
            e2.getMessage();
            return n0.o(new com.thinkup.expressad.foundation.on.om.o.o(8, nVar));
        }
    }

    private o0(int i, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<JSONObject> ooVar, boolean z) {
        super(i, str, str2, ooVar, z);
    }
}
