package p171;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p170.AbstractC7717;

/* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7725 extends AbstractC7722 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7717 f20990;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ String f20991;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7724 f20992;

    public C7725(AbstractC7724 abstractC7724, String str, AbstractC7717 abstractC7717) {
        this.f20992 = abstractC7724;
        this.f20991 = str;
        this.f20990 = abstractC7717;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13005(Object obj) {
        AbstractC7724 abstractC7724 = this.f20992;
        ArrayList arrayList = abstractC7724.f20985;
        LinkedHashMap linkedHashMap = abstractC7724.f20987;
        String str = this.f20991;
        Object obj2 = linkedHashMap.get(str);
        AbstractC7717 abstractC7717 = this.f20990;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC7717 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        arrayList.add(str);
        try {
            abstractC7724.mo135(iIntValue, abstractC7717, obj);
        } catch (Exception e) {
            arrayList.remove(str);
            throw e;
        }
    }
}
