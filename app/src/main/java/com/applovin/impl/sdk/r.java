package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.O000oO000o;
import androidx.privacysandbox.ads.adservices.measurement.oOOoooOOoo;
import androidx.privacysandbox.ads.adservices.topics.AbstractC2310oOooOoOooO;
import androidx.privacysandbox.ads.adservices.topics.C2311oOooooOooo;
import androidx.privacysandbox.ads.adservices.topics.O00ooO00oo;
import com.applovin.impl.b6;
import com.applovin.impl.o4;
import com.applovin.impl.p6;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v4;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class r {
    private final k a;
    private final Executor b;
    private final MeasurementManager e;
    private final TopicsManager h;
    private final Set c = new HashSet();
    private final Object d = new Object();
    private final AtomicReference f = new AtomicReference(new JSONArray());
    private final d g = new d(this, null);

    public class a implements OutcomeReceiver {
        public a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register impression", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered impression");
            }
        }
    }

    public class b implements OutcomeReceiver {
        public b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register click", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered click");
            }
        }
    }

    public class c implements OutcomeReceiver {
        public c() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register conversion", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered conversion");
            }
        }
    }

    public class d implements OutcomeReceiver {
        private d() {
        }

        public void a(GetTopicsResponse getTopicsResponse) throws JSONException {
            List<Topic> topics = getTopicsResponse.getTopics();
            int size = topics.size();
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().d("PrivacySandboxService", size + " topic(s) received");
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<Topic> it = topics.iterator();
            while (it.hasNext()) {
                Topic topicM5595oOooOoOooO = C2311oOooooOooo.m5595oOooOoOooO(it.next());
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putInt(jSONObject, "id", topicM5595oOooOoOooO.getTopicId());
                JsonUtils.putLong(jSONObject, "model", topicM5595oOooOoOooO.getModelVersion());
                JsonUtils.putLong(jSONObject, "taxonomy", topicM5595oOooOoOooO.getTaxonomyVersion());
                jSONArray.put(jSONObject);
            }
            r.this.f.set(jSONArray);
            r.this.b(((Boolean) r.this.a.a(v4.X6)).booleanValue(), ((Long) r.this.a.a(v4.V6)).longValue());
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) throws JSONException {
            a(O00ooO00oo.m5591oOooOoOooO(obj));
        }

        public /* synthetic */ d(r rVar, a aVar) {
            this();
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            String str;
            Long l = (Long) r.this.a.a(v4.W6);
            boolean z = l.longValue() == -1;
            r.this.a.O();
            if (o.a()) {
                o oVarO = r.this.a.O();
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to retrieve topics");
                if (z) {
                    str = "";
                } else {
                    str = ", retrying in " + l + " ms";
                }
                sb.append(str);
                oVarO.a("PrivacySandboxService", sb.toString(), exc);
            }
            if (z) {
                return;
            }
            r.this.b(((Boolean) r.this.a.a(v4.Y6)).booleanValue(), l.longValue());
        }
    }

    public r(k kVar) {
        this.a = kVar;
        this.b = kVar.r0().b();
        Context contextO = k.o();
        this.e = O000oO000o.m5577oOooOoOooO(contextO.getSystemService(oOOoooOOoo.m5586oOooOoOooO()));
        this.h = androidx.privacysandbox.ads.adservices.topics.O000oO000o.m5590oOooOoOooO(contextO.getSystemService(androidx.privacysandbox.ads.adservices.topics.oOOoooOOoo.m5592oOooOoOooO()));
        if (((Boolean) kVar.a(v4.U6)).booleanValue()) {
            b(((Boolean) kVar.a(v4.X6)).booleanValue(), 0L);
        }
    }

    private boolean c(String str) {
        synchronized (this.d) {
            try {
                if (this.c.contains(str)) {
                    return false;
                }
                this.c.add(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(final List list) {
        a("register impression", new Runnable() { // from class: com.applovin.impl.sdk.Ooo0oƘOoo0oฑƘ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7896oOOoooOOoo.a(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        if (list == null || list.isEmpty() || this.e == null || !o4.e(k.E0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering impression...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.registerSource(Uri.parse((String) it.next()), null, this.b, new a());
        }
    }

    public void b(final List list, final InputEvent inputEvent) {
        a("register click", new Runnable() { // from class: com.applovin.impl.sdk.Oooo0ƜOooo0भƜ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7901oOOoooOOoo.a(list, inputEvent);
            }
        });
    }

    public void b(final String str) {
        a("register conversion trigger event", new Runnable() { // from class: com.applovin.impl.sdk.OooOoƛOooOo߰ƛ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7898oOOoooOOoo.a(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final boolean z, final long j) {
        a("retrieve topics", new Runnable() { // from class: com.applovin.impl.sdk.Ooo00ƕOoo00ชƕ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7892oOOoooOOoo.a(z, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, InputEvent inputEvent) {
        if (list == null || list.isEmpty() || this.e == null || !o4.e(k.E0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering click...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.registerSource(Uri.parse((String) it.next()), inputEvent, this.b, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (TextUtils.isEmpty(str) || this.e == null || !o4.e(k.E0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering conversion: " + str);
        }
        this.e.registerTrigger(Uri.parse(str), this.b, new c());
    }

    public JSONArray a() {
        return (JSONArray) this.f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, long j) {
        if (this.h == null) {
            return;
        }
        final GetTopicsRequest getTopicsRequestBuild = AbstractC2310oOooOoOooO.m5594oOooOoOooO().setShouldRecordObservation(z).setAdsSdkName("AppLovin").build();
        if (j > 0) {
            this.a.r0().a(new p6(this.a, true, "getTopics", new Runnable() { // from class: com.applovin.impl.sdk.Ooo0OƗOoo0OઘƗ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7894oOOoooOOoo.a(getTopicsRequestBuild);
                }
            }), b6.b.OTHER, j);
        } else {
            this.h.getTopics(getTopicsRequestBuild, this.b, this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(GetTopicsRequest getTopicsRequest) {
        this.h.getTopics(getTopicsRequest, this.b, this.g);
    }

    private void a(String str, Runnable runnable) {
        try {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Running operation: " + str);
            }
            runnable.run();
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Failed to run operation: " + str, th);
            }
            if (c(str)) {
                this.a.E().a("PrivacySandboxService", str, th);
            }
        }
    }
}
