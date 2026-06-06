package p347;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p030.InterfaceC6303;

/* JADX INFO: renamed from: 飘花落叶言苏哲子世楪兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8853 implements InterfaceC6303 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f24964;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24965;

    public /* synthetic */ C8853(int i, int i2) {
        this.f24965 = i2;
        this.f24964 = i;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        switch (this.f24965) {
        }
        return InterfaceC6303.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        int i = this.f24965;
        int i2 = this.f24964;
        switch (i) {
            case 0:
                if (!(obj instanceof InterfaceC6303) || i2 != ((InterfaceC6303) obj).number()) {
                    break;
                }
                break;
            case 1:
                if (!(obj instanceof InterfaceC6303) || i2 != ((InterfaceC6303) obj).number()) {
                    break;
                }
                break;
            case 2:
                if (!(obj instanceof InterfaceC6303) || i2 != ((InterfaceC6303) obj).number()) {
                    break;
                }
                break;
            default:
                if (!(obj instanceof InterfaceC6303) || i2 != ((InterfaceC6303) obj).number()) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.f24965;
        int i2 = this.f24964;
        switch (i) {
            case 0:
                iHashCode = AbstractC3056.m6668(-3540640636164394675L).hashCode() * 127;
                iHashCode2 = Integer.hashCode(i2);
                break;
            case 1:
                iHashCode = AbstractC3056.m6668(-3540640636164394675L).hashCode() * 127;
                iHashCode2 = Integer.hashCode(i2);
                break;
            case 2:
                iHashCode = AbstractC3056.m6668(-3540640636164394675L).hashCode() * 127;
                iHashCode2 = Integer.hashCode(i2);
                break;
            default:
                iHashCode = AbstractC3056.m6668(-3540640636164394675L).hashCode() * 127;
                iHashCode2 = Integer.hashCode(i2);
                break;
        }
        return iHashCode2 ^ iHashCode;
    }

    @Override // p030.InterfaceC6303
    public final /* synthetic */ int number() {
        switch (this.f24965) {
        }
        return this.f24964;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        int i = this.f24965;
        int i2 = this.f24964;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(AbstractC3056.m6668(-3540640606099623603L));
                return AbstractC0053.m154(sb, i2, ')');
            case 1:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AbstractC3056.m6668(-3540640606099623603L));
                return AbstractC0053.m154(sb2, i2, ')');
            case 2:
                StringBuilder sb3 = new StringBuilder();
                sb3.append(AbstractC3056.m6668(-3540640606099623603L));
                return AbstractC0053.m154(sb3, i2, ')');
            default:
                StringBuilder sb4 = new StringBuilder();
                sb4.append(AbstractC3056.m6668(-3540640606099623603L));
                return AbstractC0053.m154(sb4, i2, ')');
        }
    }
}
