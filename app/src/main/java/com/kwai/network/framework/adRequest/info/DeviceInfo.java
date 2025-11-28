package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.kwai.network.a.h6;
import com.kwai.network.sdk.api.SdkConfig;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class DeviceInfo implements a9 {

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static String f13244OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public static String f13245OooooOoooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f13246O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f13247O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f13248O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String f13249O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String f13250O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public String f13251O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public String f13252O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String f13253O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public String f13254O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public String f13255O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public String f13256O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public String f13257O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String f13258O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public String f13259O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public String f13260O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public String f13261OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public String f13262OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public Integer f13263OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public Integer f13264Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public Integer f13265Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public Long f13266Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public String f13267Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public Long f13268Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public Integer f13269OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public Long f13270OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public String f13271OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String f13272OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public String f13273OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public String f13274OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public String f13275OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public JSONArray f13276Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public float f13277Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public boolean f13278Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public boolean f13279OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public long f13280Oooo0Oooo0;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public long f13281OoooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public GeoInfo f13282oOOoooOOoo;

    @Keep
    public DeviceInfo() {
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01b1  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.framework.adRequest.info.DeviceInfo m11888oOooOoOooO() {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.framework.adRequest.info.DeviceInfo.m11888oOooOoOooO():com.kwai.network.framework.adRequest.info.DeviceInfo");
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = "";
        JSONObject jSONObject = new JSONObject();
        GeoInfo geoInfo = this.f13282oOOoooOOoo;
        if (geoInfo != null) {
            f.a(jSONObject, "geo", geoInfo.toJson());
        }
        f.b(jSONObject, "ifa", this.f13246O000oO000o);
        f.a(jSONObject, "connectionType", this.f13247O00ooO00oo);
        f.b(jSONObject, "language", this.f13248O0O0oO0O0o);
        f.b(jSONObject, "model", this.f13249O0OOoO0OOo);
        f.b(jSONObject, "make", this.f13250O0Oo0O0Oo0);
        f.b(jSONObject, "vendor", this.f13251O0OooO0Ooo);
        f.b(jSONObject, "deviceNameMd5", this.f13252O0o00O0o00);
        f.b(jSONObject, h6.i(), this.f13253O0o0OO0o0O);
        try {
            str = new String(f.d(new String(f.d("WkhCcFpBPT0="))));
        } catch (Exception unused) {
            str = "";
        }
        f.b(jSONObject, str, this.f13254O0o0oO0o0o);
        try {
            str2 = new String(f.d(new String(f.d("WkhCcFpHMWtOUT09"))));
        } catch (Exception unused2) {
            str2 = "";
        }
        f.b(jSONObject, str2, this.f13255O0oO0O0oO0);
        try {
            str3 = new String(f.d(new String(f.d("WkhCcFpITm9ZVEU9"))));
        } catch (Exception unused3) {
            str3 = "";
        }
        f.b(jSONObject, str3, this.f13256O0oOOO0oOO);
        try {
            str4 = new String(f.d(new String(f.d("YldGag=="))));
        } catch (Exception unused4) {
            str4 = "";
        }
        f.b(jSONObject, str4, this.f13257O0oOoO0oOo);
        try {
            str5 = new String(f.d(new String(f.d("YldGamJXUTE="))));
        } catch (Exception unused5) {
            str5 = "";
        }
        f.b(jSONObject, str5, this.f13258O0oo0O0oo0);
        f.b(jSONObject, "os", this.f13260O0ooO0oo);
        f.b(jSONObject, "osv", this.f13259O0oooO0ooo);
        f.b(jSONObject, "ua", this.f13261OOOoOOOo);
        try {
            str6 = new String(f.d(new String(f.d("YVhBPQ=="))));
        } catch (Exception unused6) {
        }
        f.b(jSONObject, str6, this.f13262OOo0OOo0);
        f.a(jSONObject, CmcdData.STREAMING_FORMAT_HLS, this.f13263OOoOOOoO);
        f.a(jSONObject, SRStrategy.MEDIAINFO_KEY_WIDTH, this.f13264Oo00oOo00o);
        f.a(jSONObject, "bright", this.f13265Oo0OOOo0OO);
        f.b(jSONObject, IVideoEventLogger.LOG_CALLBCK_RESOLUTION, this.f13267Oo0o0Oo0o0);
        f.a(jSONObject, "physicalMemoryKBytes", this.f13266Oo0OoOo0Oo);
        f.a(jSONObject, "hardDiskSizeKBytes", this.f13268Oo0oOOo0oO);
        f.b(jSONObject, "timeZone", this.f13271OoO0OoO0);
        f.a(jSONObject, "simMobile", this.f13269OoO0OOoO0O);
        f.a(jSONObject, "battery", this.f13270OoO0oOoO0o);
        f.b(jSONObject, "systemBootTimeMilliSec", this.f13275OoOoOoOo);
        f.b(jSONObject, "systemUpdateTimeNanoSec", this.f13273OoOoOOoOoO);
        f.b(jSONObject, "mobileClick", this.f13274OoOooOoOoo);
        f.b(jSONObject, "mobileSlide", f13245OooooOoooo);
        f.b(jSONObject, "mobileDoubleClick", f13244OoooOOoooO);
        f.a(jSONObject, "installedPackages", this.f13276Ooo00Ooo00);
        try {
            jSONObject.put(ITTVideoEngineEventSource.KEY_VOLUME, this.f13277Ooo0OOoo0O);
        } catch (Throwable unused7) {
        }
        f.a(jSONObject, "hasWifiModule", this.f13278Ooo0oOoo0o);
        f.a(jSONObject, "charge", this.f13279OooOoOooOo);
        f.a(jSONObject, "appBackActivityTime", this.f13280Oooo0Oooo0);
        f.a(jSONObject, "appFrontActivityTime", this.f13281OoooOooo);
        SdkConfig sdkConfig = f.b;
        if (sdkConfig != null) {
            f.a(jSONObject, "enableCoppaMode", sdkConfig.enableCoppaMode);
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
