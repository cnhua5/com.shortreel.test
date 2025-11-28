package com.ss.texturerender.vsync;

import android.os.Handler;
import android.os.Looper;
import com.ss.texturerender.TextureRenderLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class LocalVsyncHelper implements IVsyncHelper {
    private final String TAG;
    private ArrayList<IVsyncCallback> mCallbackList;
    private boolean mEnable;
    private Handler mMainHandler;
    private long mPostDelayedMS;
    Runnable mRunnable = new Runnable() { // from class: com.ss.texturerender.vsync.LocalVsyncHelper.1
        @Override // java.lang.Runnable
        public void run() {
            if (LocalVsyncHelper.this.mCallbackList == null || LocalVsyncHelper.this.mCallbackList.size() <= 0 || !LocalVsyncHelper.this.mEnable) {
                return;
            }
            Iterator it = LocalVsyncHelper.this.mCallbackList.iterator();
            while (it.hasNext()) {
                ((IVsyncCallback) it.next()).notifyVsync();
            }
            LocalVsyncHelper.this.mMainHandler.postDelayed(this, LocalVsyncHelper.this.mPostDelayedMS);
        }
    };
    private int mTexType;

    public LocalVsyncHelper(int i, float f) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mPostDelayedMS = (long) (1000.0f / f);
        this.mTexType = i;
        this.mCallbackList = new ArrayList<>();
        TextureRenderLog.d(i, logTag, "new LocalVsyncHelper,fps:" + f);
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void addObserver(IVsyncCallback iVsyncCallback) {
        ArrayList<IVsyncCallback> arrayList = this.mCallbackList;
        if (arrayList == null || arrayList.contains(iVsyncCallback)) {
            return;
        }
        this.mCallbackList.add(iVsyncCallback);
        if (this.mCallbackList.size() == 1) {
            this.mMainHandler.post(this.mRunnable);
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public boolean isWorking() {
        return this.mCallbackList.size() > 0 && this.mEnable;
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void removeObserver(IVsyncCallback iVsyncCallback) {
        ArrayList<IVsyncCallback> arrayList = this.mCallbackList;
        if (arrayList != null) {
            arrayList.remove(iVsyncCallback);
        }
        if (this.mCallbackList.size() == 0) {
            this.mMainHandler.removeCallbacks(this.mRunnable);
        }
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    @Override // com.ss.texturerender.vsync.IVsyncHelper
    public void update() {
    }
}
