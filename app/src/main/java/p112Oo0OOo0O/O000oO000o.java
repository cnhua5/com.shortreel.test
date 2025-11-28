package p112Oo0OOo0O;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.google.common.base.OOo0OOo0;
import com.google.gson.Gson;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EncryptionUtil;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.log.LogReportModel;
import com.shortreel.base.util.utils.log.NetCostTimeModel;
import com.shortreel.base.util.utils.log.ReportModel;
import com.shortreel.drama.work.CoreApplication;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: Oo0O̧Oo0Oͽ̧.O000oŠO000o͗Š */
/* loaded from: classes6.dex */
public abstract class O000oO000o {

    /* renamed from: O00ooťO00ooӂť */
    public static CopyOnWriteArrayList f3114O00ooO00oo;

    /* renamed from: oOooOęoOooOၑę */
    public static CommonCallBack f3117oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public static CopyOnWriteArrayList f3118oOooooOooo = new CopyOnWriteArrayList();

    /* renamed from: oOoOŞoOoO๓Ş */
    public static LinkedList f3116oOoOoOoO = new LinkedList();

    /* renamed from: oOOooşoOOooವş */
    public static HashSet f3115oOOoooOOoo = new HashSet();

    /* renamed from: O000oŠO000o͗Š */
    public static AtomicBoolean f3113O000oO000o = new AtomicBoolean(false);

    /* renamed from: Oo0O̧Oo0Oͽ̧.O000oŠO000o͗Š$oOoOŞoOoO๓Ş */
    public class oOoOoOoO extends RequestBody {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ RequestBody f3119oOooOoOooO;

        public oOoOoOoO(RequestBody requestBody) {
            this.f3119oOooOoOooO = requestBody;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return -1L;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: contentType */
        public MediaType getContentType() {
            return this.f3119oOooOoOooO.getContentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            BufferedSink bufferedSinkBuffer = Okio.buffer(new GzipSink(bufferedSink));
            this.f3119oOooOoOooO.writeTo(bufferedSinkBuffer);
            bufferedSinkBuffer.close();
        }
    }

