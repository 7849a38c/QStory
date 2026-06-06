package org.apache.commons.lang3.time;

import java.util.function.Consumer;

/* JADX INFO: renamed from: org.apache.commons.lang3.time.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5682 implements Consumer {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f15612;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15613;

    public /* synthetic */ C5682(StringBuilder sb, int i) {
        this.f15613 = i;
        this.f15612 = sb;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f15613;
        StringBuilder sb = this.f15612;
        String str = (String) obj;
        switch (i) {
            case 0:
                FastDateParser.lambda$appendDisplayNames$1(sb, str);
                break;
            default:
                sb.append('|');
                FastDateParser.simpleQuote(sb, str);
                break;
        }
    }
}
