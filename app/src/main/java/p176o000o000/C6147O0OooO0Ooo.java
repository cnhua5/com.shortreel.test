package p176o000o000;

import android.util.Base64;
import android.util.JsonReader;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO;
import p216o0o0Oo0o0O.oOOoooOOoo;
import p333oooooooo.AbstractC6781OoOoOoOo;
import p333oooooooo.C6793oOooOoOooO;

/* renamed from: o000ɸo000دɸ.O0OooūO0Oooېū */
/* loaded from: classes5.dex */
public class C6147O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę */
    public static final InterfaceC6359oOooOoOooO f16142oOooOoOooO = new oOOoooOOoo().m17067O0OooO0Ooo(C6793oOooOoOooO.f19650oOooOoOooO).m17068O0o00O0o00(true).m17066O0Oo0O0Oo0();

    /* renamed from: o000ɸo000دɸ.O0OooūO0Oooېū$oOooOęoOooOၑę */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        Object mo16024oOooOoOooO(JsonReader jsonReader);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static AbstractC6781OoOoOoOo.O000oO000o.AbstractC6784oOooOoOooO m16030O0o0OO0o0O(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.AbstractC6784oOooOoOooO.AbstractC0738oOooOoOooO abstractC0738oOooOoOooOM19636oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.AbstractC6784oOooOoOooO.m19636oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0738oOooOoOooOM19636oOooOoOooO.mo19399O000oO000o(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0738oOooOoOooOM19636oOooOoOooO.mo19405oOooooOooo(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0738oOooOoOooOM19636oOooOoOooO.mo19403oOoOoOoO(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0738oOooOoOooOM19636oOooOoOooO.mo19401O0O0oO0O0o(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0738oOooOoOooOM19636oOooOoOooO.mo19400O00ooO00oo(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0738oOooOoOooOM19636oOooOoOooO.mo19402oOOoooOOoo(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0738oOooOoOooOM19636oOooOoOooO.mo19404oOooOoOooO();
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO m16031O0o0oO0o0o(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.oOooooOooo ooooooooooM19641oOooOoOooO = AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.m19641oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    ooooooooooM19641oOooOoOooO.mo19668oOooooOooo(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.oOooOęoOooOၑę
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16033O0oOOO0oOO(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    ooooooooooM19641oOooOoOooO.mo19665oOOoooOOoo(jsonReader.nextInt());
                    break;
                case "pss":
                    ooooooooooM19641oOooOoOooO.mo19660O00ooO00oo(jsonReader.nextLong());
                    break;
                case "rss":
                    ooooooooooM19641oOooOoOooO.mo19662O0OOoO0OOo(jsonReader.nextLong());
                    break;
                case "timestamp":
                    ooooooooooM19641oOooOoOooO.mo19663O0Oo0O0Oo0(jsonReader.nextLong());
                    break;
                case "processName":
                    ooooooooooM19641oOooOoOooO.mo19659O000oO000o(jsonReader.nextString());
                    break;
                case "reasonCode":
                    ooooooooooM19641oOooOoOooO.mo19661O0O0oO0O0o(jsonReader.nextInt());
                    break;
                case "traceFile":
                    ooooooooooM19641oOooOoOooO.mo19664O0OooO0Ooo(jsonReader.nextString());
                    break;
                case "importance":
                    ooooooooooM19641oOooOoOooO.mo19666oOoOoOoO(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ooooooooooM19641oOooOoOooO.mo19667oOooOoOooO();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static List m16032O0oO0O0oO0(JsonReader jsonReader, oOooOoOooO oooooooooo) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(oooooooooo.mo16024oOooOoOooO(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO m16033O0oOOO0oOO(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.AbstractC0740oOooOoOooO abstractC0740oOooOoOooOM19651oOooOoOooO = AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.AbstractC0739oOooOoOooO.m19651oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC0740oOooOoOooOM19651oOooOoOooO.mo19655oOOoooOOoo(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC0740oOooOoOooOM19651oOooOoOooO.mo19658oOooooOooo(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC0740oOooOoOooOM19651oOooOoOooO.mo19656oOoOoOoO(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0740oOooOoOooOM19651oOooOoOooO.mo19657oOooOoOooO();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static AbstractC6781OoOoOoOo.oOoOoOoO m16034O0oOoO0oOo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.oOoOoOoO.oOooOoOooO ooooooooooM19640oOooOoOooO = AbstractC6781OoOoOoOo.oOoOoOoO.m19640oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                ooooooooooM19640oOooOoOooO.mo19355oOooooOooo(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                ooooooooooM19640oOooOoOooO.mo19353oOoOoOoO(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19640oOooOoOooO.mo19354oOooOoOooO();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOoOoOoO m16035O0oo0O0oo0(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOoOoOoO.oOooOoOooO ooooooooooM19635oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOoOoOoO.m19635oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    ooooooooooM19635oOooOoOooO.mo19419O0Oo0O0Oo0(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    ooooooooooM19635oOooOoOooO.mo19415O000oO000o(jsonReader.nextString());
                    break;
                case "ram":
                    ooooooooooM19635oOooOoOooO.mo19418O0OOoO0OOo(jsonReader.nextLong());
                    break;
                case "arch":
                    ooooooooooM19635oOooOoOooO.mo19424oOooooOooo(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    ooooooooooM19635oOooOoOooO.mo19421oOOoooOOoo(jsonReader.nextLong());
                    break;
                case "cores":
                    ooooooooooM19635oOooOoOooO.mo19422oOoOoOoO(jsonReader.nextInt());
                    break;
                case "model":
                    ooooooooooM19635oOooOoOooO.mo19416O00ooO00oo(jsonReader.nextString());
                    break;
                case "state":
                    ooooooooooM19635oOooOoOooO.mo19420O0OooO0Ooo(jsonReader.nextInt());
                    break;
                case "modelClass":
                    ooooooooooM19635oOooOoOooO.mo19417O0O0oO0O0o(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ooooooooooM19635oOooOoOooO.mo19423oOooOoOooO();
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO m16036O0oooO0ooo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.AbstractC0727oOooOoOooO abstractC0727oOooOoOooOM19625oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.m19625oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19454oOooooOooo(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.oOoOŞoOoO๓Ş
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16050OoOoOOoOoO(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19452oOoOoOoO(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19448O00ooO00oo(m16040OOoOOOoO(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19449O0O0oO0O0o(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.oOoooĚoOoooюĚ
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16034O0oOoO0oOo(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19447O000oO000o(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.oOoooĚoOoooюĚ
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16034O0oOoO0oOo(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19450O0OOoO0OOo(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC0727oOooOoOooOM19625oOooOoOooO.mo19451oOOoooOOoo(m16050OoOoOOoOoO(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0727oOooOoOooOM19625oOooOoOooO.mo19453oOooOoOooO();
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m16037O0ooO0oo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC6783oOooooOooo abstractC6783oOooooOoooM19619oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.m19619oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    abstractC6783oOooooOoooM19619oOooOoOooO.mo19436oOoOoOoO(m16039OOo0OOo0(jsonReader));
                    break;
                case "rollouts":
                    abstractC6783oOooooOoooM19619oOooOoOooO.mo19432O000oO000o(m16045Oo0oOOo0oO(jsonReader));
                    break;
                case "app":
                    abstractC6783oOooooOoooM19619oOooOoOooO.mo19438oOooooOooo(m16036O0oooO0ooo(jsonReader));
                    break;
                case "log":
                    abstractC6783oOooooOoooM19619oOooOoOooO.mo19435oOOoooOOoo(m16043Oo0OoOo0Oo(jsonReader));
                    break;
                case "type":
                    abstractC6783oOooooOoooM19619oOooOoOooO.mo19434O0O0oO0O0o(jsonReader.nextString());
                    break;
                case "timestamp":
                    abstractC6783oOooooOoooM19619oOooOoOooO.mo19433O00ooO00oo(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC6783oOooooOoooM19619oOooOoOooO.mo19437oOooOoOooO();
    }

    /* renamed from: OOOoźOOOoօź */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO m16038OOOoOOOo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.AbstractC0736oOooOoOooO abstractC0736oOooOoOooOM19632oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0735oOooOoOooO.m19632oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0736oOooOoOooOM19632oOooOoOooO.mo19472oOoOoOoO(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0736oOooOoOooOM19632oOooOoOooO.mo19471oOOoooOOoo(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0736oOooOoOooOM19632oOooOoOooO.m19634O00ooO00oo(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0736oOooOoOooOM19632oOooOoOooO.mo19474oOooooOooo(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0736oOooOoOooOM19632oOooOoOooO.mo19473oOooOoOooO();
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOoOoOoO m16039OOo0OOo0(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOoOoOoO.oOooOoOooO ooooooooooM19624oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOoOoOoO.m19624oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    ooooooooooM19624oOooOoOooO.mo19532oOooooOooo(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    ooooooooooM19624oOooOoOooO.mo19530oOoOoOoO(jsonReader.nextInt());
                    break;
                case "orientation":
                    ooooooooooM19624oOooOoOooO.mo19526O000oO000o(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    ooooooooooM19624oOooOoOooO.mo19529oOOoooOOoo(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    ooooooooooM19624oOooOoOooO.mo19528O0O0oO0O0o(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    ooooooooooM19624oOooOoOooO.mo19527O00ooO00oo(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ooooooooooM19624oOooOoOooO.mo19531oOooOoOooO();
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo m16040OOoOOOoO(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0737oOooooOooo abstractC0737oOooooOoooM19627oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.m19627oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0737oOooooOoooM19627oOooOoOooO.mo19465oOooooOooo(m16031O0o0oO0o0o(jsonReader));
                    break;
                case "threads":
                    abstractC0737oOooooOoooM19627oOooOoOooO.mo19461O00ooO00oo(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.O0O0oŦO0O0oࢼŦ
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16047OoO0oOoO0o(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0737oOooooOoooM19627oOooOoOooO.mo19460O000oO000o(m16048OoO0OoO0(jsonReader));
                    break;
                case "binaries":
                    abstractC0737oOooooOoooM19627oOooOoOooO.mo19463oOoOoOoO(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.O0OOoŨO0OOoચŨ
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16038OOOoOOOo(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0737oOooooOoooM19627oOooOoOooO.mo19462oOOoooOOoo(m16041Oo00oOo00o(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0737oOooooOoooM19627oOooOoOooO.mo19464oOooOoOooO();
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO m16041Oo00oOo00o(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO.AbstractC0734oOooOoOooO abstractC0734oOooOoOooOM19631oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.oOoOoOoO.m19631oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0734oOooOoOooOM19631oOooOoOooO.mo19483oOoOoOoO(m16032O0oO0O0oO0(jsonReader, new O0Oo0O0Oo0()));
                    break;
                case "reason":
                    abstractC0734oOooOoOooOM19631oOooOoOooO.mo19480O000oO000o(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0734oOooOoOooOM19631oOooOoOooO.mo19481O00ooO00oo(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0734oOooOoOooOM19631oOooOoOooO.mo19485oOooooOooo(m16041Oo00oOo00o(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0734oOooOoOooOM19631oOooOoOooO.mo19482oOOoooOOoo(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0734oOooOoOooOM19631oOooOoOooO.mo19484oOooOoOooO();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0730oOooooOooo m16042Oo0OOOo0OO(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0730oOooooOooo.AbstractC0731oOooOoOooO abstractC0731oOooOoOooOM19629oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0730oOooooOooo.m19629oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0731oOooOoOooOM19629oOooOoOooO.mo19500oOOoooOOoo(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0731oOooOoOooOM19629oOooOoOooO.mo19499O00ooO00oo(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0731oOooOoOooOM19629oOooOoOooO.mo19498O000oO000o(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0731oOooOoOooOM19629oOooOoOooO.mo19503oOooooOooo(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0731oOooOoOooOM19629oOooOoOooO.mo19501oOoOoOoO(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0731oOooOoOooOM19629oOooOoOooO.mo19502oOooOoOooO();
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo m16043Oo0OoOo0Oo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.oOooOoOooO ooooooooooM19623oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.m19623oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                ooooooooooM19623oOooOoOooO.mo19535oOooooOooo(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19623oOooOoOooO.mo19534oOooOoOooO();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o m16044Oo0o0Oo0o0(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.oOooOoOooO ooooooooooM19620oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.m19620oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    ooooooooooM19620oOooOoOooO.mo19544oOooooOooo(jsonReader.nextString());
                    break;
                case "templateVersion":
                    ooooooooooM19620oOooOoOooO.mo19540O000oO000o(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    ooooooooooM19620oOooOoOooO.mo19541oOOoooOOoo(m16053Ooo00Ooo00(jsonReader));
                    break;
                case "parameterValue":
                    ooooooooooM19620oOooOoOooO.mo19542oOoOoOoO(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ooooooooooM19620oOooOoOooO.mo19543oOooOoOooO();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo m16045Oo0oOOo0oO(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.oOooOoOooO ooooooooooM19622oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.m19622oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("assignments")) {
                ooooooooooM19622oOooOoOooO.mo19552oOooooOooo(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.O00ooťO00ooӂť
                    @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                    /* renamed from: oOooOęoOooOၑę */
                    public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                        return C6147O0OooO0Ooo.m16044Oo0o0Oo0o0(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19622oOooOoOooO.mo19551oOooOoOooO();
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo m16046OoO0OOoO0O(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO ooooooooooM19639oOooOoOooO = AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.m19639oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                ooooooooooM19639oOooOoOooO.mo19363oOoOoOoO(jsonReader.nextString());
            } else if (strNextName.equals(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS)) {
                ooooooooooM19639oOooOoOooO.mo19365oOooooOooo(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19639oOooOoOooO.mo19364oOooOoOooO();
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o m16047OoO0oOoO0o(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.AbstractC0729oOooOoOooO abstractC0729oOooOoOooOM19628oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0728O000oO000o.m19628oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0729oOooOoOooOM19628oOooOoOooO.mo19510oOooooOooo(m16032O0oO0O0oO0(jsonReader, new O0Oo0O0Oo0()));
                    break;
                case "name":
                    abstractC0729oOooOoOooOM19628oOooOoOooO.mo19507oOOoooOOoo(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0729oOooOoOooOM19628oOooOoOooO.mo19508oOoOoOoO(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0729oOooOoOooOM19628oOooOoOooO.mo19509oOooOoOooO();
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo m16048OoO0OoO0(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.AbstractC0733oOooOoOooO abstractC0733oOooOoOooOM19630oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOooooOooo.AbstractC0732oOOoooOOoo.m19630oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0733oOooOoOooOM19630oOooOoOooO.mo19492oOooooOooo(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0733oOooOoOooOM19630oOooOoOooO.mo19490oOoOoOoO(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0733oOooOoOooOM19630oOooOoOooO.mo19489oOOoooOOoo(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0733oOooOoOooOM19630oOooOoOooO.mo19491oOooOoOooO();
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public static AbstractC6781OoOoOoOo.oOOoooOOoo m16049OoOO0OoOO0(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.oOOoooOOoo.oOooOoOooO ooooooooooM19638oOooOoOooO = AbstractC6781OoOoOoOo.oOOoooOOoo.m19638oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                ooooooooooM19638oOooOoOooO.mo19360oOooooOooo(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.O000oŠO000o͗Š
                    @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                    public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                        return C6147O0OooO0Ooo.m16046OoO0OOoO0O(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                ooooooooooM19638oOooOoOooO.mo19358oOoOoOoO(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19638oOooOoOooO.mo19359oOooOoOooO();
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO m16050OoOoOOoOoO(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.AbstractC0726oOooOoOooO abstractC0726oOooOoOooOM19626oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.m19626oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC0726oOooOoOooOM19626oOooOoOooO.mo19516oOOoooOOoo(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC0726oOooOoOooOM19626oOooOoOooO.mo19515O000oO000o(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC0726oOooOoOooOM19626oOooOoOooO.mo19519oOooooOooo(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC0726oOooOoOooOM19626oOooOoOooO.mo19517oOoOoOoO(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0726oOooOoOooOM19626oOooOoOooO.mo19518oOooOoOooO();
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public static AbstractC6781OoOoOoOo m16051OoOooOoOoo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.AbstractC6788oOooooOooo abstractC6788oOooooOoooM19591oOooooOooo = AbstractC6781OoOoOoOo.m19591oOooooOooo();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19674O0OooO0Ooo(m16049OoOO0OoOO0(jsonReader));
                    break;
                case "sdkVersion":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19676O0o0OO0o0O(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19679oOoOoOoO(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19681oOooooOooo(m16031O0o0oO0o0o(jsonReader));
                    break;
                case "buildVersion":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19678oOOoooOOoo(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19670O00ooO00oo(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19672O0OOoO0OOo(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19673O0Oo0O0Oo0(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19671O0O0oO0O0o(jsonReader.nextString());
                    break;
                case "platform":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19675O0o00O0o00(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19669O000oO000o(jsonReader.nextString());
                    break;
                case "session":
                    abstractC6788oOooooOoooM19591oOooooOooo.mo19677O0o0oO0o0o(m16054Ooo0OOoo0O(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC6788oOooooOoooM19591oOooooOooo.mo19680oOooOoOooO();
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public static AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o m16052OoOoOoOo(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.oOooOoOooO ooooooooooM19617oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.AbstractC0723O000oO000o.m19617oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    ooooooooooM19617oOooOoOooO.mo19561oOooooOooo(jsonReader.nextString());
                    break;
                case "jailbroken":
                    ooooooooooM19617oOooOoOooO.mo19559oOoOoOoO(jsonReader.nextBoolean());
                    break;
                case "version":
                    ooooooooooM19617oOooOoOooO.mo19557O000oO000o(jsonReader.nextString());
                    break;
                case "platform":
                    ooooooooooM19617oOooOoOooO.mo19558oOOoooOOoo(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ooooooooooM19617oOooOoOooO.mo19560oOooOoOooO();
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public static AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo m16053Ooo00Ooo00(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.oOooOoOooO ooooooooooM19621oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.m19621oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("variantId")) {
                ooooooooooM19621oOooOoOooO.mo19547oOoOoOoO(jsonReader.nextString());
            } else if (strNextName.equals("rolloutId")) {
                ooooooooooM19621oOooOoOooO.mo19549oOooooOooo(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19621oOooOoOooO.mo19548oOooOoOooO();
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public static AbstractC6781OoOoOoOo.O000oO000o m16054Ooo0OOoo0O(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.AbstractC6785oOooooOooo abstractC6785oOooooOoooM19612oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.m19612oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19386O0o0oO0o0o(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19389oOoOoOoO(jsonReader.nextString());
                    break;
                case "identifier":
                    abstractC6785oOooooOoooM19612oOooOoOooO.m19637O0o00O0o00(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19380O00ooO00oo(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19379O000oO000o(m16035O0oo0O0oo0(jsonReader));
                    break;
                case "events":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19381O0O0oO0O0o(m16032O0oO0O0oO0(jsonReader, new oOooOoOooO() { // from class: o000ɸo000دɸ.oOOooşoOOooವş
                        @Override // p176o000o000.C6147O0OooO0Ooo.oOooOoOooO
                        /* renamed from: oOooOęoOooOၑę */
                        public final Object mo16024oOooOoOooO(JsonReader jsonReader2) {
                            return C6147O0OooO0Ooo.m16037O0ooO0oo(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19385O0o0OO0o0O(m16052OoOoOoOo(jsonReader));
                    break;
                case "app":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19391oOooooOooo(m16030O0o0OO0o0O(jsonReader));
                    break;
                case "user":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19387O0oO0O0oO0(m16055Ooo0oOoo0o(jsonReader));
                    break;
                case "generator":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19382O0OOoO0OOo(jsonReader.nextString());
                    break;
                case "crashed":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19388oOOoooOOoo(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    abstractC6785oOooooOoooM19612oOooOoOooO.mo19383O0Oo0O0Oo0(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC6785oOooooOoooM19612oOooOoOooO.mo19390oOooOoOooO();
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public static AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo m16055Ooo0oOoo0o(JsonReader jsonReader) throws IOException {
        AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo.oOooOoOooO ooooooooooM19618oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.O00ooO00oo.m19618oOooOoOooO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                ooooooooooM19618oOooOoOooO.mo19564oOooooOooo(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return ooooooooooM19618oOooOoOooO.mo19563oOooOoOooO();
    }

    /* renamed from: O0OooūO0Oooېū */
    public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m16060O0OooO0Ooo(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo ooooooooooM16037O0ooO0oo = m16037O0ooO0oo(jsonReader);
                jsonReader.close();
                return ooooooooooM16037O0ooO0oo;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public String m16061O0o00O0o00(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo) {
        return f16142oOooOoOooO.mo16895oOooooOooo(oooooooooo);
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public AbstractC6781OoOoOoOo m16062OooOoOooOo(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                AbstractC6781OoOoOoOo abstractC6781OoOoOoOoM16051OoOooOoOoo = m16051OoOooOoOoo(jsonReader);
                jsonReader.close();
                return abstractC6781OoOoOoOoM16051OoOooOoOoo;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public String m16063Oooo0Oooo0(AbstractC6781OoOoOoOo abstractC6781OoOoOoOo) {
        return f16142oOooOoOooO.mo16895oOooooOooo(abstractC6781OoOoOoOo);
    }
}
