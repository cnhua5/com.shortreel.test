package sg.bigo.ads.a.a;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import sg.bigo.ads.a.a.b;

/* loaded from: classes8.dex */
public final class a implements d {
    public CustomTabsClient a;
    public CustomTabsServiceConnection b;
    public InterfaceC0744a c;
    public CustomTabsCallback d;
    private CustomTabsSession e;

    /* renamed from: sg.bigo.ads.a.a.a$1 */
    public class AnonymousClass1 extends CustomTabsCallback {
        public AnonymousClass1() {
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void extraCallback(String str, Bundle bundle) {
            super.extraCallback(str, bundle);
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onMessageChannelReady(Bundle bundle) {
            super.onMessageChannelReady(bundle);
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onNavigationEvent(int i, @Nullable Bundle bundle) {
            super.onNavigationEvent(i, bundle);
            CustomTabsCallback customTabsCallback = a.this.d;
            if (customTabsCallback != null) {
                customTabsCallback.onNavigationEvent(i, bundle);
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onPostMessage(String str, Bundle bundle) {
            super.onPostMessage(str, bundle);
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            super.onRelationshipValidationResult(i, uri, z, bundle);
        }
    }

    /* renamed from: sg.bigo.ads.a.a.a$a */
    public interface InterfaceC0744a {
        void c();

        void d();
    }

    public interface b {
        void a(Context context, b.a aVar);

        void a(b.a aVar);
    }

    public final CustomTabsSession a() {
        CustomTabsSession customTabsSessionNewSession;
        CustomTabsClient customTabsClient = this.a;
        if (customTabsClient != null) {
            customTabsSessionNewSession = this.e == null ? customTabsClient.newSession(new CustomTabsCallback() { // from class: sg.bigo.ads.a.a.a.1
                public AnonymousClass1() {
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void extraCallback(String str, Bundle bundle) {
                    super.extraCallback(str, bundle);
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onMessageChannelReady(Bundle bundle) {
                    super.onMessageChannelReady(bundle);
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onNavigationEvent(int i, @Nullable Bundle bundle) {
                    super.onNavigationEvent(i, bundle);
                    CustomTabsCallback customTabsCallback = a.this.d;
                    if (customTabsCallback != null) {
                        customTabsCallback.onNavigationEvent(i, bundle);
                    }
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onPostMessage(String str, Bundle bundle) {
                    super.onPostMessage(str, bundle);
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
                    super.onRelationshipValidationResult(i, uri, z, bundle);
                }
            }) : null;
            return this.e;
        }
        this.e = customTabsSessionNewSession;
        return this.e;
    }

    @Override // sg.bigo.ads.a.a.d
    public final void b() {
        this.a = null;
        this.e = null;
        InterfaceC0744a interfaceC0744a = this.c;
        if (interfaceC0744a != null) {
            interfaceC0744a.d();
        }
    }

    @Override // sg.bigo.ads.a.a.d
    public final void a(CustomTabsClient customTabsClient) {
        this.a = customTabsClient;
        customTabsClient.warmup(0L);
        InterfaceC0744a interfaceC0744a = this.c;
        if (interfaceC0744a != null) {
            interfaceC0744a.c();
        }
    }
}