    /* renamed from: Oo0O̧Oo0Oͽ̧.O000oŠO000o͗Š$oOooOęoOooOၑę */
    public class oOooOoOooO implements Callback {
        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            if (O000oO000o.f3116oOoOoOoO != null && !O000oO000o.f3116oOoOoOoO.isEmpty()) {
                long j = ((LogReportModel) O000oO000o.f3116oOoOoOoO.getLast()).localtime;
                LogReportModel logReportModel = new LogReportModel();
                logReportModel.localtime = j;
                logReportModel.id = p123Oo0oOo0o.oOooOoOooO.m2781O0o00O0o00();
                logReportModel.event = Module.UPLOAD;
                logReportModel.action = "onFailure";
                if (th != null) {
                    logReportModel.context = oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("msg", th.getMessage() + "")});
                }
                O000oO000o.f3116oOoOoOoO.add(logReportModel);
            }
            O000oO000o.f3113O000oO000o.set(false);
            if (O000oO000o.f3117oOooOoOooO != null) {
                O000oO000o.f3117oOooOoOooO.onResult(Boolean.FALSE);
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            ReportModel reportModel;
            if (O000oO000o.f3116oOoOoOoO != null) {
                O000oO000o.f3116oOoOoOoO.clear();
            }
            if (O000oO000o.f3115oOOoooOOoo != null) {
                O000oO000o.f3115oOOoooOOoo.clear();
            }
            O000oO000o.f3113O000oO000o.set(false);
            if (O000oO000o.f3117oOooOoOooO != null) {
                O000oO000o.f3117oOooOoOooO.onResult(Boolean.TRUE);
            }
            if (response == null || response.code() != 200 || response.body() == null) {
                return;
            }
            String string = ((ReportModel) response.body()).toString();
            if (TextUtils.isEmpty(string) || TextUtils.equals(string, AbstractJsonLexerKt.NULL) || (reportModel = (ReportModel) response.body()) == null) {
                return;
            }
            int i = reportModel.error;
            if (i == 1008611) {
                PageManager.INSTANCE.m12267oOooOoOooO().m12257O000oO000o();
            } else if (i == 10086) {
                throw new RuntimeException("This Crash create for report! You can go to Bugly see more detail!");
            }
        }
    }

    /* renamed from: Oo0O̧Oo0Oͽ̧.O000oŠO000o͗Š$oOoooĚoOoooюĚ */
    public class C1183oOooooOooo extends RequestBody {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ RequestBody f3120oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ Buffer f3121oOooooOooo;

        public C1183oOooooOooo(RequestBody requestBody, Buffer buffer) {
            this.f3120oOooOoOooO = requestBody;
            this.f3121oOooooOooo = buffer;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f3121oOooooOooo.size();
        }

        @Override // okhttp3.RequestBody
        /* renamed from: contentType */
        public MediaType getContentType() {
            return this.f3120oOooOoOooO.getContentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            bufferedSink.write(this.f3121oOooooOooo.snapshot());
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static RequestBody m2518O000oO000o(RequestBody requestBody) throws IOException {
        Buffer buffer = new Buffer();
        requestBody.writeTo(buffer);
        return new C1183oOooooOooo(requestBody, buffer);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static LogReportModel m2519O00ooO00oo(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = f3114O00ooO00oo;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return null;
        }
        if (!TextUtils.equals(str, "onBackground") && f3114O00ooO00oo.size() < 20) {
            return null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList(f3114O00ooO00oo);
        f3114O00ooO00oo.clear();
        LogReportModel logReportModel = new LogReportModel();
        logReportModel.event = "httpCost";
        logReportModel.action = ProxyConfig.MATCH_HTTP;
        logReportModel.context = oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("cost", new Gson().toJson(copyOnWriteArrayList2))});
        logReportModel.clock = ProcessTimeUtils.m12250oOooOoOooO();
        logReportModel.localtime = System.currentTimeMillis() / 1000;
        logReportModel.id = p123Oo0oOo0o.oOooOoOooO.m2781O0o00O0o00();
        return logReportModel;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static RequestBody m2520O0O0oO0O0o(RequestBody requestBody) {
        return new oOoOoOoO(requestBody);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static void m2521O0OOoO0OOo(String str, String str2, long j, long j2, String str3, String str4, long j3, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        LogReportModel logReportModel = new LogReportModel();
        logReportModel.page = str;
        logReportModel.refer = str2;
        logReportModel.pageSession = j;
        logReportModel.pageTime = j2;
        logReportModel.event = str3;
        logReportModel.action = str4;
        logReportModel.context = map;
        logReportModel.clock = ProcessTimeUtils.m12250oOooOoOooO();
        logReportModel.localtime = System.currentTimeMillis() / 1000;
        logReportModel.dur = j3;
        logReportModel.id = p123Oo0oOo0o.oOooOoOooO.m2781O0o00O0o00();
        if (f3118oOooooOooo == null) {
            f3118oOooooOooo = new CopyOnWriteArrayList();
        }
        f3118oOooooOooo.add(logReportModel);
        if (f3118oOooooOooo.size() >= 10) {
            m2524O0o00O0o00();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static void m2522O0Oo0O0Oo0(String str, String str2, long j, long j2, String str3, String str4, Map map) {
        m2521O0OOoO0OOo(str, str2, j, j2, str3, str4, 0L, map);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static void m2523O0OooO0Ooo(String str, long j) {
        if (f3114O00ooO00oo == null) {
            f3114O00ooO00oo = new CopyOnWriteArrayList();
        }
        f3114O00ooO00oo.add(new NetCostTimeModel(str, j));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static void m2524O0o00O0o00() {
        m2526O0o0oO0o0o("");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static void m2525O0o0OO0o0O(String str) {
        m2526O0o0oO0o0o(str);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static synchronized void m2526O0o0oO0o0o(String str) {
        if (f3113O000oO000o.get()) {
            CommonCallBack commonCallBack = f3117oOooOoOooO;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f3118oOooooOooo;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            f3113O000oO000o.set(true);
            ArrayList arrayList = new ArrayList(f3118oOooooOooo);
            f3118oOooooOooo.clear();
            if (f3116oOoOoOoO == null) {
                f3116oOoOoOoO = new LinkedList();
            }
            if (f3115oOOoooOOoo == null) {
                f3115oOOoooOOoo = new HashSet();
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                LogReportModel logReportModel = (LogReportModel) arrayList.get(i);
                if (!f3115oOOoooOOoo.contains(logReportModel.id)) {
                    f3115oOOoooOOoo.add(logReportModel.id);
                    f3116oOoOoOoO.add(logReportModel);
                }
            }
            if (f3116oOoOoOoO.isEmpty()) {
                return;
            }
            LogReportModel logReportModelM2519O00ooO00oo = m2519O00ooO00oo(str);
            if (logReportModelM2519O00ooO00oo != null) {
                f3116oOoOoOoO.add(logReportModelM2519O00ooO00oo);
            }
            String json = new Gson().toJson(f3116oOoOoOoO);
            String strM12228oOooOoOooO = EncryptionUtil.m12228oOooOoOooO();
            try {
                ((InterfaceC1185oOooooOooo) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1185oOooooOooo.class)).m2533oOooOoOooO(strM12228oOooOoOooO, m2518O000oO000o(m2520O0O0oO0O0o(RequestBody.create(MediaType.parse("application/octet-stream"), RetrofitManager.m12223oOooOoOooO(strM12228oOooOoOooO, new StringBuilder(p123Oo0oOo0o.oOooOoOooO.m2791OOo0OOo0(CoreApplication.get())).reverse().toString(), json))))).enqueue(new oOooOoOooO());
            } catch (IOException e) {
                new Bundle().putString(PglCryptUtils.KEY_MESSAGE, OOo0OOo0.m10720O000oO000o(e.getMessage()));
            }
        }
    }
}
