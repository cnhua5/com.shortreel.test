package com.google.firebase.sessions;

import com.google.firebase.encoders.json.NumberedEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/sessions/LogEnvironment;", "Lcom/google/firebase/encoders/json/NumberedEnum;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LogEnvironment implements NumberedEnum {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ LogEnvironment[] f12780O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f12781O0Oo0O0Oo0;
    private final int number;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final LogEnvironment f12782oOOoooOOoo = new LogEnvironment("LOG_ENVIRONMENT_UNKNOWN", 0, 0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final LogEnvironment f12777O000oO000o = new LogEnvironment("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final LogEnvironment f12778O00ooO00oo = new LogEnvironment("LOG_ENVIRONMENT_STAGING", 2, 2);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final LogEnvironment f12779O0O0oO0O0o = new LogEnvironment("LOG_ENVIRONMENT_PROD", 3, 3);

    static {
        LogEnvironment[] logEnvironmentArrM11489oOooOoOooO = m11489oOooOoOooO();
        f12780O0OOoO0OOo = logEnvironmentArrM11489oOooOoOooO;
        f12781O0Oo0O0Oo0 = EnumEntriesKt.enumEntries(logEnvironmentArrM11489oOooOoOooO);
    }

    public LogEnvironment(String str, int i, int i2) {
        this.number = i2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ LogEnvironment[] m11489oOooOoOooO() {
        return new LogEnvironment[]{f12782oOOoooOOoo, f12777O000oO000o, f12778O00ooO00oo, f12779O0O0oO0O0o};
    }

    public static LogEnvironment valueOf(String str) {
        return (LogEnvironment) Enum.valueOf(LogEnvironment.class, str);
    }

    public static LogEnvironment[] values() {
        return (LogEnvironment[]) f12780O0OOoO0OOo.clone();
    }

    @Override // com.google.firebase.encoders.json.NumberedEnum
    public int getNumber() {
        return this.number;
    }
}
