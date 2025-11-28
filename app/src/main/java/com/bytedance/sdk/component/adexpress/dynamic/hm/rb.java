package com.bytedance.sdk.component.adexpress.dynamic.hm;

import android.text.TextUtils;
import com.ss.ttm.player.MediaFormat;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class rb {
    public static final Map<String, Integer> fxn;
    private String bh;
    private String gff;
    private bh hm;
    private String kg;
    private bh rb;

    static {
        HashMap map = new HashMap();
        fxn = map;
        map.put("root", 8);
        map.put("footer", 6);
        map.put("empty", 6);
        map.put("title", 0);
        map.put(MediaFormat.KEY_SUBTITLE, 0);
        map.put("source", 0);
        map.put("score-count", 0);
        map.put("text_star", 0);
        map.put("text", 0);
        map.put("tag-group", 17);
        map.put("app-version", 0);
        map.put("development-name", 0);
        map.put("privacy-detail", 23);
        map.put("image", 1);
        map.put("image-wide", 1);
        map.put("image-square", 1);
        map.put("image-long", 1);
        map.put("image-splash", 1);
        map.put("image-cover", 1);
        map.put("app-icon", 1);
        map.put("icon-download", 1);
        map.put("logoad", 4);
        map.put("logounion", 5);
        map.put("logo-union", 9);
        map.put("dislike", 3);
        map.put("close", 3);
        map.put("close-fill", 3);
        map.put("webview-close", 22);
        map.put("feedback-dislike", 12);
        map.put("button", 2);
        map.put("downloadWithIcon", 2);
        map.put("downloadButton", 2);
        map.put("fillButton", 2);
        map.put("laceButton", 2);
        map.put("cardButton", 2);
        map.put("colourMixtureButton", 2);
        map.put("arrowButton", 1);
        map.put("download-progress-button", 2);
        map.put("vessel", 6);
        map.put("image-group", 6);
        map.put("custom-component-vessel", 6);
        map.put("carousel", 24);
        map.put("carousel-vessel", 26);
        map.put("leisure-interact", 25);
        map.put("video-hd", 7);
        map.put("video", 7);
        map.put("video-vd", 7);
        map.put("video-sq", 7);
        map.put("muted", 10);
        map.put("star", 11);
        map.put("skip-countdowns", 19);
        map.put("skip-with-countdowns-skip-btn", 21);
        map.put("skip-with-countdowns-video-countdown", 13);
        map.put("skip-with-countdowns-skip-countdown", 20);
        map.put("skip-with-time", 14);
        map.put("skip-with-time-countdown", 13);
        map.put("skip-with-time-skip-btn", 15);
        map.put("skip", 27);
        map.put("timedown", 13);
        map.put("icon", 16);
        map.put("scoreCountWithIcon", 6);
        map.put("split-line", 18);
        map.put("creative-playable-bait", 0);
        map.put("score-count-type-2", 0);
        map.put("lottie", 28);
    }

    public int bh() {
        return this.hm.gs();
    }

    public int fxn() {
        if (TextUtils.isEmpty(this.kg)) {
            return 0;
        }
        if (this.kg.equals("logo")) {
            String str = this.kg + this.gff;
            this.kg = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.kg.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = fxn;
        if (map.get(this.kg) != null) {
            return map.get(this.kg).intValue();
        }
        return -1;
    }

    public String gff() {
        return this.gff;
    }

    public String hm() {
        return this.bh;
    }

    public String kg() {
        return this.kg;
    }

    public bh rb() {
        return this.hm;
    }

    public bh sg() {
        return this.rb;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.kg + "', data='" + this.gff + "', value=" + this.hm + ", themeValue=" + this.rb + ", dataExtraInfo='" + this.bh + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public void gff(String str) {
        this.bh = str;
    }

    public void kg(String str) {
        this.gff = str;
    }

    public void kg(bh bhVar) {
        this.rb = bhVar;
    }

    public void fxn(String str) {
        this.kg = str;
    }

    public void fxn(bh bhVar) {
        this.hm = bhVar;
    }
}
