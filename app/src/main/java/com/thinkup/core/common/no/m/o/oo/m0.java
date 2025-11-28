package com.thinkup.core.common.no.m.o.oo;

import com.thinkup.core.common.no.m.o.oo.o0;
import com.thinkup.core.common.no.n.om0;
import com.thinkup.core.common.no.n.oon;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.UShort;

/* loaded from: classes7.dex */
final class m0 implements Closeable {
    static final Logger o = Logger.getLogger(oo.class.getName());
    final o0.o m;
    private final com.thinkup.core.common.no.n.oo n;
    private final o o0;
    private final boolean oo;

    public interface m {
        void m();

        void o();

        void o(int i, long j);

        void o(int i, com.thinkup.core.common.no.m.o.oo.m mVar);

        void o(int i, com.thinkup.core.common.no.n.om omVar);

        void o(int i, List<n> list);

        void o(no noVar);

        void o(boolean z, int i, int i2);

        void o(boolean z, int i, com.thinkup.core.common.no.n.oo ooVar, int i2);

        void o(boolean z, int i, List<n> list);

        void o0();
    }

    public static final class o implements oon {
        byte m;
        int n;
        int o;
        int o0;
        private final com.thinkup.core.common.no.n.oo om;
        short oo;

        public o(com.thinkup.core.common.no.n.oo ooVar) {
            this.om = ooVar;
        }

        private void m() throws IOException {
            int i = this.n;
            int iO = m0.o(this.om);
            this.o0 = iO;
            this.o = iO;
            byte bMn = (byte) (this.om.mn() & UByte.MAX_VALUE);
            this.m = (byte) (this.om.mn() & UByte.MAX_VALUE);
            Logger logger = m0.o;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(oo.o(true, this.n, this.o, bMn, this.m));
            }
            int iNo = this.om.no() & Integer.MAX_VALUE;
            this.n = iNo;
            if (bMn != 9) {
                throw oo.m("%s != TYPE_CONTINUATION", Byte.valueOf(bMn));
            }
            if (iNo != i) {
                throw oo.m("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.thinkup.core.common.no.n.oon
        public final long a_(com.thinkup.core.common.no.n.n nVar, long j) throws IOException {
            int i;
            int iNo;
            do {
                int i2 = this.o0;
                if (i2 != 0) {
                    long jA_ = this.om.a_(nVar, Math.min(j, i2));
                    if (jA_ == -1) {
                        return -1L;
                    }
                    this.o0 = (int) (this.o0 - jA_);
                    return jA_;
                }
                this.om.mo(this.oo);
                this.oo = (short) 0;
                if ((this.m & 4) != 0) {
                    return -1L;
                }
                i = this.n;
                int iO = m0.o(this.om);
                this.o0 = iO;
                this.o = iO;
                byte bMn = (byte) (this.om.mn() & UByte.MAX_VALUE);
                this.m = (byte) (this.om.mn() & UByte.MAX_VALUE);
                Logger logger = m0.o;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(oo.o(true, this.n, this.o, bMn, this.m));
                }
                iNo = this.om.no() & Integer.MAX_VALUE;
                this.n = iNo;
                if (bMn != 9) {
                    throw oo.m("%s != TYPE_CONTINUATION", Byte.valueOf(bMn));
                }
            } while (iNo == i);
            throw oo.m("TYPE_CONTINUATION streamId changed", new Object[0]);
        }

        @Override // com.thinkup.core.common.no.n.oon, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // com.thinkup.core.common.no.n.oon
        public final om0 o() {
            return this.om.o();
        }
    }

    public m0(com.thinkup.core.common.no.n.oo ooVar, boolean z) {
        this.n = ooVar;
        this.oo = z;
        o oVar = new o(ooVar);
        this.o0 = oVar;
        this.m = new o0.o(oVar, (byte) 0);
    }

