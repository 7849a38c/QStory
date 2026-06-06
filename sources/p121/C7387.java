package p121;

import android.view.textclassifier.TextClassification;
import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7387 extends AbstractC7385 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f20041;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final TextClassification f20042;

    public C7387(Object obj, TextClassification textClassification, int i) {
        super(obj);
        this.f20042 = textClassification;
        this.f20041 = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb.append(this.f20039);
        sb.append(", textClassification=");
        sb.append(this.f20042);
        sb.append(", index=");
        return AbstractC0053.m154(sb, this.f20041, ')');
    }
}
