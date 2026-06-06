package p112;

import androidx.activity.AbstractC0053;
import io.ktor.client.plugins.AbstractC3932;

/* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7324 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7324 f19540 = new C7324(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final float f19541;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final float f19542;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float f19543;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f19544;

    public C7324(float f, float f2, float f3, float f4) {
        this.f19544 = f;
        this.f19543 = f2;
        this.f19542 = f3;
        this.f19541 = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7324)) {
            return false;
        }
        C7324 c7324 = (C7324) obj;
        return Float.compare(this.f19544, c7324.f19544) == 0 && Float.compare(this.f19543, c7324.f19543) == 0 && Float.compare(this.f19542, c7324.f19542) == 0 && Float.compare(this.f19541, c7324.f19541) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f19541) + AbstractC0053.m144(AbstractC0053.m144(Float.hashCode(this.f19544) * 31, this.f19543, 31), this.f19542, 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC3932.m8302(this.f19544) + ", " + AbstractC3932.m8302(this.f19543) + ", " + AbstractC3932.m8302(this.f19542) + ", " + AbstractC3932.m8302(this.f19541) + ')';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean m12490() {
        return (this.f19544 >= this.f19542) | (this.f19543 >= this.f19541);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C7324 m12491(C7324 c7324) {
        return new C7324(Math.max(this.f19544, c7324.f19544), Math.max(this.f19543, c7324.f19543), Math.min(this.f19542, c7324.f19542), Math.min(this.f19541, c7324.f19541));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final long m12492() {
        return (((long) Float.floatToRawIntBits(this.f19544)) << 32) | (((long) Float.floatToRawIntBits(this.f19543)) & 4294967295L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long m12493() {
        float f = this.f19542 - this.f19544;
        return (((long) Float.floatToRawIntBits(this.f19541 - this.f19543)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long m12494() {
        float f = this.f19542;
        float f2 = this.f19544;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.f19541;
        float f5 = this.f19543;
        return (((long) Float.floatToRawIntBits(((f4 - f5) / 2.0f) + f5)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m12495(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.f19544) & (fIntBitsToFloat < this.f19542) & (fIntBitsToFloat2 >= this.f19543) & (fIntBitsToFloat2 < this.f19541);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C7324 m12496(float f, float f2) {
        return new C7324(this.f19544 + f, this.f19543 + f2, this.f19542 + f, this.f19541 + f2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean m12497(C7324 c7324) {
        return (this.f19544 < c7324.f19542) & (c7324.f19544 < this.f19542) & (this.f19543 < c7324.f19541) & (c7324.f19543 < this.f19541);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C7324 m12498(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new C7324(Float.intBitsToFloat(i) + this.f19544, Float.intBitsToFloat(i2) + this.f19543, Float.intBitsToFloat(i) + this.f19542, Float.intBitsToFloat(i2) + this.f19541);
    }
}
