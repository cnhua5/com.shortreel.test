package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes7.dex */
final class a extends ContentObserver {
    private float a;
    private final Context b;
    private final InterfaceC0837a c;

    /* renamed from: sg.bigo.ads.core.mraid.a$a, reason: collision with other inner class name */
    public interface InterfaceC0837a {
        void a(float f);
    }

    public a(Handler handler, Context context, InterfaceC0837a interfaceC0837a) {
        super(handler);
        this.a = -1.0f;
        this.b = context.getApplicationContext();
        this.c = interfaceC0837a;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float streamVolume = ((AudioManager) this.b.getSystemService("audio")) != null ? 100.0f * (r4.getStreamVolume(3) / r4.getStreamMaxVolume(3)) : 100.0f;
        if (streamVolume != this.a) {
            this.a = streamVolume;
            sg.bigo.ads.common.t.a.a(0, 3, "AudioVolumeContentObserver", String.format("Volume change, current value: %s", Float.valueOf(streamVolume)));
            InterfaceC0837a interfaceC0837a = this.c;
            if (interfaceC0837a != null) {
                interfaceC0837a.a(this.a);
            }
        }
    }
}
