package com.bykv.vk.openvk.fxn.fxn.fxn.gff;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff implements Serializable {
    private kg bh;
    private int ckl;
    private int dx;
    public int gff;
    private boolean je;
    private boolean jq;
    private int ke;
    public String kg;
    private String rlu;
    private long rmu;

    /* renamed from: sg */
    private kg f19852sg;
    private String tw;
    private boolean ud;
    private int ums;
    private String xdg;
    private int zu;
    private int hie = 204800;
    private int dgx = 0;
    private int mvp = 0;
    protected float fxn = -1.0f;
    public final HashMap<String, Object> hm = new HashMap<>();
    private int iwp = 10000;
    private int jz = 10000;
    private int bx = 10000;
    private int uhw = 0;
    public int rb = 1;
    private JSONObject mve = new JSONObject();

    public gff(String str, kg kgVar, kg kgVar2, int i, int i2) {
        this.dx = 0;
        this.ums = 0;
        this.tw = str;
        this.bh = kgVar;
        this.f19852sg = kgVar2;
        this.dx = i;
        this.ums = i2;
    }

    public int bh() {
        if (zu()) {
            return this.f19852sg.ckl();
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            return kgVar.ckl();
        }
        return 0;
    }

    public kg bx() {
        return this.f19852sg;
    }

    public float ckl() {
        float f = this.fxn;
        if (f != -1.0f) {
            return f;
        }
        if (zu()) {
            return this.f19852sg.tw();
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            return kgVar.tw();
        }
        return -1.0f;
    }

    public boolean dgx() {
        return this.je;
    }

    public int dx() {
        return this.jz;
    }

    public void fxn(int i) {
        this.ke = i;
    }

    public JSONObject gff() {
        return this.mve;
    }

    public long hie() {
        return this.rmu;
    }

    public int hm() {
        return this.mve.optInt("pitaya_cache_size", 0);
    }

    public int iwp() {
        return this.uhw;
    }

    public int je() {
        return this.dx;
    }

    public int jq() {
        return this.ckl;
    }

    public kg jz() {
        return this.bh;
    }

    public boolean kg() {
        return this.ke == 2;
    }

    public long mvp() {
        if (zu()) {
            return this.f19852sg.rb();
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            return kgVar.rb();
        }
        return 0L;
    }

    public String rb() {
        return this.tw;
    }

    public boolean rlu() {
        if (zu()) {
            return this.f19852sg.ums();
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            return kgVar.ums();
        }
        return true;
    }

    public String rmu() {
        if (zu()) {
            return this.f19852sg.zu();
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            return kgVar.zu();
        }
        return null;
    }

    public boolean sg() {
        return this.ud;
    }

    public int tw() {
        return this.zu;
    }

    public int ud() {
        return this.iwp;
    }

    public boolean uhw() {
        return this.jq;
    }

    public int ums() {
        return this.bx;
    }

    public String xdg() {
        if (zu()) {
            return this.f19852sg.dgx();
        }
        kg kgVar = this.bh;
        if (kgVar != null) {
            return kgVar.dgx();
        }
        return null;
    }

    public boolean zu() {
        kg kgVar;
        if (this.ums != 1 || (kgVar = this.f19852sg) == null || TextUtils.isEmpty(kgVar.dgx())) {
            return false;
        }
        return com.bykv.vk.openvk.fxn.fxn.fxn.gff.bh() == 2 ? Build.VERSION.SDK_INT >= 26 : this.dx == 1;
    }

    public boolean fxn() {
        int i = this.ke;
        return i == 1 || i == 2;
    }

    public void gff(int i) {
        this.ckl = i;
    }

    public void hm(String str) {
        this.kg = str;
    }

    public void kg(String str) {
        this.rlu = str;
    }

    public synchronized Object rb(String str) {
        return this.hm.get(str);
    }

    public void sg(int i) {
        this.bx = i;
    }

    public void tw(int i) {
        this.uhw = i;
    }

    public void fxn(String str) {
        this.tw = str;
    }

    public void gff(String str) {
        this.xdg = str;
    }

    public void hm(int i) {
        this.gff = i;
    }

    public void kg(int i) {
        this.zu = i;
    }

    public void rb(int i) {
        this.iwp = i;
    }

    public void fxn(long j) {
        this.rmu = j;
    }

    public void kg(boolean z) {
        this.jq = z;
    }

    public void bh(int i) {
        this.jz = i;
    }

    public void fxn(boolean z) {
        this.je = z;
    }

    public synchronized void fxn(String str, Object obj) {
        this.hm.put(str, obj);
    }
}
