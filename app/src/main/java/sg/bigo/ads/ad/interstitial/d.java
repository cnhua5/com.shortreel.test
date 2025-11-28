package sg.bigo.ads.ad.interstitial;

import android.webkit.ValueCallback;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.common.w.b;

/* loaded from: classes8.dex */
public final class d {
    public static int a = -1;
    public static int b = -14671580;
    private final WeakHashMap<TextView, d> d = new WeakHashMap<>();
    private final WeakHashMap<ValueCallback<Double>, d> e = new WeakHashMap<>();
    private double f = Double.NaN;
    int c = b;

    /* renamed from: sg.bigo.ads.ad.interstitial.d$1 */
    public static class AnonymousClass1 extends b.a {
        final /* synthetic */ TextView a;
        final /* synthetic */ b.a b;

        public AnonymousClass1(TextView textView, b.a aVar) {
            textView = textView;
            aVar = aVar;
        }

        @Override // sg.bigo.ads.common.w.b.a
        public final long a() {
            b.a aVar = aVar;
            if (aVar != null) {
                return aVar.a();
            }
            return 0L;
        }

        @Override // sg.bigo.ads.common.w.b.a
        public final void b(int i) {
            b.a aVar = aVar;
            if (aVar != null) {
                aVar.b(i);
            }
        }

        @Override // sg.bigo.ads.common.w.b.a
        public final boolean a(int i) {
            d.a(textView, sg.bigo.ads.common.w.b.a(i));
            b.a aVar = aVar;
            if (aVar == null) {
                return false;
            }
            aVar.a(i);
            return false;
        }
    }

    public interface a {
        int a();
    }

    public final int a(int i) {
        int iB = sg.bigo.ads.common.w.b.b(i);
        this.f = sg.bigo.ads.common.w.b.a(iB);
        Iterator<Map.Entry<TextView, d>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            TextView key = it.next().getKey();
            if (key != null) {
                a(key, this.f);
                this.c = this.f <= 3.0d ? b : a;
            }
        }
        Iterator<Map.Entry<ValueCallback<Double>, d>> it2 = this.e.entrySet().iterator();
        while (it2.hasNext()) {
            ValueCallback<Double> key2 = it2.next().getKey();
            if (key2 != null) {
                key2.onReceiveValue(Double.valueOf(this.f));
            }
        }
        return iB;
    }

    public final void b(TextView textView) {
        if (textView == null) {
            return;
        }
        this.d.put(textView, this);
        double d = this.f;
        if (d != Double.NaN) {
            a(textView, d);
        }
    }

    public static void b(@NonNull TextView textView, int i) {
        a(textView, i, null);
    }

    public final void a(ValueCallback<Double> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        this.e.put(valueCallback, this);
        double d = this.f;
        if (d != Double.MIN_VALUE) {
            valueCallback.onReceiveValue(Double.valueOf(d));
        }
    }

    public final void a(TextView textView) {
        if (textView == null) {
            return;
        }
        this.d.remove(textView);
    }

    public static void a(@NonNull TextView textView, double d) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(d <= 3.0d ? b : a);
    }

    public static void a(@NonNull TextView textView, int i) {
        if (textView == null) {
            return;
        }
        a(textView, sg.bigo.ads.common.w.b.a(i));
    }

    public static void a(@NonNull TextView textView, int i, @Nullable b.a aVar) {
        if (textView == null) {
            return;
        }
        sg.bigo.ads.common.w.b.a(textView, i, new b.a() { // from class: sg.bigo.ads.ad.interstitial.d.1
            final /* synthetic */ TextView a;
            final /* synthetic */ b.a b;

            public AnonymousClass1(TextView textView2, b.a aVar2) {
                textView = textView2;
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.common.w.b.a
            public final long a() {
                b.a aVar2 = aVar;
                if (aVar2 != null) {
                    return aVar2.a();
                }
                return 0L;
            }

            @Override // sg.bigo.ads.common.w.b.a
            public final void b(int i2) {
                b.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.b(i2);
                }
            }

            @Override // sg.bigo.ads.common.w.b.a
            public final boolean a(int i2) {
                d.a(textView, sg.bigo.ads.common.w.b.a(i2));
                b.a aVar2 = aVar;
                if (aVar2 == null) {
                    return false;
                }
                aVar2.a(i2);
                return false;
            }
        });
    }
}
