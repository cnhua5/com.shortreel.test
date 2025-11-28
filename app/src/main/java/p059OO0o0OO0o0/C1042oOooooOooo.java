package p059OO0o0OO0o0;

import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* renamed from: OO0o0ȵOO0o0ڰȵ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1042oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f1477oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f1478oOooooOooo;

    /* renamed from: OO0o0ȵOO0o0ڰȵ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f1479oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f1480oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f1481oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f1482oOooooOooo;

        public oOooOoOooO(String str, String str2, long j, long j2) {
            this.f1481oOooOoOooO = str;
            this.f1482oOooooOooo = str2;
            this.f1480oOoOoOoO = j;
            this.f1479oOOoooOOoo = j2;
        }
    }

    public C1042oOooooOooo(long j, List list) {
        this.f1477oOooOoOooO = j;
        this.f1478oOooooOooo = list;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public MotionPhotoMetadata m1204oOooOoOooO(long j) {
        long j2;
        if (this.f1478oOooooOooo.size() < 2) {
            return null;
        }
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        boolean z = false;
        for (int size = this.f1478oOooooOooo.size() - 1; size >= 0; size--) {
            oOooOoOooO oooooooooo = (oOooOoOooO) this.f1478oOooooOooo.get(size);
            boolean zEquals = "video/mp4".equals(oooooooooo.f1481oOooOoOooO) | z;
            if (size == 0) {
                j3 -= oooooooooo.f1479oOOoooOOoo;
                j2 = 0;
            } else {
                j2 = j3 - oooooooooo.f1480oOoOoOoO;
            }
            long j8 = j2;
            long j9 = j3;
            j3 = j8;
            if (!zEquals || j3 == j9) {
                z = zEquals;
            } else {
                j7 = j9 - j3;
                j6 = j3;
                z = false;
            }
            if (size == 0) {
                j4 = j3;
                j5 = j9;
            }
        }
        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j4, j5, this.f1477oOooOoOooO, j6, j7);
    }
}
