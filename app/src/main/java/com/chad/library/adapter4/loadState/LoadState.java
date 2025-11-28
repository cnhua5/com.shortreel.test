package com.chad.library.adapter4.loadState;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/chad/library/adapter4/loadState/LoadState;", "", "", "endOfPaginationReached", "<init>", "(Z)V", "oOooOęoOooOၑę", "Z", "()Z", "None", "NotLoading", "Loading", "Error", "Lcom/chad/library/adapter4/loadState/LoadState$Error;", "Lcom/chad/library/adapter4/loadState/LoadState$Loading;", "Lcom/chad/library/adapter4/loadState/LoadState$None;", "Lcom/chad/library/adapter4/loadState/LoadState$NotLoading;", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class LoadState {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final boolean endOfPaginationReached;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/chad/library/adapter4/loadState/LoadState$Error;", "Lcom/chad/library/adapter4/loadState/LoadState;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "oOoooĚoOoooюĚ", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "error", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error extends LoadState {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata and from toString */
        public final Throwable error;

        public boolean equals(Object other) {
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return getEndOfPaginationReached() == error.getEndOfPaginationReached() && Intrinsics.areEqual(this.error, error.error);
        }

        public int hashCode() {
            return Boolean.hashCode(getEndOfPaginationReached()) + this.error.hashCode();
        }

        public String toString() {
            return "Error(endOfPaginationReached=" + getEndOfPaginationReached() + ", error=" + this.error + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/chad/library/adapter4/loadState/LoadState$Loading;", "Lcom/chad/library/adapter4/loadState/LoadState;", "<init>", "()V", "toString", "", "equals", "", "other", "", "hashCode", "", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends LoadState {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final Loading f8440oOooooOooo = new Loading();

        private Loading() {
            super(false, null);
        }

        public boolean equals(Object other) {
            return (other instanceof Loading) && getEndOfPaginationReached() == ((Loading) other).getEndOfPaginationReached();
        }

        public int hashCode() {
            return Boolean.hashCode(getEndOfPaginationReached());
        }

        public String toString() {
            return "Loading(endOfPaginationReached=" + getEndOfPaginationReached() + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/chad/library/adapter4/loadState/LoadState$None;", "Lcom/chad/library/adapter4/loadState/LoadState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class None extends LoadState {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final None f8441oOooooOooo = new None();

        private None() {
            super(false, null);
        }

        public boolean equals(Object other) {
            return (other instanceof None) && getEndOfPaginationReached() == ((None) other).getEndOfPaginationReached();
        }

        public int hashCode() {
            return Boolean.hashCode(getEndOfPaginationReached());
        }

        public String toString() {
            return "None(endOfPaginationReached=" + getEndOfPaginationReached() + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/chad/library/adapter4/loadState/LoadState$NotLoading;", "Lcom/chad/library/adapter4/loadState/LoadState;", "endOfPaginationReached", "", "<init>", "(Z)V", "toString", "", "equals", "other", "", "hashCode", "", "Companion", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotLoading extends LoadState {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final NotLoading f8443oOooooOooo = new NotLoading(true);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final NotLoading f8442oOoOoOoO = new NotLoading(false);

        public NotLoading(boolean z) {
            super(z, null);
        }

        public boolean equals(Object other) {
            return (other instanceof NotLoading) && getEndOfPaginationReached() == ((NotLoading) other).getEndOfPaginationReached();
        }

        public int hashCode() {
            return Boolean.hashCode(getEndOfPaginationReached());
        }

        public String toString() {
            return "NotLoading(endOfPaginationReached=" + getEndOfPaginationReached() + ")";
        }
    }

    public /* synthetic */ LoadState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final boolean getEndOfPaginationReached() {
        return this.endOfPaginationReached;
    }

    public LoadState(boolean z) {
        this.endOfPaginationReached = z;
    }
}