    private void m(m mVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw oo.m("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            throw oo.m("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short sMn = (b & 8) != 0 ? (short) (this.n.mn() & UByte.MAX_VALUE) : (short) 0;
        mVar.o(z, i2, this.n, o(i, b, sMn));
        this.n.mo(sMn);
    }

    private void n(m mVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw oo.m("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b & 1) != 0) {
            if (i != 0) {
                throw oo.m("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            return;
        }
        if (i % 6 != 0) {
            throw oo.m("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        no noVar = new no();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int iN0 = this.n.n0() & UShort.MAX_VALUE;
            int iNo = this.n.no();
            if (iN0 == 2) {
                if (iNo != 0 && iNo != 1) {
                    throw oo.m("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (iN0 == 3) {
                iN0 = 4;
            } else if (iN0 != 4) {
                if (iN0 == 5 && (iNo < 16384 || iNo > 16777215)) {
                    throw oo.m("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iNo));
                }
            } else {
                if (iNo < 0) {
                    throw oo.m("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                iN0 = 7;
            }
            noVar.o(iN0, iNo);
        }
        mVar.o(noVar);
    }

    private void o0(m mVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw oo.m("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short sMn = (b & 8) != 0 ? (short) (this.n.mn() & UByte.MAX_VALUE) : (short) 0;
        mVar.o(this.n.no() & Integer.MAX_VALUE, o(o(i - 4, b, sMn), sMn, b, i2));
    }

    private void oo(m mVar, int i, byte b, int i2) throws IOException {
        if (i != 8) {
            throw oo.m("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw oo.m("TYPE_PING streamId != 0", new Object[0]);
        }
        mVar.o((b & 1) != 0, this.n.no(), this.n.no());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.n.close();
    }

    public final void o(m mVar) throws IOException {
        if (this.oo) {
            if (!o(true, mVar)) {
                throw oo.m("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.thinkup.core.common.no.n.oo ooVar = this.n;
        com.thinkup.core.common.no.n.om omVar = oo.o;
        com.thinkup.core.common.no.n.om omVarO0 = ooVar.o0(omVar.mm());
        Logger logger = o;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.thinkup.core.common.no.m.o.n.o("<< CONNECTION %s", omVarO0.on()));
        }
        if (!omVar.equals(omVarO0)) {
            throw oo.m("Expected a connection header but was %s", omVarO0.o());
        }
    }

    private void m(m mVar, int i, int i2) throws IOException {
        if (i < 8) {
            throw oo.m("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 == 0) {
            int iNo = this.n.no();
            int iNo2 = this.n.no();
            int i3 = i - 8;
            if (com.thinkup.core.common.no.m.o.oo.m.o(iNo2) != null) {
                com.thinkup.core.common.no.n.om omVarO0 = com.thinkup.core.common.no.n.om.m;
                if (i3 > 0) {
                    omVarO0 = this.n.o0(i3);
                }
                mVar.o(iNo, omVarO0);
                return;
            }
            throw oo.m("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iNo2));
        }
        throw oo.m("TYPE_GOAWAY streamId != 0", new Object[0]);
    }

    public final boolean o(boolean z, m mVar) throws IOException {
        try {
            this.n.o(9L);
            int iO = o(this.n);
            if (iO >= 0 && iO <= 16384) {
                byte bMn = (byte) (this.n.mn() & UByte.MAX_VALUE);
                if (z && bMn != 4) {
                    throw oo.m("Expected a SETTINGS frame but was %s", Byte.valueOf(bMn));
                }
                byte bMn2 = (byte) (this.n.mn() & UByte.MAX_VALUE);
                int iNo = this.n.no() & Integer.MAX_VALUE;
                Logger logger = o;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(oo.o(true, iNo, iO, bMn, bMn2));
                }
                switch (bMn) {
                    case 0:
                        if (iNo == 0) {
                            throw oo.m("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                        }
                        boolean z2 = (bMn2 & 1) != 0;
                        if ((bMn2 & 32) == 0) {
                            short sMn = (bMn2 & 8) != 0 ? (short) (this.n.mn() & UByte.MAX_VALUE) : (short) 0;
                            mVar.o(z2, iNo, this.n, o(iO, bMn2, sMn));
                            this.n.mo(sMn);
                            return true;
                        }
                        throw oo.m("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    case 1:
                        if (iNo != 0) {
                            boolean z3 = (bMn2 & 1) != 0;
                            short sMn2 = (bMn2 & 8) != 0 ? (short) (this.n.mn() & UByte.MAX_VALUE) : (short) 0;
                            if ((bMn2 & 32) != 0) {
                                o();
                                iO -= 5;
                            }
                            mVar.o(z3, iNo, o(o(iO, bMn2, sMn2), sMn2, bMn2, iNo));
                            return true;
                        }
                        throw oo.m("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    case 2:
                        if (iO != 5) {
                            throw oo.m("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iO));
                        }
                        if (iNo != 0) {
                            o();
                            return true;
                        }
                        throw oo.m("TYPE_PRIORITY streamId == 0", new Object[0]);
                    case 3:
                        if (iO != 4) {
                            throw oo.m("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iO));
                        }
                        if (iNo != 0) {
                            int iNo2 = this.n.no();
                            com.thinkup.core.common.no.m.o.oo.m mVarO = com.thinkup.core.common.no.m.o.oo.m.o(iNo2);
                            if (mVarO != null) {
                                mVar.o(iNo, mVarO);
                                return true;
                            }
                            throw oo.m("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iNo2));
                        }
                        throw oo.m("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    case 4:
                        if (iNo != 0) {
                            throw oo.m("TYPE_SETTINGS streamId != 0", new Object[0]);
                        }
                        if ((bMn2 & 1) != 0) {
                            if (iO != 0) {
                                throw oo.m("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                            }
                        } else if (iO % 6 == 0) {
                            no noVar = new no();
                            for (int i = 0; i < iO; i += 6) {
                                int iN0 = this.n.n0() & UShort.MAX_VALUE;
                                int iNo3 = this.n.no();
                                if (iN0 == 2) {
                                    if (iNo3 != 0 && iNo3 != 1) {
                                        throw oo.m("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    }
                                } else if (iN0 == 3) {
                                    iN0 = 4;
                                } else if (iN0 != 4) {
                                    if (iN0 == 5 && (iNo3 < 16384 || iNo3 > 16777215)) {
                                        throw oo.m("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iNo3));
                                    }
                                } else {
                                    if (iNo3 < 0) {
                                        throw oo.m("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                    }
                                    iN0 = 7;
                                }
                                noVar.o(iN0, iNo3);
                            }
                            mVar.o(noVar);
                        } else {
                            throw oo.m("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iO));
                        }
                        return true;
                    case 5:
                        if (iNo != 0) {
                            short sMn3 = (bMn2 & 8) != 0 ? (short) (this.n.mn() & UByte.MAX_VALUE) : (short) 0;
                            mVar.o(this.n.no() & Integer.MAX_VALUE, o(o(iO - 4, bMn2, sMn3), sMn3, bMn2, iNo));
                            return true;
                        }
                        throw oo.m("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    case 6:
                        if (iO != 8) {
                            throw oo.m("TYPE_PING length != 8: %s", Integer.valueOf(iO));
                        }
                        if (iNo == 0) {
                            mVar.o((bMn2 & 1) != 0, this.n.no(), this.n.no());
                            return true;
                        }
                        throw oo.m("TYPE_PING streamId != 0", new Object[0]);
                    case 7:
                        if (iO < 8) {
                            throw oo.m("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iO));
                        }
                        if (iNo == 0) {
                            int iNo4 = this.n.no();
                            int iNo5 = this.n.no();
                            int i2 = iO - 8;
                            if (com.thinkup.core.common.no.m.o.oo.m.o(iNo5) != null) {
                                com.thinkup.core.common.no.n.om omVarO0 = com.thinkup.core.common.no.n.om.m;
                                if (i2 > 0) {
                                    omVarO0 = this.n.o0(i2);
                                }
                                mVar.o(iNo4, omVarO0);
                                return true;
                            }
                            throw oo.m("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iNo5));
                        }
                        throw oo.m("TYPE_GOAWAY streamId != 0", new Object[0]);
                    case 8:
                        if (iO == 4) {
                            long jNo = this.n.no() & 2147483647L;
                            if (jNo != 0) {
                                mVar.o(iNo, jNo);
                                return true;
                            }
                            throw oo.m("windowSizeIncrement was 0", Long.valueOf(jNo));
                        }
                        throw oo.m("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iO));
                    default:
                        this.n.mo(iO);
                        return true;
                }
            }
            throw oo.m("FRAME_SIZE_ERROR: %s", Integer.valueOf(iO));
        } catch (EOFException unused) {
            return false;
        }
    }

    private void n(m mVar, int i, int i2) throws IOException {
        if (i == 4) {
            long jNo = this.n.no() & 2147483647L;
            if (jNo != 0) {
                mVar.o(i2, jNo);
                return;
            }
            throw oo.m("windowSizeIncrement was 0", Long.valueOf(jNo));
        }
        throw oo.m("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
    }

    private void o(m mVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            short sMn = (b & 8) != 0 ? (short) (this.n.mn() & UByte.MAX_VALUE) : (short) 0;
            if ((b & 32) != 0) {
                o();
                i -= 5;
            }
            mVar.o(z, i2, o(o(i, b, sMn), sMn, b, i2));
            return;
        }
        throw oo.m("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    private List<n> o(int i, short s, byte b, int i2) throws IOException {
        o oVar = this.o0;
        oVar.o0 = i;
        oVar.o = i;
        oVar.oo = s;
        oVar.m = b;
        oVar.n = i2;
        this.m.o();
        return this.m.m();
    }

    private void o(int i, int i2) throws IOException {
        if (i != 5) {
            throw oo.m("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 != 0) {
            o();
            return;
        }
        throw oo.m("TYPE_PRIORITY streamId == 0", new Object[0]);
    }

    private void o() {
        this.n.no();
        this.n.mn();
    }

    private void o(m mVar, int i, int i2) throws IOException {
        if (i != 4) {
            throw oo.m("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 != 0) {
            int iNo = this.n.no();
            com.thinkup.core.common.no.m.o.oo.m mVarO = com.thinkup.core.common.no.m.o.oo.m.o(iNo);
            if (mVarO != null) {
                mVar.o(i2, mVarO);
                return;
            }
            throw oo.m("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iNo));
        }
        throw oo.m("TYPE_RST_STREAM streamId == 0", new Object[0]);
    }

    public static int o(com.thinkup.core.common.no.n.oo ooVar) {
        return (ooVar.mn() & UByte.MAX_VALUE) | ((ooVar.mn() & UByte.MAX_VALUE) << 16) | ((ooVar.mn() & UByte.MAX_VALUE) << 8);
    }

    private static int o(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw oo.m("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
