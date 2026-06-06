package androidx.compose.animation;

import androidx.compose.animation.core.C0339;
import androidx.compose.animation.core.C0357;
import androidx.compose.animation.core.InterfaceC0358;
import androidx.compose.ui.graphics.AbstractC1581;
import androidx.compose.ui.graphics.C1599;
import androidx.compose.ui.graphics.colorspace.AbstractC1490;
import androidx.compose.ui.graphics.colorspace.C1489;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.animation.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0409 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC6554 f1357 = new InterfaceC6554() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1
        @Override // p052.InterfaceC6554
        public final InterfaceC0358 invoke(final AbstractC1490 abstractC1490) {
            return new C0357(new InterfaceC6554() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.1
                @Override // p052.InterfaceC6554
                public /* synthetic */ Object invoke(Object obj) {
                    return m895invoke8_81llA(((C1599) obj).f4699);
                }

                /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
                public final C0339 m895invoke8_81llA(long j) {
                    long jM2941 = C1599.m2941(j, C1489.f4219);
                    return new C0339(C1599.m2938(jM2941), C1599.m2942(jM2941), C1599.m2943(jM2941), C1599.m2937(jM2941));
                }
            }, new InterfaceC6554() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.2
                {
                    super(1);
                }

                @Override // p052.InterfaceC6554
                public /* synthetic */ Object invoke(Object obj) {
                    return new C1599(m896invokevNxB06k((C0339) obj));
                }

                /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
                public final long m896invokevNxB06k(C0339 c0339) {
                    float f = c0339.f1145;
                    if (f < 0.0f) {
                        f = 0.0f;
                    }
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                    float f2 = c0339.f1144;
                    if (f2 < -0.5f) {
                        f2 = -0.5f;
                    }
                    if (f2 > 0.5f) {
                        f2 = 0.5f;
                    }
                    float f3 = c0339.f1143;
                    float f4 = f3 >= -0.5f ? f3 : -0.5f;
                    float f5 = f4 <= 0.5f ? f4 : 0.5f;
                    float f6 = c0339.f1146;
                    float f7 = f6 >= 0.0f ? f6 : 0.0f;
                    return C1599.m2941(AbstractC1581.m2873(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, C1489.f4219), abstractC1490);
                }
            });
        }
    };
}
