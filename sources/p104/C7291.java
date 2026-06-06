package p104;

import java.util.Arrays;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.text.Regex;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7291 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC7276[] f19424;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6554 f19425;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Collection f19426;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Regex f19427;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4690 f19428;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7291(C4690 c4690, InterfaceC7276[] interfaceC7276Arr, InterfaceC6554 interfaceC6554) {
        this(c4690, null, null, interfaceC6554, (InterfaceC7276[]) Arrays.copyOf(interfaceC7276Arr, interfaceC7276Arr.length));
        c4690.getClass();
    }

    public /* synthetic */ C7291(C4690 c4690, InterfaceC7276[] interfaceC7276Arr) {
        this(c4690, interfaceC7276Arr, C7292.f19436);
    }

    public C7291(C4690 c4690, Regex regex, Collection collection, InterfaceC6554 interfaceC6554, InterfaceC7276... interfaceC7276Arr) {
        this.f19428 = c4690;
        this.f19427 = regex;
        this.f19426 = collection;
        this.f19425 = interfaceC6554;
        this.f19424 = interfaceC7276Arr;
    }

    public /* synthetic */ C7291(Collection collection, InterfaceC7276[] interfaceC7276Arr) {
        this(collection, interfaceC7276Arr, C7292.f19431);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7291(Collection collection, InterfaceC7276[] interfaceC7276Arr, InterfaceC6554 interfaceC6554) {
        this(null, null, collection, interfaceC6554, (InterfaceC7276[]) Arrays.copyOf(interfaceC7276Arr, interfaceC7276Arr.length));
        collection.getClass();
    }
}
