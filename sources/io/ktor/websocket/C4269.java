package io.ktor.websocket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import p086.C7057;
import p086.InterfaceC7056;

/* JADX INFO: renamed from: io.ktor.websocket.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4269 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f12811;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f12812;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f12813 = 2;

    public C4269(String str) {
        str.getClass();
        this.f12811 = str;
        this.f12812 = new ArrayList(0);
        InterfaceC7056.f18964.getClass();
        List listM12352 = C7057.m12352();
        new ArrayList();
        Iterator it = listM12352.iterator();
        while (it.hasNext()) {
            ((InterfaceC7056) it.next()).getClass();
        }
    }

    public String toString() {
        int i = this.f12813;
        String str = this.f12811;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(' ');
                ArrayList arrayList = this.f12812;
                sb.append(arrayList.isEmpty() ? "" : ", ".concat(AbstractC4343.m8813(arrayList, ",", null, null, null, 62)));
                return sb.toString();
            case 1:
            default:
                return super.toString();
            case 2:
                return str;
        }
    }

    public C4269(ArrayList arrayList, String str) {
        this.f12812 = arrayList;
        this.f12811 = str;
    }

    public C4269(String str, ArrayList arrayList) {
        str.getClass();
        this.f12811 = str;
        this.f12812 = arrayList;
    }
}
