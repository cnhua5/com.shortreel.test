package sg.bigo.ads.core.e;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.u.a.e;
import sg.bigo.ads.common.u.c.c;
import sg.bigo.ads.common.u.g;
import sg.bigo.ads.common.u.h;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: sg.bigo.ads.core.e.b$1 */
    public static class AnonymousClass1 extends sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.a> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ sg.bigo.ads.common.u.a e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ int h;
        final /* synthetic */ int i;
        final /* synthetic */ Map j;
        private final List<Integer> k = new ArrayList();
        private int l = -1;
        private boolean m = false;

        public AnonymousClass1(int i, String str, sg.bigo.ads.common.u.a aVar, String str2, boolean z, int i2, int i3, Map map) {
            i = i;
            str = str;
            aVar = aVar;
            str = str2;
            z = z;
            i = i2;
            i = i3;
            map = map;
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* bridge */ /* synthetic */ c a(@NonNull sg.bigo.ads.common.u.c.a aVar) {
            return aVar;
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @Nullable String str, int i) {
            super.a((sg.bigo.ads.common.u.b.a) cVar, str, i);
            this.k.add(Integer.valueOf(i));
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull c cVar2) {
            sg.bigo.ads.common.u.c.a aVar = (sg.bigo.ads.common.u.c.a) cVar2;
            a aVar2 = aVar;
            if (aVar2 != null) {
                aVar2.b();
            }
            b.b(i, str, "success", aVar, str, z, i, i, map, aVar.a, "success");
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull h hVar) {
            int i;
            String str;
            sg.bigo.ads.common.u.a aVar;
            String str2;
            boolean z;
            int i2;
            int i3;
            Map map;
            int i4;
            String message;
            String str3;
            sg.bigo.ads.common.u.b.a aVar2 = (sg.bigo.ads.common.u.b.a) cVar;
            if (this.m || a(aVar2)) {
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.b();
                }
                i = i;
                str = str;
                aVar = aVar;
                str2 = str;
                z = z;
                i2 = i;
                i3 = i;
                map = map;
                i4 = this.l;
                message = "Something wrong occurs when handling the request, but it is still successful";
                str3 = "success";
            } else {
                sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "track onError e=" + hVar.getMessage());
                a aVar4 = aVar;
                if (aVar4 != null) {
                    aVar4.a();
                }
                i = i;
                str = str;
                aVar = aVar;
                str2 = str;
                z = z;
                i2 = i;
                i3 = i;
                map = map;
                i4 = hVar.a;
                message = hVar.getMessage();
                str3 = "failure";
            }
            b.b(i, str, str3, aVar, str2, z, i2, i3, map, i4, message);
        }

        private boolean a(@NonNull sg.bigo.ads.common.u.b.a aVar) {
            Iterator<Integer> it = this.k.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                a aVar2 = aVar;
                if ((aVar2 != null && aVar2.a(iIntValue)) || super.a((AnonymousClass1) aVar, iIntValue)) {
                    this.l = iIntValue;
                    this.m = true;
                    return true;
                }
            }
            return false;
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ boolean a(@NonNull sg.bigo.ads.common.u.b.c cVar, int i) {
            this.k.add(Integer.valueOf(i));
            return a((sg.bigo.ads.common.u.b.a) cVar);
        }
    }

    public interface a {
        void a();

        boolean a(int i);

        void b();
    }

    public static void b(int i, String str, String str2, @NonNull sg.bigo.ads.common.u.a aVar, String str3, boolean z, int i2, int i3, Map<String, String> map, int i4, String str4) {
        HashMap map2;
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        map2 = new HashMap(map);
        map2.put("action", str);
        map2.put("track_url", aVar.a());
        map2.put("domain_front", aVar.e() ? aVar.d() : "");
        map2.put("track_name", str3);
        map2.put("states", str2);
        map2.put("src", z ? "1" : "0");
        map2.put("res_code", String.valueOf(i4));
        if (str4 == null) {
            str4 = "";
        }
        map2.put("res_msg", str4);
        map2.put("retry", String.valueOf(i2));
        map2.put("out_ad", String.valueOf(i3));
        map2.put("replace", String.valueOf(i));
        str.getClass();
        switch (str) {
            case "va_cpn_cli":
            case "va_cli":
            case "click_track":
                sg.bigo.ads.core.d.b.b(map2);
                break;
            case "va_cpn_imp":
            case "impl_track":
            case "va_show":
                sg.bigo.ads.core.d.b.a(map2);
                break;
            default:
                sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "reportTrack dont report action =".concat(str));
                break;
        }
    }

    private static void a(int i, String str, @NonNull sg.bigo.ads.common.u.a aVar, String str2, boolean z, int i2, int i3, Map<String, String> map) {
        b(i, str, "start", aVar, str2, z, i2, i3, map, 0, "");
    }

    public static void a(Context context, int i, String str, @NonNull sg.bigo.ads.common.u.a aVar, String str2, int i2, Map<String, String> map, a aVar2) {
        a(context, i, str, aVar, str2, i2, false, 0, map, aVar2);
    }

    public static void a(Context context, int i, String str, @NonNull sg.bigo.ads.common.u.a aVar, String str2, int i2, boolean z, int i3, Map<String, String> map, a aVar2) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "track url = " + aVar.a());
        if (i.a.n().a(9) && URLUtil.isHttpUrl(aVar.a())) {
            b(i, str, "failure", aVar, str2, z, i3, i2, map, 901, "Invalid http url");
            return;
        }
        a(i, str, aVar, str2, z, i3, i2, map);
        sg.bigo.ads.common.u.b.a aVar3 = new sg.bigo.ads.common.u.b.a(aVar, context);
        aVar3.k = e.g();
        g.a(aVar3, new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.a>() { // from class: sg.bigo.ads.core.e.b.1
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ sg.bigo.ads.common.u.a e;
            final /* synthetic */ String f;
            final /* synthetic */ boolean g;
            final /* synthetic */ int h;
            final /* synthetic */ int i;
            final /* synthetic */ Map j;
            private final List<Integer> k = new ArrayList();
            private int l = -1;
            private boolean m = false;

            public AnonymousClass1(int i4, String str3, sg.bigo.ads.common.u.a aVar4, String str22, boolean z2, int i32, int i22, Map map2) {
                i = i4;
                str = str3;
                aVar = aVar4;
                str = str22;
                z = z2;
                i = i32;
                i = i22;
                map = map2;
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* bridge */ /* synthetic */ c a(@NonNull sg.bigo.ads.common.u.c.a aVar4) {
                return aVar4;
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @Nullable String str3, int i4) {
                super.a((sg.bigo.ads.common.u.b.a) cVar, str3, i4);
                this.k.add(Integer.valueOf(i4));
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull c cVar2) {
                sg.bigo.ads.common.u.c.a aVar4 = (sg.bigo.ads.common.u.c.a) cVar2;
                a aVar22 = aVar;
                if (aVar22 != null) {
                    aVar22.b();
                }
                b.b(i, str, "success", aVar, str, z, i, i, map, aVar4.a, "success");
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull h hVar) {
                int i4;
                String str3;
                sg.bigo.ads.common.u.a aVar4;
                String str22;
                boolean z2;
                int i22;
                int i32;
                Map map2;
                int i42;
                String message;
                String str32;
                sg.bigo.ads.common.u.b.a aVar22 = (sg.bigo.ads.common.u.b.a) cVar;
                if (this.m || a(aVar22)) {
                    a aVar32 = aVar;
                    if (aVar32 != null) {
                        aVar32.b();
                    }
                    i4 = i;
                    str3 = str;
                    aVar4 = aVar;
                    str22 = str;
                    z2 = z;
                    i22 = i;
                    i32 = i;
                    map2 = map;
                    i42 = this.l;
                    message = "Something wrong occurs when handling the request, but it is still successful";
                    str32 = "success";
                } else {
                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerRequestHelper", "track onError e=" + hVar.getMessage());
                    a aVar42 = aVar;
                    if (aVar42 != null) {
                        aVar42.a();
                    }
                    i4 = i;
                    str3 = str;
                    aVar4 = aVar;
                    str22 = str;
                    z2 = z;
                    i22 = i;
                    i32 = i;
                    map2 = map;
                    i42 = hVar.a;
                    message = hVar.getMessage();
                    str32 = "failure";
                }
                b.b(i4, str3, str32, aVar4, str22, z2, i22, i32, map2, i42, message);
            }

            private boolean a(@NonNull sg.bigo.ads.common.u.b.a aVar4) {
                Iterator<Integer> it = this.k.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    a aVar22 = aVar;
                    if ((aVar22 != null && aVar22.a(iIntValue)) || super.a((AnonymousClass1) aVar4, iIntValue)) {
                        this.l = iIntValue;
                        this.m = true;
                        return true;
                    }
                }
                return false;
            }

            @Override // sg.bigo.ads.common.u.b
            public final /* synthetic */ boolean a(@NonNull sg.bigo.ads.common.u.b.c cVar, int i4) {
                this.k.add(Integer.valueOf(i4));
                return a((sg.bigo.ads.common.u.b.a) cVar);
            }
        });
    }
}
