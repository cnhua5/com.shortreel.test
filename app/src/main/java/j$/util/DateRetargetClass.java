package j$.util;

import j$.time.Instant;
import java.util.Date;

/* loaded from: classes2.dex */
public final /* synthetic */ class DateRetargetClass {
    public static Instant toInstant(Date date) {
        long time = date.getTime();
        Instant instant = Instant.c;
        long j = 1000;
        return Instant.q(Math.floorDiv(time, j), ((int) Math.floorMod(time, j)) * 1000000);
    }
}
