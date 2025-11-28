package com.ss.ttm.player;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.ss.ttm.player.TTPNetClient;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

@RequiresApi(api = 18)
/* loaded from: classes7.dex */
public class AJMediaDrmManager {
    private static final int DRM_KEY_REQUEST_FAILED_BAD_LICENSE_URL = -1100;
    private static final int DRM_KEY_REQUEST_FAILED_BAD_PSSH = -1101;
    private static final int DRM_KEY_REQUEST_FAILED_BAD_RESPONSE = -1105;
    private static final int DRM_KEY_REQUEST_FAILED_DENIED_BY_SERVER = -1106;
    private static final int DRM_KEY_REQUEST_FAILED_NO_PROVISIONED = -1102;
    private static final int DRM_KEY_REQUEST_FAILED_NULL = -1103;
    private static final int DRM_KEY_REQUEST_FAILED_REQUEST = -1104;
    private static final int DRM_KEY_REQUEST_FAILED_RESTORE_KEYS = -1107;
    private static final int DRM_OPEN_FAILED_NO_PROVISIONED = -1002;
    private static final int DRM_OPEN_FAILED_RESOURCE_BUSY = -1001;
    private static final int DRM_OPEN_FAILED_UNSUPPORTED_SCHEME = -1000;
    private static final int DRM_PROVISION_FAILED_BAD_RESPONSE = -1052;
    private static final int DRM_PROVISION_FAILED_DENIED_BY_SERVER = -1053;
    private static final int DRM_PROVISION_FAILED_REQUEST = -1051;
    private static final int DRM_PROVISION_FAILED_UNSUPPORTED_SCHEME = -1050;
    private static final int MAX_LICENSE_DURATION_TO_RENEW_SECONDS = 21600;
    public static final String PROPERTY_LICENSE_DURATION_REMAINING = "LicenseDurationRemaining";
    public static final String PROPERTY_PLAYBACK_DURATION_REMAINING = "PlaybackDurationRemaining";
    private String TAG;
    private AJMediaDrm mAJMediaDrm;
    private boolean mEnableUseNetClient;
    private final Condition mNetClientCon;
    private final Lock mNetClientLock;
    private OkHttpClient mOkHttpClient;
    private static final AJMediaDrmManager INSTANCE = new AJMediaDrmManager();
    public static UUID WIDEVINE_UUID = new UUID(-1301668207276963122L, -6645017420763422227L);

