package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import net.bytebuddy.asm.Advice;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8516 extends AbstractC8499 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public final char[] f23648;

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public final char[] f23649;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final byte[] f23650;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final byte[] f23651;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final byte[] f23652;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final byte[] f23653;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final char[] f23654;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final char[] f23655;

    public AbstractC8516(String str, int i, long j, String str2, String str3, Class cls, Class cls2, Field field, Method method) {
        super(str, i, j, str2, null, str3, cls, cls2, field, method);
        byte[] bArr = this.f23606;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 4);
        byte[] bArr2 = this.f23606;
        bArrCopyOf[bArr2.length] = 116;
        bArrCopyOf[bArr2.length + 1] = 114;
        bArrCopyOf[bArr2.length + 2] = 117;
        bArrCopyOf[bArr2.length + 3] = 101;
        this.f23651 = bArrCopyOf;
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length + 5);
        byte[] bArr3 = this.f23606;
        bArrCopyOf2[bArr3.length] = 102;
        bArrCopyOf2[bArr3.length + 1] = 97;
        bArrCopyOf2[bArr3.length + 2] = 108;
        bArrCopyOf2[bArr3.length + 3] = 115;
        bArrCopyOf2[bArr3.length + 4] = 101;
        this.f23650 = bArrCopyOf2;
        byte[] bArrCopyOf3 = Arrays.copyOf(bArr3, bArr3.length + 1);
        byte[] bArr4 = this.f23606;
        bArrCopyOf3[bArr4.length] = 49;
        this.f23653 = bArrCopyOf3;
        byte[] bArrCopyOf4 = Arrays.copyOf(bArr4, bArr4.length + 1);
        bArrCopyOf4[this.f23606.length] = 48;
        this.f23652 = bArrCopyOf4;
        char[] cArr = this.f23605;
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + 4);
        char[] cArr2 = this.f23605;
        cArrCopyOf[cArr2.length] = Advice.OffsetMapping.ForOrigin.Renderer.ForTypeName.SYMBOL;
        cArrCopyOf[cArr2.length + 1] = Advice.OffsetMapping.ForOrigin.Renderer.ForReturnTypeName.SYMBOL;
        cArrCopyOf[cArr2.length + 2] = 'u';
        cArrCopyOf[cArr2.length + 3] = 'e';
        this.f23648 = cArrCopyOf;
        char[] cArrCopyOf2 = Arrays.copyOf(cArr2, cArr2.length + 5);
        char[] cArr3 = this.f23605;
        cArrCopyOf2[cArr3.length] = 'f';
        cArrCopyOf2[cArr3.length + 1] = 'a';
        cArrCopyOf2[cArr3.length + 2] = 'l';
        cArrCopyOf2[cArr3.length + 3] = Advice.OffsetMapping.ForOrigin.Renderer.ForJavaSignature.SYMBOL;
        cArrCopyOf2[cArr3.length + 4] = 'e';
        this.f23649 = cArrCopyOf2;
        char[] cArrCopyOf3 = Arrays.copyOf(cArr3, cArr3.length + 1);
        char[] cArr4 = this.f23605;
        cArrCopyOf3[cArr4.length] = '1';
        this.f23655 = cArrCopyOf3;
        char[] cArrCopyOf4 = Arrays.copyOf(cArr4, cArr4.length + 1);
        cArrCopyOf4[this.f23605.length] = '0';
        this.f23654 = cArrCopyOf4;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC8528 mo13973(AbstractC2896 abstractC2896, Class cls) {
        return cls == this.f23624 ? C8493.f23588 : abstractC2896.m6031(cls);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final void m14069(AbstractC2896 abstractC2896, boolean z) {
        long jM6032 = abstractC2896.m6032(this.f23618);
        if ((JSONWriter$Feature.WriteNonStringValueAsString.mask & jM6032) != 0) {
            m14057(abstractC2896);
            abstractC2896.mo5972(z ? "true" : "false");
        } else if (abstractC2896.f9174) {
            abstractC2896.mo5929((jM6032 & JSONWriter$Feature.WriteBooleanAsNumber.mask) != 0 ? z ? this.f23653 : this.f23652 : z ? this.f23651 : this.f23650);
        } else if (abstractC2896.f9175) {
            abstractC2896.mo5921((jM6032 & JSONWriter$Feature.WriteBooleanAsNumber.mask) != 0 ? z ? this.f23655 : this.f23654 : z ? this.f23648 : this.f23649);
        } else {
            m14057(abstractC2896);
            abstractC2896.mo5944(z);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        Boolean bool = (Boolean) mo13974(obj);
        if (bool == null) {
            abstractC2896.mo5922();
        } else {
            abstractC2896.mo5944(bool.booleanValue());
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        try {
            Boolean bool = (Boolean) mo13974(obj);
            long j = this.f23618;
            if (bool == null) {
                long j2 = j | abstractC2896.f9176.f9151;
                long j3 = JSONWriter$Feature.WriteNulls.mask | JSONWriter$Feature.NullAsDefaultValue.mask;
                JSONWriter$Feature jSONWriter$Feature = JSONWriter$Feature.WriteNullBooleanAsFalse;
                if (((j3 | jSONWriter$Feature.mask) & j2) != 0) {
                    m14057(abstractC2896);
                    if ((j2 & jSONWriter$Feature.mask) != 0) {
                        abstractC2896.mo5944(false);
                        return true;
                    }
                    abstractC2896.m6022();
                    return true;
                }
            } else if (this.f23624 != Boolean.TYPE || bool.booleanValue() || (abstractC2896.m6032(j) & JSONWriter$Feature.NotWriteDefaultValue.mask) == 0) {
                m14069(abstractC2896, bool.booleanValue());
                return true;
            }
        } catch (RuntimeException e) {
            if (!abstractC2896.m6026()) {
                throw e;
            }
        }
        return false;
    }
}
