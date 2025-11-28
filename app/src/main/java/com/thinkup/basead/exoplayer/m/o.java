package com.thinkup.basead.exoplayer.m;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.m0.o00;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class o {
    public static final int m = 10;
    private static final int n = 256;
    public static final int o = 16;
    private static final int o0 = 1536;
    private static final int[] oo = {1, 2, 3, 6};
    private static final int[] om = {OpusUtil.SAMPLE_RATE, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, 32000};
    private static final int[] on = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] m0 = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] mo = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, o00.o.o, 512, 576, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK};
    private static final int[] mm = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, TTVideoEngineInterface.PLAYER_OPTION_SET_NETSPEED_LEVEL, 557, 696, MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_OFFER_CREATED_TIME, 975, 1114, MediaPlayer.MEDIA_PLAYER_OPTION_CACHE_OPEN_END_TIME, 1393};

    /* renamed from: com.thinkup.basead.exoplayer.m.o$o, reason: collision with other inner class name */
    public static final class C0461o {
        public static final int m = 0;
        public static final int n = 1;
        public static final int o = -1;
        public static final int o0 = 2;
        public final int m0;
        public final int mm;
        public final int mo;
        public final int om;
        public final int on;
        public final String oo;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.thinkup.basead.exoplayer.m.o$o$o, reason: collision with other inner class name */
        public @interface InterfaceC0462o {
        }

        public /* synthetic */ C0461o(String str, int i, int i2, int i3, int i4, int i5, byte b) {
            this(str, i, i2, i3, i4, i5);
        }

        private C0461o(String str, int i, int i2, int i3, int i4, int i5) {
            this.oo = str;
            this.om = i;
            this.m0 = i2;
            this.on = i3;
            this.mo = i4;
            this.mm = i5;
        }
    }

    private o() {
    }

    public static com.thinkup.basead.exoplayer.no m(com.thinkup.basead.exoplayer.mn.o0n o0nVar, String str, String str2, com.thinkup.basead.exoplayer.o0.oo ooVar) {
        o0nVar.o0(2);
        int i = om[(o0nVar.o0() & 192) >> 6];
        int iO0 = o0nVar.o0();
        int i2 = m0[(iO0 & 14) >> 1];
        if ((iO0 & 1) != 0) {
            i2++;
        }
        if (((o0nVar.o0() & 30) >> 1) > 0 && (2 & o0nVar.o0()) != 0) {
            i2 += 2;
        }
        return com.thinkup.basead.exoplayer.no.o(str, (o0nVar.o() <= 0 || (o0nVar.o0() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc", null, -1, i2, i, null, ooVar, str2);
    }

    public static int o() {
        return o0;
    }

    public static com.thinkup.basead.exoplayer.no o(com.thinkup.basead.exoplayer.mn.o0n o0nVar, String str, String str2, com.thinkup.basead.exoplayer.o0.oo ooVar) {
        int i = om[(o0nVar.o0() & 192) >> 6];
        int iO0 = o0nVar.o0();
        int i2 = m0[(iO0 & 56) >> 3];
        if ((iO0 & 4) != 0) {
            i2++;
        }
        return com.thinkup.basead.exoplayer.no.o(str, "audio/ac3", null, -1, i2, i, null, ooVar, str2);
    }

    private static C0461o o(com.thinkup.basead.exoplayer.mn.o0m o0mVar) {
        int iO;
        int i;
        int i2;
        String str;
        int i3;
        int iN;
        int i4;
        int i5;
        int iM = o0mVar.m();
        o0mVar.m(40);
        boolean z = o0mVar.n(5) == 16;
        o0mVar.o(iM);
        int i6 = -1;
        if (z) {
            o0mVar.m(16);
            int iN2 = o0mVar.n(2);
            if (iN2 == 0) {
                i6 = 0;
            } else if (iN2 == 1) {
                i6 = 1;
            } else if (iN2 == 2) {
                i6 = 2;
            }
            o0mVar.m(3);
            iO = (o0mVar.n(11) + 1) * 2;
            int iN3 = o0mVar.n(2);
            if (iN3 == 3) {
                i4 = 6;
                i = on[o0mVar.n(2)];
                iN = 3;
            } else {
                iN = o0mVar.n(2);
                i4 = oo[iN];
                i = om[iN3];
            }
            i3 = i4 * 256;
            int iN4 = o0mVar.n(3);
            boolean zO0 = o0mVar.o0();
            i2 = m0[iN4] + (zO0 ? 1 : 0);
            o0mVar.m(10);
            if (o0mVar.o0()) {
                o0mVar.m(8);
            }
            if (iN4 == 0) {
                o0mVar.m(5);
                if (o0mVar.o0()) {
                    o0mVar.m(8);
                }
            }
            if (i6 == 1 && o0mVar.o0()) {
                o0mVar.m(16);
            }
            if (o0mVar.o0()) {
                if (iN4 > 2) {
                    o0mVar.m(2);
                }
                if ((iN4 & 1) != 0 && iN4 > 2) {
                    o0mVar.m(6);
                }
                if ((iN4 & 4) != 0) {
                    o0mVar.m(6);
                }
                if (zO0 && o0mVar.o0()) {
                    o0mVar.m(5);
                }
                if (i6 == 0) {
                    if (o0mVar.o0()) {
                        o0mVar.m(6);
                    }
                    if (iN4 == 0 && o0mVar.o0()) {
                        o0mVar.m(6);
                    }
                    if (o0mVar.o0()) {
                        o0mVar.m(6);
                    }
                    int iN5 = o0mVar.n(2);
                    if (iN5 == 1) {
                        o0mVar.m(5);
                    } else if (iN5 == 2) {
                        o0mVar.m(12);
                    } else if (iN5 == 3) {
                        int iN6 = o0mVar.n(5);
                        if (o0mVar.o0()) {
                            o0mVar.m(5);
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                o0mVar.m(4);
                            }
                            if (o0mVar.o0()) {
                                if (o0mVar.o0()) {
                                    o0mVar.m(4);
                                }
                                if (o0mVar.o0()) {
                                    o0mVar.m(4);
                                }
                            }
                        }
                        if (o0mVar.o0()) {
                            o0mVar.m(5);
                            if (o0mVar.o0()) {
                                o0mVar.m(7);
                                if (o0mVar.o0()) {
                                    o0mVar.m(8);
                                }
                            }
                        }
                        o0mVar.m((iN6 + 2) * 8);
                        o0mVar.oo();
                    }
                    if (iN4 < 2) {
                        if (o0mVar.o0()) {
                            o0mVar.m(14);
                        }
                        if (iN4 == 0 && o0mVar.o0()) {
                            o0mVar.m(14);
                        }
                    }
                    if (o0mVar.o0()) {
                        if (iN == 0) {
                            o0mVar.m(5);
                        } else {
                            for (int i7 = 0; i7 < i4; i7++) {
                                if (o0mVar.o0()) {
                                    o0mVar.m(5);
                                }
                            }
                        }
                    }
                }
            }
            if (o0mVar.o0()) {
                o0mVar.m(5);
                if (iN4 == 2) {
                    o0mVar.m(4);
                }
                if (iN4 >= 6) {
                    o0mVar.m(2);
                }
                if (o0mVar.o0()) {
                    o0mVar.m(8);
                }
                if (iN4 == 0 && o0mVar.o0()) {
                    o0mVar.m(8);
                }
                i5 = 3;
                if (iN3 < 3) {
                    o0mVar.n();
                }
            } else {
                i5 = 3;
            }
            if (i6 == 0 && iN != i5) {
                o0mVar.n();
            }
            if (i6 == 2 && (iN == i5 || o0mVar.o0())) {
                o0mVar.m(6);
            }
            if (o0mVar.o0() && o0mVar.n(6) == 1 && o0mVar.n(8) == 1) {
                str = "audio/eac3-joc";
            } else {
                str = "audio/eac3";
            }
        } else {
            o0mVar.m(32);
            int iN7 = o0mVar.n(2);
            iO = o(iN7, o0mVar.n(6));
            o0mVar.m(8);
            int iN8 = o0mVar.n(3);
            if ((iN8 & 1) != 0 && iN8 != 1) {
                o0mVar.m(2);
            }
            if ((iN8 & 4) != 0) {
                o0mVar.m(2);
            }
            if (iN8 == 2) {
                o0mVar.m(2);
            }
            i = om[iN7];
            i2 = m0[iN8] + (o0mVar.o0() ? 1 : 0);
            str = "audio/ac3";
            i3 = o0;
        }
        return new C0461o(str, i6, i2, i, iO, i3, (byte) 0);
    }

    public static int m(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((byteBuffer.getInt(i + 4) & (-16777217)) == -1167101192) {
                return i - iPosition;
            }
        }
        return -1;
    }

    private static int m(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                return 40 << ((bArr[(b & UByte.MAX_VALUE) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    private static int o(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        byte b = bArr[4];
        return o((b & 192) >> 6, b & 63);
    }

    public static int o(ByteBuffer byteBuffer) {
        return (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? oo[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
    }

    public static int o(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & UByte.MAX_VALUE) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int o(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = om;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = mm;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = mo[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }
}
