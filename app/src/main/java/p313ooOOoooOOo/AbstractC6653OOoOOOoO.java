package p313ooOOoooOOo;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p330oooooooooo.InterfaceC6727oOOoooOOoo;

/* renamed from: ooOOoȂooOOoྔȂ.OOoOŽOOoOࣗŽ */
/* loaded from: classes4.dex */
public abstract class AbstractC6653OOoOOOoO implements Closeable {

    /* renamed from: ooOOoȂooOOoྔȂ.OOoOŽOOoOࣗŽ$oOooOęoOooOၑę */
    public interface oOooOoOooO {
        AbstractC6653OOoOOOoO build();

        oOooOoOooO setApplicationContext(Context context);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo18782oOooooOooo().close();
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract OOo0OOo0 mo18781oOOoooOOoo();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract InterfaceC6727oOOoooOOoo mo18782oOooooOooo();
}
