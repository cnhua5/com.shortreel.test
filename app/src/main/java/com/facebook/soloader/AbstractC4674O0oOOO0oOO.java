package com.facebook.soloader;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import kotlin.UByte;
import kotlin.UShort;

/* renamed from: com.facebook.soloader.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4674O0oOOO0oOO {

    /* renamed from: com.facebook.soloader.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends UnsatisfiedLinkError {
        public oOooOoOooO(String str) {
            super(str);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m7926O000oO000o(O0O0oO0O0o o0O0oO0O0o, ByteBuffer byteBuffer, long j) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sM7929O0OOoO0OOo = m7929O0OOoO0OOo(o0O0oO0O0o, byteBuffer, j);
            if (sM7929O0OOoO0OOo == 0) {
                return sb.toString();
            }
            sb.append((char) sM7929O0OOoO0OOo);
            j = j2;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m7927O00ooO00oo(O0O0oO0O0o o0O0oO0O0o, ByteBuffer byteBuffer, long j) {
        m7930O0Oo0O0Oo0(o0O0oO0O0o, byteBuffer, 2, j);
        return byteBuffer.getShort() & UShort.MAX_VALUE;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static long m7928O0O0oO0O0o(O0O0oO0O0o o0O0oO0O0o, ByteBuffer byteBuffer, long j) {
        m7930O0Oo0O0Oo0(o0O0oO0O0o, byteBuffer, 4, j);
        return byteBuffer.getInt() & 4294967295L;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static short m7929O0OOoO0OOo(O0O0oO0O0o o0O0oO0O0o, ByteBuffer byteBuffer, long j) {
        m7930O0Oo0O0Oo0(o0O0oO0O0o, byteBuffer, 1, j);
        return (short) (byteBuffer.get() & UByte.MAX_VALUE);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m7930O0Oo0O0Oo0(O0O0oO0O0o o0O0oO0O0o, ByteBuffer byteBuffer, int i, long j) {
        int iMo7906O00ooO00oo;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (iMo7906O00ooO00oo = o0O0oO0O0o.mo7906O00ooO00oo(byteBuffer, j)) != -1) {
            j += iMo7906O00ooO00oo;
        }
        if (byteBuffer.remaining() > 0) {
            throw new oOooOoOooO("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static long m7931oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o, ByteBuffer byteBuffer, long j) {
        m7930O0Oo0O0Oo0(o0O0oO0O0o, byteBuffer, 8, j);
        return byteBuffer.getLong();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String[] m7932oOoOoOoO(O0OOoO0OOo o0OOoO0OOo) throws ClosedByInterruptException {
        int i = 0;
        while (true) {
            try {
                return m7934oOooooOooo(o0OOoO0OOo);
            } catch (ClosedByInterruptException e) {
                i++;
                if (i > 4) {
                    throw e;
                }
                Thread.interrupted();
                AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e);
                o0OOoO0OOo.m7907oOooooOooo();
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String[] m7933oOooOoOooO(O0O0oO0O0o o0O0oO0O0o) {
        return o0O0oO0O0o instanceof O0OOoO0OOo ? m7932oOoOoOoO((O0OOoO0OOo) o0O0oO0O0o) : m7934oOooooOooo(o0O0oO0O0o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String[] m7934oOooooOooo(O0O0oO0O0o o0O0oO0O0o) {
        long j;
        long jM7927O00ooO00oo;
        long jM7928O0O0oO0O0o;
        long jM7928O0O0oO0O0o2;
        long jM7928O0O0oO0O0o3;
        long j2;
        long jM7928O0O0oO0O0o4;
        long j3;
        long jM7931oOOoooOOoo;
        long j4;
        long jM7931oOOoooOOoo2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jM7928O0O0oO0O0o5 = m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, 0L);
        if (jM7928O0O0oO0O0o5 != 1179403647) {
            throw new oOooOoOooO("file is not ELF: magic is 0x" + Long.toHexString(jM7928O0O0oO0O0o5) + ", it should be " + Long.toHexString(1179403647L));
        }
        boolean z = m7929O0OOoO0OOo(o0O0oO0O0o, byteBufferAllocate, 4L) == 1;
        long j5 = 5;
        if (m7929O0OOoO0OOo(o0O0oO0O0o, byteBufferAllocate, 5L) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        long jM7928O0O0oO0O0o6 = z ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, 28L) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, 32L);
        if (z) {
            j = 44;
            jM7927O00ooO00oo = m7927O00ooO00oo(o0O0oO0O0o, byteBufferAllocate, 44L);
        } else {
            j = 44;
            jM7927O00ooO00oo = m7927O00ooO00oo(o0O0oO0O0o, byteBufferAllocate, 56L);
        }
        int iM7927O00ooO00oo = m7927O00ooO00oo(o0O0oO0O0o, byteBufferAllocate, z ? 42L : 54L);
        boolean z2 = z;
        long j6 = 40;
        if (jM7927O00ooO00oo == 65535) {
            long jM7928O0O0oO0O0o7 = z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, 32L) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, 40L);
            jM7927O00ooO00oo = z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, jM7928O0O0oO0O0o7 + 28) : m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, jM7928O0O0oO0O0o7 + j);
        }
        long j7 = jM7928O0O0oO0O0o6;
        long j8 = 0;
        while (true) {
            if (j8 >= jM7927O00ooO00oo) {
                jM7928O0O0oO0O0o = 0;
                break;
            }
            if ((z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j7) : m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j7)) == 2) {
                jM7928O0O0oO0O0o = z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j7 + 4) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, j7 + 8);
            } else {
                j7 += iM7927O00ooO00oo;
                j8++;
                j6 = j6;
            }
        }
        long j9 = j6;
        if (jM7928O0O0oO0O0o == 0) {
            throw new oOooOoOooO("ELF file does not contain dynamic linking information");
        }
        long j10 = jM7928O0O0oO0O0o;
        long jM7928O0O0oO0O0o8 = 0;
        int i = 0;
        while (true) {
            long jM7928O0O0oO0O0o9 = z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j10) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, j10);
            long j11 = j5;
            if (jM7928O0O0oO0O0o9 == 1) {
                if (i == Integer.MAX_VALUE) {
                    throw new oOooOoOooO("malformed DT_NEEDED section");
                }
                i++;
            } else if (jM7928O0O0oO0O0o9 == j11) {
                jM7928O0O0oO0O0o8 = z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j10 + 4) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, j10 + 8);
            }
            j10 += z2 ? 8L : 16L;
            if (jM7928O0O0oO0O0o9 == 0) {
                if (jM7928O0O0oO0O0o8 == 0) {
                    throw new oOooOoOooO("Dynamic section string-table not found");
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= jM7927O00ooO00oo) {
                        jM7928O0O0oO0O0o2 = 0;
                        break;
                    }
                    if (z2) {
                        j2 = jM7928O0O0oO0O0o6;
                        jM7928O0O0oO0O0o4 = m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j2);
                    } else {
                        j2 = jM7928O0O0oO0O0o6;
                        jM7928O0O0oO0O0o4 = m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j2);
                    }
                    if (jM7928O0O0oO0O0o4 == 1) {
                        if (z2) {
                            j3 = jM7927O00ooO00oo;
                            jM7931oOOoooOOoo = m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j2 + 8);
                        } else {
                            j3 = jM7927O00ooO00oo;
                            jM7931oOOoooOOoo = m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, j2 + 16);
                        }
                        if (z2) {
                            j4 = jM7931oOOoooOOoo;
                            jM7931oOOoooOOoo2 = m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j2 + 20);
                        } else {
                            j4 = jM7931oOOoooOOoo;
                            jM7931oOOoooOOoo2 = m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, j2 + j9);
                        }
                        if (j4 <= jM7928O0O0oO0O0o8 && jM7928O0O0oO0O0o8 < j4 + jM7931oOOoooOOoo2) {
                            jM7928O0O0oO0O0o2 = (z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, j2 + 4) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, j2 + 8)) + (jM7928O0O0oO0O0o8 - j4);
                        }
                    } else {
                        j3 = jM7927O00ooO00oo;
                    }
                    jM7928O0O0oO0O0o6 = j2 + iM7927O00ooO00oo;
                    i2++;
                    jM7927O00ooO00oo = j3;
                }
                if (jM7928O0O0oO0O0o2 == 0) {
                    throw new oOooOoOooO("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i];
                int i3 = 0;
                do {
                    jM7928O0O0oO0O0o3 = z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, jM7928O0O0oO0O0o) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, jM7928O0O0oO0O0o);
                    if (jM7928O0O0oO0O0o3 == 1) {
                        strArr[i3] = m7926O000oO000o(o0O0oO0O0o, byteBufferAllocate, (z2 ? m7928O0O0oO0O0o(o0O0oO0O0o, byteBufferAllocate, jM7928O0O0oO0O0o + 4) : m7931oOOoooOOoo(o0O0oO0O0o, byteBufferAllocate, jM7928O0O0oO0O0o + 8)) + jM7928O0O0oO0O0o2);
                        if (i3 == Integer.MAX_VALUE) {
                            throw new oOooOoOooO("malformed DT_NEEDED section");
                        }
                        i3++;
                    }
                    jM7928O0O0oO0O0o += z2 ? 8L : 16L;
                } while (jM7928O0O0oO0O0o3 != 0);
                if (i3 == i) {
                    return strArr;
                }
                throw new oOooOoOooO("malformed DT_NEEDED section");
            }
            j5 = j11;
        }
    }
}
