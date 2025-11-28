package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class h implements s {
    private final com.bykv.vk.openvk.preload.a.b.b a;
    private final com.bykv.vk.openvk.preload.a.c b;
    private final com.bykv.vk.openvk.preload.a.b.c c;
    private final com.bykv.vk.openvk.preload.a.b.b.b d = com.bykv.vk.openvk.preload.a.b.b.b.a();

    public static abstract class b {
        final String a;
        final boolean b;
        final boolean c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public abstract void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj) throws IllegalAccessException, IOException;

        public abstract void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException;

        public abstract boolean a(Object obj) throws IllegalAccessException, IOException;
    }

    public h(com.bykv.vk.openvk.preload.a.b.b bVar, com.bykv.vk.openvk.preload.a.c cVar, com.bykv.vk.openvk.preload.a.b.c cVar2) {
        this.a = bVar;
        this.b = cVar;
        this.c = cVar2;
    }

    private boolean a(Field field, boolean z) {
        com.bykv.vk.openvk.preload.a.b.c cVar = this.c;
        return (cVar.a(field.getType(), z) || cVar.a(field, z)) ? false : true;
    }

    private List<String> a(Field field) {
        com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (bVar == null) {
            return Collections.singletonList(this.b.a(field));
        }
        String strA = bVar.a();
        String[] strArrB = bVar.b();
        if (strArrB.length == 0) {
            return Collections.singletonList(strA);
        }
        ArrayList arrayList = new ArrayList(strArrB.length + 1);
        arrayList.add(strA);
        for (String str : strArrB) {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.h$1 */
    public class AnonymousClass1 extends b {
        private /* synthetic */ Field d;
        private /* synthetic */ boolean e;
        private /* synthetic */ r f;
        private /* synthetic */ com.bykv.vk.openvk.preload.a.d g;
        private /* synthetic */ com.bykv.vk.openvk.preload.a.c.a h;
        private /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, boolean z2, Field field, boolean z3, r rVar, com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a aVar, boolean z4) {
            super(str, z, z2);
            field = field;
            z = z3;
            rVar = rVar;
            dVar = dVar;
            aVar = aVar;
            z = z4;
        }

        @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            (z ? rVar : new l(dVar, rVar, aVar.b())).a(cVar, field.get(obj));
        }

        @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
        public final void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            Object objA = rVar.a(aVar);
            if (objA == null && z) {
                return;
            }
            field.set(obj, objA);
        }

        @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
        public final boolean a(Object obj) throws IllegalAccessException, IOException {
            return this.b && field.get(obj) != obj;
        }
    }

    public static final class a<T> extends r<T> {
        private final com.bykv.vk.openvk.preload.a.b.h<T> a;
        private final Map<String, b> b;

        public a(com.bykv.vk.openvk.preload.a.b.h<T> hVar, Map<String, b> map) {
            this.a = hVar;
            this.b = map;
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            T tA = this.a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.b.get(aVar.g());
                    if (bVar == null || !bVar.c) {
                        aVar.n();
                    } else {
                        bVar.a(aVar, tA);
                    }
                }
                aVar.d();
                return tA;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new p(e2);
            }
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.h();
                return;
            }
            cVar.f();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.a(t)) {
                        cVar.a(bVar.a);
                        bVar.a(cVar, t);
                    }
                }
                cVar.g();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.s
    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Class<? super T> clsA = aVar.a();
        if (Object.class.isAssignableFrom(clsA)) {
            return new a(this.a.a(aVar), a(dVar, aVar, clsA));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    private Map<String, b> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<?> aVar, Class<?> cls) {
        com.bykv.vk.openvk.preload.a.c.a<?> aVar2;
        Field[] fieldArr;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        com.bykv.vk.openvk.preload.a.d dVar2 = dVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type typeB = aVar.b();
            com.bykv.vk.openvk.preload.a.c.a<?> aVarA = aVar;
            Class<?> clsA = cls;
            while (clsA != Object.class) {
                Field[] declaredFields = clsA.getDeclaredFields();
                int length = declaredFields.length;
                boolean z3 = false;
                int i4 = 0;
                while (i4 < length) {
                    Field field = declaredFields[i4];
                    boolean zA = a(field, true);
                    boolean z4 = true;
                    boolean zA2 = a(field, z3);
                    if (zA || zA2) {
                        this.d.a(field);
                        Type typeA = com.bykv.vk.openvk.preload.a.b.a.a(aVarA.b(), clsA, field.getGenericType());
                        List<String> listA = a(field);
                        int size = listA.size();
                        aVar2 = aVarA;
                        fieldArr = declaredFields;
                        b bVar = null;
                        for (?? r13 = z3; r13 < size; r13++) {
                            String str = listA.get(r13);
                            if (r13 != 0) {
                                zA = z3;
                            }
                            List<String> list = listA;
                            com.bykv.vk.openvk.preload.a.c.a<?> aVarA2 = com.bykv.vk.openvk.preload.a.c.a.a(typeA);
                            Class<? super Object> clsA2 = aVarA2.a();
                            if (clsA2 == null || !clsA2.isPrimitive()) {
                                i3 = size;
                                z2 = z3;
                            } else {
                                i3 = size;
                                z2 = z4;
                            }
                            com.bykv.vk.openvk.preload.a.a.a aVar3 = (com.bykv.vk.openvk.preload.a.a.a) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
                            r<?> rVarA = aVar3 != null ? d.a(this.a, dVar2, aVarA2, aVar3) : null;
                            int i5 = i4;
                            boolean z5 = zA;
                            boolean z6 = rVarA != null;
                            if (rVarA == null) {
                                rVarA = dVar2.a((com.bykv.vk.openvk.preload.a.c.a) aVarA2);
                            }
                            int i6 = length;
                            b bVar2 = (b) linkedHashMap.put(str, new b(str, z5, zA2) { // from class: com.bykv.vk.openvk.preload.a.b.a.h.1
                                private /* synthetic */ Field d;
                                private /* synthetic */ boolean e;
                                private /* synthetic */ r f;
                                private /* synthetic */ com.bykv.vk.openvk.preload.a.d g;
                                private /* synthetic */ com.bykv.vk.openvk.preload.a.c.a h;
                                private /* synthetic */ boolean i;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(String str2, boolean z52, boolean zA22, Field field2, boolean z62, r rVarA2, com.bykv.vk.openvk.preload.a.d dVar22, com.bykv.vk.openvk.preload.a.c.a aVarA22, boolean z22) {
                                    super(str2, z52, zA22);
                                    field = field2;
                                    z = z62;
                                    rVar = rVarA2;
                                    dVar = dVar22;
                                    aVar = aVarA22;
                                    z = z22;
                                }

                                @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                                public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
                                    (z ? rVar : new l(dVar, rVar, aVar.b())).a(cVar, field.get(obj));
                                }

                                @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                                public final void a(com.bykv.vk.openvk.preload.a.d.a aVar4, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
                                    Object objA = rVar.a(aVar4);
                                    if (objA == null && z) {
                                        return;
                                    }
                                    field.set(obj, objA);
                                }

                                @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                                public final boolean a(Object obj) throws IllegalAccessException, IOException {
                                    return this.b && field.get(obj) != obj;
                                }
                            });
                            if (bVar == null) {
                                bVar = bVar2;
                            }
                            dVar22 = dVar;
                            zA = z52;
                            i4 = i5;
                            listA = list;
                            size = i3;
                            z3 = false;
                            z4 = true;
                            length = i6;
                        }
                        i = length;
                        z = z3;
                        i2 = i4;
                        if (bVar != null) {
                            throw new IllegalArgumentException(typeB + " declares multiple JSON fields named " + bVar.a);
                        }
                    } else {
                        i = length;
                        z = z3;
                        i2 = i4;
                        aVar2 = aVarA;
                        fieldArr = declaredFields;
                    }
                    i4 = i2 + 1;
                    dVar22 = dVar;
                    aVarA = aVar2;
                    declaredFields = fieldArr;
                    z3 = z;
                    length = i;
                }
                aVarA = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.a.a(aVarA.b(), clsA, clsA.getGenericSuperclass()));
                clsA = aVarA.a();
                dVar22 = dVar;
            }
        }
        return linkedHashMap;
    }
}
