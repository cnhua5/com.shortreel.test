package p236oO000oO000;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: oO000ǋoO000ٷǋ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Queue f17722oOooOoOooO = new ArrayBlockingQueue(20);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final oOooOoOooO f17721oOooooOooo = new oOooOoOooO();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean f17720oOoOoOoO = true;

    /* renamed from: oO000ǋoO000ٷǋ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public enum EnumC0698oOooOoOooO {
        ON_SET_HIERARCHY,
        ON_CLEAR_HIERARCHY,
        ON_SET_CONTROLLER,
        ON_CLEAR_OLD_CONTROLLER,
        ON_CLEAR_CONTROLLER,
        ON_INIT_CONTROLLER,
        ON_ATTACH_CONTROLLER,
        ON_DETACH_CONTROLLER,
        ON_RELEASE_CONTROLLER,
        ON_DATASOURCE_SUBMIT,
        ON_DATASOURCE_RESULT,
        ON_DATASOURCE_RESULT_INT,
        ON_DATASOURCE_FAILURE,
        ON_DATASOURCE_FAILURE_INT,
        ON_HOLDER_ATTACH,
        ON_HOLDER_DETACH,
        ON_DRAWABLE_SHOW,
        ON_DRAWABLE_HIDE,
        ON_ACTIVITY_START,
        ON_ACTIVITY_STOP,
        ON_RUN_CLEAR_CONTROLLER,
        ON_SCHEDULE_CLEAR_CONTROLLER,
        ON_SAME_CONTROLLER_SKIPPED,
        ON_SUBMIT_CACHE_HIT
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m17717oOooOoOooO() {
        return f17720oOoOoOoO ? new oOooOoOooO() : f17721oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m17718oOooooOooo(EnumC0698oOooOoOooO enumC0698oOooOoOooO) {
        if (f17720oOoOoOoO) {
            for (int i = 5; !this.f17722oOooOoOooO.offer(enumC0698oOooOoOooO) && i > 0; i--) {
                this.f17722oOooOoOooO.poll();
            }
        }
    }

    public String toString() {
        return this.f17722oOooOoOooO.toString();
    }
}
