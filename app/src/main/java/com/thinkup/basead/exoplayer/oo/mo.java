package com.thinkup.basead.exoplayer.oo;

import com.thinkup.basead.exoplayer.on.m.on;
import com.thinkup.basead.exoplayer.on.o;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class mo {
    private static final String o0 = "com.apple.iTunes";
    private static final String oo = "iTunSMPB";
    public int m = -1;
    public int n = -1;
    public static final on.o o = new on.o() { // from class: com.thinkup.basead.exoplayer.oo.mo.1
        @Override // com.thinkup.basead.exoplayer.on.m.on.o
        public final boolean o(int i, int i2, int i3, int i4, int i5) {
            if (i2 == 67 && i3 == 79 && i4 == 77) {
                return i5 == 77 || i == 2;
            }
            return false;
        }
    };
    private static final Pattern om = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    private boolean o(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.m = i2;
        this.n = i3;
        return true;
    }

    public final boolean o(com.thinkup.basead.exoplayer.on.o oVar) {
        for (int i = 0; i < oVar.o(); i++) {
            o.InterfaceC0479o interfaceC0479oO = oVar.o(i);
            if (interfaceC0479oO instanceof com.thinkup.basead.exoplayer.on.m.oo) {
                com.thinkup.basead.exoplayer.on.m.oo ooVar = (com.thinkup.basead.exoplayer.on.m.oo) interfaceC0479oO;
                if (oo.equals(ooVar.n) && o(ooVar.o0)) {
                    return true;
                }
            } else if (interfaceC0479oO instanceof com.thinkup.basead.exoplayer.on.m.mo) {
                com.thinkup.basead.exoplayer.on.m.mo moVar = (com.thinkup.basead.exoplayer.on.m.mo) interfaceC0479oO;
                if (o0.equals(moVar.m) && oo.equals(moVar.n) && o(moVar.o0)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private boolean o(String str) throws NumberFormatException {
        Matcher matcher = om.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt(matcher.group(1), 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.m = i;
            this.n = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean o() {
        return (this.m == -1 || this.n == -1) ? false : true;
    }
}
