package com.thinkup.core.api;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.mn.o0.m;
import com.thinkup.expressad.foundation.on.o;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class TUBaseAdAdapter extends TUBaseAdInternalAdapter {
    private void cleanLoadListener() {
        this.mBiddingListener = null;
        this.mLoadListener = null;
    }

    public String getAdCustomExt() {
        m mVar = this.serverExtraInfo;
        return mVar != null ? mVar.o0() : "";
    }

    public Map<String, Object> getAdExtraInfoMap() {
        return null;
    }

    public BaseAd getBaseAdObject(Context context) {
        return null;
    }

    public MediationBidManager getBidManager() {
        return null;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        if (tUBidRequestInfoListener != null) {
            tUBidRequestInfoListener.onFailed(TUBidRequestInfo.NO_SUPPORT_BIDDING_TYPE);
        }
    }

    public final int getDismissType() {
        return this.mDismissType;
    }

    public String getILRD() {
        return null;
    }

    public TUInitMediation getMediationInitManager() {
        return null;
    }

    public Map<String, Object> getNetworkInfoMap() {
        return null;
    }

    public final String getUserCustomData() {
        return this.mUserData;
    }

    public final String getUserId() {
        return this.mUserId;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        return false;
    }

    public void internalFormatShow(Activity activity, ViewGroup viewGroup, TUCommonImpressionListener tUCommonImpressionListener) {
    }

    public final void notifyATLoadFail(String str, String str2) {
        String str3;
        if (this.mBiddingListener != null) {
            if (TextUtils.isEmpty(str)) {
                str3 = str2;
            } else {
                str3 = str + o.moon + str2;
            }
            this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.fail(str3), null);
        }
        TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
        if (tUCustomLoadListener != null) {
            tUCustomLoadListener.onAdLoadError(str, str2);
        }
    }

    @Override // com.thinkup.core.common.n.m.o
    public void onCreate(Activity activity) {
    }

    @Override // com.thinkup.core.common.n.m.o
    public void onDestroy(Activity activity) {
    }

    @Override // com.thinkup.core.common.n.m.o
    public void onPause(Activity activity) {
    }

    @Override // com.thinkup.core.common.n.m.o
    public void onResume(Activity activity) {
    }

    @Override // com.thinkup.core.common.n.m.o
    public void onStart(Activity activity) {
    }

    @Override // com.thinkup.core.common.n.m.o
    public void onStop(Activity activity) {
    }

    public void releaseLoadResource() {
        cleanLoadListener();
    }

    public final void setFetchAdTimeout(int i) {
        this.mFetchAdTimeout = i;
    }

    public final void setRequestNum(int i) {
        if (i > 0) {
            this.mRequestNum = i;
        }
    }

    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return false;
    }

    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, TUBiddingListener tUBiddingListener) {
        return false;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean supportImpressionCallback() {
        return true;
    }

    public final void notifyATLoadFail(String str, String str2, TUBiddingNotice tUBiddingNotice, TUAdConst.CURRENCY currency) {
        String str3;
        if (this.mBiddingListener != null) {
            if (TextUtils.isEmpty(str)) {
                str3 = str2;
            } else {
                str3 = str + o.moon + str2;
            }
            this.mBiddingListener.onC2SBiddingResultWithCache(TUBiddingResult.fail(str3, tUBiddingNotice, currency), null);
        }
        TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
        if (tUCustomLoadListener != null) {
            tUCustomLoadListener.onAdLoadError(str, str2);
        }
    }
}
