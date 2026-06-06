package kotlinx.serialization.protobuf.internal;

import androidx.collection.C0276;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3064;
import io.ktor.util.C4210;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlinx.serialization.SerializationException;
import p030.C6304;
import p030.InterfaceC6303;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.protobuf.internal.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5529 extends C5520 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public boolean f15275;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public boolean f15276;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final long f15277;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5529(C6304 c6304, C5524 c5524, long j, InterfaceC7187 interfaceC7187) {
        super(c6304, c5524, interfaceC7187);
        interfaceC7187.getClass();
        this.f15277 = j;
    }

    @Override // kotlinx.serialization.protobuf.internal.C5520
    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏 */
    public final String mo10718(long j) {
        Object next;
        String strMo12356;
        if (j != 19501) {
            return super.mo10718(j);
        }
        C1245 c1245 = this.f15263.f17385;
        int i = (int) (this.f15277 & 2147483647L);
        InterfaceC7187 interfaceC7187 = this.f15257;
        interfaceC7187.getClass();
        c1245.getClass();
        Iterator it = AbstractC3064.m6763(interfaceC7187, c1245).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((int) (AbstractC3064.m6767((InterfaceC7187) next, 0) & 2147483647L)) == i) {
                break;
            }
        }
        InterfaceC7187 interfaceC71872 = (InterfaceC7187) next;
        if (interfaceC71872 != null && (strMo12356 = interfaceC71872.mo12356()) != null) {
            return strMo12356;
        }
        throw new SerializationException("Cannot find a subclass of " + interfaceC7187.mo12356() + " annotated with @ProtoNumber(" + i + ").");
    }

    @Override // kotlinx.serialization.protobuf.internal.C5520
    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰世苏 */
    public final long mo10704(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        if (i == 0) {
            return 19501L;
        }
        return AbstractC3064.m6767(interfaceC7187, 0);
    }

    @Override // kotlinx.serialization.protobuf.internal.C5520, p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7185 mo6876(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        if (interfaceC7187.equals(this.f15257)) {
            return this;
        }
        C5526 c5526 = new C5526(this.f15263, this.f15258, interfaceC7187);
        if (interfaceC7187.mo12354() != 1) {
            C4210.m8610(interfaceC7187.mo12354(), interfaceC7187.mo12356(), " should contain only 1 element, but get ", "Implementation of oneOf type ");
            return null;
        }
        List listMo12358 = interfaceC7187.mo12358(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo12358) {
            if (obj instanceof InterfaceC6303) {
                arrayList.add(obj);
            }
        }
        InterfaceC6303 interfaceC6303 = (InterfaceC6303) AbstractC4343.m8815(arrayList);
        if (interfaceC6303 != null) {
            interfaceC6303.number();
            return c5526;
        }
        C0276.m848(interfaceC7187.mo12356(), "Implementation of oneOf type ", " should have @ProtoNumber annotation");
        return null;
    }

    @Override // kotlinx.serialization.protobuf.internal.C5520, p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final int mo10672(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        if (!this.f15276) {
            this.f15276 = true;
            return 0;
        }
        if (this.f15275) {
            return -1;
        }
        this.f15275 = true;
        return 1;
    }
}
