package com.ss.ttvideoengine.cache;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public class CopyCacheItem {
    public String mCustomDir;
    public String mDestPath;
    public String mFileKey;
    public boolean mForceCopyUnfinished;

    @Nullable
    public final CopyCacheListener mListener;
    public boolean mWaitIfCaching;

    public CopyCacheItem(String str, String str2, @Nullable CopyCacheListener copyCacheListener) {
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = copyCacheListener;
        this.mCustomDir = null;
        this.mWaitIfCaching = false;
        this.mForceCopyUnfinished = false;
    }

    public CopyCacheItem(String str, String str2, boolean z, @Nullable CopyCacheListener copyCacheListener) {
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = copyCacheListener;
        this.mCustomDir = null;
        this.mWaitIfCaching = z;
        this.mForceCopyUnfinished = false;
    }

    public CopyCacheItem(String str, String str2, boolean z, boolean z2, @Nullable CopyCacheListener copyCacheListener) {
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = copyCacheListener;
        this.mCustomDir = null;
        this.mWaitIfCaching = z;
        this.mForceCopyUnfinished = z2;
        if (z2) {
            this.mWaitIfCaching = false;
        }
    }
}
