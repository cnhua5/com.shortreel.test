package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class vj {
    public static final ConcurrentHashMap<String, Pattern> a = new ConcurrentHashMap<>();
    public static a b = null;

    public static class a {
        public final String a;
        public final String b;
        public Pattern c;
        public Matcher d;
        public Boolean e;
        public Boolean f;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public boolean a() {
            if (this.f == null) {
                this.e = null;
                this.f = Boolean.valueOf(this.d.find());
            }
            return this.f.booleanValue();
        }

        public boolean b() {
            if (this.e == null) {
                this.f = null;
                this.e = Boolean.valueOf(this.d.matches());
            }
            return this.e.booleanValue();
        }

        public boolean equals(@Nullable Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }
    }

    public static a a(@NonNull String str, @NonNull String str2) {
        a aVar = b;
        a aVar2 = new a(str, str2);
        if (aVar2.equals(aVar)) {
            return aVar;
        }
        ConcurrentHashMap<String, Pattern> concurrentHashMap = a;
        Pattern patternCompile = concurrentHashMap.get(str);
        if (patternCompile == null) {
            patternCompile = Pattern.compile(str);
            if (concurrentHashMap.size() >= 16) {
                concurrentHashMap.clear();
            }
            concurrentHashMap.put(str, patternCompile);
        }
        aVar2.c = patternCompile;
        aVar2.d = patternCompile.matcher(str2);
        b = aVar2;
        return aVar2;
    }
}
