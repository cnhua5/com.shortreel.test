package com.thinkup.basead.exoplayer.on;

import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public interface o0 {
    public static final o0 o = new o0() { // from class: com.thinkup.basead.exoplayer.on.o0.1
        @Override // com.thinkup.basead.exoplayer.on.o0
        public final m m(no noVar) {
            String str = noVar.m0;
            str.getClass();
            switch (str) {
                case "application/id3":
                    return new com.thinkup.basead.exoplayer.on.m.on();
                case "application/x-emsg":
                    return new com.thinkup.basead.exoplayer.on.o.m();
                case "application/x-scte35":
                    return new com.thinkup.basead.exoplayer.on.n.n();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }

        @Override // com.thinkup.basead.exoplayer.on.o0
        public final boolean o(no noVar) {
            String str = noVar.m0;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str);
        }
    };

    m m(no noVar);

    boolean o(no noVar);
}
