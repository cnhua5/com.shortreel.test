package com.ss.ttm.player;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.utils.OnceConfig;
import com.ss.ttm.utils.ReuseConfig;
import java.util.HashMap;

/* loaded from: classes7.dex */
public abstract class ITTPlayerRef {
    public static synchronized ITTPlayerRef create(Context context, TTPlayerClient tTPlayerClient, HashMap<Integer, Integer> map, OnceConfig onceConfig) {
        TTPlayerRef tTPlayerRefCreate;
        try {
            OnceConfig onceConfig2 = onceConfig == null ? new OnceConfig((ReuseConfig) null) : onceConfig;
            onceConfig2.setIntValue(42097, (map == null || map.get(33) == null) ? 1 : map.get(33).intValue());
            onceConfig2.setIntValue(42098, (map == null || map.get(43) == null) ? 0 : map.get(43).intValue());
            tTPlayerRefCreate = TTPlayerRef.create(tTPlayerClient, context, onceConfig2);
            if (tTPlayerRefCreate != null) {
                if (onceConfig == null) {
                    tTPlayerRefCreate.mOnceBySelf = onceConfig2;
                }
                if (TTPlayerConfiger.isPrintInfo()) {
                    Log.i(TTPlayerConfiger.TAG, "---------->ttplayer on<------------");
                }
            }
            if (tTPlayerRefCreate == null) {
                Log.i(TTPlayerConfiger.TAG, TTPlayerConfiger.getValue(16, "not find start service info."));
                Integer num = map != null ? map.get(100) : 0;
                if (map == null || num == null || num.intValue() != 1) {
                    if (!TTPlayerConfiger.getValue(7, false) && TTPlayerConfiger.getValue(10, 0) < 3) {
                        TTPlayerConfiger.setValue(7, true);
                    }
                } else if (map.get(7).intValue() == 0 && map.get(10).intValue() < 3) {
                    map.put(7, 1);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return tTPlayerRefCreate;
    }

    public static void setGlobalIntOptionForKey(int i, int i2) {
        TTPlayerRef.setGlobalIntOptionForKey(i, i2);
    }

    public abstract void close();

    public abstract Context getContext();

    public abstract double getDoubleOption(int i, double d);

    public abstract float getFloatOption(int i, float f);

    public abstract int getIntOption(int i, int i2);

    public abstract int getLifeId();

    public abstract long getLongOption(int i, long j);

    public abstract Object getObjectOption(int i);

    public abstract String getStringOption(int i);

    public abstract String getSubtitleContent(int i);

    public abstract MediaPlayer.TrackInfo[] getTrackInfo();

    public abstract int getType();

    public void invalid() {
    }

    public abstract boolean isValid();

    public abstract void mouseEvent(int i, int i2, int i3);

    public abstract void pause();

    public abstract int preDemux();

    public abstract void prepare();

    public abstract void prevClose();

    public abstract void release();

    public abstract void reset();

    public abstract void rotateCamera(float f, float f2);

    public abstract void seekTo(int i);

    public abstract void seekTo(int i, int i2);

    public abstract void setABRStrategy(ABRStrategy aBRStrategy);

    public abstract void setAIBarrageInfo(MaskInfo maskInfo);

    public abstract void setAudioProcessor(AudioProcessor audioProcessor);

    public abstract void setCacheFile(String str, int i);

    public abstract void setDataSource(IMediaDataSource iMediaDataSource);

    public abstract void setDataSource(String str);

    public abstract void setDataSourceFd(int i);

    public abstract int setDoubleOption(int i, double d);

    public abstract int setFloatOption(int i, float f);

    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        return -1;
    }

    public abstract void setFrameMetadataListener(FrameMetadataListener frameMetadataListener);

    public abstract int setIntOption(int i, int i2);

    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        return -1;
    }

    public abstract void setLoadControl(LoadControl loadControl);

    public abstract int setLongOption(int i, long j);

    public int setLongOptionArray(int[] iArr, long[] jArr) {
        return -1;
    }

    public abstract void setLooping(int i);

    public abstract void setMaskInfo(MaskInfo maskInfo);

    public abstract void setMediaTransport(MediaTransport mediaTransport);

    public abstract void setNetClient(TTPNetClient tTPNetClient);

    public abstract void setNotifyState(long j);

    public abstract void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler);

    public abstract void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener);

    public abstract void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport);

    public abstract int setStringOption(int i, String str);

    public int setStringOptionArray(int[] iArr, String[] strArr) {
        return -1;
    }

    public abstract void setSubInfo(SubInfo subInfo);

    @Deprecated
    public abstract void setSurface(Surface surface);

    public abstract void setSurfaceTimeOut(Surface surface, int i);

    public abstract void setTraitObject(int i, TraitObject traitObject);

    public abstract void setVolume(float f, float f2);

    public abstract void setupMediaCodec();

    public abstract void start();

    public abstract void stop();

    public abstract void switchStream(int i, int i2);

    public abstract void takeScreenshot();
}
