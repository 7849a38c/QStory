package org.luckypray.dexkit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.Lambda;
import org.luckypray.dexkit.wrap.InterfaceC5732;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p367.C8949;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"D", "Lorg/luckypray/dexkit/wrap/飘花落叶言子楪世哲兰苏;", "R", "", "invoke", "()Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
public final class DexKitCacheBridge$RecyclableBridge$getDirectInternalList$loader$1$1 extends Lambda implements InterfaceC6539 {
    final /* synthetic */ InterfaceC6554 $executor;
    final /* synthetic */ InterfaceC6554 $mapper;
    final /* synthetic */ C5742 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DexKitCacheBridge$RecyclableBridge$getDirectInternalList$loader$1$1(C5742 c5742, InterfaceC6554 interfaceC6554, InterfaceC6554 interfaceC65542) {
        super(0);
        this.this$0 = c5742;
        this.$executor = interfaceC6554;
        this.$mapper = interfaceC65542;
    }

    @Override // p052.InterfaceC6539
    public final List<InterfaceC5732> invoke() {
        DexKitBridge dexKitBridge;
        boolean z;
        C5742 c5742 = this.this$0;
        InterfaceC6554 interfaceC6554 = this.$executor;
        InterfaceC6554 interfaceC65542 = this.$mapper;
        C8949 c8949M11077 = c5742.m11077();
        C8949.m14540(c8949M11077);
        try {
            synchronized (c8949M11077.f25171) {
                dexKitBridge = c8949M11077.f25165;
                if (dexKitBridge == null) {
                    Object objInvoke = c8949M11077.f25160.invoke();
                    c8949M11077.f25165 = (DexKitBridge) objInvoke;
                    dexKitBridge = (DexKitBridge) objInvoke;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                c8949M11077.f25159.invoke();
            }
            Iterable iterable = (Iterable) interfaceC6554.invoke(dexKitBridge);
            ArrayList arrayList = new ArrayList(AbstractC4344.m8832(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(interfaceC65542.invoke(it.next()));
            }
            C8949.m14539(c8949M11077);
            return arrayList;
        } catch (Throwable th) {
            C8949.m14539(c8949M11077);
            throw th;
        }
    }
}
