package p091;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言世苏兰楪子哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7191 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f19207;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public List f19206 = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f19205 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final HashSet f19204 = new HashSet();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final ArrayList f19203 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final ArrayList f19202 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ArrayList f19208 = new ArrayList();

    public C7191(String str) {
        this.f19207 = str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m12411(C7191 c7191, String str, InterfaceC7187 interfaceC7187) {
        EmptyList emptyList = EmptyList.INSTANCE;
        c7191.getClass();
        interfaceC7187.getClass();
        emptyList.getClass();
        if (!c7191.f19204.add(str)) {
            StringBuilder sbM11550 = AbstractC6133.m11550("Element with name '", str, "' is already registered in ");
            sbM11550.append(c7191.f19207);
            throw new IllegalArgumentException(sbM11550.toString().toString());
        }
        c7191.f19205.add(str);
        c7191.f19203.add(interfaceC7187);
        c7191.f19202.add(emptyList);
        c7191.f19208.add(false);
    }
}
