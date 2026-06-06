package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0330;
import androidx.compose.animation.core.C0302;
import androidx.compose.animation.core.C0364;
import androidx.compose.foundation.layout.InterfaceC0659;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.C1389;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.ui.C2125;
import androidx.compose.ui.InterfaceC2129;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.bytebuddy.jar.asm.Opcodes;
import p052.InterfaceC6547;
import p052.InterfaceC6550;
import p052.InterfaceC6554;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class AnimatedVisibilityKt$AnimatedVisibility$10 extends Lambda implements InterfaceC6550 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ InterfaceC6547 $content;
    final /* synthetic */ AbstractC0396 $enter;
    final /* synthetic */ AbstractC0394 $exit;
    final /* synthetic */ String $label;
    final /* synthetic */ InterfaceC2129 $modifier;
    final /* synthetic */ InterfaceC0659 $this_AnimatedVisibility;
    final /* synthetic */ C0302 $visibleState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$10(InterfaceC0659 interfaceC0659, C0302 c0302, InterfaceC2129 interfaceC2129, AbstractC0396 abstractC0396, AbstractC0394 abstractC0394, String str, InterfaceC6547 interfaceC6547, int i, int i2) {
        super(2);
        this.$this_AnimatedVisibility = interfaceC0659;
        this.$visibleState = c0302;
        this.$modifier = interfaceC2129;
        this.$enter = abstractC0396;
        this.$exit = abstractC0394;
        this.$label = str;
        this.$content = interfaceC6547;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(InterfaceC1373 interfaceC1373, int i) {
        int i2;
        InterfaceC0659 interfaceC0659 = this.$this_AnimatedVisibility;
        C0302 c0302 = this.$visibleState;
        InterfaceC2129 interfaceC2129 = this.$modifier;
        AbstractC0396 abstractC0396M1098 = this.$enter;
        AbstractC0394 abstractC0394M1097 = this.$exit;
        String str = this.$label;
        InterfaceC6547 interfaceC6547 = this.$content;
        int iM2460 = AbstractC1367.m2460(this.$$changed | 1);
        int i3 = this.$$default;
        C1324 c1324 = (C1324) interfaceC1373;
        c1324.m2381(1763490971);
        if ((iM2460 & 48) == 0) {
            i2 = ((iM2460 & 64) == 0 ? c1324.m2350(c0302) : c1324.m2368(c0302) ? 32 : 16) | iM2460;
        } else {
            i2 = iM2460;
        }
        int i4 = i3 & 2;
        if (i4 != 0) {
            i2 |= 384;
        } else if ((iM2460 & 384) == 0) {
            i2 |= c1324.m2350(interfaceC2129) ? 256 : 128;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i2 |= 3072;
        } else if ((iM2460 & 3072) == 0) {
            i2 |= c1324.m2350(abstractC0396M1098) ? 2048 : 1024;
        }
        int i6 = i3 & 8;
        if (i6 != 0) {
            i2 |= 24576;
        } else if ((iM2460 & 24576) == 0) {
            i2 |= c1324.m2350(abstractC0394M1097) ? 16384 : 8192;
        }
        int i7 = i3 & 16;
        int i8 = 196608;
        if (i7 != 0) {
            i2 |= i8;
        } else if ((iM2460 & 196608) == 0) {
            i8 = c1324.m2350(str) ? 131072 : 65536;
            i2 |= i8;
        }
        if ((iM2460 & 1572864) == 0) {
            i2 |= c1324.m2368(interfaceC6547) ? 1048576 : Opcodes.ASM8;
        }
        if (c1324.m2333(i2 & 1, (i2 & 599185) != 599184)) {
            if (i4 != 0) {
                interfaceC2129 = C2125.f6275;
            }
            InterfaceC2129 interfaceC21292 = interfaceC2129;
            if (i5 != 0) {
                abstractC0396M1098 = AbstractC0387.m1083().m1098(AbstractC0387.m1079(null, 3));
            }
            AbstractC0396 abstractC0396 = abstractC0396M1098;
            if (i6 != 0) {
                abstractC0394M1097 = AbstractC0387.m1093().m1097(AbstractC0387.m1090(null, 3));
            }
            AbstractC0394 abstractC0394 = abstractC0394M1097;
            if (i7 != 0) {
                str = "AnimatedVisibility";
            }
            int i9 = i2 >> 3;
            C0364 c0364M1019 = AbstractC0330.m1019(c0302, str, c1324, (i9 & 14) | ((i2 >> 12) & 112));
            Object objM2335 = c1324.m2335();
            if (objM2335 == C1369.f3973) {
                objM2335 = new InterfaceC6554() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9$1
                    @Override // p052.InterfaceC6554
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }

                    public final Boolean invoke(boolean z) {
                        return Boolean.valueOf(z);
                    }
                };
                c1324.m2376(objM2335);
            }
            AbstractC0401.m1110(c0364M1019, (InterfaceC6554) objM2335, interfaceC21292, abstractC0396, abstractC0394, interfaceC6547, c1324, (i2 & 896) | 48 | (i2 & 7168) | (i2 & 57344) | (i9 & Opcodes.ASM7));
            interfaceC6547 = interfaceC6547;
            interfaceC2129 = interfaceC21292;
            abstractC0396M1098 = abstractC0396;
            abstractC0394M1097 = abstractC0394;
        } else {
            c1324.m2329();
        }
        C1389 c1389M2365 = c1324.m2365();
        if (c1389M2365 != null) {
            c1389M2365.f4033 = new AnimatedVisibilityKt$AnimatedVisibility$10(interfaceC0659, c0302, interfaceC2129, abstractC0396M1098, abstractC0394M1097, str, interfaceC6547, iM2460, i3);
        }
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1373) obj, ((Number) obj2).intValue());
        return C5175.f14739;
    }
}
