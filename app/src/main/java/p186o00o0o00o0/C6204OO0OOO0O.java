package p186o00o0o00o0;

import android.accounts.Account;
import android.content.Context;

/* renamed from: o00o0Ʃo00o0శƩ.OO0OȼOO0Oڞȼ */
/* loaded from: classes3.dex */
public class C6204OO0OOO0O {

    /* renamed from: oOoOŞoOoO๓Ş */
    public C6197O0ooOO0ooO f16491oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public volatile C6319oooOOoooOO f16492oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public Account f16493oOooooOooo;

    /* renamed from: oOooOęoOooOၑę */
    public C6319oooOOoooOO m16461oOooOoOooO(C6210OOo0OOo0 c6210OOo0OOo0, Context context, C6322oooooooo c6322oooooooo) {
        if (this.f16492oOooOoOooO == null) {
            synchronized (C6204OO0OOO0O.class) {
                try {
                    if (this.f16492oOooOoOooO == null) {
                        if (context == null) {
                            throw new IllegalArgumentException("context == null");
                        }
                        if (this.f16491oOoOoOoO == null) {
                            this.f16491oOoOoOoO = new C6197O0ooOO0ooO(c6210OOo0OOo0, context);
                        }
                        if (this.f16492oOooOoOooO == null) {
                            this.f16492oOooOoOooO = new C6319oooOOoooOO(c6210OOo0OOo0, context, c6322oooooooo, this.f16491oOoOoOoO);
                            if (this.f16493oOooooOooo != null) {
                                this.f16492oOooOoOooO.m16688oOoOoOoO(this.f16493oOooooOooo);
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return this.f16492oOooOoOooO;
    }
}
