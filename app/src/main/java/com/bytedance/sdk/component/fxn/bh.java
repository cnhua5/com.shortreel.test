package com.bytedance.sdk.component.fxn;

import com.bytedance.sdk.component.fxn.gff;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;

/* loaded from: classes3.dex */
class bh {
    private final sg fxn;

    /* renamed from: sg */
    private final dgx f20001sg;
    private final com.bytedance.sdk.component.fxn.fxn tw;
    private final Map<String, kg> kg = new HashMap();
    private final rmu<String, je> gff = new rmu<>();
    private final Map<String, gff.kg> hm = new HashMap();
    private final List<zu> rb = new ArrayList();
    private final Set<gff> bh = new HashSet();

    public static final class fxn {
        boolean fxn;
        String kg;

        public /* synthetic */ fxn(boolean z, String str, AnonymousClass1 anonymousClass1) {
            this(z, str);
        }

        private fxn(boolean z, String str) {
            this.fxn = z;
            this.kg = str;
        }
    }

    public bh(jq jqVar, com.bytedance.sdk.component.fxn.fxn fxnVar) {
        this.tw = fxnVar;
        this.fxn = jqVar.hm;
        this.f20001sg = jqVar.tw;
    }

    public fxn fxn(zu zuVar, rb rbVar) throws Exception {
        kg kgVar = this.kg.get(zuVar.hm);
        if (kgVar != null) {
            try {
                if (kgVar instanceof hm) {
                    zuVar.toString();
                    return fxn(zuVar, (hm) kgVar, rbVar);
                }
            } catch (IllegalStateException unused) {
                zuVar.toString();
                this.rb.add(zuVar);
                return new fxn(false, ud.fxn());
            }
        }
        je jeVarFxn = this.gff.fxn(zuVar.hm);
        if (jeVarFxn != null) {
            zuVar.toString();
            return fxn(zuVar, jeVarFxn, rbVar);
        }
        gff.kg kgVar2 = this.hm.get(zuVar.hm);
        if (kgVar2 == null) {
            zuVar.toString();
            return null;
        }
        gff gffVarFxn = kgVar2.fxn();
        gffVarFxn.fxn(zuVar.hm);
        zuVar.toString();
        return fxn(zuVar, gffVarFxn, rbVar);
    }

    /* renamed from: com.bytedance.sdk.component.fxn.bh$1 */
    public class AnonymousClass1 implements gff.fxn {
        final /* synthetic */ gff fxn;
        final /* synthetic */ zu kg;

        public AnonymousClass1(gff gffVar, zu zuVar) {
            gffVar = gffVar;
            zuVar = zuVar;
        }

        @Override // com.bytedance.sdk.component.fxn.gff.fxn
        public void fxn(Object obj) {
            if (bh.this.tw == null) {
                return;
            }
            bh.this.tw.kg(ud.fxn(bh.this.fxn.fxn((sg) obj), gffVar.kg()), zuVar);
            bh.this.bh.remove(gffVar);
        }

        @Override // com.bytedance.sdk.component.fxn.gff.fxn
        public void fxn(Throwable th) {
            if (bh.this.tw == null) {
                return;
            }
            bh.this.tw.kg(ud.fxn(th), zuVar);
            bh.this.bh.remove(gffVar);
        }
    }

    public void fxn(String str, hm<?, ?> hmVar) {
        hmVar.fxn(str);
        this.kg.put(str, hmVar);
    }

    public void fxn(Set<String> set, je<?, ?> jeVar) {
        jeVar.fxn(set);
        this.gff.fxn(set, jeVar);
        Objects.toString(set);
    }

    public void fxn(String str, gff.kg kgVar) {
        this.hm.put(str, kgVar);
    }

    public void fxn() {
        Iterator<gff> it = this.bh.iterator();
        while (it.hasNext()) {
            it.next().rb();
        }
        this.bh.clear();
        this.kg.clear();
        this.hm.clear();
        this.gff.fxn();
    }

    private fxn fxn(zu zuVar, hm hmVar, rb rbVar) throws Exception {
        return new fxn(true, ud.fxn(this.fxn.fxn((sg) hmVar.fxn(zuVar.hm, fxn(zuVar.rb, (kg) hmVar), rbVar)), hmVar.kg()));
    }

    private fxn fxn(zu zuVar, gff gffVar, rb rbVar) throws Exception {
        this.bh.add(gffVar);
        gffVar.fxn(fxn(zuVar.rb, gffVar), rbVar, new gff.fxn() { // from class: com.bytedance.sdk.component.fxn.bh.1
            final /* synthetic */ gff fxn;
            final /* synthetic */ zu kg;

            public AnonymousClass1(gff gffVar2, zu zuVar2) {
                gffVar = gffVar2;
                zuVar = zuVar2;
            }

            @Override // com.bytedance.sdk.component.fxn.gff.fxn
            public void fxn(Object obj) {
                if (bh.this.tw == null) {
                    return;
                }
                bh.this.tw.kg(ud.fxn(bh.this.fxn.fxn((sg) obj), gffVar.kg()), zuVar);
                bh.this.bh.remove(gffVar);
            }

            @Override // com.bytedance.sdk.component.fxn.gff.fxn
            public void fxn(Throwable th) {
                if (bh.this.tw == null) {
                    return;
                }
                bh.this.tw.kg(ud.fxn(th), zuVar);
                bh.this.bh.remove(gffVar);
            }
        });
        return new fxn(false, ud.fxn());
    }

    private Object fxn(String str, kg kgVar) throws JSONException {
        return this.fxn.fxn(str, fxn(kgVar)[0]);
    }

    private static Type[] fxn(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
