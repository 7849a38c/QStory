package p110;

import androidx.activity.AbstractC0053;
import androidx.compose.ui.input.pointer.AbstractC1646;
import p112.C7325;

/* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7317 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final long f19519;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final float f19520;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f19521;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f19522;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f19523;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f19524;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean f19525;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final long f19526;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public boolean f19527;

    public C7317(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2) {
        this.f19524 = j;
        this.f19523 = j2;
        this.f19522 = j3;
        this.f19521 = z;
        this.f19520 = f;
        this.f19519 = j4;
        this.f19526 = j5;
        this.f19525 = z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndirectPointerInputChange(id=");
        sb.append((Object) AbstractC1646.m3024(this.f19524));
        sb.append(", uptimeMillis=");
        sb.append(this.f19523);
        sb.append(", position=");
        sb.append((Object) C7325.m12505(this.f19522));
        sb.append(", pressed=");
        sb.append(this.f19521);
        sb.append(", pressure=");
        sb.append(this.f19520);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f19519);
        sb.append(", previousPosition=");
        sb.append((Object) C7325.m12505(this.f19526));
        sb.append(", previousPressed=");
        sb.append(this.f19525);
        sb.append(", isConsumed=");
        return AbstractC0053.m150(sb, this.f19527, ')');
    }
}
