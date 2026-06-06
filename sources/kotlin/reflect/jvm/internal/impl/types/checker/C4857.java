package kotlin.reflect.jvm.internal.impl.types.checker;

import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4895;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4913;
import kotlin.reflect.jvm.internal.impl.types.C4871;
import kotlin.reflect.jvm.internal.impl.types.C4905;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p049.AbstractC6526;
import p069.C6893;
import p073.C6936;
import p097.InterfaceC7215;
import p097.InterfaceC7216;
import p097.InterfaceC7217;
import p097.InterfaceC7219;
import p097.InterfaceC7220;
import p097.InterfaceC7222;
import p097.InterfaceC7223;
import p097.InterfaceC7224;
import p097.InterfaceC7226;
import p097.InterfaceC7227;
import p098.C7236;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.checker.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4857 implements InterfaceC4852 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C4857 f14136 = new C4857();

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public final InterfaceC7227 mo9612(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        InterfaceC7215 interfaceC7215M9716 = AbstractC4859.m9716(interfaceC7216);
        if (interfaceC7215M9716 == null) {
            interfaceC7215M9716 = mo9615(interfaceC7216);
        }
        return AbstractC4859.m9729(interfaceC7215M9716);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4852
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪 */
    public final /* bridge */ AbstractC4877 mo9601(AbstractC4881 abstractC4881) {
        return AbstractC4859.m9716(abstractC4881);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final /* bridge */ boolean mo9613(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9695(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final boolean mo9614(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        return interfaceC7216 instanceof C6936;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final InterfaceC7215 mo9615(InterfaceC7216 interfaceC7216) {
        AbstractC4877 abstractC4877M9677;
        interfaceC7216.getClass();
        AbstractC4895 abstractC4895M9717 = AbstractC4859.m9717(interfaceC7216);
        if (abstractC4895M9717 != null && (abstractC4877M9677 = AbstractC4859.m9677(abstractC4895M9717)) != null) {
            return abstractC4877M9677;
        }
        AbstractC4877 abstractC4877M9716 = AbstractC4859.m9716(interfaceC7216);
        abstractC4877M9716.getClass();
        return abstractC4877M9716;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final /* bridge */ boolean mo9616(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9692(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final /* bridge */ boolean mo9617(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9693(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final boolean mo9618(InterfaceC7219 interfaceC7219) {
        return interfaceC7219 instanceof C6893;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final /* bridge */ boolean mo9619(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9688(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final void mo9620(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        AbstractC4859.m9717(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final InterfaceC7219 mo9621(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9699(this, m9641(interfaceC7215));
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final InterfaceC7215 mo9622(InterfaceC7216 interfaceC7216) {
        AbstractC4877 abstractC4877M9727;
        interfaceC7216.getClass();
        AbstractC4895 abstractC4895M9717 = AbstractC4859.m9717(interfaceC7216);
        if (abstractC4895M9717 != null && (abstractC4877M9727 = AbstractC4859.m9727(abstractC4895M9717)) != null) {
            return abstractC4877M9727;
        }
        AbstractC4877 abstractC4877M9716 = AbstractC4859.m9716(interfaceC7216);
        abstractC4877M9716.getClass();
        return abstractC4877M9716;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7219 mo9623(InterfaceC7223 interfaceC7223) {
        return AbstractC4859.m9699(this, interfaceC7223);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7226 mo9624(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9720(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final boolean mo9625(InterfaceC7215 interfaceC7215) {
        interfaceC7215.getClass();
        return AbstractC4859.m9692(mo9612(interfaceC7215)) && !AbstractC4859.m9683(interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7216 mo9626(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9722(this, interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final /* bridge */ boolean mo9627(InterfaceC7226 interfaceC7226) {
        return AbstractC4859.m9684(interfaceC7226);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final InterfaceC7216 mo9628(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9679(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲世兰楪苏, reason: contains not printable characters */
    public final boolean mo9629(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        return AbstractC4859.m9693(mo9615(interfaceC7216)) != AbstractC4859.m9693(mo9622(interfaceC7216));
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲世兰苏楪, reason: contains not printable characters */
    public final /* bridge */ int mo9630(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9678(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲世楪兰苏, reason: contains not printable characters */
    public final boolean mo9631(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9695(AbstractC4859.m9729(interfaceC7215));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4852
    /* JADX INFO: renamed from: 飘花落叶言子哲世苏兰楪 */
    public final /* bridge */ AbstractC4913 mo9602(InterfaceC7223 interfaceC7223, InterfaceC7223 interfaceC72232) {
        return AbstractC4859.m9711(this, interfaceC7223, interfaceC72232);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲世苏楪兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7227 mo9632(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9729(interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏, reason: contains not printable characters */
    public final int mo9633(InterfaceC7222 interfaceC7222) {
        interfaceC7222.getClass();
        if (interfaceC7222 instanceof InterfaceC7215) {
            return AbstractC4859.m9701((InterfaceC7216) interfaceC7222);
        }
        if (interfaceC7222 instanceof ArgumentList) {
            return ((ArgumentList) interfaceC7222).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(interfaceC7222);
        C4210.m8630(AbstractC4395.f12971.mo8927(interfaceC7222.getClass()), sb);
        return 0;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲楪世苏兰, reason: contains not printable characters */
    public final /* bridge */ boolean mo9634(InterfaceC7224 interfaceC7224, InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9691(interfaceC7224, interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
    public final /* bridge */ boolean mo9635(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9694(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲楪苏世兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7217 mo9636(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9717(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子哲楪苏兰世, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7215 mo9637(InterfaceC7215 interfaceC7215, CaptureStatus captureStatus) {
        return AbstractC4859.m9721(interfaceC7215, captureStatus);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4852, p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final /* bridge */ AbstractC4877 mo9603(InterfaceC7217 interfaceC7217) {
        return AbstractC4859.m9727(interfaceC7217);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4852, p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final /* bridge */ AbstractC4877 mo9604(InterfaceC7217 interfaceC7217) {
        return AbstractC4859.m9677(interfaceC7217);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4852, p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final /* bridge */ AbstractC4877 mo9605(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9723(interfaceC7215, true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4852
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final AbstractC6526 mo9606() {
        throw new UnsupportedOperationException("Not supported");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C4871 m9638() {
        return AbstractC4859.m9719(false, this, null, 24);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7216 m9639(InterfaceC7216 interfaceC7216) {
        AbstractC4877 abstractC4877M9723;
        interfaceC7216.getClass();
        AbstractC4877 abstractC4877M9716 = AbstractC4859.m9716(interfaceC7216);
        return (abstractC4877M9716 == null || (abstractC4877M9723 = AbstractC4859.m9723(abstractC4877M9716, true)) == null) ? interfaceC7216 : abstractC4877M9723;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* bridge */ int mo9640(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9701(interfaceC7216);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final InterfaceC7223 m9641(InterfaceC7215 interfaceC7215) {
        AbstractC4877 abstractC4877;
        C4905 c4905M9698 = AbstractC4859.m9698(interfaceC7215);
        return (c4905M9698 == null || (abstractC4877 = c4905M9698.f14226) == null) ? (InterfaceC7223) interfaceC7215 : abstractC4877;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7222 mo9642(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9700(interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final boolean mo9643(InterfaceC7215 interfaceC7215) {
        AbstractC4877 abstractC4877M9716 = AbstractC4859.m9716(interfaceC7215);
        return (abstractC4877M9716 != null ? AbstractC4859.m9699(this, m9641(abstractC4877M9716)) : null) != null;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final boolean mo9644(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        return !AbstractC4394.m8917(AbstractC4859.m9729(mo9615(interfaceC7216)), AbstractC4859.m9729(mo9622(interfaceC7216)));
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* bridge */ CaptureStatus mo9645(InterfaceC7219 interfaceC7219) {
        return AbstractC4859.m9718(interfaceC7219);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final /* bridge */ boolean mo9646(InterfaceC7227 interfaceC7227, InterfaceC7227 interfaceC72272) {
        return AbstractC4859.m9702(interfaceC7227, interfaceC72272);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final boolean mo9647(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        AbstractC4877 abstractC4877M9716 = AbstractC4859.m9716(interfaceC7216);
        return (abstractC4877M9716 != null ? AbstractC4859.m9698(abstractC4877M9716) : null) != null;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* bridge */ boolean mo9648(InterfaceC7215 interfaceC7215, InterfaceC7215 interfaceC72152) {
        return AbstractC4859.m9690(interfaceC7215, interfaceC72152);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* bridge */ void mo9649(InterfaceC7215 interfaceC7215) {
        AbstractC4859.m9680(interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7216 mo9650(InterfaceC7226 interfaceC7226) {
        return AbstractC4859.m9704(this, interfaceC7226);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7215 mo9652(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9716(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7220 mo9653(InterfaceC7219 interfaceC7219) {
        return AbstractC4859.m9726(interfaceC7219);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final InterfaceC7226 mo9654(InterfaceC7215 interfaceC7215, int i) {
        if (i < 0 || i >= AbstractC4859.m9701(interfaceC7215)) {
            return null;
        }
        return AbstractC4859.m9714(interfaceC7215, i);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final /* bridge */ void mo9655(InterfaceC7215 interfaceC7215) {
        AbstractC4859.m9681(interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* bridge */ AbstractC4892 mo9656(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9724(this, interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final /* bridge */ TypeVariance mo9657(InterfaceC7226 interfaceC7226) {
        return AbstractC4859.m9709(interfaceC7226);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
    public final /* bridge */ boolean mo9658(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9689(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
    public final /* bridge */ boolean mo9659(InterfaceC7216 interfaceC7216) {
        return AbstractC4859.m9697(interfaceC7216);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
    public final InterfaceC7226 mo9660(InterfaceC7222 interfaceC7222, int i) {
        interfaceC7222.getClass();
        if (interfaceC7222 instanceof InterfaceC7223) {
            return AbstractC4859.m9714((InterfaceC7216) interfaceC7222, i);
        }
        if (interfaceC7222 instanceof ArgumentList) {
            InterfaceC7226 interfaceC7226 = ((ArgumentList) interfaceC7222).get(i);
            interfaceC7226.getClass();
            return interfaceC7226;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(interfaceC7222);
        C4210.m8630(AbstractC4395.f12971.mo8927(interfaceC7222.getClass()), sb);
        return null;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲楪世, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7216 mo9661(InterfaceC7219 interfaceC7219) {
        return AbstractC4859.m9676(interfaceC7219);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪世哲, reason: contains not printable characters */
    public final /* bridge */ boolean mo9662(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9687(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7224 mo9663(InterfaceC7227 interfaceC7227, int i) {
        return AbstractC4859.m9712(interfaceC7227, i);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪, reason: contains not printable characters */
    public final boolean mo9664(InterfaceC7215 interfaceC7215) {
        interfaceC7215.getClass();
        return AbstractC4859.m9698(interfaceC7215) != null;
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
    public final /* bridge */ boolean mo9665(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9686(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
    public final /* bridge */ boolean mo9666(InterfaceC7219 interfaceC7219) {
        return AbstractC4859.m9685(interfaceC7219);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰楪世, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7226 mo9667(InterfaceC7220 interfaceC7220) {
        return AbstractC4859.m9675(interfaceC7220);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
    public final /* bridge */ TypeVariance mo9668(InterfaceC7224 interfaceC7224) {
        return AbstractC4859.m9706(interfaceC7224);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final /* bridge */ Collection mo9669(InterfaceC7227 interfaceC7227) {
        return AbstractC4859.m9728(interfaceC7227);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final /* bridge */ InterfaceC7226 mo9670(InterfaceC7216 interfaceC7216, int i) {
        return AbstractC4859.m9714(interfaceC7216, i);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public final InterfaceC7216 mo9671(ArrayList arrayList) {
        AbstractC4877 abstractC4877;
        int size = arrayList.size();
        if (size == 0) {
            C5880.m11233("Expected some types");
            return null;
        }
        if (size == 1) {
            return (AbstractC4913) AbstractC4343.m8822(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            AbstractC4913 abstractC4913 = (AbstractC4913) it.next();
            z = z || AbstractC4892.m9835(abstractC4913);
            if (abstractC4913 instanceof AbstractC4877) {
                abstractC4877 = (AbstractC4877) abstractC4913;
            } else {
                if (!(abstractC4913 instanceof AbstractC4895)) {
                    C4210.m8621();
                    return null;
                }
                abstractC4877 = ((AbstractC4895) abstractC4913).f14212;
                z2 = true;
            }
            arrayList2.add(abstractC4877);
        }
        if (z) {
            return C7236.m12444(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        C4856 c4856 = C4856.f14135;
        if (!z2) {
            return c4856.m9611(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC4892.m9813((AbstractC4913) it2.next()));
        }
        return AbstractC4892.m9815(c4856.m9611(arrayList2), c4856.m9611(arrayList3));
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final /* bridge */ Collection mo9672(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9674(this, interfaceC7215);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public final boolean mo9673(InterfaceC7215 interfaceC7215) {
        interfaceC7215.getClass();
        return AbstractC4859.m9688(AbstractC4859.m9729(interfaceC7215));
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final /* bridge */ InterfaceC7215 mo9603(InterfaceC7217 interfaceC7217) {
        return AbstractC4859.m9727(interfaceC7217);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final /* bridge */ InterfaceC7215 mo9604(InterfaceC7217 interfaceC7217) {
        return AbstractC4859.m9677(interfaceC7217);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final /* bridge */ InterfaceC7215 mo9605(InterfaceC7215 interfaceC7215) {
        return AbstractC4859.m9723(interfaceC7215, false);
    }

    @Override // p097.InterfaceC7225
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void mo9651(InterfaceC7215 interfaceC7215, InterfaceC7227 interfaceC7227) {
    }
}
