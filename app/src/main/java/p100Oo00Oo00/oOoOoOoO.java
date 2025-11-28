package p100Oo00Oo00;

import java.io.Closeable;

/* renamed from: Oo00ɆOo00θɆ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public interface oOoOoOoO extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    C1147oOooooOooo getDownload();

    int getPosition();

    default boolean moveToNext() {
        return moveToPosition(getPosition() + 1);
    }

    boolean moveToPosition(int i);
}
