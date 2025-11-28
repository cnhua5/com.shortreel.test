package com.kwai.network.a;

import androidx.camera.video.AudioStats;
import com.kwai.network.a.d;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class b {
    public static final Charset a = Charset.forName("UTF-8");
    public static final Object b;

    static {
        Charset.forName("ISO-8859-1");
        b = new Object();
    }

    public static Object a(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
            case 2:
                return Float.valueOf(0.0f);
            case 3:
            case 4:
            case 6:
            case 16:
            case 18:
                return 0L;
            case 5:
            case 7:
            case 13:
            case 14:
            case 15:
            case 17:
                return 0;
            case 8:
                return Boolean.FALSE;
            case 9:
                return "";
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException("Type: " + i + " is not a primitive type.");
            case 12:
                return g.d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> a(a aVar, Map<K, V> map, d.b bVar, int i, int i2, V v, int i3, int i4) {
        ((d.a) bVar).getClass();
        Object map2 = map;
        if (map == null) {
            map2 = new HashMap();
        }
        int iB = aVar.b(aVar.g());
        Object objA = null;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == i3) {
                objA = aVar.c(i);
            } else if (iJ == i4) {
                if (i2 == 11) {
                    aVar.a((e) v);
                } else {
                    v = (V) aVar.c(i2);
                }
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        aVar.a(0);
        aVar.g = iB;
        aVar.k();
        if (objA == null) {
            objA = a(i);
        }
        if (v == 0) {
            v = a(i2);
        }
        ((Map) map2).put(objA, v);
        return (Map<K, V>) map2;
    }
}
