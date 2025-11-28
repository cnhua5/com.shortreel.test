package p063OO0oOO0o;

/* renamed from: OO0ơOO0oԾ̛.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC1055oOooooOooo {
    None(0, false, false, false, false, false),
    PullDownToRefresh(1, true, false, false, false, false),
    PullUpToLoad(2, true, false, false, false, false),
    PullDownCanceled(1, false, false, false, false, false),
    PullUpCanceled(2, false, false, false, false, false),
    ReleaseToRefresh(1, true, false, false, false, true),
    ReleaseToLoad(2, true, false, false, false, true),
    ReleaseToTwoLevel(1, true, false, false, true, true),
    TwoLevelReleased(1, false, false, false, true, false),
    RefreshReleased(1, false, false, false, false, false),
    LoadReleased(2, false, false, false, false, false),
    Refreshing(1, false, true, false, false, false),
    Loading(2, false, true, false, false, false),
    TwoLevel(1, false, true, false, true, false),
    RefreshFinish(1, false, false, true, false, false),
    LoadFinish(2, false, false, true, false, false),
    TwoLevelFinish(1, false, false, true, true, false);

    public final boolean isDragging;
    public final boolean isFinishing;
    public final boolean isFooter;
    public final boolean isHeader;
    public final boolean isOpening;
    public final boolean isReleaseToOpening;
    public final boolean isTwoLevel;

    EnumC1055oOooooOooo(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.isHeader = i == 1;
        this.isFooter = i == 2;
        this.isDragging = z;
        this.isOpening = z2;
        this.isFinishing = z3;
        this.isTwoLevel = z4;
        this.isReleaseToOpening = z5;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public EnumC1055oOooooOooo m1322oOoOoOoO() {
        return (!this.isFooter || this.isTwoLevel) ? this : values()[ordinal() - 1];
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public EnumC1055oOooooOooo m1323oOooooOooo() {
        return (!this.isHeader || this.isTwoLevel) ? this : values()[ordinal() + 1];
    }
}
