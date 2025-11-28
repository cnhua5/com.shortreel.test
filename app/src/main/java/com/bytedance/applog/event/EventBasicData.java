package com.bytedance.applog.event;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p186o00o0o00o0.O0O0oO0O0o;
import p186o00o0o00o0.OO0OOO0O;

@Keep
/* loaded from: classes3.dex */
public class EventBasicData {
    public final String abSdkVersion;
    public final long eventCreateTime;
    public final long eventIndex;
    public final String sessionId;
    public final String ssid;
    public final String uuid;
    public final String uuidType;

    public EventBasicData(OO0OOO0O oo0ooo0o) {
        this.eventIndex = oo0ooo0o.f16477O0O0oO0O0o;
        this.eventCreateTime = oo0ooo0o.f16476O00ooO00oo;
        this.sessionId = oo0ooo0o.f16478O0OOoO0OOo;
        this.uuid = oo0ooo0o.f16480O0OooO0Ooo;
        this.uuidType = oo0ooo0o.f16481O0o00O0o00;
        this.ssid = oo0ooo0o.f16482O0o0OO0o0O;
        this.abSdkVersion = oo0ooo0o.f16483O0o0oO0o0o;
    }

    public String getAbSdkVersion() {
        return this.abSdkVersion;
    }

    public long getEventCreateTime() {
        return this.eventCreateTime;
    }

    public long getEventIndex() {
        return this.eventIndex;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getUuidType() {
        return this.uuidType;
    }

    public String toString() {
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("EventBasisData{eventIndex=");
        sbM16348oOooooOooo.append(this.eventIndex);
        sbM16348oOooooOooo.append(", eventCreateTime=");
        sbM16348oOooooOooo.append(this.eventCreateTime);
        sbM16348oOooooOooo.append(", sessionId='");
        sbM16348oOooooOooo.append(this.sessionId);
        sbM16348oOooooOooo.append('\'');
        sbM16348oOooooOooo.append(", uuid='");
        sbM16348oOooooOooo.append(this.uuid);
        sbM16348oOooooOooo.append('\'');
        sbM16348oOooooOooo.append(", uuidType='");
        sbM16348oOooooOooo.append(this.uuidType);
        sbM16348oOooooOooo.append('\'');
        sbM16348oOooooOooo.append(", ssid='");
        sbM16348oOooooOooo.append(this.ssid);
        sbM16348oOooooOooo.append('\'');
        sbM16348oOooooOooo.append(", abSdkVersion='");
        sbM16348oOooooOooo.append(this.abSdkVersion);
        sbM16348oOooooOooo.append('\'');
        sbM16348oOooooOooo.append(AbstractJsonLexerKt.END_OBJ);
        return sbM16348oOooooOooo.toString();
    }
}
