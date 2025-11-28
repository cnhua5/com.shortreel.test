package com.google.firebase.logger;

import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/logger/Logger;", "", "Companion", "FakeLogger", "Level", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class Logger {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final ConcurrentHashMap f12734oOooOoOooO = new ConcurrentHashMap();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/firebase/logger/Logger$FakeLogger;", "Lcom/google/firebase/logger/Logger;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$FakeLogger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1755#2,3:197\n1755#2,3:200\n1#3:203\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$FakeLogger\n*L\n144#1:197,3\n148#1:200,3\n*E\n"})
    public static final class FakeLogger extends Logger {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/logger/Logger$Level;", "", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(Ljava/lang/String;II)V", "I", "getPriority$com_google_firebase_firebase_common", "()I", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "O0OOoŨO0OOoચŨ", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Level {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static final /* synthetic */ Level[] f12739O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public static final /* synthetic */ EnumEntries f12740O0OooO0Ooo;
        private final int priority;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final Level f12741oOOoooOOoo = new Level("VERBOSE", 0, 2);

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final Level f12735O000oO000o = new Level("DEBUG", 1, 3);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final Level f12736O00ooO00oo = new Level("INFO", 2, 4);

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final Level f12737O0O0oO0O0o = new Level("WARN", 3, 5);

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public static final Level f12738O0OOoO0OOo = new Level("ERROR", 4, 6);

        static {
            Level[] levelArrM11434oOooOoOooO = m11434oOooOoOooO();
            f12739O0Oo0O0Oo0 = levelArrM11434oOooOoOooO;
            f12740O0OooO0Ooo = EnumEntriesKt.enumEntries(levelArrM11434oOooOoOooO);
        }

        public Level(String str, int i, int i2) {
            this.priority = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ Level[] m11434oOooOoOooO() {
            return new Level[]{f12741oOOoooOOoo, f12735O000oO000o, f12736O00ooO00oo, f12737O0O0oO0O0o, f12738O0OOoO0OOo};
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public static Level[] values() {
            return (Level[]) f12739O0Oo0O0Oo0.clone();
        }
    }
}
