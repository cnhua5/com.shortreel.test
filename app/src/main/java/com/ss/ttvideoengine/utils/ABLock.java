package com.ss.ttvideoengine.utils;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes7.dex */
public abstract class ABLock {
    public static int LOCK_IMPL_NORMAL = 0;
    public static int LOCK_IMPL_READ_WRITE = 2;
    public static int LOCK_IMPL_VOID = 1;
    private static final String TAG = "ABLock";
    public static int TYPE_READ = 1;
    public static int TYPE_VOID = 0;
    public static int TYPE_WRITE = 2;
    private final int mImplType;

    public static class NormalLock extends ABLock {
        private ReentrantLock mLock;

        public NormalLock(int i) {
            super(i);
            this.mLock = new ReentrantLock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void lock(int i) {
            this.mLock.lock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i) {
            return this.mLock.tryLock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void unlock(int i) {
            this.mLock.unlock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i, long j, TimeUnit timeUnit) throws InterruptedException {
            return this.mLock.tryLock(j, timeUnit);
        }
    }

    public static class VoidLock extends ABLock {
        public VoidLock(int i) {
            super(i);
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void lock(int i) {
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i) {
            return true;
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void unlock(int i) {
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i, long j, TimeUnit timeUnit) throws InterruptedException {
            return true;
        }
    }

    public ABLock(int i) {
        this.mImplType = i;
    }

    public static ABLock create(int i) {
        TTVideoEngineLog.i(TAG, "create ABLock type: " + i);
        int i2 = LOCK_IMPL_NORMAL;
        return i == i2 ? new NormalLock(i) : i == LOCK_IMPL_VOID ? new VoidLock(i) : i == LOCK_IMPL_READ_WRITE ? new OptimizedLock(i) : new NormalLock(i2);
    }

    public int getType() {
        return this.mImplType;
    }

    public void lock() {
        lock(TYPE_VOID);
    }

    public abstract void lock(int i);

    public abstract boolean tryLock(int i);

    public abstract boolean tryLock(int i, long j, TimeUnit timeUnit) throws InterruptedException;

    public void unlock() {
        unlock(TYPE_VOID);
    }

    public abstract void unlock(int i);

    public static class OptimizedLock extends ABLock {
        private final ReentrantReadWriteLock.ReadLock mReadLock;
        private final ReentrantReadWriteLock.WriteLock mWriteLock;

        public OptimizedLock(int i) {
            super(i);
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.mReadLock = reentrantReadWriteLock.readLock();
            this.mWriteLock = reentrantReadWriteLock.writeLock();
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void lock(int i) {
            if (i == ABLock.TYPE_READ) {
                this.mReadLock.lock();
            } else if (i == ABLock.TYPE_WRITE) {
                this.mWriteLock.lock();
            }
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i) {
            if (i == ABLock.TYPE_READ) {
                return this.mReadLock.tryLock();
            }
            if (i == ABLock.TYPE_WRITE) {
                return this.mWriteLock.tryLock();
            }
            return true;
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public void unlock(int i) {
            if (i == ABLock.TYPE_READ) {
                this.mReadLock.unlock();
            } else if (i == ABLock.TYPE_WRITE) {
                this.mWriteLock.unlock();
            }
        }

        @Override // com.ss.ttvideoengine.utils.ABLock
        public boolean tryLock(int i, long j, TimeUnit timeUnit) throws InterruptedException {
            if (i == ABLock.TYPE_READ) {
                return this.mReadLock.tryLock(j, timeUnit);
            }
            if (i == ABLock.TYPE_WRITE) {
                return this.mWriteLock.tryLock(j, timeUnit);
            }
            return true;
        }
    }
}
