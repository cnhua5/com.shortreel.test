package com.unity3d.services.ads.operation.show;

import android.app.Activity;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.services.ads.operation.OperationState;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.misc.Utilities;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class ShowOperationState extends OperationState {
    public WeakReference<Activity> activity;
    public IUnityAdsShowListener listener;
    public UnityAdsShowOptions showOptions;

    public ShowOperationState(String str, IUnityAdsShowListener iUnityAdsShowListener, Activity activity, UnityAdsShowOptions unityAdsShowOptions, Configuration configuration) {
        super(str, configuration);
        this.listener = iUnityAdsShowListener;
        this.activity = new WeakReference<>(activity);
        this.showOptions = unityAdsShowOptions;
    }

    public void onUnityAdsShowClick() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.listener != null) {
            Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.services.ads.operation.show.oOoooĚoOoooюĚ
                @Override // java.lang.Runnable
                public final void run() {
                    ShowOperationState showOperationState = this.f15213oOOoooOOoo;
                    showOperationState.listener.onUnityAdsShowClick(showOperationState.placementId);
                }
            });
        }
    }

    public void onUnityAdsShowComplete(final UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.listener != null) {
            Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.services.ads.operation.show.oOOooşoOOooವş
                @Override // java.lang.Runnable
                public final void run() {
                    ShowOperationState showOperationState = this.f15207oOOoooOOoo;
                    showOperationState.listener.onUnityAdsShowComplete(showOperationState.placementId, unityAdsShowCompletionState);
                }
            });
        }
    }

    public void onUnityAdsShowFailure(final UnityAds.UnityAdsShowError unityAdsShowError, final String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.listener != null) {
            Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.services.ads.operation.show.O000oŠO000o͗Š
                @Override // java.lang.Runnable
                public final void run() {
                    ShowOperationState showOperationState = this.f15205oOOoooOOoo;
                    showOperationState.listener.onUnityAdsShowFailure(showOperationState.placementId, unityAdsShowError, str);
                }
            });
        }
    }

    public void onUnityAdsShowStart(final String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.listener != null) {
            Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.services.ads.operation.show.oOoOŞoOoO๓Ş
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15209oOOoooOOoo.listener.onUnityAdsShowStart(str);
                }
            });
        }
    }
}
