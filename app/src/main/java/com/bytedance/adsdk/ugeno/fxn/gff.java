package com.bytedance.adsdk.ugeno.fxn;

import java.util.Map;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff {
    private fxn bh;
    private Map<String, TreeMap<Float, String>> fxn;
    private int gff;
    private JSONObject hie;
    private String hm;
    private int jq = 1;
    private long kg;
    private long rb;

    /* renamed from: sg, reason: collision with root package name */
    private String f19924sg;
    private String tw;

    public static class fxn {
        public String fxn;
        public String kg;
    }

    public long bh() {
        return this.rb;
    }

    public JSONObject fxn() {
        return this.hie;
    }

    public long gff() {
        return this.kg;
    }

    public int hie() {
        return this.jq;
    }

    public int hm() {
        return this.gff;
    }

    public String jq() {
        return this.tw;
    }

    public Map<String, TreeMap<Float, String>> kg() {
        return this.fxn;
    }

    public String rb() {
        return this.hm;
    }

    public fxn sg() {
        return this.bh;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.fxn + ", mDuration=" + this.kg + ", mPlayCount=" + this.gff + ", mPlayDirection=" + this.hm + ", mDelay=" + this.rb + ", mName=" + this.tw + ", mPlayState=" + this.jq + ", mTransformOrigin='" + this.bh + "', mTimingFunction='" + this.f19924sg + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public String tw() {
        return this.f19924sg;
    }

    public void fxn(JSONObject jSONObject) {
        this.hie = jSONObject;
    }

    public void gff(String str) {
        this.tw = str;
    }

    public void kg(long j) {
        this.rb = j;
    }

    public void fxn(Map<String, TreeMap<Float, String>> map) {
        this.fxn = map;
    }

    public void kg(String str) {
        this.f19924sg = str;
    }

    public void fxn(long j) {
        this.kg = j;
    }

    public void kg(int i) {
        this.jq = i;
    }

    public void fxn(int i) {
        this.gff = i;
    }

    public void fxn(String str) {
        this.hm = str;
    }

    public void fxn(fxn fxnVar) {
        this.bh = fxnVar;
    }
}
