package sg.bigo.ads.core.b.b;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes7.dex */
public final class b {
    final sg.bigo.ads.core.b.a.a a;
    public Set<sg.bigo.ads.common.g.b.a> b;
    public Set<sg.bigo.ads.common.g.b.a> c;
    long d = 0;
    a e;

    /* renamed from: sg.bigo.ads.core.b.b.b$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            long jCurrentTimeMillis = System.currentTimeMillis() - bVar.a.c;
            sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "clearEventInfo");
            sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "clearEventInfo count = ".concat(String.valueOf(sg.bigo.ads.common.g.a.a.b("tb_event", "ctime < ".concat(String.valueOf(jCurrentTimeMillis)), null))));
            bVar.b.addAll(bVar.f());
            long j = sg.bigo.ads.common.x.a.j();
            bVar.d = j;
            if (j == 0) {
                bVar.d = System.currentTimeMillis();
            }
            bVar.e = a.a();
            bVar.a();
        }
    }

    public static class a {
        int a;
        int b;
        int c;
        int d;

        private a() {
        }

        public static a a() {
            a aVar = new a();
            String strK = sg.bigo.ads.common.x.a.k();
            if (!q.a((CharSequence) strK)) {
                String[] strArrSplit = strK.split(",");
                if (strArrSplit.length == 4) {
                    try {
                        aVar.a = Integer.parseInt(strArrSplit[0]);
                        aVar.b = Integer.parseInt(strArrSplit[1]);
                        aVar.c = Integer.parseInt(strArrSplit[2]);
                        aVar.d = Integer.parseInt(strArrSplit[3]);
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return aVar;
        }

        public final boolean b() {
            return ((this.a + this.b) + this.c) + this.d == 0;
        }

        public final void c() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            sg.bigo.ads.common.x.a.d(toString());
        }

        @NonNull
        public final String toString() {
            return this.a + "," + this.b + "," + this.c + "," + this.d;
        }
    }

    public b(@NonNull sg.bigo.ads.core.b.a.a aVar) {
        this.a = aVar;
        this.b = p.a(aVar.a);
        this.c = p.a(aVar.a);
        sg.bigo.ads.core.b.c.b.a(new Runnable() { // from class: sg.bigo.ads.core.b.b.b.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                long jCurrentTimeMillis = System.currentTimeMillis() - bVar.a.c;
                sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "clearEventInfo");
                sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "clearEventInfo count = ".concat(String.valueOf(sg.bigo.ads.common.g.a.a.b("tb_event", "ctime < ".concat(String.valueOf(jCurrentTimeMillis)), null))));
                bVar.b.addAll(bVar.f());
                long j = sg.bigo.ads.common.x.a.j();
                bVar.d = j;
                if (j == 0) {
                    bVar.d = System.currentTimeMillis();
                }
                bVar.e = a.a();
                bVar.a();
            }
        });
    }

    public final void a() {
        a aVar = this.e;
        if (aVar == null || aVar.b()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.d;
        if (jCurrentTimeMillis - j >= 300000) {
            a aVar2 = this.e;
            sg.bigo.ads.core.d.b.a(j, aVar2.a, aVar2.b, aVar2.c, aVar2.d);
            this.d = jCurrentTimeMillis;
            sg.bigo.ads.common.x.a.d(jCurrentTimeMillis);
            this.e.c();
        }
    }

    public final synchronized List<sg.bigo.ads.common.g.b.a> b() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.b);
            Iterator<sg.bigo.ads.common.g.b.a> it = this.c.iterator();
            while (it.hasNext()) {
                arrayList.remove(it.next());
            }
            this.b.clear();
            this.c.addAll(arrayList);
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized int c() {
        return this.b.size();
    }

    public final synchronized boolean d() {
        return this.b.isEmpty();
    }

    public final synchronized void e() {
        try {
            if (this.b.isEmpty()) {
                List<sg.bigo.ads.common.g.b.a> listF = f();
                Iterator<sg.bigo.ads.common.g.b.a> it = this.c.iterator();
                while (it.hasNext()) {
                    listF.remove(it.next());
                }
                this.b.addAll(listF);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final List<sg.bigo.ads.common.g.b.a> f() {
        return sg.bigo.ads.common.g.c.a.a(this.a.a());
    }

    public final synchronized void g() {
        this.c.clear();
        this.b.clear();
    }

    public final synchronized void a(List<sg.bigo.ads.common.g.b.a> list, boolean z) {
        try {
            this.c.removeAll(list);
            if (!z) {
                this.b.addAll(list);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<sg.bigo.ads.common.g.b.a> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(it.next().a));
            }
            sg.bigo.ads.common.g.c.a.a(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final synchronized void a(sg.bigo.ads.common.g.b.a aVar) {
        try {
            this.b.add(aVar);
            sg.bigo.ads.common.t.a.a(0, 3, "EventDbHelper", "insertEventInfo:" + aVar.toString());
            ContentValues contentValues = new ContentValues();
            contentValues.put("event_action", aVar.b);
            contentValues.put("event_info", aVar.c);
            contentValues.put("states", Integer.valueOf(aVar.d));
            contentValues.put("ext", aVar.e);
            long jCurrentTimeMillis = aVar.f;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            contentValues.put("ctime", Long.valueOf(jCurrentTimeMillis));
            long jCurrentTimeMillis2 = aVar.g;
            if (jCurrentTimeMillis2 == 0) {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            contentValues.put("mtime", Long.valueOf(jCurrentTimeMillis2));
            aVar.a = sg.bigo.ads.common.g.a.a.a("tb_event", contentValues);
            a();
            a aVar2 = this.e;
            String str = aVar.b;
            switch (str.hashCode()) {
                case -1274499742:
                    if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED)) {
                        aVar2.b++;
                        break;
                    }
                    break;
                case 3327206:
                    if (str.equals("load")) {
                        aVar2.a++;
                        break;
                    }
                    break;
                case 120623625:
                    if (str.equals("impression")) {
                        aVar2.c++;
                        break;
                    }
                    break;
                case 860524583:
                    if (str.equals("clicked")) {
                        aVar2.d++;
                        break;
                    }
                    break;
            }
            sg.bigo.ads.common.x.a.d(aVar2.toString());
        } catch (Throwable th) {
            throw th;
        }
    }
}
