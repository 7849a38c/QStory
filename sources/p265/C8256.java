package p265;

import com.android.dx.io.Opcodes;
import com.materialkolor.dynamiccolor.AbstractC3803;
import com.materialkolor.dynamiccolor.C3795;
import com.materialkolor.dynamiccolor.C3805;
import com.materialkolor.dynamiccolor.ColorSpec$SpecVersion;
import com.materialkolor.scheme.DynamicScheme$Platform;
import com.materialkolor.scheme.Variant;
import io.ktor.util.C4210;
import java.util.HashMap;
import p000.AbstractC6084;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p263.C8251;
import p266.C8259;

/* JADX INFO: renamed from: 飘花落叶言楪哲兰苏世子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8256 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8259 f22862;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8259 f22863;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8259 f22864;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f22865;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Variant f22866;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8251 f22867;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C8259 f22868;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C8259 f22869;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final ColorSpec$SpecVersion f22870;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C3795 f22871;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final DynamicScheme$Platform f22872;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C8259 f22873;

    public C8256(C8251 c8251, Variant variant, boolean z, C8259 c8259, C8259 c82592, C8259 c82593, C8259 c82594, C8259 c82595, DynamicScheme$Platform dynamicScheme$Platform, ColorSpec$SpecVersion colorSpec$SpecVersion, C8259 c82596) {
        c8251.getClass();
        variant.getClass();
        c8259.getClass();
        c82592.getClass();
        c82593.getClass();
        c82594.getClass();
        c82595.getClass();
        dynamicScheme$Platform.getClass();
        colorSpec$SpecVersion.getClass();
        c82596.getClass();
        this.f22867 = c8251;
        this.f22866 = variant;
        this.f22865 = z;
        this.f22864 = c8259;
        this.f22863 = c82592;
        this.f22862 = c82593;
        this.f22869 = c82594;
        this.f22868 = c82595;
        this.f22872 = dynamicScheme$Platform;
        this.f22873 = c82596;
        switch (AbstractC8258.f22874[variant.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                colorSpec$SpecVersion = ColorSpec$SpecVersion.SPEC_2021;
                break;
            default:
                C4210.m8621();
                throw null;
        }
        this.f22870 = colorSpec$SpecVersion;
        this.f22871 = new C3795();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m13808(C3805 c3805) {
        InterfaceC6554 interfaceC6554 = c3805.f11990;
        HashMap map = c3805.f11988;
        C8251 c8251Mo8165 = (C8251) map.get(this);
        if (c8251Mo8165 == null) {
            c8251Mo8165 = (this.f22870 == ColorSpec$SpecVersion.SPEC_2025 ? AbstractC3803.f11968 : AbstractC3803.f11969).mo8165(this, c3805);
            if (map.size() > 4) {
                map.clear();
            }
            map.put(this, c8251Mo8165);
        }
        int i = c8251Mo8165.f22856;
        Double d = interfaceC6554 != null ? (Double) interfaceC6554.invoke(this) : null;
        if (interfaceC6554 == null || d == null) {
            return i;
        }
        return (AbstractC6084.m11420((int) Math.rint(d.doubleValue() * 255.0d), 0, Opcodes.CONST_METHOD_TYPE) << 24) | (i & 16777215);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8256(C8251 c8251, Variant variant, boolean z, DynamicScheme$Platform dynamicScheme$Platform, ColorSpec$SpecVersion colorSpec$SpecVersion, C8259 c8259, C8259 c82592, C8259 c82593, C8259 c82594, C8259 c82595, C8259 c82596) {
        this(c8251, variant, z, c8259, c82592, c82593, c82594, c82595, dynamicScheme$Platform, colorSpec$SpecVersion, c82596 == null ? AbstractC6557.m12033(25.0d, 84.0d) : c82596);
        variant.getClass();
        c8259.getClass();
        c82592.getClass();
        c82593.getClass();
        c82594.getClass();
        c82595.getClass();
    }
}
