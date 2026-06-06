package kotlin.reflect.jvm.internal.impl.km.jvm;

import androidx.profileinstaller.C2444;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.km.internal.AbstractC4507;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import p015.C6227;
import p067.C6881;
import p067.C6889;
import p070.C6902;
import p175.AbstractC7734;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.jvm.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4521 extends AbstractC7734 {
    public C4521(Metadata metadata) {
        String[] strArrD1 = metadata.d1();
        strArrD1 = strArrD1.length == 0 ? null : strArrD1;
        if (strArrD1 != null) {
            Pair pairM12146 = C6889.m12146(strArrD1, metadata.d2());
            C6881 c6881 = (C6881) pairM12146.component1();
            ProtoBuf$Function protoBuf$Function = (ProtoBuf$Function) pairM12146.component2();
            boolean z = new C4516(metadata.mv()).compareTo(new C4516(1, 4, 0)) < 0;
            protoBuf$Function.getClass();
            c6881.getClass();
            ProtoBuf$TypeTable typeTable = protoBuf$Function.getTypeTable();
            typeTable.getClass();
            AbstractC4507.m9112(protoBuf$Function, new C2444(c6881, new C6227(typeTable), C6902.f18425, z, (List) null, 48));
        }
        new C4516(metadata.mv());
        metadata.xi();
    }
}
