package com.ss.ttm.player;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.os.RemoteException;
import android.view.Surface;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttm.utils.OnceConfig;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class TTPlayerRef extends ITTPlayerRef implements IPlayerNotifyer {
    private static final String TAG = "TTPlayerRef";
    private static String mAppPath = null;
    private static String mLoadErr = null;
    private static boolean mLoadSoSuccess = false;
    private TTPlayerClient mClient;
    private final Context mContext;
    private long mId = System.currentTimeMillis();
    OnceConfig mOnceBySelf = null;
    private TTPlayer mPlayer;

    public TTPlayerRef(Context context) {
        this.mContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[Catch: all -> 0x0019, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001d, B:15:0x0023, B:17:0x0027, B:19:0x002b, B:20:0x0181, B:25:0x019a, B:30:0x01a9, B:31:0x01c1, B:29:0x01a5, B:32:0x01c2, B:33:0x01c9, B:26:0x019f, B:21:0x018b), top: B:40:0x0003, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[Catch: all -> 0x0019, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001d, B:15:0x0023, B:17:0x0027, B:19:0x002b, B:20:0x0181, B:25:0x019a, B:30:0x01a9, B:31:0x01c1, B:29:0x01a5, B:32:0x01c2, B:33:0x01c9, B:26:0x019f, B:21:0x018b), top: B:40:0x0003, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01c2 A[Catch: all -> 0x0019, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001d, B:15:0x0023, B:17:0x0027, B:19:0x002b, B:20:0x0181, B:25:0x019a, B:30:0x01a9, B:31:0x01c1, B:29:0x01a5, B:32:0x01c2, B:33:0x01c9, B:26:0x019f, B:21:0x018b), top: B:40:0x0003, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final synchronized com.ss.ttm.player.TTPlayerRef create(com.ss.ttm.player.TTPlayerClient r4, android.content.Context r5, @androidx.annotation.NonNull com.ss.ttm.utils.OnceConfig r6) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.TTPlayerRef.create(com.ss.ttm.player.TTPlayerClient, android.content.Context, com.ss.ttm.utils.OnceConfig):com.ss.ttm.player.TTPlayerRef");
    }

    public static void setGlobalIntOptionForKey(int i, int i2) {
        if (i == 1015) {
            TTPlayerConfiger.setValue(31, i2);
        } else if (i == 1016) {
            TTPlayerConfiger.setValue(32, i2);
        } else if (i == 1306) {
            TTPlayerConfiger.setValue(52, i2);
        } else if (i == 1307) {
            TTPlayerConfiger.setValue(53, i2);
        } else if (i == 40002) {
            TTPlayerConfiger.setValue(49, i2);
        } else if (i == 40007) {
            TTPlayerConfiger.setValue(54, i2);
        } else if (i != 40034) {
            switch (i) {
                case 1356:
                    TTPlayerConfiger.setValue(44, i2);
                    break;
                case 1357:
                    TTPlayerConfiger.setValue(45, i2);
                    break;
                case 1358:
                    TTPlayerConfiger.setValue(46, i2);
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_GS_AUDIOTRACK_POOL_SIZE /* 1359 */:
                    TTPlayerConfiger.setValue(47, i2);
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_GS_AUDIOTRACK_POOL_MAX_USED_COUNT /* 1360 */:
                    TTPlayerConfiger.setValue(50, i2);
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_GS_AUDIOTRACK_POOL_SAMPLES_CHECK /* 1361 */:
                    TTPlayerConfiger.setValue(51, i2);
                    break;
                default:
                    switch (i) {
                        case 40013:
                            TTPlayerConfiger.setValue(55, i2);
                            break;
                        case 40014:
                            TTPlayerConfiger.setValue(56, i2);
                            break;
                        case 40015:
                            TTPlayerConfiger.setValue(57, i2);
                            break;
                        case 40016:
                            TTPlayerConfiger.setValue(58, i2);
                            break;
                        case 40017:
                            TTPlayerConfiger.setValue(59, i2);
                            break;
                        case 40018:
                            TTPlayerConfiger.setValue(60, i2);
                            break;
                        case 40019:
                            TTPlayerConfiger.setValue(61, i2);
                            break;
                        case 40020:
                            TTPlayerConfiger.setValue(62, i2);
                            break;
                        case 40021:
                            TTPlayerConfiger.setValue(63, i2);
                            break;
                        case 40022:
                            TTPlayerConfiger.setValue(64, i2);
                            break;
                        case 40023:
                            TTPlayerConfiger.setValue(65, i2);
                            break;
                        case 40024:
                            TTPlayerConfiger.setValue(66, i2);
                            break;
                        case 40025:
                            TTPlayerConfiger.setValue(67, i2);
                            break;
                        case 40026:
                            TTPlayerConfiger.setValue(68, i2);
                            break;
                        case 40027:
                            TTPlayerConfiger.setValue(69, i2);
                            break;
                        case 40028:
                            TTPlayerConfiger.setValue(70, i2);
                            break;
                        case 40029:
                            TTPlayerConfiger.setValue(71, i2);
                            break;
                        case 40030:
                            TTPlayerConfiger.setValue(72, i2);
                            break;
                        case 40031:
                            TTPlayerConfiger.setValue(73, i2);
                            break;
                    }
            }
        } else {
            TTPlayerConfiger.setValue(75, i2);
        }
        if (mLoadSoSuccess) {
            TTPlayer.setGlobalIntOptionForKey(i, i2);
        }
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void close() {
        this.mPlayer.close();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public double getDoubleOption(int i, double d) {
        return this.mPlayer.getDoubleOption(i, d);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public float getFloatOption(int i, float f) {
        return this.mPlayer.getFloatOption(i, f);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int getIntOption(int i, int i2) {
        return this.mPlayer.getIntOption(i, i2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int getLifeId() {
        return this.mPlayer.getIntOption(35, -1);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public long getLongOption(int i, long j) {
        return this.mPlayer.getLongOption(i, j);
    }

    public long getNativeObject() {
        return this.mPlayer.getNativePlayer();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public Object getObjectOption(int i) {
        return this.mPlayer.getObjectValue(i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public String getStringOption(int i) {
        return this.mPlayer.getStringOption(i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public String getSubtitleContent(int i) {
        return this.mPlayer.getSubtitleContent(i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public MediaPlayer.TrackInfo[] getTrackInfo() {
        return this.mPlayer.getTrackInfo();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int getType() {
        return 1;
    }

    @Override // com.ss.ttm.player.IPlayerNotifyer
    public void handleErrorNotify(long j, int i, int i2, String str) {
        this.mClient.onPlayLogInfo(i, i2, str);
    }

    @Override // com.ss.ttm.player.IPlayerNotifyer
    public void handlePlayerNotify(long j, int i, int i2, int i3, String str) {
        this.mClient.onPlayerNotify(i, i2, i3, str);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public boolean isValid() {
        return this.mPlayer != null;
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void mouseEvent(int i, int i2, int i3) {
        this.mPlayer.mouseEvent(i, i2, i3);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void pause() {
        this.mPlayer.pause();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int preDemux() {
        return this.mPlayer.preDemux();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void prepare() {
        this.mPlayer.prepare();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void prevClose() {
        this.mPlayer.prevClose();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void release() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        OnceConfig onceConfig = this.mOnceBySelf;
        if (onceConfig != null) {
            onceConfig.release();
            this.mOnceBySelf = null;
        }
        TTPlayer tTPlayer = this.mPlayer;
        this.mPlayer = null;
        String str = TAG;
        AVLogger.d(str, "release native player start");
        tTPlayer.release();
        AVLogger.d(str, "release native player end");
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void reset() {
        this.mPlayer.reset();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void rotateCamera(float f, float f2) {
        this.mPlayer.rotateCamera(f, f2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void seekTo(int i) {
        this.mPlayer.seekTo(i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setABRStrategy(ABRStrategy aBRStrategy) {
        this.mPlayer.setABRStrategy(aBRStrategy);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setAIBarrageInfo(MaskInfo maskInfo) {
        this.mPlayer.setAIBarrageInfo(maskInfo);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        this.mPlayer.setAudioProcessor(audioProcessor);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setCacheFile(String str, int i) {
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setDataSource(String str) {
        this.mPlayer.setDataSource(str);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setDataSourceFd(int i) {
        this.mPlayer.setDataSourceFd(i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setDoubleOption(int i, double d) {
        return this.mPlayer.setDoubleOption(i, d);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setFloatOption(int i, float f) {
        return this.mPlayer.setFloatOption(i, f);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        return this.mPlayer.setFloatOptionArray(iArr, fArr);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
        this.mPlayer.setFrameMetadataListener(frameMetadataListener);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setIntOption(int i, int i2) {
        try {
            return this.mPlayer.setIntOption(i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        return this.mPlayer.setIntOptionArray(iArr, iArr2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setLoadControl(LoadControl loadControl) {
        this.mPlayer.setLoadControl(loadControl);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setLongOption(int i, long j) {
        return this.mPlayer.setLongOption(i, j);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setLongOptionArray(int[] iArr, long[] jArr) {
        return this.mPlayer.setLongOptionArray(iArr, jArr);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setLooping(int i) {
        this.mPlayer.setLooping(i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setMaskInfo(MaskInfo maskInfo) {
        this.mPlayer.setMaskInfo(maskInfo);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setMediaTransport(MediaTransport mediaTransport) {
        this.mPlayer.setMediaTransport(mediaTransport);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setNetClient(TTPNetClient tTPNetClient) {
        this.mPlayer.setNetClient(tTPNetClient);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setNotifyState(long j) {
        this.mPlayer.setNotifyerState(j);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        this.mPlayer.setOnImageAvailableListener(onImageAvailableListener, handler);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        this.mPlayer.setOnScreenshotListener(onScreenshotListener);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport) {
        this.mPlayer.setStrategyParamsTransport(strategyParamsTransport);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setStringOption(int i, String str) {
        return this.mPlayer.setStringOption(i, str);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setStringOptionArray(int[] iArr, String[] strArr) {
        return this.mPlayer.setStringOptionArray(iArr, strArr);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setSubInfo(SubInfo subInfo) {
        this.mPlayer.setSubInfo(subInfo);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setSurface(Surface surface) {
        this.mPlayer.setVideoSurface(surface);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setSurfaceTimeOut(Surface surface, int i) {
        this.mPlayer.setVideoSurfaceTimeOut(surface, i);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setTraitObject(int i, TraitObject traitObject) {
        this.mPlayer.setTraitObject(i, traitObject);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setVolume(float f, float f2) {
        this.mPlayer.setVolume(f, f2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setupMediaCodec() {
        this.mPlayer.setupMediaCodec();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void start() {
        this.mPlayer.start();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void stop() {
        this.mPlayer.stop();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void switchStream(int i, int i2) {
        this.mPlayer.switchStream(i, i2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void takeScreenshot() {
        this.mPlayer.takeScreenshot();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void seekTo(int i, int i2) {
        this.mPlayer.seekTo(i, i2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setDataSource(IMediaDataSource iMediaDataSource) throws IllegalStateException, SecurityException, IllegalArgumentException {
        this.mPlayer.setDataSource(iMediaDataSource);
    }
}
