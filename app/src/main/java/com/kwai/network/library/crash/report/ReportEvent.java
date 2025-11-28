package com.kwai.network.library.crash.report;

import androidx.annotation.Keep;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.ss.ttvideoengine.net.DNSParser;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ReportEvent implements a9, Serializable {
    public long a;
    public long b;
    public String c;
    public CommonPackage d;
    public StatPackage e;

    public static class AppPackage implements a9, Serializable {
        public int a;
        public String b;
        public String c;
        public String d;
        public int e;
        public String f;
        public String g;

        @Keep
        public AppPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.a(jSONObject, "platform", this.a);
            f.b(jSONObject, "language", this.b);
            f.b(jSONObject, "channel", this.c);
            f.b(jSONObject, "versionName", this.d);
            f.a(jSONObject, "versionCode", this.e);
            f.b(jSONObject, HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.f);
            f.b(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PRODUCTNAME, this.g);
            return jSONObject;
        }
    }

    public static class CommonPackage implements a9, Serializable {
        public IdentityPackage a;
        public AppPackage b;
        public DevicePackage c;
        public NetworkPackage d;
        public LocationPackage e;
        public ArrayList<Experiment> f;
        public String g;
        public String h;

        @Keep
        public CommonPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            f.a(jSONObject, "identityPackage", (a9) this.a);
            f.a(jSONObject, "appPackage", (a9) this.b);
            f.a(jSONObject, "devicePackage", (a9) this.c);
            f.a(jSONObject, "networkPackage", (a9) this.d);
            f.a(jSONObject, "locationPackage", (a9) this.e);
            f.a(jSONObject, "experiment", (List<?>) this.f);
            f.b(jSONObject, "sdkVersion", this.g);
            f.b(jSONObject, "serviceName", this.h);
            return jSONObject;
        }
    }

    public static class CustomStatEvent implements a9, Serializable {
        @Keep
        public CustomStatEvent() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, "key", null);
            f.b(jSONObject, "value", null);
            return jSONObject;
        }
    }

    public static class DevicePackage implements a9, Serializable {
        public String a;
        public String b;
        public String c;

        @Keep
        public DevicePackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, this.a);
            f.b(jSONObject, "model", this.b);
            f.b(jSONObject, "ua", this.c);
            return jSONObject;
        }
    }

    public static class ExceptionEvent implements a9, Serializable {
        public int a;
        public String b;
        public UrlPackage c;

        @Keep
        public ExceptionEvent() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            f.a(jSONObject, "type", this.a);
            f.b(jSONObject, PglCryptUtils.KEY_MESSAGE, this.b);
            f.a(jSONObject, "urlPackage", (a9) this.c);
            f.b(jSONObject, "flag", null);
            return jSONObject;
        }
    }

    public static class Experiment implements a9, Serializable {
        @Keep
        public Experiment() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, "name", null);
            f.b(jSONObject, "value", null);
            return jSONObject;
        }
    }

    public static class IdentityPackage implements a9, Serializable {
        public String a;

        @Keep
        public IdentityPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            String str;
            JSONObject jSONObject = new JSONObject();
            try {
                str = new String(f.d(new String(f.d("WkdWMmFXTmxTV1E9"))));
            } catch (Exception unused) {
                str = "";
            }
            f.b(jSONObject, str, this.a);
            f.a(jSONObject, "userId", 0L);
            f.b(jSONObject, "iuId", null);
            f.b(jSONObject, "globalId", null);
            f.b(jSONObject, "unionId", null);
            f.b(jSONObject, "randomDeviceId", null);
            f.b(jSONObject, "deviceIdTag", null);
            return jSONObject;
        }
    }

    public static class LaunchEvent implements a9, Serializable {
        public int a;
        public boolean b;
        public int c;

        @Keep
        public LaunchEvent() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.a(jSONObject, "source", this.a);
            f.a(jSONObject, "cold", this.b);
            f.a(jSONObject, "timeCost", 0L);
            f.a(jSONObject, "mode", this.c);
            return jSONObject;
        }
    }

    public static class LocationPackage implements a9, Serializable {
        public String a;
        public double b;
        public double c;

        @Keep
        public LocationPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, "country", this.a);
            f.b(jSONObject, "province", null);
            f.b(jSONObject, "city", null);
            f.b(jSONObject, "county", null);
            f.b(jSONObject, "street", null);
            f.a(jSONObject, "latitude", this.b);
            f.a(jSONObject, "longitude", this.c);
            return jSONObject;
        }
    }

    public static class NetworkPackage implements a9, Serializable {
        public int a;
        public String b;

        @Keep
        public NetworkPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.a(jSONObject, "type", this.a);
            f.b(jSONObject, "isp", null);
            f.b(jSONObject, DNSParser.DNS_RESULT_IP, this.b);
            return jSONObject;
        }
    }

    public static class StatPackage implements a9, Serializable {
        public LaunchEvent a;
        public ExceptionEvent b;

        @Keep
        public StatPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            LaunchEvent launchEvent = this.a;
            if (launchEvent != null) {
                f.a(jSONObject, "launchEvent", (a9) launchEvent);
            }
            f.a(jSONObject, "exceptionEvent", (a9) this.b);
            f.a(jSONObject, "customStatEvent", (a9) null);
            return jSONObject;
        }
    }

    public static class UrlPackage implements a9, Serializable {
        @Keep
        public UrlPackage() {
        }

        @Override // com.kwai.network.a.a9
        public void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.a9
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, "page", null);
            f.b(jSONObject, "params", null);
            f.b(jSONObject, "identity", null);
            f.a(jSONObject, "pageType", 0);
            return jSONObject;
        }
    }

    @Keep
    public ReportEvent() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "clientTimestamp", this.a);
        f.a(jSONObject, "clientIncrementId", this.b);
        f.b(jSONObject, JsonStorageKeyNames.SESSION_ID_KEY, this.c);
        f.a(jSONObject, "statPackage", (a9) this.e);
        f.a(jSONObject, "commonPackage", (a9) this.d);
        return jSONObject;
    }
}