    private AJMediaDrmManager() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mNetClientLock = reentrantLock;
        this.mNetClientCon = reentrantLock.newCondition();
        this.mAJMediaDrm = null;
        this.mEnableUseNetClient = false;
        this.TAG = "AJMediaDrmManager";
        this.mOkHttpClient = new OkHttpClient();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ss.ttm.player.AJMediaDrm OpenDrmInternal(int[] r6) throws android.media.ResourceBusyException, android.media.NotProvisionedException {
        /*
            r5 = this;
            java.lang.String r0 = "openDrm failed! exception:"
            r1 = 0
            r2 = 0
            android.media.MediaDrm r3 = new android.media.MediaDrm     // Catch: android.media.ResourceBusyException -> L10 android.media.UnsupportedSchemeException -> L12
            java.util.UUID r4 = com.ss.ttm.player.AJMediaDrmManager.WIDEVINE_UUID     // Catch: android.media.ResourceBusyException -> L10 android.media.UnsupportedSchemeException -> L12
            r3.<init>(r4)     // Catch: android.media.ResourceBusyException -> L10 android.media.UnsupportedSchemeException -> L12
            byte[] r6 = r3.openSession()     // Catch: android.media.ResourceBusyException -> L10 android.media.UnsupportedSchemeException -> L12
            goto L50
        L10:
            r3 = move-exception
            goto L14
        L12:
            r3 = move-exception
            goto L33
        L14:
            r4 = -1001(0xfffffffffffffc17, float:NaN)
            r6[r1] = r4
            java.lang.String r6 = r5.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = r3.toString()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.e(r6, r0)
        L30:
            r6 = r2
            r3 = r6
            goto L50
        L33:
            r4 = -1000(0xfffffffffffffc18, float:NaN)
            r6[r1] = r4
            java.lang.String r6 = r5.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = r3.toString()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.e(r6, r0)
            goto L30
        L50:
            if (r3 != 0) goto L58
            if (r6 == 0) goto L58
            int r0 = r6.length
            if (r0 <= 0) goto L58
            goto L5d
        L58:
            com.ss.ttm.player.AJMediaDrm r2 = new com.ss.ttm.player.AJMediaDrm
            r2.<init>(r3, r6)
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaDrmManager.OpenDrmInternal(int[]):com.ss.ttm.player.AJMediaDrm");
    }

    private static long getDurationRemainingSec(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    public static AJMediaDrmManager getInstance() {
        return INSTANCE;
    }

    public AJMediaDrm OpenDrm(boolean z, int[] iArr) {
        try {
            return OpenDrmInternal(iArr);
        } catch (NotProvisionedException e) {
            Log.d(this.TAG, "openDrm catch exception:" + e.toString());
            if (!doProvisionRequest(z, iArr)) {
                return null;
            }
            try {
                return OpenDrmInternal(iArr);
            } catch (NotProvisionedException e2) {
                iArr[0] = -1002;
                Log.d(this.TAG, "openDrm catch exception:" + e2.toString());
                return null;
            }
        }
    }

    public void closeDrm(AJMediaDrm aJMediaDrm) {
        if (aJMediaDrm == null) {
            return;
        }
        MediaDrm mediaDrm = aJMediaDrm.getMediaDrm();
        byte[] session = aJMediaDrm.getSession();
        if (mediaDrm != null) {
            if (session != null) {
                mediaDrm.closeSession(session);
            }
            mediaDrm.release();
        }
        aJMediaDrm.setMediaDrm(null);
        aJMediaDrm.setSession(null);
    }

    public boolean doKeyRequest(AJMediaDrm aJMediaDrm, String str, String str2, int[] iArr) throws DeniedByServerException, NotProvisionedException {
        if (str == null || str.isEmpty()) {
            iArr[0] = DRM_KEY_REQUEST_FAILED_BAD_LICENSE_URL;
            return false;
        }
        if (str2 == null || str2.isEmpty()) {
            iArr[0] = DRM_KEY_REQUEST_FAILED_BAD_PSSH;
            return false;
        }
        MediaDrm mediaDrm = aJMediaDrm.getMediaDrm();
        byte[] session = aJMediaDrm.getSession();
        try {
            MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(session, Base64.decode(str2, 0), "video/mp4", 1, new HashMap<>());
            Log.d(this.TAG, "drm getKeyRequest id:" + Arrays.toString(session));
            if (keyRequest == null) {
                iArr[0] = DRM_KEY_REQUEST_FAILED_NULL;
                return false;
            }
            byte[] data = keyRequest.getData();
            final byte[][] bArr = new byte[1][];
            TTPNetClient netClient = TTPlayer.getNetClient();
            final boolean[] zArr = {false};
            if (netClient == null || !this.mEnableUseNetClient) {
                try {
                    Response responseExecute = this.mOkHttpClient.newCall(new Request.Builder().url(str).addHeader("Content-Type", "application/octet-stream").post(RequestBody.create((MediaType) null, data)).build()).execute();
                    Log.d(this.TAG, "postKeyRequest response code:" + responseExecute.code());
                    if (responseExecute.getIsSuccessful()) {
                        bArr[0] = responseExecute.body().bytes();
                    } else {
                        zArr[0] = true;
                    }
                } catch (IOException e) {
                    Log.e(this.TAG, "post keyRequest failed! exception:" + e.toString());
                }
            } else {
                HashMap map = new HashMap();
                map.put("Content-Type", "application/octet-stream");
                netClient.startTask(str, map, data, 1, new TTPNetClient.PlayerCompletionListener() { // from class: com.ss.ttm.player.AJMediaDrmManager.1
                    @Override // com.ss.ttm.player.TTPNetClient.PlayerCompletionListener
                    public void onCompletion(byte[] bArr2, int i, String str3) {
                        if (i == 0 && str3 == null) {
                            bArr[0] = bArr2;
                        } else {
                            zArr[0] = true;
                            Log.e(AJMediaDrmManager.this.TAG, "post keyRequest failed! code: " + i + " exception: " + str3);
                        }
                        AJMediaDrmManager.this.mNetClientLock.lock();
                        try {
                            AJMediaDrmManager.this.mNetClientCon.signal();
                        } finally {
                            AJMediaDrmManager.this.mNetClientLock.unlock();
                        }
                    }
                });
                this.mNetClientLock.lock();
                try {
                    try {
                        this.mNetClientCon.await();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                } finally {
                    this.mNetClientLock.unlock();
                }
            }
            if (zArr[0]) {
                iArr[0] = DRM_KEY_REQUEST_FAILED_REQUEST;
                return false;
            }
            byte[] bArr2 = bArr[0];
            if (bArr2 == null) {
                iArr[0] = DRM_KEY_REQUEST_FAILED_BAD_RESPONSE;
                return false;
            }
            try {
                mediaDrm.provideKeyResponse(session, bArr2);
                return true;
            } catch (DeniedByServerException e3) {
                iArr[0] = DRM_KEY_REQUEST_FAILED_DENIED_BY_SERVER;
                Log.e(this.TAG, "provideKeyResponse failed! exception:" + e3.toString());
                return false;
            } catch (NotProvisionedException e4) {
                iArr[0] = DRM_KEY_REQUEST_FAILED_NO_PROVISIONED;
                Log.e(this.TAG, "provideKeyResponse failed! exception:" + e4.toString());
                return false;
            }
        } catch (NotProvisionedException e5) {
            iArr[0] = DRM_KEY_REQUEST_FAILED_NO_PROVISIONED;
            Log.e(this.TAG, "make keyRequest exception:" + e5.toString());
            return false;
        }
    }

    public boolean doProvisionRequest(boolean z, int[] iArr) throws DeniedByServerException {
        try {
            MediaDrm mediaDrm = new MediaDrm(WIDEVINE_UUID);
            MediaDrm.ProvisionRequest provisionRequest = mediaDrm.getProvisionRequest();
            String strReplace = provisionRequest.getDefaultUrl() + "&signedRequest=" + new String(provisionRequest.getData(), Charset.forName("UTF-8"));
            if (!z) {
                strReplace = strReplace.replace("www.googleapis.com", "www.googleapis.cn");
            }
            String str = strReplace;
            final byte[][] bArr = new byte[1][];
            TTPNetClient netClient = TTPlayer.getNetClient();
            final boolean[] zArr = {false};
            if (netClient == null || !this.mEnableUseNetClient) {
                try {
                    Response responseExecute = this.mOkHttpClient.newCall(new Request.Builder().url(str).post(RequestBody.create((MediaType) null, new byte[0])).build()).execute();
                    Log.d(this.TAG, "post provision request response code:" + responseExecute.code());
                    if (responseExecute.getIsSuccessful()) {
                        bArr[0] = responseExecute.body().bytes();
                    } else {
                        zArr[0] = true;
                    }
                } catch (IOException e) {
                    Log.e(this.TAG, "post provision request failed! exception:" + e.toString());
                }
            } else {
                netClient.startTask(str, null, new byte[0], 1, new TTPNetClient.PlayerCompletionListener() { // from class: com.ss.ttm.player.AJMediaDrmManager.2
                    @Override // com.ss.ttm.player.TTPNetClient.PlayerCompletionListener
                    public void onCompletion(byte[] bArr2, int i, String str2) {
                        if (i == 0 && str2 == null) {
                            bArr[0] = bArr2;
                        } else {
                            zArr[0] = true;
                            Log.e(AJMediaDrmManager.this.TAG, "post provision request failed! code: " + i + " exception: " + str2);
                        }
                        AJMediaDrmManager.this.mNetClientLock.lock();
                        try {
                            AJMediaDrmManager.this.mNetClientCon.signal();
                        } finally {
                            AJMediaDrmManager.this.mNetClientLock.unlock();
                        }
                    }
                });
                this.mNetClientLock.lock();
                try {
                    try {
                        this.mNetClientCon.await();
                    } catch (Throwable th) {
                        this.mNetClientLock.unlock();
                        throw th;
                    }
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.mNetClientLock.unlock();
            }
            if (zArr[0]) {
                iArr[0] = DRM_PROVISION_FAILED_REQUEST;
                return false;
            }
            byte[] bArr2 = bArr[0];
            if (bArr2 == null) {
                iArr[0] = DRM_PROVISION_FAILED_BAD_RESPONSE;
                return false;
            }
            try {
                mediaDrm.provideProvisionResponse(bArr2);
                return true;
            } catch (DeniedByServerException e3) {
                iArr[0] = DRM_PROVISION_FAILED_DENIED_BY_SERVER;
                Log.e(this.TAG, "provideProvisionResponse failed! exception:" + e3.toString());
                return false;
            }
        } catch (UnsupportedSchemeException e4) {
            iArr[0] = DRM_PROVISION_FAILED_UNSUPPORTED_SCHEME;
            Log.e(this.TAG, "make MediaDrm failed! exception:" + e4.toString());
            return false;
        }
    }

    public AJMediaDrm getAjMediaDrm() {
        return this.mAJMediaDrm;
    }

    public long getLicenseDurationRemainingSec() {
        HashMap<String, String> mapQueryKeyStatus = this.mAJMediaDrm.getMediaDrm().queryKeyStatus(this.mAJMediaDrm.getSession());
        if (mapQueryKeyStatus == null) {
            return Long.MAX_VALUE;
        }
        Pair pair = new Pair(Long.valueOf(getDurationRemainingSec(mapQueryKeyStatus, "LicenseDurationRemaining")), Long.valueOf(getDurationRemainingSec(mapQueryKeyStatus, "PlaybackDurationRemaining")));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    public void setAJMediaDrm(AJMediaDrm aJMediaDrm) {
        this.mAJMediaDrm = aJMediaDrm;
    }

    public void setUseNetClientEnable(Boolean bool) {
        this.mEnableUseNetClient = bool.booleanValue();
    }
}
