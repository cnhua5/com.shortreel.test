package com.bykv.vk.openvk.preload.geckox.h;

import android.util.Pair;
import com.bykv.vk.openvk.preload.a.j;
import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.h;
import com.bykv.vk.openvk.preload.b.l;
import com.bykv.vk.openvk.preload.geckox.d.c;
import com.bykv.vk.openvk.preload.geckox.d.e;
import com.bykv.vk.openvk.preload.geckox.d.f;
import com.bykv.vk.openvk.preload.geckox.d.g;
import com.bykv.vk.openvk.preload.geckox.d.i;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.thinkup.expressad.om.o.m;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$3 */
    public static class AnonymousClass3 extends com.bykv.vk.openvk.preload.b.b.a {
        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar, d dVar, Throwable th) {
            super.a(bVar, dVar, th);
            bVar.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar, d dVar) {
            super.b(bVar, dVar);
            bVar.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
        }
    }

    public static b<Object> a(com.bykv.vk.openvk.preload.geckox.e.a aVar, File file, com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.falconx.a.a aVar2, Map<String, Map<String, Object>> map, Map<String, List<CheckRequestBodyModel.TargetChannel>> map2, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(h.a.a().a(e.class).a(file, bVar.d()).a(aVar2.a(e.class)).b());
        arrayList.add(h.a.a().a(c.class).a(bVar, map, map2, aVar, str).a(new com.bykv.vk.openvk.preload.b.b.b(new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.6
            public AnonymousClass6() {
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar) {
                super.a(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar) {
                super.b(bVar2, dVar);
                List<UpdatePackage> list = (List) bVar2.b(c.class);
                bVar2.a(c.class);
                HashMap map3 = new HashMap();
                for (UpdatePackage updatePackage : list) {
                    String accessKey = updatePackage.getAccessKey();
                    List arrayList2 = (List) map3.get(accessKey);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(updatePackage);
                    map3.put(accessKey, arrayList2);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
                super.a(bVar2, dVar, th);
                bVar2.a(c.class);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
                super.b(bVar2, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        }, aVar2.a(c.class))).b());
        arrayList.add(h.a.a().a(f.class).a(com.bykv.vk.openvk.preload.geckox.b.g()).a(new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.1
            private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

            public AnonymousClass1(com.bykv.vk.openvk.preload.geckox.b bVar2) {
                bVar = bVar2;
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
                super.a(bVar2, dVar, th);
                if (aVar != null) {
                    ((UpdatePackage) bVar2.b(f.class)).getChannel();
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
                super.b(bVar2, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void c(b<T> bVar2, d dVar) {
                super.c(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onPipelineEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar) {
                super.b(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar) {
                super.a(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }
        }).b());
        l.b bVar2 = new l.b();
        l.a aVarA = bVar2.a("branch_zip");
        l.b bVar3 = new l.b();
        l.a aVarA2 = bVar3.a("patch");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.h.class).b());
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.b.c.class).a(bVar2, file).a(new com.bykv.vk.openvk.preload.b.b.b(b(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.b.c.class))).b());
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.b.b.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.b.b.class))).b());
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.b.d.class).a(bVar2).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.b.d.class))).b());
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.b.a.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.b.a.class))).b());
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.b.f.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.b.f.class))).b());
        arrayList2.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.b.e.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar))).b());
        aVarA2.a(arrayList2);
        l.a aVarA3 = bVar3.a(m.o0n0);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(h.a.a().a(g.class).b());
        arrayList3.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.a.b.class).a(bVar2, file).a(new com.bykv.vk.openvk.preload.b.b.b(b(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.a.b.class))).b());
        arrayList3.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.a.a.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.a.a.class))).b());
        arrayList3.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.a.d.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.a.d.class))).b());
        arrayList3.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.b.a.c.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar))).b());
        aVarA3.a(arrayList3);
        aVarA.a(bVar3.a(com.bykv.vk.openvk.preload.geckox.d.b.class)).a(h.a.a().a(com.bykv.vk.openvk.preload.b.f.class).a(a(bVar2)).b());
        l.a aVarA4 = bVar2.a("branch_single_file");
        l.b bVar4 = new l.b();
        l.a aVarA5 = bVar4.a("patch");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.h.class).b());
        arrayList4.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.b.c.class).a(bVar2, file).a(new com.bykv.vk.openvk.preload.b.b.b(b(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.b.c.class))).b());
        arrayList4.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.b.b.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.b.b.class))).b());
        arrayList4.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.b.d.class).a(bVar2).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.b.d.class))).b());
        arrayList4.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.b.a.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.b.a.class))).b());
        arrayList4.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.b.e.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.b.e.class))).b());
        aVarA5.a(arrayList4);
        l.a aVarA6 = bVar4.a(m.o0n0);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(h.a.a().a(g.class).b());
        arrayList5.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.a.b.class).a(bVar2, file).a(new com.bykv.vk.openvk.preload.b.b.b(b(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.a.b.class))).b());
        arrayList5.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.a.a.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar, bVar2), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.a.a.class))).b());
        arrayList5.add(h.a.a().a(com.bykv.vk.openvk.preload.geckox.d.a.a.c.class).a(new com.bykv.vk.openvk.preload.b.b.b(a(aVar), aVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.a.c.class))).b());
        aVarA6.a(arrayList5);
        aVarA4.a(bVar4.a(com.bykv.vk.openvk.preload.geckox.d.b.class)).a(h.a.a().a(com.bykv.vk.openvk.preload.b.f.class).a(a(bVar2)).b());
        l.a aVarA7 = bVar2.a("branch_myarchive_file");
        l.b bVar5 = new l.b();
        l.a aVarA8 = bVar5.a("patch");
        List<h> list = Collections.EMPTY_LIST;
        aVarA8.a(list);
        bVar5.a(m.o0n0).a(list);
        aVarA7.a(bVar5.a(com.bykv.vk.openvk.preload.geckox.d.b.class)).a(h.a.a().a(com.bykv.vk.openvk.preload.b.f.class).a(a(bVar2)).b());
        arrayList.add(bVar2.a(com.bykv.vk.openvk.preload.geckox.d.a.class));
        arrayList.add(h.a.a().a(i.class).a(new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.2
            private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

            public AnonymousClass2(com.bykv.vk.openvk.preload.geckox.b bVar22) {
                bVar = bVar22;
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar6, d dVar, Throwable th) {
                super.a(bVar6, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar6, d dVar, Throwable th) {
                super.b(bVar6, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void c(b<T> bVar6, d dVar) {
                super.c(bVar6, dVar);
                Pair pair = (Pair) bVar6.a(i.class);
                if (aVar != null) {
                    Object obj = pair.first;
                    ((Long) pair.second).getClass();
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar6, d dVar) {
                super.a(bVar6, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar6, d dVar) {
                super.b(bVar6, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }
        }).b());
        return com.bykv.vk.openvk.preload.b.c.a(arrayList, null);
    }

    private static com.bykv.vk.openvk.preload.b.b.a b(com.bykv.vk.openvk.preload.geckox.e.a aVar, com.bykv.vk.openvk.preload.geckox.b bVar) {
        return new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.5
            private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

            public AnonymousClass5(com.bykv.vk.openvk.preload.geckox.b bVar2) {
                bVar = bVar2;
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar) {
                super.a(bVar2, dVar);
                if (aVar != null) {
                    bVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar) {
                super.b(bVar2, dVar);
                if (aVar != null) {
                    bVar2.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
                super.a(bVar2, dVar, th);
                if (aVar != null) {
                    bVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
                super.b(bVar2, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$1 */
    public static class AnonymousClass1 extends com.bykv.vk.openvk.preload.b.b.a {
        private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

        public AnonymousClass1(com.bykv.vk.openvk.preload.geckox.b bVar22) {
            bVar = bVar22;
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
            super.a(bVar2, dVar, th);
            if (aVar != null) {
                ((UpdatePackage) bVar2.b(f.class)).getChannel();
            }
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
            super.b(bVar2, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void c(b<T> bVar2, d dVar) {
            super.c(bVar2, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onPipelineEnd", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar2, d dVar) {
            super.b(bVar2, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar2, d dVar) {
            super.a(bVar2, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$2 */
    public static class AnonymousClass2 extends com.bykv.vk.openvk.preload.b.b.a {
        private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

        public AnonymousClass2(com.bykv.vk.openvk.preload.geckox.b bVar22) {
            bVar = bVar22;
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar6, d dVar, Throwable th) {
            super.a(bVar6, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar6, d dVar, Throwable th) {
            super.b(bVar6, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void c(b<T> bVar6, d dVar) {
            super.c(bVar6, dVar);
            Pair pair = (Pair) bVar6.a(i.class);
            if (aVar != null) {
                Object obj = pair.first;
                ((Long) pair.second).getClass();
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar6, d dVar) {
            super.a(bVar6, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar6, d dVar) {
            super.b(bVar6, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$4 */
    public static class AnonymousClass4 extends com.bykv.vk.openvk.preload.b.b.a {
        private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

        public AnonymousClass4(com.bykv.vk.openvk.preload.geckox.b bVar) {
            bVar = bVar;
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar, d dVar, Throwable th) {
            super.a(bVar, dVar, th);
            if (aVar != null) {
                bVar.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar, d dVar) {
            super.b(bVar, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar, d dVar, Throwable th) {
            super.b(bVar, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar, d dVar) {
            super.a(bVar, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$6 */
    public static class AnonymousClass6 extends com.bykv.vk.openvk.preload.b.b.a {
        public AnonymousClass6() {
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar2, d dVar) {
            super.a(bVar2, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar2, d dVar) {
            super.b(bVar2, dVar);
            List<UpdatePackage> list = (List) bVar2.b(c.class);
            bVar2.a(c.class);
            HashMap map3 = new HashMap();
            for (UpdatePackage updatePackage : list) {
                String accessKey = updatePackage.getAccessKey();
                List arrayList2 = (List) map3.get(accessKey);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(updatePackage);
                map3.put(accessKey, arrayList2);
            }
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
            super.a(bVar2, dVar, th);
            bVar2.a(c.class);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
            super.b(bVar2, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$7 */
    public static class AnonymousClass7 extends com.bykv.vk.openvk.preload.b.b.a {
        public AnonymousClass7() {
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar, d dVar, Throwable th) {
            super.a(bVar, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar, d dVar, Throwable th) {
            super.b(bVar, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar, d dVar) {
            super.a(bVar, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar, d dVar) {
            super.b(bVar, dVar);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.h.a$5 */
    public static class AnonymousClass5 extends com.bykv.vk.openvk.preload.b.b.a {
        private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

        public AnonymousClass5(com.bykv.vk.openvk.preload.geckox.b bVar2) {
            bVar = bVar2;
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar2, d dVar) {
            super.a(bVar2, dVar);
            if (aVar != null) {
                bVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar2, d dVar) {
            super.b(bVar2, dVar);
            if (aVar != null) {
                bVar2.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
            super.a(bVar2, dVar, th);
            if (aVar != null) {
                bVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
            } catch (Throwable unused) {
            }
        }

        @Override // com.bykv.vk.openvk.preload.b.b.a
        public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
            super.b(bVar2, dVar, th);
            try {
                bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
            } catch (Throwable unused) {
            }
        }
    }

    private static com.bykv.vk.openvk.preload.b.b.a a(com.bykv.vk.openvk.preload.geckox.e.a aVar) {
        if (aVar == null) {
            return null;
        }
        return new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.3
            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                bVar.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                bVar.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
        };
    }

    private static com.bykv.vk.openvk.preload.b.b.a a(com.bykv.vk.openvk.preload.geckox.e.a aVar, com.bykv.vk.openvk.preload.geckox.b bVar) {
        return new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.4
            private /* synthetic */ com.bykv.vk.openvk.preload.geckox.b b;

            public AnonymousClass4(com.bykv.vk.openvk.preload.geckox.b bVar2) {
                bVar = bVar2;
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
                super.a(bVar2, dVar, th);
                if (aVar != null) {
                    bVar2.a(com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar) {
                super.b(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
                super.b(bVar2, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar) {
                super.a(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }
        };
    }

    private static com.bykv.vk.openvk.preload.b.b.a a(com.bykv.vk.openvk.preload.geckox.b bVar) {
        return new com.bykv.vk.openvk.preload.b.b.a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.7
            public AnonymousClass7() {
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar, Throwable th) {
                super.a(bVar2, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar, Throwable th) {
                super.b(bVar2, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void a(b<T> bVar2, d dVar) {
                super.a(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.vk.openvk.preload.b.b.a
            public final <T> void b(b<T> bVar2, d dVar) {
                super.b(bVar2, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static com.bykv.vk.openvk.preload.a.i a(com.bykv.vk.openvk.preload.a.d.a aVar) throws com.bykv.vk.openvk.preload.a.m {
        boolean z;
        try {
            try {
                aVar.f();
                z = false;
                try {
                    return com.bykv.vk.openvk.preload.a.b.a.m.A.a(aVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return k.a;
                    }
                    throw new p(e);
                }
            } catch (com.bykv.vk.openvk.preload.a.d.d e2) {
                throw new p(e2);
            } catch (IOException e3) {
                throw new j(e3);
            } catch (NumberFormatException e4) {
                throw new p(e4);
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
    }

    public static void a(com.bykv.vk.openvk.preload.a.i iVar, com.bykv.vk.openvk.preload.a.d.c cVar) throws IOException {
        com.bykv.vk.openvk.preload.a.b.a.m.A.a(cVar, iVar);
    }
}
