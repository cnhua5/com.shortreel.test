package com.google.gson.internal.sql;

import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import java.sql.Timestamp;
import java.util.Date;
import p045O0ooO0oo.C1013oOooooOooo;
import p045O0ooO0oo.oOoOoOoO;

/* loaded from: classes5.dex */
public final class SqlTypesSupport {
    public static final DefaultDateTypeAdapter.DateType<? extends Date> DATE_DATE_TYPE;
    public static final TypeAdapterFactory DATE_FACTORY;
    public static final boolean SUPPORTS_SQL_TYPES;
    public static final DefaultDateTypeAdapter.DateType<? extends Date> TIMESTAMP_DATE_TYPE;
    public static final TypeAdapterFactory TIMESTAMP_FACTORY;
    public static final TypeAdapterFactory TIME_FACTORY;

    /* renamed from: com.google.gson.internal.sql.SqlTypesSupport$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends DefaultDateTypeAdapter.DateType {
        public oOooOoOooO(Class cls) {
            super(cls);
        }

        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public java.sql.Date deserialize(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    /* renamed from: com.google.gson.internal.sql.SqlTypesSupport$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5348oOooooOooo extends DefaultDateTypeAdapter.DateType {
        public C5348oOooooOooo(Class cls) {
            super(cls);
        }

        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Timestamp deserialize(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        SUPPORTS_SQL_TYPES = z;
        if (z) {
            DATE_DATE_TYPE = new oOooOoOooO(java.sql.Date.class);
            TIMESTAMP_DATE_TYPE = new C5348oOooooOooo(Timestamp.class);
            DATE_FACTORY = p045O0ooO0oo.oOooOoOooO.f1175oOooooOooo;
            TIME_FACTORY = C1013oOooooOooo.f1177oOooooOooo;
            TIMESTAMP_FACTORY = oOoOoOoO.f1173oOooooOooo;
            return;
        }
        DATE_DATE_TYPE = null;
        TIMESTAMP_DATE_TYPE = null;
        DATE_FACTORY = null;
        TIME_FACTORY = null;
        TIMESTAMP_FACTORY = null;
    }

    private SqlTypesSupport() {
    }
}
