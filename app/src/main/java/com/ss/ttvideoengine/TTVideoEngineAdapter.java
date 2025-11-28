package com.ss.ttvideoengine;

import com.bytedance.vcloud.cacheModule.CacheModule;
import com.bytedance.vcloud.cacheModule.PlayTaskKeyManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoader;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderManager;
import com.bytedance.vcloud.cacheModule.PreConnectTaskManager;
import com.bytedance.vcloud.cacheModule.info.MasterPlaylist;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineMasterPlaylist;
import com.ss.ttvideoengine.TTVideoEnginePreloadHLSChooseUrlCallback;
import com.ss.ttvideoengine.TTVideoEnginePreloadHLSChooseUrlCallbackV2;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class TTVideoEngineAdapter {
    private static final String TAG = "TTVideoEngineAdapter";
    private static TTVideoEnginePreloadHLSChooseUrlCallback hlsChooseUrlCallback = null;
    private static TTVideoEnginePreloadHLSChooseUrlCallbackV2 hlsChooseUrlCallbackV2 = null;
    private static boolean mHasRegisterHlsProxyProto = false;

    private static void bindMasterPlaylistListener(final int i) {
        if ((i == 1 && hlsChooseUrlCallback == null) || (i == 2 && hlsChooseUrlCallbackV2 == null)) {
            PlaylistLoaderManager.getInstance().setOnMasterPlaylistListener(null);
        } else {
            PlaylistLoaderManager.getInstance().setOnMasterPlaylistListener(new PlaylistLoader.OnMasterPlaylistListener(PlaylistLoader.OnMasterPlaylistListener.Version.v2) { // from class: com.ss.ttvideoengine.TTVideoEngineAdapter.1
                @Override // com.bytedance.vcloud.cacheModule.PlaylistLoader.OnMasterPlaylistListener
                public List<PlaylistLoader.PreloadUrlInfoV2> onSelectPreloadUrlsV2(MasterPlaylist masterPlaylist) {
                    TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylistConvert = TTVideoEngineAdapter.convert(masterPlaylist);
                    LinkedList linkedList = new LinkedList();
                    int i2 = i;
                    if (i2 == 1) {
                        List<TTVideoEnginePreloadHLSChooseUrlCallback.TTVideoEnginePreloadUrlInfo> listChooseUrls = TTVideoEngineAdapter.hlsChooseUrlCallback.chooseUrls(tTVideoEngineMasterPlaylistConvert);
                        if (listChooseUrls == null || listChooseUrls.isEmpty()) {
                            return null;
                        }
                        for (TTVideoEnginePreloadHLSChooseUrlCallback.TTVideoEnginePreloadUrlInfo tTVideoEnginePreloadUrlInfo : listChooseUrls) {
                            PlaylistLoader.PreloadUrlInfoV2 preloadUrlInfoV2 = new PlaylistLoader.PreloadUrlInfoV2();
                            preloadUrlInfoV2.mPreloadSize = Long.valueOf(tTVideoEnginePreloadUrlInfo.preloadSize);
                            preloadUrlInfoV2.mUrl = tTVideoEnginePreloadUrlInfo.uri;
                            linkedList.add(preloadUrlInfoV2);
                        }
                    } else if (i2 == 2) {
                        List<TTVideoEnginePreloadHLSChooseUrlCallbackV2.TTVideoEnginePreloadUrlInfoV2> listChooseUrls2 = TTVideoEngineAdapter.hlsChooseUrlCallbackV2.chooseUrls(tTVideoEngineMasterPlaylistConvert);
                        if (listChooseUrls2 == null || listChooseUrls2.isEmpty()) {
                            return null;
                        }
                        for (TTVideoEnginePreloadHLSChooseUrlCallbackV2.TTVideoEnginePreloadUrlInfoV2 tTVideoEnginePreloadUrlInfoV2 : listChooseUrls2) {
                            PlaylistLoader.PreloadUrlInfoV2 preloadUrlInfoV22 = new PlaylistLoader.PreloadUrlInfoV2();
                            preloadUrlInfoV22.mPreloadSize = Long.valueOf(tTVideoEnginePreloadUrlInfoV2.preloadSize);
                            preloadUrlInfoV22.mUrl = tTVideoEnginePreloadUrlInfoV2.uri;
                            linkedList.add(preloadUrlInfoV22);
                        }
                    }
                    return linkedList;
                }
            });
        }
    }

    public static TTVideoEngineMasterPlaylist convert(MasterPlaylist masterPlaylist) {
        if (masterPlaylist == null) {
            return null;
        }
        TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist = new TTVideoEngineMasterPlaylist();
        MasterPlaylist.VariantStream[] variantStreamArr = masterPlaylist.mVariantStreams;
        if (variantStreamArr != null && variantStreamArr.length > 0) {
            int length = variantStreamArr.length;
            tTVideoEngineMasterPlaylist.variantStreams = new TTVideoEngineMasterPlaylist.TTVideoEngineVariantStream[length];
            for (int i = 0; i < length; i++) {
                MasterPlaylist.VariantStream variantStream = masterPlaylist.mVariantStreams[i];
                TTVideoEngineMasterPlaylist.TTVideoEngineVariantStream tTVideoEngineVariantStream = new TTVideoEngineMasterPlaylist.TTVideoEngineVariantStream();
                tTVideoEngineVariantStream.audioGroupId = variantStream.mAudioGroupId;
                tTVideoEngineVariantStream.videoGroupId = variantStream.mVideoGroupId;
                tTVideoEngineVariantStream.programId = (int) variantStream.mProgramId;
                tTVideoEngineVariantStream.bandwidth = (int) variantStream.mBandWidth;
                tTVideoEngineVariantStream.averageBandwidth = (int) variantStream.mAverageBandWidth;
                tTVideoEngineVariantStream.codecs = variantStream.mCodecs;
                tTVideoEngineVariantStream.closedCaptionsGroupId = variantStream.mClosedCaptionsGroupId;
                tTVideoEngineVariantStream.frameRate = variantStream.mFrameRate;
                tTVideoEngineVariantStream.hdcpLevel = variantStream.mHDCPLevel;
                tTVideoEngineVariantStream.resolution = variantStream.mResolution;
                tTVideoEngineVariantStream.subtitleGroupId = variantStream.mSubtitleGroupId;
                tTVideoEngineVariantStream.uri = variantStream.mUri;
                tTVideoEngineMasterPlaylist.variantStreams[i] = tTVideoEngineVariantStream;
            }
        }
        MasterPlaylist.Rendition[] renditionArr = masterPlaylist.mRenditions;
        if (renditionArr != null && renditionArr.length > 0) {
            int length2 = renditionArr.length;
            tTVideoEngineMasterPlaylist.renditions = new TTVideoEngineMasterPlaylist.TTVideoEngineRendition[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                MasterPlaylist.Rendition rendition = masterPlaylist.mRenditions[i2];
                TTVideoEngineMasterPlaylist.TTVideoEngineRendition tTVideoEngineRendition = new TTVideoEngineMasterPlaylist.TTVideoEngineRendition();
                tTVideoEngineRendition.assocLanguage = rendition.mAssocLanguage;
                tTVideoEngineRendition.autoSelect = rendition.mAutoSelect;
                tTVideoEngineRendition.characteristics = rendition.mCharacteristics;
                tTVideoEngineRendition.channels = rendition.mChannels;
                tTVideoEngineRendition.forced = rendition.mForced;
                tTVideoEngineRendition.groupId = rendition.mGroupId;
                tTVideoEngineRendition.inStreamId = rendition.mInStreamId;
                tTVideoEngineRendition.isDefault = rendition.mDefault;
                tTVideoEngineRendition.language = rendition.mLanguage;
                tTVideoEngineRendition.name = rendition.mName;
                tTVideoEngineRendition.type = rendition.mType;
                tTVideoEngineRendition.uri = rendition.mUri;
                tTVideoEngineMasterPlaylist.renditions[i2] = tTVideoEngineRendition;
            }
        }
        MasterPlaylist.SessionKey[] sessionKeyArr = masterPlaylist.mSessionKeys;
        if (sessionKeyArr != null && sessionKeyArr.length > 0) {
            int length3 = sessionKeyArr.length;
            tTVideoEngineMasterPlaylist.sessionKeys = new TTVideoEngineMasterPlaylist.TTVideoEngineSessionKey[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                MasterPlaylist.SessionKey sessionKey = masterPlaylist.mSessionKeys[i3];
                TTVideoEngineMasterPlaylist.TTVideoEngineSessionKey tTVideoEngineSessionKey = new TTVideoEngineMasterPlaylist.TTVideoEngineSessionKey();
                tTVideoEngineSessionKey.method = sessionKey.mMethod;
                tTVideoEngineSessionKey.uri = sessionKey.mUri;
                tTVideoEngineSessionKey.keyFormat = sessionKey.mKeyFormat;
                tTVideoEngineSessionKey.keyFormatVersions = sessionKey.mKeyFormatVersions;
                tTVideoEngineSessionKey.IV = sessionKey.mIV;
                tTVideoEngineMasterPlaylist.sessionKeys[i3] = tTVideoEngineSessionKey;
            }
        }
        MasterPlaylist.SessionData[] sessionDataArr = masterPlaylist.mSessionDatas;
        if (sessionDataArr != null && sessionDataArr.length > 0) {
            int length4 = sessionDataArr.length;
            tTVideoEngineMasterPlaylist.sessionDatas = new TTVideoEngineMasterPlaylist.TTVideoEngineSessionData[length4];
            for (int i4 = 0; i4 < length4; i4++) {
                MasterPlaylist.SessionData sessionData = masterPlaylist.mSessionDatas[i4];
                TTVideoEngineMasterPlaylist.TTVideoEngineSessionData tTVideoEngineSessionData = new TTVideoEngineMasterPlaylist.TTVideoEngineSessionData();
                tTVideoEngineSessionData.dataId = sessionData.mDataId;
                tTVideoEngineSessionData.value = sessionData.mValue;
                tTVideoEngineSessionData.uri = sessionData.mUri;
                tTVideoEngineSessionData.language = sessionData.mLanguage;
                tTVideoEngineMasterPlaylist.sessionDatas[i4] = tTVideoEngineSessionData;
            }
        }
        MasterPlaylist.IFrameStream[] iFrameStreamArr = masterPlaylist.mIFrameStreams;
        if (iFrameStreamArr != null && iFrameStreamArr.length > 0) {
            int length5 = iFrameStreamArr.length;
            tTVideoEngineMasterPlaylist.iFrameStreams = new TTVideoEngineMasterPlaylist.TTVideoEngineIFrameStream[length5];
            for (int i5 = 0; i5 < length5; i5++) {
                MasterPlaylist.IFrameStream iFrameStream = masterPlaylist.mIFrameStreams[i5];
                TTVideoEngineMasterPlaylist.TTVideoEngineIFrameStream tTVideoEngineIFrameStream = new TTVideoEngineMasterPlaylist.TTVideoEngineIFrameStream();
                tTVideoEngineIFrameStream.codecs = iFrameStream.mCodecs;
                tTVideoEngineIFrameStream.resolution = iFrameStream.mResolution;
                tTVideoEngineIFrameStream.HDCPLevel = iFrameStream.mHDCPLevel;
                tTVideoEngineIFrameStream.bandWidth = iFrameStream.mBandWidth;
                tTVideoEngineIFrameStream.averageBandWidth = iFrameStream.mAverageBandWidth;
                tTVideoEngineIFrameStream.programId = iFrameStream.mProgramId;
                tTVideoEngineIFrameStream.uri = iFrameStream.mUri;
                tTVideoEngineMasterPlaylist.iFrameStreams[i5] = tTVideoEngineIFrameStream;
            }
        }
        return tTVideoEngineMasterPlaylist;
    }

    public static boolean isHlsProxyEnabled() {
        if (DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY) == 0) {
            TTVideoEngineLog.w(TAG, "DATALOADER_KEY_ENABLE_HLS_PROXY not enabled");
            return false;
        }
        if (CacheModule.getHlsProxyProtocol() != -1) {
            return InfoWrapper.isHlsProxyEnable();
        }
        TTVideoEngineLog.w(TAG, "get HlsProxyHandle: -1 ");
        return false;
    }

    public static void removePlayTask(String str) {
        PlayTaskKeyManager.getInstance().removePlayTask(str);
    }

    public static void removePreConnectTask(String str) {
        PreConnectTaskManager.getInstance().erasePreConnectTask(str);
    }

    @Deprecated
    public static void setPreloadChooseUrlCallback(TTVideoEnginePreloadHLSChooseUrlCallback tTVideoEnginePreloadHLSChooseUrlCallback) {
        hlsChooseUrlCallback = tTVideoEnginePreloadHLSChooseUrlCallback;
        bindMasterPlaylistListener(1);
    }

    public static void setPreloadChooseUrlCallbackV2(TTVideoEnginePreloadHLSChooseUrlCallbackV2 tTVideoEnginePreloadHLSChooseUrlCallbackV2) {
        hlsChooseUrlCallbackV2 = tTVideoEnginePreloadHLSChooseUrlCallbackV2;
        bindMasterPlaylistListener(2);
    }

    public static void tryRegisterHlsProxyHandle(MediaPlayer mediaPlayer) {
        if (DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_HLS_PROXY) == 0) {
            mHasRegisterHlsProxyProto = false;
            TTVideoEngineLog.i(TAG, "tryRegisterHlsProxyHandle, dataloader hlsproxy disabled:");
            return;
        }
        String str = TAG;
        TTVideoEngineLog.i(str, "tryRegisterHlsProxyHandle, player type:" + mediaPlayer.getPlayerType());
        if (mHasRegisterHlsProxyProto || mediaPlayer.getPlayerType() != 1) {
            return;
        }
        long hlsProxyProtocol = CacheModule.getHlsProxyProtocol();
        if (hlsProxyProtocol != -1) {
            mediaPlayer.setLongOption(502, hlsProxyProtocol);
            mHasRegisterHlsProxyProto = true;
        }
        TTVideoEngineLog.i(str, "get HlsProxyHandle: " + hlsProxyProtocol);
    }
}
