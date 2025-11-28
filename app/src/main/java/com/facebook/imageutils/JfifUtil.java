package com.facebook.imageutils;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/facebook/imageutils/JfifUtil;", "", "<init>", "()V", "", "orientation", "oOooOęoOooOၑę", "(I)I", "Ljava/io/InputStream;", "inputStream", "oOoooĚoOoooюĚ", "(Ljava/io/InputStream;)I", "markerToFind", "", "O000oŠO000o͗Š", "(Ljava/io/InputStream;I)Z", "marker", "oOoOŞoOoO๓Ş", "(I)Z", "oOOooşoOOooವş", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class JfifUtil {

    /* renamed from: oOooOęoOooOၑę */
    public static final JfifUtil f9315oOooOoOooO = new JfifUtil();

    private JfifUtil() {
    }

    /* renamed from: O000oŠO000o͗Š */
    public static final boolean m7871O000oO000o(InputStream inputStream, int markerToFind) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        while (StreamProcessor.m7876oOooOoOooO(inputStream, 1, false) == 255) {
            int iM7876oOooOoOooO = 255;
            while (iM7876oOooOoOooO == 255) {
                iM7876oOooOoOooO = StreamProcessor.m7876oOooOoOooO(inputStream, 1, false);
            }
            if ((markerToFind == 192 && f9315oOooOoOooO.m7875oOoOoOoO(iM7876oOooOoOooO)) || iM7876oOooOoOooO == markerToFind) {
                return true;
            }
            if (iM7876oOooOoOooO != 1 && iM7876oOooOoOooO != 216) {
                if (iM7876oOooOoOooO == 217 || iM7876oOooOoOooO == 218) {
                    break;
                }
                inputStream.skip(StreamProcessor.m7876oOooOoOooO(inputStream, 2, false) - 2);
            }
        }
        return false;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final int m7872oOooOoOooO(int orientation) {
        return TiffUtil.m7878oOooOoOooO(orientation);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static final int m7873oOooooOooo(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            int iM7874oOOoooOOoo = f9315oOooOoOooO.m7874oOOoooOOoo(inputStream);
            if (iM7874oOOoooOOoo == 0) {
                return 0;
            }
            return TiffUtil.m7877oOOoooOOoo(inputStream, iM7874oOOoooOOoo);
        } catch (IOException unused) {
            return 0;
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public final int m7874oOOoooOOoo(InputStream inputStream) throws IOException {
        if (m7871O000oO000o(inputStream, VideoRef.VALUE_VIDEO_REF_PEAK)) {
            int iM7876oOooOoOooO = StreamProcessor.m7876oOooOoOooO(inputStream, 2, false);
            if (iM7876oOooOoOooO - 2 > 6) {
                int iM7876oOooOoOooO2 = StreamProcessor.m7876oOooOoOooO(inputStream, 4, false);
                int iM7876oOooOoOooO3 = StreamProcessor.m7876oOooOoOooO(inputStream, 2, false);
                int i = iM7876oOooOoOooO - 8;
                if (iM7876oOooOoOooO2 == 1165519206 && iM7876oOooOoOooO3 == 0) {
                    return i;
                }
            }
        }
        return 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean m7875oOoOoOoO(int marker) {
        switch (marker) {
            case 192:
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT /* 193 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY /* 194 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO /* 195 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY /* 197 */:
            case 198:
            case 199:
            case 201:
            case 202:
            case 203:
            case 205:
            case 206:
            case 207:
                return true;
            case MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE /* 196 */:
            case 200:
            case 204:
            default:
                return false;
        }
    }
}
