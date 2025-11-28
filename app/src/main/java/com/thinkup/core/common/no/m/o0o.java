package com.thinkup.core.common.no.m;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public interface o0o {
    public static final o0o o = new o0o() { // from class: com.thinkup.core.common.no.m.oOOooşoOOooವş
        @Override // com.thinkup.core.common.no.m.o0o
        public final List lookup(String str) {
            return o0o.o(str);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ List o(String str) throws UnknownHostException {
        if (str == null) {
            throw new UnknownHostException("hostname == null");
        }
        try {
            return Arrays.asList(InetAddress.getAllByName(str));
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    List<InetAddress> lookup(String str);
}
