package sg.bigo.ads.api.b;

import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.c;

/* loaded from: classes8.dex */
public abstract class e<T extends Ad, U extends sg.bigo.ads.api.core.c> extends g<T, U> {
    public int b;
    public boolean c;

    public e(sg.bigo.ads.api.b bVar) {
        super(bVar);
        this.c = false;
    }

    public abstract int h();

    public abstract int i();

    public abstract int j();
}
