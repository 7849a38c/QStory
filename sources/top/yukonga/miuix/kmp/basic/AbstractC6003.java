package top.yukonga.miuix.kmp.basic;

import androidx.compose.foundation.layout.C0666;
import androidx.compose.runtime.AbstractC1347;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1334;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.ui.graphics.C1599;
import p345.AbstractC8834;
import p345.C8835;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6003 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C0666 f16422 = new C0666(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C6004 m11321(InterfaceC1373 interfaceC1373) {
        C1334 c1334 = AbstractC8834.f24846;
        long j = ((C1599) ((AbstractC1347) ((C8835) ((C1324) interfaceC1373).m2373(c1334)).f24853).getValue()).f4699;
        long j2 = ((C1599) ((AbstractC1347) ((C8835) ((C1324) interfaceC1373).m2373(c1334)).f24854).getValue()).f4699;
        boolean zM2351 = ((C1324) interfaceC1373).m2351(j) | ((C1324) interfaceC1373).m2351(j2);
        C1324 c1324 = (C1324) interfaceC1373;
        Object objM2335 = c1324.m2335();
        if (zM2351 || objM2335 == C1369.f3973) {
            objM2335 = new C6004(j, j2);
            c1324.m2376(objM2335);
        }
        return (C6004) objM2335;
    }
}
