package com.tramini.plugin.o.m0;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    public static final String o = "o";

    /* renamed from: com.tramini.plugin.o.m0.o$o, reason: collision with other inner class name */
    public interface InterfaceC0641o {
        void o(com.tramini.plugin.o.o0.o oVar);
    }

    public static void o(final com.tramini.plugin.m.m mVar, final String str, final String str2, final String str3, final InterfaceC0641o interfaceC0641o) {
        if (mVar == null) {
            interfaceC0641o.o(null);
        } else {
            com.tramini.plugin.o.m0.m.o.o().o(new Runnable() { // from class: com.tramini.plugin.o.m0.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentHashMap<String, com.tramini.plugin.o.o0.n> concurrentHashMapOm;
                    com.tramini.plugin.o.o0.o oVarO = null;
                    try {
                        concurrentHashMapOm = mVar.om();
                    } catch (Throwable unused) {
                    }
                    if (concurrentHashMapOm == null) {
                        InterfaceC0641o interfaceC0641o2 = interfaceC0641o;
                        if (interfaceC0641o2 != null) {
                            interfaceC0641o2.o(null);
                            return;
                        }
                        return;
                    }
                    com.tramini.plugin.o.o0.n nVar = concurrentHashMapOm.get(TextUtils.equals(str, "33") ? "2" : str);
                    String str4 = nVar != null ? nVar.o0 : "";
                    if (TextUtils.isEmpty(str4)) {
                        InterfaceC0641o interfaceC0641o3 = interfaceC0641o;
                        if (interfaceC0641o3 != null) {
                            interfaceC0641o3.o(null);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str4);
                    String str5 = str;
                    int iHashCode = str5.hashCode();
                    if (iHashCode != 50) {
                        if (iHashCode != 56) {
                            if (iHashCode != 1572) {
                                if (iHashCode != 1632) {
                                    if (iHashCode != 1691) {
                                        if (iHashCode != 53) {
                                            if (iHashCode != 54) {
                                                if (iHashCode != 1606) {
                                                    if (iHashCode == 1607 && str5.equals("29")) {
                                                        oVarO = com.tramini.plugin.o.om.m0.o(jSONObject, nVar, str2);
                                                    }
                                                } else if (str5.equals("28")) {
                                                    oVarO = com.tramini.plugin.o.om.o0.o(jSONObject, nVar, str2);
                                                }
                                            } else if (str5.equals("6")) {
                                                oVarO = com.tramini.plugin.o.om.oo.o(jSONObject, nVar, str2, str3);
                                            }
                                        } else if (str5.equals("5")) {
                                            oVarO = com.tramini.plugin.o.om.m.o(jSONObject, nVar, str2, str3);
                                        }
                                    } else if (str5.equals("50")) {
                                        oVarO = com.tramini.plugin.o.om.on.o(jSONObject, nVar, str2);
                                    }
                                } else if (str5.equals("33")) {
                                    oVarO = com.tramini.plugin.o.om.o.o(jSONObject, nVar, str2, str3);
                                }
                            } else if (str5.equals("15")) {
                                oVarO = com.tramini.plugin.o.om.mo.o(jSONObject, nVar, str2);
                            }
                        } else if (str5.equals("8")) {
                            oVarO = com.tramini.plugin.o.om.n.o(jSONObject, nVar, str2);
                        }
                    } else if (str5.equals("2")) {
                        oVarO = com.tramini.plugin.o.om.o.o(jSONObject, nVar, str2, str3);
                    }
                    InterfaceC0641o interfaceC0641o4 = interfaceC0641o;
                    if (interfaceC0641o4 != null) {
                        interfaceC0641o4.o(oVarO);
                    }
                }
            });
        }
    }
}
