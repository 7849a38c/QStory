package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: org.apache.commons.lang3.time.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5653 implements InterfaceC5669 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f15554;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f15555;

    public C5653(int i, int i2) {
        if (i2 < 3) {
            C5880.m11226();
            throw null;
        }
        this.f15555 = i;
        this.f15554 = i2;
    }

    @Override // org.apache.commons.lang3.time.InterfaceC5669
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void mo10986(Appendable appendable, int i) throws IOException {
        FastDatePrinter.appendFullDigits(appendable, i, this.f15554);
    }

    @Override // org.apache.commons.lang3.time.InterfaceC5652
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo10984(Calendar calendar, Appendable appendable) throws IOException {
        mo10986(appendable, calendar.get(this.f15555));
    }

    @Override // org.apache.commons.lang3.time.InterfaceC5652
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo10985() {
        return this.f15554;
    }
}
