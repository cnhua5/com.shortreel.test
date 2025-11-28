package com.google.protobuf;

import com.unity3d.services.core.fid.Constants;

/* renamed from: com.google.protobuf.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OOOoOOOo implements InterfaceC5392OooooOoooo {
    private static final InterfaceC5379Oo0OoOo0Oo EMPTY_FACTORY = new oOooOoOooO();
    private final InterfaceC5379Oo0OoOo0Oo messageInfoFactory;

    /* renamed from: com.google.protobuf.OOOoźOOOoօź$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO implements InterfaceC5379Oo0OoOo0Oo {
        private InterfaceC5379Oo0OoOo0Oo[] factories;

        public oOoOoOoO(InterfaceC5379Oo0OoOo0Oo... interfaceC5379Oo0OoOo0OoArr) {
            this.factories = interfaceC5379Oo0OoOo0OoArr;
        }

        @Override // com.google.protobuf.InterfaceC5379Oo0OoOo0Oo
        public boolean isSupported(Class<?> cls) {
            for (InterfaceC5379Oo0OoOo0Oo interfaceC5379Oo0OoOo0Oo : this.factories) {
                if (interfaceC5379Oo0OoOo0Oo.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.InterfaceC5379Oo0OoOo0Oo
        public Oo0OOOo0OO messageInfoFor(Class<?> cls) {
            for (InterfaceC5379Oo0OoOo0Oo interfaceC5379Oo0OoOo0Oo : this.factories) {
                if (interfaceC5379Oo0OoOo0Oo.isSupported(cls)) {
                    return interfaceC5379Oo0OoOo0Oo.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    /* renamed from: com.google.protobuf.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC5379Oo0OoOo0Oo {
        @Override // com.google.protobuf.InterfaceC5379Oo0OoOo0Oo
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.google.protobuf.InterfaceC5379Oo0OoOo0Oo
        public Oo0OOOo0OO messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* renamed from: com.google.protobuf.OOOoźOOOoօź$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static /* synthetic */ class C5377oOooooOooo {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$ProtoSyntax;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            $SwitchMap$com$google$protobuf$ProtoSyntax = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public OOOoOOOo() {
        this(getDefaultMessageInfoFactory());
    }

    private static boolean allowExtensions(Oo0OOOo0OO oo0OOOo0OO) {
        return C5377oOooooOooo.$SwitchMap$com$google$protobuf$ProtoSyntax[oo0OOOo0OO.getSyntax().ordinal()] != 1;
    }

    private static InterfaceC5379Oo0OoOo0Oo getDefaultMessageInfoFactory() {
        return new oOoOoOoO(C5371O0oO0O0oO0.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static InterfaceC5379Oo0OoOo0Oo getDescriptorMessageInfoFactory() {
        try {
            return (InterfaceC5379Oo0OoOo0Oo) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            return EMPTY_FACTORY;
        }
    }

    private static <T> InterfaceC5393OoooOooo newSchema(Class<T> cls, Oo0OOOo0OO oo0OOOo0OO) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? allowExtensions(oo0OOOo0OO) ? C5380Oo0oOOo0oO.newSchema(cls, oo0OOOo0OO, OoOO0OoOO0.lite(), O0ooO0oo.lite(), C5391OoooOOoooO.unknownFieldSetLiteSchema(), C5369O0o0OO0o0O.lite(), Oo00oOo00o.lite()) : C5380Oo0oOOo0oO.newSchema(cls, oo0OOOo0OO, OoOO0OoOO0.lite(), O0ooO0oo.lite(), C5391OoooOOoooO.unknownFieldSetLiteSchema(), null, Oo00oOo00o.lite()) : allowExtensions(oo0OOOo0OO) ? C5380Oo0oOOo0oO.newSchema(cls, oo0OOOo0OO, OoOO0OoOO0.full(), O0ooO0oo.full(), C5391OoooOOoooO.unknownFieldSetFullSchema(), C5369O0o0OO0o0O.full(), Oo00oOo00o.full()) : C5380Oo0oOOo0oO.newSchema(cls, oo0OOOo0OO, OoOO0OoOO0.full(), O0ooO0oo.full(), C5391OoooOOoooO.unknownFieldSetFullSchema(), null, Oo00oOo00o.full());
    }

    @Override // com.google.protobuf.InterfaceC5392OooooOoooo
    public <T> InterfaceC5393OoooOooo createSchema(Class<T> cls) {
        C5391OoooOOoooO.requireGeneratedMessage(cls);
        Oo0OOOo0OO oo0OOOo0OOMessageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        return oo0OOOo0OOMessageInfoFor.isMessageSetWireFormat() ? GeneratedMessageLite.class.isAssignableFrom(cls) ? C5382OoO0OoO0.newSchema(C5391OoooOOoooO.unknownFieldSetLiteSchema(), C5369O0o0OO0o0O.lite(), oo0OOOo0OOMessageInfoFor.getDefaultInstance()) : C5382OoO0OoO0.newSchema(C5391OoooOOoooO.unknownFieldSetFullSchema(), C5369O0o0OO0o0O.full(), oo0OOOo0OOMessageInfoFor.getDefaultInstance()) : newSchema(cls, oo0OOOo0OOMessageInfoFor);
    }

    private OOOoOOOo(InterfaceC5379Oo0OoOo0Oo interfaceC5379Oo0OoOo0Oo) {
        this.messageInfoFactory = (InterfaceC5379Oo0OoOo0Oo) Internal.checkNotNull(interfaceC5379Oo0OoOo0Oo, "messageInfoFactory");
    }
}
