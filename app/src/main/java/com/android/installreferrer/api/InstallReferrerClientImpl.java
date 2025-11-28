package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.android.installreferrer.commons.InstallReferrerCommons;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import p129OoO0OoO0.oOooOoOooO;

/* loaded from: classes3.dex */
public class InstallReferrerClientImpl extends InstallReferrerClient {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ServiceConnection f7190oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public p129OoO0OoO0.oOooOoOooO f7191oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f7192oOooOoOooO = 0;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Context f7193oOooooOooo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ClientState {
        public static final int CLOSED = 3;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int DISCONNECTED = 0;
    }

    /* renamed from: com.android.installreferrer.api.InstallReferrerClientImpl$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class ServiceConnectionC2458oOooooOooo implements ServiceConnection {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final InstallReferrerStateListener f7195oOOoooOOoo;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
            InstallReferrerClientImpl.this.f7191oOoOoOoO = oOooOoOooO.AbstractBinderC0039oOooOoOooO.m3082oOooooOooo(iBinder);
            InstallReferrerClientImpl.this.f7192oOooOoOooO = 2;
            this.f7195oOOoooOOoo.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
            InstallReferrerClientImpl.this.f7191oOoOoOoO = null;
            InstallReferrerClientImpl.this.f7192oOooOoOooO = 0;
            this.f7195oOOoooOOoo.onInstallReferrerServiceDisconnected();
        }

        public ServiceConnectionC2458oOooooOooo(InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f7195oOOoooOOoo = installReferrerStateListener;
        }
    }

    public InstallReferrerClientImpl(Context context) {
        this.f7193oOooooOooo = context.getApplicationContext();
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        this.f7192oOooOoOooO = 3;
        if (this.f7190oOOoooOOoo != null) {
            InstallReferrerCommons.logVerbose("InstallReferrerClient", "Unbinding from service.");
            this.f7193oOooooOooo.unbindService(this.f7190oOOoooOOoo);
            this.f7190oOOoooOOoo = null;
        }
        this.f7191oOoOoOoO = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() throws RemoteException {
        if (!isReady()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f7193oOooooOooo.getPackageName());
        try {
            return new ReferrerDetails(this.f7191oOoOoOoO.mo3081oOooOoOooO(bundle));
        } catch (RemoteException e) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f7192oOooOoOooO = 0;
            throw e;
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        return (this.f7192oOooOoOooO != 2 || this.f7191oOoOoOoO == null || this.f7190oOOoooOOoo == null) ? false : true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m6141oOoOoOoO() {
        return this.f7193oOooooOooo.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void startConnection(InstallReferrerStateListener installReferrerStateListener) {
        ServiceInfo serviceInfo;
        if (isReady()) {
            InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            installReferrerStateListener.onInstallReferrerSetupFinished(0);
            return;
        }
        int i = this.f7192oOooOoOooO;
        if (i == 1) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i == 3) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = this.f7193oOooooOooo.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f7192oOooOoOooO = 0;
            InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service unavailable on device.");
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !m6141oOoOoOoO()) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f7192oOooOoOooO = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        ServiceConnectionC2458oOooooOooo serviceConnectionC2458oOooooOooo = new ServiceConnectionC2458oOooooOooo(installReferrerStateListener);
        this.f7190oOOoooOOoo = serviceConnectionC2458oOooooOooo;
        try {
            if (this.f7193oOooooOooo.bindService(intent2, serviceConnectionC2458oOooooOooo, 1)) {
                InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Connection to service is blocked.");
            this.f7192oOooOoOooO = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(1);
        } catch (SecurityException unused) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "No permission to connect to service.");
            this.f7192oOooOoOooO = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(4);
        }
    }
}
