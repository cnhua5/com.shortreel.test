package p048O0oO0o;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.m0.o00;
import java.nio.ByteBuffer;
import kotlin.UByte;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: O0oȥO0oࡐȥ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1027oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int[] f1286oOooOoOooO = {1, 2, 3, 6};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int[] f1287oOooooOooo = {OpusUtil.SAMPLE_RATE, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, 32000};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f1285oOoOoOoO = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int[] f1284oOOoooOOoo = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int[] f1282O000oO000o = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, o00.o.o, 512, 576, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK};

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int[] f1283O00ooO00oo = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, TTVideoEngineInterface.PLAYER_OPTION_SET_NETSPEED_LEVEL, 557, 696, MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_OFFER_CREATED_TIME, 975, 1114, MediaPlayer.MEDIA_PLAYER_OPTION_CACHE_OPEN_END_TIME, 1393};

    /* renamed from: O0oȥO0oࡐȥ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static final class C0010oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int f1288O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f1289O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f1290O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f1291oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f1292oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f1293oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f1294oOooooOooo;

        public C0010oOooooOooo(String str, int i, int i2, int i3, int i4, int i5, int i6) {
            this.f1293oOooOoOooO = str;
            this.f1294oOooooOooo = i;
            this.f1291oOOoooOOoo = i2;
            this.f1292oOoOoOoO = i3;
            this.f1288O000oO000o = i4;
            this.f1289O00ooO00oo = i5;
            this.f1290O0O0oO0O0o = i6;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m1061O000oO000o(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f1286oOooOoOooO[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static C0010oOooooOooo m1062O00ooO00oo(Oo0o0Oo0o0 oo0o0Oo0o0) {
        int iM1068oOoOoOoO;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iM17467O000oO000o = oo0o0Oo0o0.m17467O000oO000o();
        oo0o0Oo0o0.m17481O0ooO0oo(40);
        boolean z = oo0o0Oo0o0.m17470O0OOoO0OOo(5) > 10;
        oo0o0Oo0o0.m17478O0oOoO0oOo(iM17467O000oO000o);
        int i10 = -1;
        if (z) {
            oo0o0Oo0o0.m17481O0ooO0oo(16);
            int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(2);
            if (iM17470O0OOoO0OOo == 0) {
                i10 = 0;
            } else if (iM17470O0OOoO0OOo == 1) {
                i10 = 1;
            } else if (iM17470O0OOoO0OOo == 2) {
                i10 = 2;
            }
            oo0o0Oo0o0.m17481O0ooO0oo(3);
            iM1068oOoOoOoO = (oo0o0Oo0o0.m17470O0OOoO0OOo(11) + 1) * 2;
            int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(2);
            if (iM17470O0OOoO0OOo2 == 3) {
                i = f1285oOoOoOoO[oo0o0Oo0o0.m17470O0OOoO0OOo(2)];
                i5 = 3;
                i6 = 6;
            } else {
                int iM17470O0OOoO0OOo3 = oo0o0Oo0o0.m17470O0OOoO0OOo(2);
                int i11 = f1286oOooOoOooO[iM17470O0OOoO0OOo3];
                i5 = iM17470O0OOoO0OOo3;
                i = f1287oOooooOooo[iM17470O0OOoO0OOo2];
                i6 = i11;
            }
            i3 = i6 * 256;
            int iM1069oOooOoOooO = m1069oOooOoOooO(iM1068oOoOoOoO, i, i6);
            int iM17470O0OOoO0OOo4 = oo0o0Oo0o0.m17470O0OOoO0OOo(3);
            boolean zM17469O0O0oO0O0o = oo0o0Oo0o0.m17469O0O0oO0O0o();
            i2 = f1284oOOoooOOoo[iM17470O0OOoO0OOo4] + (zM17469O0O0oO0O0o ? 1 : 0);
            oo0o0Oo0o0.m17481O0ooO0oo(10);
            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                oo0o0Oo0o0.m17481O0ooO0oo(8);
            }
            if (iM17470O0OOoO0OOo4 == 0) {
                oo0o0Oo0o0.m17481O0ooO0oo(5);
                if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                    oo0o0Oo0o0.m17481O0ooO0oo(8);
                }
            }
            if (i10 == 1 && oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                oo0o0Oo0o0.m17481O0ooO0oo(16);
            }
            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                if (iM17470O0OOoO0OOo4 > 2) {
                    oo0o0Oo0o0.m17481O0ooO0oo(2);
                }
                if ((iM17470O0OOoO0OOo4 & 1) == 0 || iM17470O0OOoO0OOo4 <= 2) {
                    i8 = 6;
                } else {
                    i8 = 6;
                    oo0o0Oo0o0.m17481O0ooO0oo(6);
                }
                if ((iM17470O0OOoO0OOo4 & 4) != 0) {
                    oo0o0Oo0o0.m17481O0ooO0oo(i8);
                }
                if (zM17469O0O0oO0O0o && oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                    oo0o0Oo0o0.m17481O0ooO0oo(5);
                }
                if (i10 == 0) {
                    if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                        i9 = 6;
                        oo0o0Oo0o0.m17481O0ooO0oo(6);
                    } else {
                        i9 = 6;
                    }
                    if (iM17470O0OOoO0OOo4 == 0 && oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                        oo0o0Oo0o0.m17481O0ooO0oo(i9);
                    }
                    if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                        oo0o0Oo0o0.m17481O0ooO0oo(i9);
                    }
                    int iM17470O0OOoO0OOo5 = oo0o0Oo0o0.m17470O0OOoO0OOo(2);
                    if (iM17470O0OOoO0OOo5 == 1) {
                        oo0o0Oo0o0.m17481O0ooO0oo(5);
                    } else if (iM17470O0OOoO0OOo5 == 2) {
                        oo0o0Oo0o0.m17481O0ooO0oo(12);
                    } else if (iM17470O0OOoO0OOo5 == 3) {
                        int iM17470O0OOoO0OOo6 = oo0o0Oo0o0.m17470O0OOoO0OOo(5);
                        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                            oo0o0Oo0o0.m17481O0ooO0oo(5);
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(4);
                            }
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                    oo0o0Oo0o0.m17481O0ooO0oo(4);
                                }
                                if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                    oo0o0Oo0o0.m17481O0ooO0oo(4);
                                }
                            }
                        }
                        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                            oo0o0Oo0o0.m17481O0ooO0oo(5);
                            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                oo0o0Oo0o0.m17481O0ooO0oo(7);
                                if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                    oo0o0Oo0o0.m17481O0ooO0oo(8);
                                }
                            }
                        }
                        oo0o0Oo0o0.m17481O0ooO0oo((iM17470O0OOoO0OOo6 + 2) * 8);
                        oo0o0Oo0o0.m17483oOoOoOoO();
                    }
                    if (iM17470O0OOoO0OOo4 < 2) {
                        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                            oo0o0Oo0o0.m17481O0ooO0oo(14);
                        }
                        if (iM17470O0OOoO0OOo4 == 0 && oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                            oo0o0Oo0o0.m17481O0ooO0oo(14);
                        }
                    }
                    if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                        if (i5 == 0) {
                            oo0o0Oo0o0.m17481O0ooO0oo(5);
                        } else {
                            for (int i12 = 0; i12 < i6; i12++) {
                                if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                                    oo0o0Oo0o0.m17481O0ooO0oo(5);
                                }
                            }
                        }
                    }
                }
            }
            if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                oo0o0Oo0o0.m17481O0ooO0oo(5);
                if (iM17470O0OOoO0OOo4 == 2) {
                    oo0o0Oo0o0.m17481O0ooO0oo(4);
                }
                if (iM17470O0OOoO0OOo4 >= 6) {
                    oo0o0Oo0o0.m17481O0ooO0oo(2);
                }
                if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                    oo0o0Oo0o0.m17481O0ooO0oo(8);
                }
                if (iM17470O0OOoO0OOo4 == 0 && oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                    oo0o0Oo0o0.m17481O0ooO0oo(8);
                }
                if (iM17470O0OOoO0OOo2 < 3) {
                    oo0o0Oo0o0.m17479O0oo0O0oo0();
                }
            }
            if (i10 == 0 && i5 != 3) {
                oo0o0Oo0o0.m17479O0oo0O0oo0();
            }
            if (i10 == 2 && (i5 == 3 || oo0o0Oo0o0.m17469O0O0oO0O0o())) {
                i7 = 6;
                oo0o0Oo0o0.m17481O0ooO0oo(6);
            } else {
                i7 = 6;
            }
            str = (oo0o0Oo0o0.m17469O0O0oO0O0o() && oo0o0Oo0o0.m17470O0OOoO0OOo(i7) == 1 && oo0o0Oo0o0.m17470O0OOoO0OOo(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = iM1069oOooOoOooO;
        } else {
            oo0o0Oo0o0.m17481O0ooO0oo(32);
            int iM17470O0OOoO0OOo7 = oo0o0Oo0o0.m17470O0OOoO0OOo(2);
            String str2 = iM17470O0OOoO0OOo7 == 3 ? null : "audio/ac3";
            int iM17470O0OOoO0OOo8 = oo0o0Oo0o0.m17470O0OOoO0OOo(6);
            int i13 = f1282O000oO000o[iM17470O0OOoO0OOo8 / 2] * 1000;
            iM1068oOoOoOoO = m1068oOoOoOoO(iM17470O0OOoO0OOo7, iM17470O0OOoO0OOo8);
            oo0o0Oo0o0.m17481O0ooO0oo(8);
            int iM17470O0OOoO0OOo9 = oo0o0Oo0o0.m17470O0OOoO0OOo(3);
            if ((iM17470O0OOoO0OOo9 & 1) != 0 && iM17470O0OOoO0OOo9 != 1) {
                oo0o0Oo0o0.m17481O0ooO0oo(2);
            }
            if ((iM17470O0OOoO0OOo9 & 4) != 0) {
                oo0o0Oo0o0.m17481O0ooO0oo(2);
            }
            if (iM17470O0OOoO0OOo9 == 2) {
                oo0o0Oo0o0.m17481O0ooO0oo(2);
            }
            int[] iArr = f1287oOooooOooo;
            i = iM17470O0OOoO0OOo7 < iArr.length ? iArr[iM17470O0OOoO0OOo7] : -1;
            i2 = f1284oOOoooOOoo[iM17470O0OOoO0OOo9] + (oo0o0Oo0o0.m17469O0O0oO0O0o() ? 1 : 0);
            i3 = 1536;
            str = str2;
            i4 = i13;
        }
        return new C0010oOooooOooo(str, i10, i2, i, iM1068oOoOoOoO, i3, i4);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m1063O0O0oO0O0o(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & UByte.MAX_VALUE) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b = bArr[4];
        return m1068oOoOoOoO((b & 192) >> 6, b & 63);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.C4857o0o0o0o0 m1064O0OOoO0OOo(p232o0ooo0oo.C6454Oo0oOOo0oO r7, java.lang.String r8, java.lang.String r9, com.google.android.exoplayer2.drm.DrmInitData r10) {
        /*
            o0ooɜo0ooșɜ.Oo0o0ƄOo0o0కƄ r0 = new o0ooɜo0ooșɜ.Oo0o0ƄOo0o0కƄ
            r0.<init>()
            r0.m17475O0o0oO0o0o(r7)
            r1 = 13
            int r1 = r0.m17470O0OOoO0OOo(r1)
            int r1 = r1 * 1000
            r2 = 3
            r0.m17481O0ooO0oo(r2)
            r3 = 2
            int r3 = r0.m17470O0OOoO0OOo(r3)
            int[] r4 = p048O0oO0o.AbstractC1027oOooooOooo.f1287oOooooOooo
            r3 = r4[r3]
            r4 = 10
            r0.m17481O0ooO0oo(r4)
            int[] r4 = p048O0oO0o.AbstractC1027oOooooOooo.f1284oOOoooOOoo
            int r5 = r0.m17470O0OOoO0OOo(r2)
            r4 = r4[r5]
            r5 = 1
            int r6 = r0.m17470O0OOoO0OOo(r5)
            if (r6 == 0) goto L33
            int r4 = r4 + 1
        L33:
            r0.m17481O0ooO0oo(r2)
            r2 = 4
            int r2 = r0.m17470O0OOoO0OOo(r2)
            r0.m17481O0ooO0oo(r5)
            if (r2 <= 0) goto L4f
            r2 = 6
            r0.m17480O0oooO0ooo(r2)
            int r2 = r0.m17470O0OOoO0OOo(r5)
            if (r2 == 0) goto L4c
            int r4 = r4 + 2
        L4c:
            r0.m17481O0ooO0oo(r5)
        L4f:
            int r2 = r0.m17485oOooooOooo()
            r6 = 7
            if (r2 <= r6) goto L62
            r0.m17481O0ooO0oo(r6)
            int r2 = r0.m17470O0OOoO0OOo(r5)
            if (r2 == 0) goto L62
            java.lang.String r2 = "audio/eac3-joc"
            goto L64
        L62:
            java.lang.String r2 = "audio/eac3"
        L64:
            r0.m17483oOoOoOoO()
            int r0 = r0.m17482oOOoooOOoo()
            r7.m17528o00O0o00O0(r0)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = new com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ
            r7.<init>()
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9256o00O0o00O0(r8)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9266o0OOoo0OOo(r2)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9245Ooo0OOoo0O(r4)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9268o0Oo0o0Oo0(r3)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9250OooooOoooo(r10)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9258o00Ooo00Oo(r9)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ r7 = r7.m9262o0O0Oo0O0O(r1)
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ r7 = r7.m9242OoOoOOoOoO()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p048O0oO0o.AbstractC1027oOooooOooo.m1064O0OOoO0OOo(o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ, java.lang.String, java.lang.String, com.google.android.exoplayer2.drm.DrmInitData):com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m1065O0Oo0O0Oo0(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & UByte.MAX_VALUE) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m1066O0OooO0Ooo(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                return 40 << ((bArr[(b & UByte.MAX_VALUE) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C4857o0o0o0o0 m1067oOOoooOOoo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, String str, String str2, DrmInitData drmInitData) {
        Oo0o0Oo0o0 oo0o0Oo0o0 = new Oo0o0Oo0o0();
        oo0o0Oo0o0.m17475O0o0oO0o0o(c6454Oo0oOOo0oO);
        int i = f1287oOooooOooo[oo0o0Oo0o0.m17470O0OOoO0OOo(2)];
        oo0o0Oo0o0.m17481O0ooO0oo(8);
        int i2 = f1284oOOoooOOoo[oo0o0Oo0o0.m17470O0OOoO0OOo(3)];
        if (oo0o0Oo0o0.m17470O0OOoO0OOo(1) != 0) {
            i2++;
        }
        int i3 = f1282O000oO000o[oo0o0Oo0o0.m17470O0OOoO0OOo(5)] * 1000;
        oo0o0Oo0o0.m17483oOoOoOoO();
        c6454Oo0oOOo0oO.m17528o00O0o00O0(oo0o0Oo0o0.m17482oOOoooOOoo());
        return new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(str).m9266o0OOoo0OOo("audio/ac3").m9245Ooo0OOoo0O(i2).m9268o0Oo0o0Oo0(i).m9250OooooOoooo(drmInitData).m9258o00Ooo00Oo(str2).m9244Ooo00Ooo00(i3).m9262o0O0Oo0O0O(i3).m9242OoOoOOoOoO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1068oOoOoOoO(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f1287oOooooOooo;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f1283O00ooO00oo;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = f1282O000oO000o[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m1069oOooOoOooO(int i, int i2, int i3) {
        return (i * i2) / (i3 * 32);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m1070oOooooOooo(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((AbstractC6462OooOoOooOo.m17613OoOoOoOo(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - iPosition;
            }
        }
        return -1;
    }
}
