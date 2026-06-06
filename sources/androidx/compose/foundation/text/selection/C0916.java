package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.C2033;
import java.util.ArrayList;
import java.util.List;
import kotlin.C5175;
import okhttp3.internal.http2.ErrorCode;
import p007.AbstractC6133;
import p022.C6273;
import p052.InterfaceC6539;
import p217.AbstractC7964;
import p251.C8173;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0916 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f2604;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f2605;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2606;

    public /* synthetic */ C0916(C6273 c6273, int i, ErrorCode errorCode) {
        this.f2606 = 1;
        this.f2605 = c6273;
        this.f2604 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        ArrayList arrayList;
        switch (this.f2606) {
            case 0:
                C0920 c0920 = (C0920) this.f2605;
                return Integer.valueOf(((C2033) c0920.f2609).f5989.m3778(this.f2604));
            case 1:
                C6273 c6273 = (C6273) this.f2605;
                int i = this.f2604;
                c6273.f17312.getClass();
                synchronized (c6273) {
                    c6273.f17306.remove(Integer.valueOf(i));
                }
                return C5175.f14739;
            default:
                AbstractC7964 abstractC7964 = (AbstractC7964) this.f2605;
                int i2 = this.f2604;
                if (i2 < 0 || i2 >= abstractC7964.f22043.size()) {
                    C8173.m13642(AbstractC6133.m11559(i2, abstractC7964.f22043.size(), "position: ", ". size:"));
                    return null;
                }
                List list = abstractC7964.f22043;
                if (list instanceof ArrayList) {
                    arrayList = (ArrayList) list;
                } else {
                    arrayList = new ArrayList(abstractC7964.f22043);
                    abstractC7964.f22043 = arrayList;
                }
                arrayList.remove(i2);
                abstractC7964.f7297.m4799(i2, 1);
                abstractC7964.f22043.getClass();
                return C5175.f14739;
        }
    }

    public /* synthetic */ C0916(Object obj, int i, int i2) {
        this.f2606 = i2;
        this.f2605 = obj;
        this.f2604 = i;
    }
}
