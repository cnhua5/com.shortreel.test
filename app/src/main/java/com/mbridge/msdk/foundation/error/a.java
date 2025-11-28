package com.mbridge.msdk.foundation.error;

import android.text.TextUtils;
import android.util.SparseArray;
import com.thinkup.expressad.foundation.oo.m;

/* loaded from: classes6.dex */
public class a {
    private static final SparseArray<String> a;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        a = sparseArray;
        sparseArray.put(m.oom, "exception when request");
        sparseArray.put(m.m, "v3 params invalid");
        sparseArray.put(m.n, "v3 request error");
        sparseArray.put(m.o0, "v3 response error");
        sparseArray.put(m.oo, "video download error");
        sparseArray.put(m.om, "big template download error");
        sparseArray.put(m.on, "template download error");
        sparseArray.put(m.m0, "endcard template download error");
        sparseArray.put(m.mon, "image download error");
        sparseArray.put(m.mo, "big template render error");
        sparseArray.put(m.mm, "template render error");
        sparseArray.put(m.mn, "load time out error");
        sparseArray.put(m.n0, "render half img fail");
        sparseArray.put(m.no, "write marid fail");
        sparseArray.put(m.nm, "download js file fail");
        sparseArray.put(m.nn, "isready false error");
        sparseArray.put(m.o00, "current unit is loading");
        sparseArray.put(m.o0o, "adn no offer fill");
        sparseArray.put(m.o0m, "local return empty");
        sparseArray.put(m.ooo, "app already install");
        sparseArray.put(m.o0n, "ad over cap");
        sparseArray.put(m.oo0, "load exception");
        sparseArray.put(m.oon, "v3 time out");
        sparseArray.put(m.om0, "unknown error");
        sparseArray.put(m.omo, com.thinkup.expressad.foundation.on.m.m.o);
        sparseArray.put(m.omm, "auto refresh fail because unitId status is pause or stop");
        sparseArray.put(m.omn, "download resource fail");
        sparseArray.put(m.o, "has exception happen : ");
        sparseArray.put(m.on0, "view width or height is 0 or view size is too small");
        sparseArray.put(m.ono, "AD display requires webView but current environment not included");
        sparseArray.put(m.onm, "view is null");
        sparseArray.put(m.onn, "webView was destroyed");
        sparseArray.put(m.m00, "unitId is null");
        sparseArray.put(m.m0o, "campaign is filtered");
        sparseArray.put(m.m0m, "render dynamic view fail");
        sparseArray.put(m.m0n, "bid token is null");
        sparseArray.put(m.mo0, "view container is null");
        sparseArray.put(m.moo, "AD parameter setting error");
        sparseArray.put(m.mom, "cb is open");
        sparseArray.put(m.mm0, "db restore failed");
        sparseArray.put(m.mmo, "network no connection error");
        sparseArray.put(880049, "load second request error");
        sparseArray.put(880042, "Check ad init code because ad init error");
        sparseArray.put(880043, "Ad has error because campaign is null");
        sparseArray.put(880044, "Ad load or show environment error");
        sparseArray.put(880045, "Ad render timeout");
        sparseArray.put(880046, "Ad can not show because view is null");
        sparseArray.put(880047, "Campaign image url is null");
        sparseArray.put(880048, "Ad web resource render fail");
        sparseArray.put(890001, "context or unitid is null");
        sparseArray.put(890002, "load failed");
        sparseArray.put(890003, "show fail : unexpected destroy");
        sparseArray.put(890004, "play error");
        sparseArray.put(890005, "no adapter_model");
        sparseArray.put(890006, "no isReadyCampaign");
        sparseArray.put(890007, "all campaign is loading");
        sparseArray.put(890008, "dynamicBean parse Exception");
        sparseArray.put(890009, "show parse Exception");
        sparseArray.put(890010, "activityPresenter create exception");
        sparseArray.put(890011, "network is exception");
        sparseArray.put(990001, "build Exception");
    }

    public static String a(int i) {
        String str = a.get(i);
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static int b(int i) {
        if (i == 880023) {
            return 2;
        }
        if (i == 880035) {
            return 0;
        }
        if (i == 880038) {
            return 21;
        }
        if (i == 880048) {
            return 9;
        }
        switch (i) {
            case m.m /* 880001 */:
                return 0;
            case m.n /* 880002 */:
                return 1;
            case m.o0 /* 880003 */:
                return 3;
            case m.oo /* 880004 */:
                return 4;
            case m.om /* 880005 */:
                return 5;
            case m.on /* 880006 */:
                return 6;
            case m.m0 /* 880007 */:
                return 7;
            case m.mo /* 880008 */:
                return 8;
            case m.mm /* 880009 */:
                return 9;
            case m.mn /* 880010 */:
                return 10;
            default:
                switch (i) {
                    case m.n0 /* 880012 */:
                        return 12;
                    case m.no /* 880013 */:
                        return 13;
                    case m.nm /* 880014 */:
                        return 14;
                    case m.nn /* 880015 */:
                        return 15;
                    case m.o00 /* 880016 */:
                        return 16;
                    case m.o0o /* 880017 */:
                        return 17;
                    case m.o0m /* 880018 */:
                        return 18;
                    case m.o0n /* 880019 */:
                        return 19;
                    case m.oo0 /* 880020 */:
                        return 20;
                    case m.ooo /* 880021 */:
                        return 11;
                    default:
                        return m.om0;
                }
        }
    }

    public static String b(int i, String str) {
        return i + "#" + a.get(i) + "#" + str;
    }

    public static b a(int i, String str) {
        return new b(i, str);
    }
}
