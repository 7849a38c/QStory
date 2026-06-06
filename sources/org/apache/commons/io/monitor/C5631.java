package org.apache.commons.io.monitor;

import com.alibaba.fastjson2.C2941;
import java.util.function.Consumer;

/* JADX INFO: renamed from: org.apache.commons.io.monitor.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5631 implements Consumer {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ FileEntry f15515;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15516;

    public /* synthetic */ C5631(FileEntry fileEntry, int i) {
        this.f15516 = i;
        this.f15515 = fileEntry;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f15516;
        FileEntry fileEntry = this.f15515;
        switch (i) {
            case 0:
                if (obj != null) {
                    C2941.m6336();
                } else {
                    FileAlterationObserver.lambda$fireOnCreate$3(fileEntry, null);
                }
                break;
            default:
                if (obj != null) {
                    C2941.m6336();
                } else {
                    FileAlterationObserver.lambda$fireOnDelete$4(fileEntry, null);
                }
                break;
        }
    }
}
