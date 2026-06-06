package p087;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.AbstractC4338;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p030.InterfaceC6303;
import p052.InterfaceC6539;
import p089.InterfaceC7180;
import p091.C7194;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C7125 implements InterfaceC7187, InterfaceC7116 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final List[] f19070;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String[] f19071;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f19072 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f19073;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7075 f19074;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f19075;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public Map f19076;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean[] f19077;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final InterfaceC5183 f19078;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final InterfaceC5183 f19079;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final InterfaceC5183 f19080;

    public C7125(String str, InterfaceC7075 interfaceC7075, int i) {
        this.f19075 = str;
        this.f19074 = interfaceC7075;
        this.f19073 = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.f19071 = strArr;
        int i4 = this.f19073;
        this.f19070 = new List[i4];
        this.f19077 = new boolean[i4];
        this.f19076 = AbstractC4338.m8781();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f19079 = AbstractC5186.m10211(lazyThreadSafetyMode, new InterfaceC6539(this) { // from class: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏楪兰哲世

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C7125 f19109;

            {
                this.f19109 = this;
            }

            @Override // p052.InterfaceC6539
            public final Object invoke() {
                InterfaceC7180[] interfaceC7180ArrChildSerializers;
                ArrayList arrayList;
                InterfaceC7180[] interfaceC7180ArrTypeParametersSerializers;
                int i5 = i2;
                C7125 c7125 = this.f19109;
                switch (i5) {
                    case 0:
                        InterfaceC7075 interfaceC70752 = c7125.f19074;
                        return (interfaceC70752 == null || (interfaceC7180ArrChildSerializers = interfaceC70752.childSerializers()) == null) ? AbstractC7140.f19107 : interfaceC7180ArrChildSerializers;
                    case 1:
                        InterfaceC7075 interfaceC70753 = c7125.f19074;
                        if (interfaceC70753 == null || (interfaceC7180ArrTypeParametersSerializers = interfaceC70753.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(interfaceC7180ArrTypeParametersSerializers.length);
                            for (InterfaceC7180 interfaceC7180 : interfaceC7180ArrTypeParametersSerializers) {
                                arrayList.add(interfaceC7180.getDescriptor());
                            }
                        }
                        return AbstractC7140.m12388(arrayList);
                    default:
                        return Integer.valueOf(AbstractC7140.m12386(c7125, (InterfaceC7187[]) c7125.f19080.getValue()));
                }
            }
        });
        final int i5 = 1;
        this.f19080 = AbstractC5186.m10211(lazyThreadSafetyMode, new InterfaceC6539(this) { // from class: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏楪兰哲世

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C7125 f19109;

            {
                this.f19109 = this;
            }

            @Override // p052.InterfaceC6539
            public final Object invoke() {
                InterfaceC7180[] interfaceC7180ArrChildSerializers;
                ArrayList arrayList;
                InterfaceC7180[] interfaceC7180ArrTypeParametersSerializers;
                int i52 = i5;
                C7125 c7125 = this.f19109;
                switch (i52) {
                    case 0:
                        InterfaceC7075 interfaceC70752 = c7125.f19074;
                        return (interfaceC70752 == null || (interfaceC7180ArrChildSerializers = interfaceC70752.childSerializers()) == null) ? AbstractC7140.f19107 : interfaceC7180ArrChildSerializers;
                    case 1:
                        InterfaceC7075 interfaceC70753 = c7125.f19074;
                        if (interfaceC70753 == null || (interfaceC7180ArrTypeParametersSerializers = interfaceC70753.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(interfaceC7180ArrTypeParametersSerializers.length);
                            for (InterfaceC7180 interfaceC7180 : interfaceC7180ArrTypeParametersSerializers) {
                                arrayList.add(interfaceC7180.getDescriptor());
                            }
                        }
                        return AbstractC7140.m12388(arrayList);
                    default:
                        return Integer.valueOf(AbstractC7140.m12386(c7125, (InterfaceC7187[]) c7125.f19080.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.f19078 = AbstractC5186.m10211(lazyThreadSafetyMode, new InterfaceC6539(this) { // from class: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏楪兰哲世

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C7125 f19109;

            {
                this.f19109 = this;
            }

            @Override // p052.InterfaceC6539
            public final Object invoke() {
                InterfaceC7180[] interfaceC7180ArrChildSerializers;
                ArrayList arrayList;
                InterfaceC7180[] interfaceC7180ArrTypeParametersSerializers;
                int i52 = i6;
                C7125 c7125 = this.f19109;
                switch (i52) {
                    case 0:
                        InterfaceC7075 interfaceC70752 = c7125.f19074;
                        return (interfaceC70752 == null || (interfaceC7180ArrChildSerializers = interfaceC70752.childSerializers()) == null) ? AbstractC7140.f19107 : interfaceC7180ArrChildSerializers;
                    case 1:
                        InterfaceC7075 interfaceC70753 = c7125.f19074;
                        if (interfaceC70753 == null || (interfaceC7180ArrTypeParametersSerializers = interfaceC70753.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(interfaceC7180ArrTypeParametersSerializers.length);
                            for (InterfaceC7180 interfaceC7180 : interfaceC7180ArrTypeParametersSerializers) {
                                arrayList.add(interfaceC7180.getDescriptor());
                            }
                        }
                        return AbstractC7140.m12388(arrayList);
                    default:
                        return Integer.valueOf(AbstractC7140.m12386(c7125, (InterfaceC7187[]) c7125.f19080.getValue()));
                }
            }
        });
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7125) {
            InterfaceC7187 interfaceC7187 = (InterfaceC7187) obj;
            if (this.f19075.equals(interfaceC7187.mo12356()) && Arrays.equals((InterfaceC7187[]) this.f19080.getValue(), (InterfaceC7187[]) ((C7125) obj).f19080.getValue())) {
                int iMo12354 = interfaceC7187.mo12354();
                int i = this.f19073;
                if (i == iMo12354) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (AbstractC4394.m8917(mo12357(i2).mo12356(), interfaceC7187.mo12357(i2).mo12356()) && AbstractC4394.m8917(mo12357(i2).getKind(), interfaceC7187.mo12357(i2).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p091.InterfaceC7187
    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    @Override // p091.InterfaceC7187
    public AbstractC4921 getKind() {
        return C7194.f19212;
    }

    public int hashCode() {
        return ((Number) this.f19078.getValue()).intValue();
    }

    public String toString() {
        return AbstractC7140.m12393(this);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo12353(int i) {
        return this.f19071[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo12354() {
        return this.f19073;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12355(String str) {
        str.getClass();
        Integer num = (Integer) this.f19076.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p087.InterfaceC7116
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Set mo12379() {
        return this.f19076.keySet();
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12356() {
        return this.f19075;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public InterfaceC7187 mo12357(int i) {
        return ((InterfaceC7180[]) this.f19079.getValue())[i].getDescriptor();
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final List mo12358(int i) {
        List list = this.f19070[i];
        return list == null ? EmptyList.INSTANCE : list;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m12382(InterfaceC6303 interfaceC6303) {
        int i = this.f19072;
        List[] listArr = this.f19070;
        List arrayList = listArr[i];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            listArr[this.f19072] = arrayList;
        }
        arrayList.add(interfaceC6303);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo12359(int i) {
        return this.f19077[i];
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m12383(String str, boolean z) {
        str.getClass();
        int i = this.f19072 + 1;
        this.f19072 = i;
        String[] strArr = this.f19071;
        strArr[i] = str;
        this.f19077[i] = z;
        this.f19070[i] = null;
        if (i == this.f19073 - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.f19076 = map;
        }
    }
}
