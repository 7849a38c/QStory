package androidx.compose.ui.semantics;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p175.AbstractC7734;

/* JADX INFO: renamed from: androidx.compose.ui.semantics.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1945 implements Comparator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f5752;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f5753;

    public /* synthetic */ C1945(Object obj, int i) {
        this.f5753 = i;
        this.f5752 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f5753;
        Object obj3 = this.f5752;
        switch (i) {
            case 0:
                return ((Number) ((InterfaceC6550) obj3).invoke(obj, obj2)).intValue();
            case 1:
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int iCompareTo = Boolean.valueOf(materialButton.f10105).compareTo(Boolean.valueOf(materialButton2.f10105));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(materialButtonToggleGroup.indexOfChild(materialButton), materialButtonToggleGroup.indexOfChild(materialButton2));
            default:
                for (InterfaceC6554 interfaceC6554 : (InterfaceC6554[]) obj3) {
                    int iM13027 = AbstractC7734.m13027((Comparable) interfaceC6554.invoke(obj), (Comparable) interfaceC6554.invoke(obj2));
                    if (iM13027 != 0) {
                        return iM13027;
                    }
                }
                return 0;
        }
    }
}
