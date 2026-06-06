package org.luckypray.dexkit;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lorg/luckypray/dexkit/飘花落叶言子楪苏世兰哲;", "invoke", "()Lorg/luckypray/dexkit/飘花落叶言子楪苏世兰哲;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
final class DexKitCacheBridge$create$3 extends Lambda implements InterfaceC6539 {
    final /* synthetic */ String $appTag;
    final /* synthetic */ ClassLoader $classLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DexKitCacheBridge$create$3(String str, ClassLoader classLoader) {
        super(0);
        this.$appTag = str;
        this.$classLoader = classLoader;
    }

    @Override // p052.InterfaceC6539
    public final C5742 invoke() {
        String str = this.$appTag;
        ClassLoader classLoader = this.$classLoader;
        str.getClass();
        classLoader.getClass();
        return new C5742(str, null, null, classLoader);
    }
}
