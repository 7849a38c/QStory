package kotlin.time;

/* JADX INFO: renamed from: kotlin.time.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5162 implements InterfaceC5163 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f14726;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f14727;

    public C5162(long j, int i) {
        this.f14727 = j;
        this.f14726 = i;
    }

    @Override // kotlin.time.InterfaceC5163
    public final Instant toInstant() {
        Instant.Companion.getClass();
        long epochSeconds = Instant.MIN.getEpochSeconds();
        long j = this.f14727;
        if (j >= epochSeconds && j <= Instant.MAX.getEpochSeconds()) {
            return C5152.m10182(this.f14726, j);
        }
        throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + j + ')');
    }
}
