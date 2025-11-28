package org.chromium.support_lib_boundary;

import android.content.Context;
import android.webkit.WebView;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* loaded from: classes8.dex */
public interface WebViewBuilderBoundaryInterface {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Baseline {
        public static final int DEFAULT = 0;
    }

    public static class Config implements Consumer<BiConsumer<Integer, Object>> {
        public int baseline = 0;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public List f19832oOOoooOOoo = new ArrayList();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public List f19830O000oO000o = new ArrayList();

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public List f19831O00ooO00oo = new ArrayList();

        public void addJavascriptInterface(Object obj, String str, List<String> list) {
            this.f19832oOOoooOOoo.add(obj);
            this.f19830O000oO000o.add(str);
            this.f19831O00ooO00oo.add(list);
        }

        @Override // java.util.function.Consumer
        public void accept(BiConsumer<Integer, Object> biConsumer) {
            biConsumer.accept(0, Integer.valueOf(this.baseline));
            biConsumer.accept(1, new Object[]{this.f19832oOOoooOOoo, this.f19830O000oO000o, this.f19831O00ooO00oo});
        }
    }

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConfigField {
        public static final int BASELINE = 0;
        public static final int JAVASCRIPT_INTERFACE = 1;
    }

    WebView build(Context context, Consumer<BiConsumer<Integer, Object>> consumer);
}
