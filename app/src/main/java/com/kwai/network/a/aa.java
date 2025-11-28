package com.kwai.network.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.core.view.GravityCompat;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.am;
import com.kwai.network.a.bl;
import com.kwai.network.a.j3;
import com.kwai.network.a.pj;
import com.kwai.network.a.xl;
import com.kwai.network.a.y2;
import com.kwai.network.library.neo2.rpn.util.KeyValuePair;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class aa {
    public static Context a;

    public static float a(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    @Nullable
    public static TextUtils.TruncateAt c(int i) {
        if (i == 1) {
            return TextUtils.TruncateAt.START;
        }
        if (i == 2) {
            return TextUtils.TruncateAt.MIDDLE;
        }
        if (i != 3) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    public static void d(@Nullable in inVar, String str) {
        if (inVar != null) {
            inVar.c("ADRenderLogger", str);
        } else {
            Log.w("ADRenderLogger", str);
        }
    }

    public static boolean i(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() != 0 : obj instanceof Number ? ((Number) obj).doubleValue() != AudioStats.AUDIO_AMPLITUDE_NONE : obj instanceof String ? ((String) obj).length() > 0 : obj instanceof Boolean ? ((Boolean) obj).booleanValue() : obj != null;
    }

    public static List<?> j(Object obj) {
        if (obj == null) {
            return Collections.EMPTY_LIST;
        }
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj.getClass().getComponentType() != null) {
            return new sj(obj);
        }
        if (obj instanceof JSONArray) {
            return new tj((JSONArray) obj);
        }
        throw new IllegalArgumentException("Unsupported list type: " + obj.getClass());
    }

    public static Map k(Object obj) {
        if (obj == null) {
            return Collections.EMPTY_MAP;
        }
        if (obj instanceof Map) {
            return (Map) obj;
        }
        if (obj instanceof JSONObject) {
            return new qj((JSONObject) obj);
        }
        throw new IllegalArgumentException("Not a map type: " + obj.getClass());
    }

    public static Object l(Object obj) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) {
            return obj;
        }
        throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
    }

    public static float a(float f, float f2, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static float b(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i = uh.a[jsonTokenPeek.ordinal()];
        if (i == 1) {
            return (float) jsonReader.nextDouble();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + jsonTokenPeek);
        }
        jsonReader.beginArray();
        float fNextDouble = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return fNextDouble;
    }

    public static String c(@Nullable List<? extends e> list) {
        if (list == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends e> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray.toString();
    }

    public static void d(String str) {
        nd.f("ADBrowserLogger", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.a.jg<android.graphics.PointF, android.graphics.PointF> e(android.util.JsonReader r10, com.kwai.network.a.ud r11) throws java.io.IOException {
        /*
            r10.beginObject()
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r2
            r4 = r1
        L8:
            android.util.JsonToken r5 = r10.peek()
            android.util.JsonToken r6 = android.util.JsonToken.END_OBJECT
            if (r5 == r6) goto L75
            java.lang.String r5 = r10.nextName()
            int r6 = r5.hashCode()
            r7 = 107(0x6b, float:1.5E-43)
            r8 = 2
            r9 = 1
            if (r6 == r7) goto L3b
            r7 = 120(0x78, float:1.68E-43)
            if (r6 == r7) goto L31
            r7 = 121(0x79, float:1.7E-43)
            if (r6 == r7) goto L27
            goto L45
        L27:
            java.lang.String r6 = "y"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L45
            r5 = r8
            goto L46
        L31:
            java.lang.String r6 = "x"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L45
            r5 = r9
            goto L46
        L3b:
            java.lang.String r6 = "k"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L45
            r5 = r1
            goto L46
        L45:
            r5 = -1
        L46:
            if (r5 == 0) goto L70
            if (r5 == r9) goto L5e
            if (r5 == r8) goto L50
            r10.skipValue()
            goto L8
        L50:
            android.util.JsonToken r5 = r10.peek()
            android.util.JsonToken r6 = android.util.JsonToken.STRING
            if (r5 != r6) goto L59
            goto L66
        L59:
            com.kwai.network.a.yf r3 = a(r10, r11, r9)
            goto L8
        L5e:
            android.util.JsonToken r5 = r10.peek()
            android.util.JsonToken r6 = android.util.JsonToken.STRING
            if (r5 != r6) goto L6b
        L66:
            r10.skipValue()
            r4 = r9
            goto L8
        L6b:
            com.kwai.network.a.yf r2 = a(r10, r11, r9)
            goto L8
        L70:
            com.kwai.network.a.bg r0 = a(r10, r11)
            goto L8
        L75:
            r10.endObject()
            if (r4 == 0) goto L7f
            java.lang.String r10 = "Lottie doesn't support expressions."
            r11.a(r10)
        L7f:
            if (r0 == 0) goto L82
            return r0
        L82:
            com.kwai.network.a.fg r10 = new com.kwai.network.a.fg
            r10.<init>(r2, r3)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.aa.e(android.util.JsonReader, com.kwai.network.a.ud):com.kwai.network.a.jg");
    }

    public static int a(float f, int i, int i2) {
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fA = a(((i >> 16) & 255) / 255.0f);
        float fA2 = a(((i >> 8) & 255) / 255.0f);
        float fA3 = a((i & 255) / 255.0f);
        float fA4 = a(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fA5 = fA2 + ((a(((i2 >> 8) & 255) / 255.0f) - fA2) * f);
        float fA6 = fA3 + (f * (a((i2 & 255) / 255.0f) - fA3));
        return (Math.round(b(fA + ((fA4 - fA) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(b(fA5) * 255.0f) << 8) | Math.round(b(fA6) * 255.0f);
    }

    public static int b(int i, int i2) {
        return Math.max(Math.min(i, i2), 0);
    }

    public static void c() {
        pj.a(Class.class, "name", new pj.c() { // from class: com.kwai.network.a.oOoOŞoOoO๓Ş
            @Override // com.kwai.network.a.pj.c
            public final Object get(Object obj) {
                return ((Class) obj).getName();
            }
        });
        pj.a(Class.class, "simpleName", new pj.c() { // from class: com.kwai.network.a.oOOooşoOOooವş
            @Override // com.kwai.network.a.pj.c
            public final Object get(Object obj) {
                return ((Class) obj).getSimpleName();
            }
        });
        pj.a(KeyValuePair.class, "key", new pj.c() { // from class: com.kwai.network.a.O000oŠO000o͗Š
            @Override // com.kwai.network.a.pj.c
            public final Object get(Object obj) {
                return ((KeyValuePair) obj).key;
            }
        });
        pj.a(KeyValuePair.class, "value", new pj.c() { // from class: com.kwai.network.a.O00ooťO00ooӂť
            @Override // com.kwai.network.a.pj.c
            public final Object get(Object obj) {
                return ((KeyValuePair) obj).value;
            }
        });
    }

    public static boolean d() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static int a(int i, int i2) {
        return Math.max(Math.min(i, i2), 0);
    }

    public static int b(@NonNull Context context, float f) {
        return f < 0.0f ? (int) f : a(context, f);
    }

    public static void c(@Nullable in inVar, String str) {
        if (inVar != null) {
            inVar.a("ADRenderLogger", str);
        } else {
            Log.i("ADRenderLogger", str);
        }
    }

    public static boolean d(Object obj) {
        return (obj instanceof Map) || (obj instanceof JSONObject);
    }

    public static int a(int i, int i2, int i3) {
        if (i != -1) {
            i3 = b(i) ? Math.min(i, i3) : Math.min(i2, i3);
        }
        return Math.max(i3, 0);
    }

    @Nullable
    public static sl b(cl clVar, @NonNull Context context, @NonNull o2 o2Var) {
        if (o2Var.f == null) {
            return null;
        }
        sl slVar = new sl();
        slVar.d = a(clVar, o2Var.f.c, on.a);
        slVar.b = a(context, o2Var.f.a);
        slVar.c = a(context, o2Var.f.b);
        slVar.a = a(context, o2Var.f.d);
        p2 p2Var = o2Var.b;
        if (p2Var != null) {
            a(clVar, context, slVar.e, p2Var);
        }
        return slVar;
    }

    public static boolean c(Object obj) {
        if (obj == null) {
            return false;
        }
        return (obj instanceof List) || obj.getClass().getComponentType() != null || (obj instanceof JSONArray);
    }

    public static cg d(JsonReader jsonReader, ud udVar) {
        return new cg(a(jsonReader, udVar, ei.a(), xh.a));
    }

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Number)) {
            return obj;
        }
        Number number = (Number) obj;
        double dDoubleValue = number.doubleValue();
        return dDoubleValue == Math.rint(dDoubleValue) ? Integer.valueOf(number.intValue()) : Double.valueOf(dDoubleValue);
    }

    public static final boolean c(String str) {
        if (str != null && str.length() > 7) {
            String strSubstring = str.substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (StringsKt.equals(strSubstring, "https://", true)) {
                return true;
            }
        }
        return false;
    }

    @ColorInt
    public static int a(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        int iNextDouble = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (jsonReader.nextDouble() * 255.0d);
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return Color.argb(255, iNextDouble, iNextDouble2, iNextDouble3);
    }

    @org.jetbrains.annotations.Nullable
    public static final Object b(@org.jetbrains.annotations.Nullable Object obj, @org.jetbrains.annotations.Nullable String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{com.thinkup.core.common.n.mo.on0}, false, 0, 6, (Object) null)) != null) {
            if (listSplit$default.isEmpty()) {
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listSplit$default) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    obj = a(obj, (String) it.next());
                    if (obj == null) {
                        return null;
                    }
                }
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object c(java.lang.Object r5, java.lang.String r6) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            if (r6 == 0) goto L9c
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto Le
            goto L9c
        Le:
            int r1 = r6.length()
            r2 = 0
        L13:
            if (r2 >= r1) goto L9c
            if (r5 == 0) goto L9c
            boolean r3 = r5 instanceof com.kwai.network.a.uj
            if (r3 == 0) goto L26
            com.kwai.network.a.uj r5 = (com.kwai.network.a.uj) r5
            java.lang.String r6 = r6.substring(r2)
            java.lang.Object r5 = r5.getPath(r6)
            return r5
        L26:
            r3 = 46
            int r3 = r6.indexOf(r3, r2)
            if (r3 >= 0) goto L33
            java.lang.String r2 = r6.substring(r2)
            goto L37
        L33:
            java.lang.String r2 = r6.substring(r2, r3)
        L37:
            if (r3 >= 0) goto L3b
            r3 = r1
            goto L3d
        L3b:
            int r3 = r3 + 1
        L3d:
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L99
            boolean r4 = r5 instanceof org.json.JSONObject
            if (r4 == 0) goto L59
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L50
            goto L89
        L50:
            java.lang.Object r5 = r5.opt(r2)
            java.lang.Object r5 = b(r5)
            goto L99
        L59:
            boolean r4 = r5 instanceof java.util.Map
            if (r4 == 0) goto L64
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r5 = r5.get(r2)
            goto L99
        L64:
            boolean r4 = r5 instanceof android.os.Bundle
            if (r4 == 0) goto L6f
            android.os.Bundle r5 = (android.os.Bundle) r5
        L6a:
            java.lang.Object r5 = r5.get(r2)
            goto L99
        L6f:
            boolean r4 = r5 instanceof android.content.Intent
            if (r4 == 0) goto L8d
            java.lang.Class r4 = r5.getClass()
            com.kwai.network.a.pj$c r4 = com.kwai.network.a.pj.a(r4, r2)
            java.lang.Object r4 = r4.get(r5)
            if (r4 != 0) goto L8b
            android.content.Intent r5 = (android.content.Intent) r5
            android.os.Bundle r5 = r5.getExtras()
            if (r5 != 0) goto L6a
        L89:
            r5 = r0
            goto L99
        L8b:
            r5 = r4
            goto L99
        L8d:
            java.lang.Class r4 = r5.getClass()
            com.kwai.network.a.pj$c r2 = com.kwai.network.a.pj.a(r4, r2)
            java.lang.Object r5 = r2.get(r5)
        L99:
            r2 = r3
            goto L13
        L9c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.aa.c(java.lang.Object, java.lang.String):java.lang.Object");
    }

    public static int a(@Nullable cl clVar, String str, int i) {
        if (clVar != null && str != null && str.startsWith("$")) {
            gn gnVar = (gn) ((fn) clVar).a(gn.class);
            String strA = gnVar != null ? a(gnVar, str) : "";
            if (!TextUtils.isEmpty(strA)) {
                str = strA;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Color.parseColor(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return i;
    }

    public static List<PointF> b(JsonReader jsonReader, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            arrayList.add(a(jsonReader, f));
            jsonReader.endArray();
        }
        jsonReader.endArray();
        return arrayList;
    }

    public static int a(@Nullable j3.a aVar) {
        if (aVar == null) {
            return 8388659;
        }
        int iE = on.e(aVar.a);
        int i = aVar.b;
        if (i != 1 && i != 2 && i != 3) {
            i = 1;
        }
        int i2 = iE != 2 ? iE != 3 ? GravityCompat.START : GravityCompat.END : 1;
        return i != 2 ? i != 3 ? i2 | 48 : i2 | 80 : i2 | 16;
    }

    public static void b(@NonNull View view) {
        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
    }

    public static ag c(JsonReader jsonReader, ud udVar) {
        return new ag(a(jsonReader, udVar, 1.0f, th.a));
    }

    public static long a(int i, int i2, @NonNull wl<?> wlVar) {
        in inVarA = a(wlVar);
        mn mnVar = (mn) ((fn) wlVar.c.h).a(mn.class);
        if (i2 != 1 || mnVar == null) {
            return 0L;
        }
        wl<?> wlVarA = mnVar.a(i);
        if (wlVarA instanceof cm) {
            jn jnVar = (jn) ((fn) ((cm) wlVarA).c.h).a(jn.class);
            if (jnVar != null) {
                return jnVar.g();
            }
            return 0L;
        }
        b(inVarA, "key = " + i + " key doesn't match the node type");
        return 0L;
    }

    public static /* synthetic */ void b(ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setLayoutParams(layoutParams);
    }

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static /* synthetic */ void b(FrameLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.topMargin = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setLayoutParams(layoutParams);
    }

    @NonNull
    public static ImageView.ScaleType a(int i) {
        int iD = on.d(i);
        return iD != 1 ? iD != 2 ? iD != 3 ? iD != 4 ? iD != 5 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_XY;
    }

    public static void b(@NonNull RelativeLayout.LayoutParams layoutParams) {
        layoutParams.removeRule(6);
        layoutParams.removeRule(8);
        layoutParams.removeRule(10);
        layoutParams.removeRule(12);
        layoutParams.removeRule(2);
        layoutParams.removeRule(3);
        layoutParams.removeRule(15);
        layoutParams.removeRule(13);
    }

    @Nullable
    public static am.a a(@NonNull Context context, @NonNull cl clVar, @NonNull tl tlVar, @NonNull am.a aVar, @Nullable j2 j2Var) {
        String strA;
        int i;
        m2 m2Var;
        int i2;
        s2 s2Var;
        s2 s2Var2;
        m2 m2Var2;
        j3.a aVar2;
        x2 x2Var;
        s2 s2Var3;
        if (j2Var == null) {
            return null;
        }
        if (j2Var.a == null && j2Var.b == null) {
            return null;
        }
        am.a aVar3 = new am.a();
        a(clVar, context, aVar, aVar3, j2Var);
        j3 j3Var = j2Var.b;
        int i3 = 1;
        boolean z = j3Var != null;
        if (!z || TextUtils.isEmpty(j3Var.a)) {
            strA = aVar.h;
        } else {
            strA = j2Var.b.a;
            gn gnVar = (gn) ((fn) clVar).a(gn.class);
            if (gnVar != null) {
                strA = a(gnVar, strA);
            }
        }
        aVar3.h = strA;
        aVar3.g = (!z || (s2Var3 = j3Var.b) == null) ? aVar.g : s2Var3.a;
        aVar3.f = (!z || TextUtils.isEmpty(j3Var.d)) ? aVar.f : a(clVar, j3Var.d, aVar.f);
        aVar3.i = (!z || (x2Var = j3Var.e) == null) ? aVar.i : x2Var.a;
        aVar3.k = (!z || (aVar2 = j3Var.g) == null) ? aVar.k : a(aVar2);
        aVar3.l = (!z || (m2Var2 = j3Var.h) == null) ? aVar.l : m2Var2.a;
        aVar3.n = (!z || TextUtils.isEmpty(j3Var.c)) ? aVar.n : j3Var.c;
        aVar3.o = (!z || (s2Var2 = j3Var.k) == null) ? aVar.o : a(context, s2Var2.a);
        aVar3.p = (!z || (s2Var = j3Var.n) == null) ? aVar.p : a(context, s2Var.a);
        aVar3.q = (!z || TextUtils.isEmpty(j3Var.l)) ? aVar.q : Integer.valueOf(a(clVar, j3Var.l, aVar.q.intValue()));
        aVar3.r = (!z || (i2 = j3Var.f) == 0) ? aVar.r : c(i2);
        aVar3.s = (z && a((Object[]) j3Var.m)) ? a(context, clVar, Arrays.asList(j3Var.m)) : aVar.s;
        aVar3.m = (!z || (m2Var = j3Var.i) == null) ? aVar.m : m2Var.a;
        if (!z || (i = j3Var.j) == 0) {
            aVar3.j = aVar.j;
            return aVar3;
        }
        if (i == 2) {
            i3 = 8;
        } else if (i == 3) {
            i3 = 16;
        }
        aVar3.j = i3;
        return aVar3;
    }

    public static void b(@Nullable in inVar, String str) {
        if (inVar != null) {
            inVar.b("ADRenderLogger", str);
        } else {
            Log.e("ADRenderLogger", str);
        }
    }

    @Nullable
    public static bl a(int i, @NonNull wl<?> wlVar) {
        mn mnVar = (mn) ((fn) wlVar.c.h).a(mn.class);
        if (mnVar != null) {
            return mnVar.a(i);
        }
        return null;
    }

    public static void b(List<? extends fi<?>> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            fi<?> fiVar = list.get(i2);
            i2++;
            fiVar.f = Float.valueOf(list.get(i2).e);
        }
        fi<?> fiVar2 = list.get(i);
        if (fiVar2.b == 0) {
            list.remove(fiVar2);
        }
    }

    @Nullable
    public static in a(@Nullable wl<?> wlVar) {
        if (wlVar != null) {
            return (in) ((fn) wlVar.c.h).a(in.class);
        }
        return null;
    }

    public static boolean b() {
        boolean zA = ServiceManager.get(g0.class) != null ? ((g0) ServiceManager.get(g0.class)).a((j0) v5.SWITCH_ENABLE_ALLIANCE_DITING_RETRY, true) : false;
        nd.a("AllianceTrack", "enableFailRetry: " + zA);
        return zA;
    }

    @Nullable
    public static kl a(@Nullable v2 v2Var) {
        if (v2Var == null) {
            return null;
        }
        kl klVar = new kl();
        klVar.a = a(v2Var.a);
        klVar.c = a(v2Var.c);
        klVar.b = a(v2Var.b);
        return klVar;
    }

    public static boolean b(int i) {
        return i >= 0;
    }

    @Nullable
    public static pl a(@Nullable d3 d3Var) {
        int[] iArr;
        if (d3Var == null || (iArr = d3Var.a) == null || iArr.length <= 0) {
            return null;
        }
        pl plVar = new pl();
        plVar.a = iArr;
        return plVar;
    }

    public static final boolean b(String str) {
        if (str != null && str.length() > 6) {
            String strSubstring = str.substring(0, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (StringsKt.equals(strSubstring, "http://", true)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static xl.a a(@NonNull Context context, @NonNull cl clVar, @NonNull xl.a aVar, @Nullable j2 j2Var) {
        String strA;
        int i;
        if (j2Var == null) {
            return null;
        }
        if (j2Var.a == null && j2Var.c == null) {
            return null;
        }
        xl.a aVar2 = new xl.a();
        a(clVar, context, aVar, aVar2, j2Var);
        w2 w2Var = j2Var.c;
        boolean z = w2Var != null;
        fn fnVar = (fn) clVar;
        gn gnVar = (gn) fnVar.a(gn.class);
        if (!z || TextUtils.isEmpty(w2Var.a)) {
            strA = aVar.f;
        } else {
            strA = w2Var.a;
            if (gnVar != null) {
                strA = a(gnVar, strA);
            }
        }
        aVar2.f = strA;
        aVar2.g = (!z || TextUtils.isEmpty(w2Var.b)) ? aVar.g : gnVar != null ? a(gnVar, w2Var.b) : w2Var.b;
        aVar2.h = (!z || (i = w2Var.c) == 0) ? aVar.h : a(i);
        aVar2.i = (!z || TextUtils.isEmpty(w2Var.f)) ? aVar.i : a(fnVar, w2Var.f, 0);
        return aVar2;
    }

    @Nullable
    public static Animator b(@NonNull bl blVar, long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        final View viewD = blVar.d();
        bl.a aVarB = blVar.b();
        bl.a aVarC = blVar.c();
        if (viewD == null || aVarC == null) {
            nd.c("ADBrowserLogger", "ADShareViewAnimationBuilder view为空或showingViewInfo为空");
            return null;
        }
        final ViewGroup.LayoutParams layoutParams = viewD.getLayoutParams();
        tl tlVarA = aVarB.a();
        tl tlVarA2 = aVarC.a();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(tlVarA.a, tlVarA2.a);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.oOooOęoOooOၑę
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                aa.a(layoutParams, viewD, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(tlVarA.b, tlVarA2.b);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.oOoooĚoOoooюĚ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                aa.b(layoutParams, viewD, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(j);
        return animatorSet;
    }

    public static zc a() {
        return new zc();
    }

    public static xf b(JsonReader jsonReader, ud udVar) {
        return new xf(a(jsonReader, udVar, 1.0f, oh.a));
    }

    @org.jetbrains.annotations.Nullable
    public static final Object a(@org.jetbrains.annotations.Nullable Object obj, @org.jetbrains.annotations.Nullable String str) {
        Field it;
        if (obj != null) {
            try {
                Field[] declaredFields = obj.getClass().getDeclaredFields();
                if (declaredFields != null) {
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            it = null;
                            break;
                        }
                        it = declaredFields[i];
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        it.setAccessible(true);
                        if (Intrinsics.areEqual(it.getName(), str)) {
                            break;
                        }
                        i++;
                    }
                    if (it != null) {
                        return it.get(obj);
                    }
                }
            } catch (Throwable th) {
                nd.c("findField", ExceptionsKt.stackTraceToString(th));
            }
        }
        return null;
    }

    public static String a(long j) {
        String strValueOf;
        String strValueOf2;
        long j2 = j / 60000;
        long j3 = (j - (60000 * j2)) / 1000;
        if (j2 < 10) {
            strValueOf = "0" + j2;
        } else {
            strValueOf = String.valueOf(j2);
        }
        if (j3 < 10) {
            strValueOf2 = "0" + j3;
        } else {
            strValueOf2 = String.valueOf(j3);
        }
        return strValueOf + ":" + strValueOf2;
    }

    public static String a(@Nullable e eVar) {
        return eVar == null ? "" : eVar.toString();
    }

    public static String a(@Nullable gn gnVar, String str) {
        int i;
        StringBuilder sb = new StringBuilder();
        if (str != null && str.trim().length() > 0) {
            int length = str.length();
            int i2 = 0;
            int i3 = 0;
            boolean z = false;
            while (i2 < length) {
                if (str.charAt(i2) == '$' && (i = i2 + 1) < length && str.charAt(i) == '{') {
                    sb.append((CharSequence) str, i3, i2);
                    z = true;
                    i3 = i2;
                    i2 += 2;
                } else if (str.charAt(i2) == '}' && z) {
                    if (i2 - i3 > 2) {
                        String strTrim = str.substring(i3 + 2, i2).trim();
                        if (gnVar != null) {
                            strTrim = gnVar.a(strTrim);
                        }
                        if (TextUtils.isEmpty(strTrim)) {
                            strTrim = "";
                        }
                        sb.append(strTrim);
                    }
                    i3 = i2 + 1;
                    z = false;
                    i2 = i3;
                } else {
                    i2++;
                }
            }
            if (i3 < length) {
                sb.append((CharSequence) str, i3, length);
            }
        }
        return sb.toString();
    }

    public static String a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                Objects.toString(bundle.get(it.next()));
            }
        }
        if (!(obj instanceof Intent)) {
            return String.valueOf(obj);
        }
        return String.valueOf(obj) + "\nextras: " + a(((Intent) obj).getExtras());
    }

    @Nullable
    public static List a(@NonNull Context context, @NonNull cl clVar, @Nullable List list) {
        if (!a((List<?>) list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        gn gnVar = (gn) ((fn) clVar).a(gn.class);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j3.b bVar = (j3.b) it.next();
            boolean zIsEmpty = TextUtils.isEmpty(bVar.a);
            boolean z = bVar.b != null;
            if (!zIsEmpty && z) {
                ql qlVar = new ql();
                qlVar.b = bVar.b;
                String strA = bVar.a;
                if (gnVar != null) {
                    strA = a(gnVar, strA);
                }
                qlVar.c = strA;
                v2 v2Var = bVar.c;
                qlVar.a = v2Var != null ? a(v2Var) : null;
                qlVar.d = on.c(bVar.d);
                arrayList.add(qlVar);
            }
        }
        return arrayList;
    }

    public static <T> List<fi<T>> a(JsonReader jsonReader, ud udVar, float f, ai<T> aiVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            udVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(vh.a(jsonReader, udVar, f, aiVar, false));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(vh.a(jsonReader, udVar, f, aiVar, true));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(vh.a(jsonReader, udVar, f, aiVar, false));
            }
        }
        jsonReader.endObject();
        b((List<? extends fi<?>>) arrayList);
        return arrayList;
    }

    public static /* synthetic */ void a(int i, RelativeLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (i == 1) {
            layoutParams.setMarginStart(iIntValue);
        } else if (i == 2) {
            layoutParams.topMargin = iIntValue;
        } else if (i == 3) {
            layoutParams.setMarginEnd(iIntValue);
        } else if (i == 4) {
            layoutParams.bottomMargin = iIntValue;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void a(@NonNull Context context, @NonNull il ilVar, @Nullable y2.a aVar) {
        if (aVar != null) {
            ilVar.a = a(context, aVar.c);
            ilVar.d = a(context, aVar.d);
            ilVar.c = a(context, aVar.a);
            ilVar.b = a(context, aVar.b);
        }
    }

    public static void a(@Nullable View view) {
        if (view != null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public static void a(@Nullable View view, int i, int i2) {
        if (view != null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(i, i2));
        }
    }

    public static void a(@Nullable View view, int i, int i2, int i3, int i4) {
        if (view == null || view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = i4;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i2);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void a(@Nullable View view, @NonNull il ilVar) {
        if (view != null) {
            view.setPaddingRelative(ilVar.c, ilVar.a, ilVar.b, ilVar.d);
        }
    }

    public static /* synthetic */ void a(ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.width = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void a(FrameLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.setMarginStart((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
        view.setLayoutParams(layoutParams);
    }

    public static void a(@NonNull RelativeLayout.LayoutParams layoutParams) {
        layoutParams.removeRule(7);
        layoutParams.removeRule(19);
        layoutParams.removeRule(20);
        layoutParams.removeRule(21);
        layoutParams.removeRule(16);
        layoutParams.removeRule(17);
        layoutParams.removeRule(14);
        layoutParams.removeRule(13);
    }

    public static void a(@Nullable cl clVar, @NonNull Context context, @NonNull gl glVar, @NonNull gl glVar2, @Nullable j2 j2Var) {
        s2 s2Var;
        boolean z = (j2Var == null || j2Var.a == null) ? false : true;
        glVar2.b = (!z || (s2Var = j2Var.a.g) == null) ? glVar.b : s2Var.a;
        Drawable drawableA = z ? a(clVar, context, j2Var.a) : null;
        sl slVarB = z ? b(clVar, context, j2Var.a) : null;
        p2 p2Var = z ? j2Var.a.b : null;
        if (drawableA == null) {
            drawableA = glVar.d;
        }
        glVar2.d = drawableA;
        if (slVarB == null) {
            slVarB = glVar.c;
        }
        glVar2.c = slVarB;
        hl hlVar = new hl();
        glVar2.a = hlVar;
        if (p2Var == null) {
            glVar2.a = glVar.a;
        } else {
            a(clVar, context, hlVar, p2Var);
        }
    }

    public static void a(cl clVar, @NonNull Context context, @NonNull hl hlVar, @Nullable p2 p2Var) {
        if (p2Var != null) {
            boolean zD = d();
            int iA = a(context, p2Var.c);
            int iA2 = a(context, p2Var.a);
            int iA3 = a(context, p2Var.d);
            int iA4 = a(context, p2Var.b);
            hlVar.a = zD ? iA2 : iA;
            if (!zD) {
                iA = iA2;
            }
            hlVar.b = iA;
            hlVar.c = zD ? iA4 : iA3;
            if (!zD) {
                iA3 = iA4;
            }
            hlVar.d = iA3;
        }
    }

    public static void a(@Nullable in inVar, String str) {
        if (inVar != null) {
            inVar.d("ADRenderLogger", str);
        } else {
            Log.d("ADRenderLogger", str);
        }
    }

    public static void a(@Nullable in inVar, String str, Throwable th) {
        if (inVar != null) {
            inVar.a("ADRenderLogger", str, th);
        } else {
            Log.e("ADRenderLogger", str, th);
        }
    }

    public static /* synthetic */ void a(n0 n0Var, ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        if (n0Var.a == 4) {
            layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        } else {
            layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        view.setLayoutParams(layoutParams);
    }

    public static void a(tf tfVar, int i, List<tf> list, tf tfVar2, pe peVar) {
        if (tfVar.a(peVar.getName(), i)) {
            list.add(tfVar2.a(peVar.getName()).a(peVar));
        }
    }

    public static void a(@Nullable wl<?> wlVar, long j) {
        nn nnVar;
        if (wlVar == null || (nnVar = (nn) ((fn) wlVar.c.h).a(nn.class)) == null) {
            return;
        }
        nnVar.a(j);
    }

    public static void a(@NonNull wl<?> wlVar, @NonNull ViewGroup viewGroup, @Nullable View view) {
        in inVarA = a(wlVar);
        if (view != null) {
            if (view.getParent() == null) {
                viewGroup.addView(view);
                return;
            }
            b(inVarA, view.getClass().getName() + "  view already has parent");
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
                viewGroup.addView(view);
            } else {
                b(inVarA, view.getClass().getName() + "  parent is not view group");
            }
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Object obj, String str, Object obj2) {
        if (obj instanceof JSONObject) {
            try {
                a((JSONObject) obj, str, l(obj2));
                return;
            } catch (Exception unused) {
                throw new IllegalArgumentException("JSON path set failed: " + str);
            }
        }
        if (obj instanceof Map) {
            if (str == null) {
                return;
            }
            int iIndexOf = str.indexOf(46);
            Map map = (Map) obj;
            if (iIndexOf < 0) {
                map.put(str, obj2);
                return;
            } else {
                a(map.get(str.substring(0, iIndexOf)), str.substring(iIndexOf + 1), obj2);
                return;
            }
        }
        if (obj instanceof uj) {
            uj ujVar = (uj) obj;
            if (ujVar.canSetPath()) {
                ujVar.setPath(str, obj2);
                return;
            }
        }
        throw new IllegalArgumentException("Unsupported type for path: " + obj.getClass());
    }

    public static void a(String str) {
        nd.a("ADBrowserLogger", str);
    }

    public static void a(Throwable th, String str) {
        try {
            yr.a(th);
            nd.a("SDKInitHelper", "onInitError revert errorMag:" + str);
        } catch (Exception e) {
            nd.a("SDKInitHelper", "onInitError revert exception=" + e + "e = " + th + " errorMag = " + str);
        }
    }

    public static void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
        JSONObject jSONObject2;
        if (jSONObject == null || str == null || str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split("\\.");
        for (int i = 0; i < strArrSplit.length - 1; i++) {
            String strTrim = strArrSplit[i].trim();
            if (!strTrim.isEmpty()) {
                try {
                    Object objOpt = jSONObject.opt(strTrim);
                    if (objOpt instanceof JSONObject) {
                        jSONObject2 = (JSONObject) objOpt;
                    } else {
                        jSONObject2 = new JSONObject();
                        jSONObject.put(strTrim, jSONObject2);
                    }
                    jSONObject = jSONObject2;
                } catch (JSONException unused) {
                }
            }
        }
        String strTrim2 = strArrSplit[strArrSplit.length - 1].trim();
        if (strTrim2.isEmpty()) {
            return;
        }
        try {
            if (obj == null) {
                jSONObject.remove(strTrim2);
            } else {
                jSONObject.put(strTrim2, l(obj));
            }
        } catch (JSONException unused2) {
        }
    }

    public static final void a(@NotNull JSONObject addAll, @org.jetbrains.annotations.Nullable JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(addAll, "$this$addAll");
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            addAll.put(next, jSONObject.get(next));
        }
    }

    public static boolean a(InputStream inputStream, OutputStream outputStream, qb qbVar, int i) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable <= 0) {
            iAvailable = 512000;
        }
        byte[] bArr = new byte[i];
        if (a(qbVar, 0, iAvailable)) {
            return false;
        }
        int i2 = 0;
        do {
            int i3 = inputStream.read(bArr, 0, i);
            if (i3 == -1) {
                outputStream.flush();
                return true;
            }
            outputStream.write(bArr, 0, i3);
            i2 += i3;
        } while (!a(qbVar, i2, iAvailable));
        return false;
    }

    public static boolean a(List<?> list) {
        return list != null && list.size() > 0;
    }

    public static boolean a(Map<?, ?> map) {
        return (map == null || map.isEmpty()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(boolean r4, float r5, float r6, int r7, int r8) {
        /*
            r0 = 0
            r1 = 1
            r2 = 3
            r3 = 2
            switch(r8) {
                case 1: goto L53;
                case 2: goto L44;
                case 3: goto L35;
                case 4: goto L26;
                case 5: goto L17;
                case 6: goto L8;
                default: goto L7;
            }
        L7:
            return r4
        L8:
            if (r7 == r3) goto L12
            if (r7 != r2) goto Ld
            goto L12
        Ld:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 < 0) goto L5d
            goto L5c
        L12:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 < 0) goto L64
            goto L63
        L17:
            if (r7 == r3) goto L21
            if (r7 != r2) goto L1c
            goto L21
        L1c:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 > 0) goto L5d
            goto L5c
        L21:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 > 0) goto L64
            goto L63
        L26:
            if (r7 == r3) goto L30
            if (r7 != r2) goto L2b
            goto L30
        L2b:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L5d
            goto L5c
        L30:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L64
            goto L63
        L35:
            if (r7 == r3) goto L3f
            if (r7 != r2) goto L3a
            goto L3f
        L3a:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L5d
            goto L5c
        L3f:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L64
            goto L63
        L44:
            if (r7 == r3) goto L4e
            if (r7 != r2) goto L49
            goto L4e
        L49:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 == 0) goto L5d
            goto L5c
        L4e:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 == 0) goto L64
            goto L63
        L53:
            if (r7 == r3) goto L5f
            if (r7 != r2) goto L58
            goto L5f
        L58:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L5d
        L5c:
            r0 = r1
        L5d:
            r4 = r4 | r0
            return r4
        L5f:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L64
        L63:
            r0 = r1
        L64:
            r4 = r4 & r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.aa.a(boolean, float, float, int, int):boolean");
    }

    public static boolean a(@NonNull float[] fArr, @NonNull q2 q2Var) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        int i = q2Var.b;
        boolean zA = i != 1;
        for (r2 r2Var : q2Var.a) {
            int i2 = r2Var.a;
            if (i2 == 1) {
                zA = a(zA, r2Var.b, f, i, r2Var.c);
            } else if (i2 == 2) {
                zA = a(zA, r2Var.b, f2, i, r2Var.c);
            } else if (i2 == 3) {
                zA = a(zA, r2Var.b, f3, i, r2Var.c);
            }
        }
        return i == 3 ? !zA : zA;
    }

    public static <T> boolean a(T[] tArr) {
        return tArr != null && tArr.length > 0;
    }

    @Nullable
    public static ValueAnimator a(@NonNull final View view, @NonNull final RelativeLayout.LayoutParams layoutParams, final int i, int i2, long j) {
        int marginStart;
        if (i == 1) {
            marginStart = layoutParams.getMarginStart();
        } else if (i == 2) {
            marginStart = layoutParams.topMargin;
        } else if (i == 3) {
            marginStart = layoutParams.getMarginEnd();
        } else {
            if (i != 4) {
                nd.c("ADBrowserLogger", "ADMarginValueAnimationBuilder 不支持 marginType: " + i);
                return null;
            }
            marginStart = layoutParams.bottomMargin;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginStart, i2);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.O0O0oŦO0O0oࢼŦ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                aa.a(i, layoutParams, view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    @SuppressLint({"SwitchIntDef"})
    public static RelativeLayout.LayoutParams a(@NonNull Context context, @NonNull RelativeLayout.LayoutParams layoutParams, @NonNull q1 q1Var) {
        int i = q1Var.d;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    layoutParams.topMargin = a(context, q1Var.c);
                    return layoutParams;
                }
                if (i == 3) {
                    layoutParams.setMarginEnd(a(context, q1Var.c));
                    return layoutParams;
                }
                if (i != 4) {
                    nd.c("ADBrowserLogger", "RelativeLayoutParamBuilder buildLayoutMargin 提供了不支持的边 sourceEdge：" + q1Var.d);
                    return layoutParams;
                }
                layoutParams.bottomMargin = a(context, q1Var.c);
                return layoutParams;
            }
            layoutParams.setMarginStart(a(context, q1Var.c));
        }
        return layoutParams;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x00c7, code lost:
    
        if (r10 == (-6661)) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0059, code lost:
    
        if (r10 == (-6661)) goto L97;
     */
    @android.annotation.SuppressLint({"SwitchIntDef"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.widget.RelativeLayout.LayoutParams a(@androidx.annotation.NonNull android.widget.RelativeLayout.LayoutParams r8, @androidx.annotation.NonNull com.kwai.network.a.q1 r9, int r10) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.aa.a(android.widget.RelativeLayout$LayoutParams, com.kwai.network.a.q1, int):android.widget.RelativeLayout$LayoutParams");
    }

    public static void a(int i, @NonNull View view, @Nullable dk dkVar, @NonNull n0 n0Var, AnimatorSet animatorSet, String str, float[] fArr) {
        nd.a("ADBrowserLogger", "ADViewPropertyAnimationBuilder 执行的是单属性动画 viewProperty：" + str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, str, fArr);
        objectAnimatorOfFloat.setDuration(n0Var.b);
        int i2 = n0Var.c;
        if (i2 == -1) {
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
        } else if (i2 > 1) {
            objectAnimatorOfFloat.setRepeatCount(i2);
        }
        objectAnimatorOfFloat.addListener(new zo(dkVar, fArr, str, i));
        animatorSet.playTogether(objectAnimatorOfFloat);
    }

    @Nullable
    public static Animator a(@NonNull bl blVar, long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        final View viewD = blVar.d();
        bl.a aVarB = blVar.b();
        bl.a aVarC = blVar.c();
        if (viewD == null || aVarC == null) {
            nd.c("ADBrowserLogger", "ADShareViewAnimationBuilder view为空或showingViewInfo为空");
            return null;
        }
        if (!(viewD.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            nd.c("ADBrowserLogger", "ADShareViewAnimationBuilder view的LayoutParams不是FrameLayout.LayoutParams");
            return null;
        }
        final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewD.getLayoutParams();
        Rect rectC = aVarB.c();
        Rect rectC2 = aVarC.c();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(rectC.left, rectC2.left);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.O0Oo0ũO0Oo0ಒũ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                aa.a(layoutParams, viewD, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(rectC.top, rectC2.top);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.O0OooūO0Oooېū
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                aa.b(layoutParams, viewD, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(j);
        return animatorSet;
    }

    public static boolean a(@NonNull final View view, @NonNull final n0 n0Var, AnimatorSet animatorSet, float[] fArr) {
        nd.a("ADBrowserLogger", "ADViewPropertyAnimationBuilder 执行的是宽高改变的动画");
        if (fArr.length != 2) {
            nd.c("ADBrowserLogger", "ADObjectAnimationBuilder 动画配置错误 value.length!=2 adAnimationModel：" + n0Var.toString());
            return true;
        }
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            nd.c("ADBrowserLogger", "ADObjectAnimationBuilder view.getLayoutParams()为空");
            return true;
        }
        int[] iArr = new int[2];
        for (int i = 0; i < fArr.length; i++) {
            if (fArr[i] == -1.0f) {
                iArr[i] = n0Var.a == 4 ? view.getMeasuredWidth() : view.getMeasuredHeight();
            } else {
                iArr[i] = a(view.getContext(), fArr[i]);
            }
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(n0Var.b);
        int i2 = n0Var.c;
        if (i2 == -1) {
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(1);
        } else if (i2 > 1) {
            valueAnimatorOfInt.setRepeatCount(i2);
        }
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.O0OOoŨO0OOoચŨ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                aa.a(n0Var, layoutParams, view, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfInt);
        return false;
    }

    @Nullable
    public static Drawable a(cl clVar, @NonNull Context context, @Nullable o2 o2Var) {
        GradientDrawable.Orientation orientation;
        if (o2Var == null || o2Var.a == 0) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        int i = 0;
        gradientDrawable.setShape(0);
        p2 p2Var = o2Var.b;
        if (p2Var != null) {
            boolean zD = d();
            int iA = a(context, p2Var.c);
            int iA2 = a(context, p2Var.a);
            int iA3 = a(context, p2Var.d);
            int iA4 = a(context, p2Var.b);
            int i2 = zD ? iA2 : iA;
            if (!zD) {
                iA = iA2;
            }
            int i3 = zD ? iA4 : iA3;
            if (!zD) {
                iA3 = iA4;
            }
            float f = iA;
            float f2 = i2;
            float f3 = i3;
            float f4 = iA3;
            gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        }
        if (!TextUtils.isEmpty(o2Var.c)) {
            gradientDrawable.setColor(a(clVar, o2Var.c, on.a));
        }
        h3 h3Var = o2Var.e;
        if (h3Var != null) {
            gradientDrawable.setStroke(a(context, h3Var.a), a(clVar, o2Var.e.b, on.a), a(context, o2Var.e.c), a(context, o2Var.e.d));
        }
        u2 u2Var = o2Var.d;
        if (u2Var != null && u2Var.a != 0) {
            gradientDrawable.setGradientType(0);
            if (a((Object[]) u2Var.c)) {
                int[] iArr = new int[u2Var.c.length];
                while (true) {
                    String[] strArr = u2Var.c;
                    if (i >= strArr.length) {
                        break;
                    }
                    iArr[i] = a(clVar, strArr[i], on.a);
                    i++;
                }
                gradientDrawable.setColors(iArr);
            }
            switch (on.a(u2Var.b)) {
                case 2:
                    orientation = GradientDrawable.Orientation.BL_TR;
                    break;
                case 3:
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    break;
                case 4:
                    orientation = GradientDrawable.Orientation.BR_TL;
                    break;
                case 5:
                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    break;
                case 6:
                    orientation = GradientDrawable.Orientation.TR_BL;
                    break;
                case 7:
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    break;
                case 8:
                    orientation = GradientDrawable.Orientation.TL_BR;
                    break;
                default:
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    break;
            }
            gradientDrawable.setOrientation(orientation);
        }
        return gradientDrawable;
    }

    public static Executor a(int i, int i2, rc rcVar) {
        return new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) (rcVar == rc.LIFO ? new uc() : new LinkedBlockingQueue()), new bc(i2, "uil-pool-"));
    }

    public static int a(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    @NonNull
    public static Rect a(@NonNull Rect rect, @Nullable sl slVar) {
        Rect rect2 = new Rect();
        rect2.top = rect.top;
        rect2.left = rect.left;
        rect2.right = rect.right;
        rect2.bottom = rect.bottom;
        if (slVar != null) {
            int iA = qn.a(slVar);
            int iAbs = slVar.a + Math.abs(slVar.c);
            int i = rect.right - rect.left;
            int i2 = rect.bottom - rect.top;
            int i3 = rect2.top - iAbs;
            rect2.top = i3;
            int i4 = rect2.left - iA;
            rect2.left = i4;
            rect2.right = i4 + i + (iA * 2);
            rect2.bottom = i3 + i2 + (iAbs * 2);
        }
        return rect2;
    }

    @NonNull
    public static tl a(@NonNull tl tlVar, @Nullable sl slVar) {
        tl tlVar2 = new tl();
        int i = tlVar.a;
        tlVar2.a = i;
        tlVar2.b = tlVar.b;
        if (slVar != null) {
            tlVar2.a = i + (qn.a(slVar) * 2);
            tlVar2.b += (slVar.a + Math.abs(slVar.c)) * 2;
        }
        return tlVar2;
    }

    public static String a(Collection collection, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (z) {
                sb.append(str);
            } else {
                z = true;
            }
            sb.append(next == null ? "" : String.valueOf(next));
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.PointF a(android.util.JsonReader r6, float r7) throws java.io.IOException {
        /*
            int[] r0 = com.kwai.network.a.uh.a
            android.util.JsonToken r1 = r6.peek()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto La2
            r2 = 2
            if (r0 == r2) goto L7e
            r2 = 3
            if (r0 != r2) goto L63
            r6.beginObject()
            r0 = 0
            r2 = r0
        L1a:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L58
            java.lang.String r3 = r6.nextName()
            int r4 = r3.hashCode()
            r5 = 120(0x78, float:1.68E-43)
            if (r4 == r5) goto L3b
            r5 = 121(0x79, float:1.7E-43)
            if (r4 == r5) goto L31
            goto L45
        L31:
            java.lang.String r4 = "y"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L45
            r3 = r1
            goto L46
        L3b:
            java.lang.String r4 = "x"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L45
            r3 = 0
            goto L46
        L45:
            r3 = -1
        L46:
            if (r3 == 0) goto L53
            if (r3 == r1) goto L4e
            r6.skipValue()
            goto L1a
        L4e:
            float r0 = b(r6)
            goto L1a
        L53:
            float r2 = b(r6)
            goto L1a
        L58:
            r6.endObject()
            android.graphics.PointF r6 = new android.graphics.PointF
            float r2 = r2 * r7
            float r0 = r0 * r7
            r6.<init>(r2, r0)
            return r6
        L63:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown point starts with "
            r0.append(r1)
            android.util.JsonToken r6 = r6.peek()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L7e:
            r6.beginArray()
            double r0 = r6.nextDouble()
            float r0 = (float) r0
            double r1 = r6.nextDouble()
            float r1 = (float) r1
        L8b:
            android.util.JsonToken r2 = r6.peek()
            android.util.JsonToken r3 = android.util.JsonToken.END_ARRAY
            if (r2 == r3) goto L97
            r6.skipValue()
            goto L8b
        L97:
            r6.endArray()
            android.graphics.PointF r6 = new android.graphics.PointF
            float r0 = r0 * r7
            float r1 = r1 * r7
            r6.<init>(r0, r1)
            return r6
        La2:
            double r0 = r6.nextDouble()
            float r0 = (float) r0
            double r1 = r6.nextDouble()
            float r1 = (float) r1
        Lac:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto Lb6
            r6.skipValue()
            goto Lac
        Lb6:
            android.graphics.PointF r6 = new android.graphics.PointF
            float r0 = r0 * r7
            float r1 = r1 * r7
            r6.<init>(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.aa.a(android.util.JsonReader, float):android.graphics.PointF");
    }

    public static bg a(JsonReader jsonReader, ud udVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(new ef(udVar, vh.a(jsonReader, udVar, ei.a(), wh.a, jsonReader.peek() == JsonToken.BEGIN_OBJECT)));
            }
            jsonReader.endArray();
            b((List<? extends fi<?>>) arrayList);
        } else {
            arrayList.add(new fi(a(jsonReader, ei.a())));
        }
        return new bg(arrayList);
    }

    /* renamed from: a */
    public static ig m11852a(JsonReader jsonReader, ud udVar) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        bg bgVar = null;
        dg dgVar = null;
        ag agVar = null;
        jg<PointF, PointF> jgVarE = null;
        yf yfVarA = null;
        yf yfVarA2 = null;
        yf yfVarA3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("k")) {
                            bgVar = a(jsonReader, udVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case "o":
                    agVar = c(jsonReader, udVar);
                    continue;
                case "p":
                    jgVarE = e(jsonReader, udVar);
                    continue;
                case "r":
                    break;
                case "s":
                    dgVar = new dg((List<fi<ii>>) a(jsonReader, udVar, 1.0f, yh.a));
                    continue;
                case "eo":
                    yfVarA3 = a(jsonReader, udVar, false);
                    continue;
                case "rz":
                    udVar.a("Lottie doesn't support 3D layers.");
                    break;
                case "so":
                    yfVarA2 = a(jsonReader, udVar, false);
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            yfVarA = a(jsonReader, udVar, false);
        }
        if (z) {
            jsonReader.endObject();
        }
        if (bgVar == null) {
            Log.w("LOTTIE", "Layer has no transform property. You may be using an unsupported layer type such as a camera.");
            bgVar = new bg();
        }
        if (dgVar == null) {
            dgVar = new dg(new ii(1.0f, 1.0f));
        }
        dg dgVar2 = dgVar;
        if (agVar == null) {
            agVar = new ag();
        }
        return new ig(bgVar, jgVarE, dgVar2, yfVarA, agVar, yfVarA2, yfVarA3);
    }

    public static yf a(JsonReader jsonReader, ud udVar, boolean z) {
        return new yf(a(jsonReader, udVar, z ? ei.a() : 1.0f, rh.a));
    }

    public static void a(Throwable th, ca caVar, String str, String str2, Set<Throwable> set) {
        if (set.contains(th)) {
            ((da) caVar).a.println((Object) ("\t[CIRCULAR REFERENCE:" + th + "]"));
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        da daVar = (da) caVar;
        daVar.a.println((Object) (str2 + str + th));
        for (StackTraceElement stackTraceElement : stackTrace) {
            daVar.a.println((Object) (str2 + "\tat " + stackTraceElement));
        }
        for (Throwable th2 : th.getSuppressed()) {
            a(th2, caVar, "Suppressed: ", str2 + "\t", set);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            a(cause, caVar, "Caused by: ", str2, set);
        }
    }

    public static void a(Throwable th, ca caVar) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        synchronized (((da) caVar).a) {
            try {
                ((da) caVar).a.println(th);
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    ((da) caVar).a.println((Object) ("\tat " + stackTraceElement));
                }
                for (Throwable th2 : th.getSuppressed()) {
                    a(th2, caVar, "Suppressed: ", "\t", (Set<Throwable>) setNewSetFromMap);
                }
                Throwable cause = th.getCause();
                if (cause != null) {
                    a(cause, caVar, "Caused by: ", "", (Set<Throwable>) setNewSetFromMap);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static void a(fj fjVar) {
        fjVar.a(at.a);
        fjVar.a(at.b);
        fjVar.a(at.c);
        fjVar.a(at.d);
        fjVar.a(at.e);
        fjVar.a(ss.g, ms.c, ns.c, ps.d, qs.c, rs.c, os.c);
    }

    public static void a(@NonNull nr nrVar, @NonNull Map<String, String> map, @Nullable kr krVar) {
        nrVar.a(map);
        jr jrVar = jr.b;
        List<nr> listSingletonList = Collections.singletonList(nrVar);
        jrVar.getClass();
        if (listSingletonList == null || listSingletonList.size() == 0) {
            return;
        }
        for (nr nrVar2 : listSingletonList) {
            if (nrVar2 != null && !TextUtils.isEmpty(nrVar2.a())) {
                jrVar.a.a(new or(nrVar2, krVar));
            }
        }
        jrVar.a();
    }

    public static void a(@NonNull String str, @Nullable kn knVar, long j) throws JSONException {
        if (knVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration_ms", j);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            knVar.a(str, jSONObject);
        }
    }

    public static void a(View view, Rect rect, @Nullable sl slVar) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int iA = rect.left;
                int iAbs = rect.top;
                int iAbs2 = rect.right;
                int iAbs3 = rect.bottom;
                if (slVar != null) {
                    iA -= qn.a(slVar);
                    iAbs2 += slVar.a + Math.abs(slVar.b);
                    iAbs -= slVar.a + Math.abs(slVar.c);
                    iAbs3 += slVar.a + Math.abs(slVar.c);
                }
                marginLayoutParams.topMargin = iAbs;
                marginLayoutParams.bottomMargin = iAbs3;
                marginLayoutParams.setMarginStart(iA);
                marginLayoutParams.setMarginEnd(iAbs2);
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean a(qb qbVar, int i, int i2) {
        if (qbVar != null) {
            kc kcVar = (kc) qbVar;
            if (!kcVar.p) {
                if (kcVar.d() || kcVar.e()) {
                    if ((i * 100) / i2 < 75) {
                        return true;
                    }
                } else if (kcVar.o != null) {
                    kc.a(new jc(kcVar, i, i2), false, kcVar.c, kcVar.a);
                }
            }
        }
        return false;
    }
}
