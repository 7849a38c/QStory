package p071;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4728;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4699;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4700;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: renamed from: 飘花落叶言世楪哲兰苏子.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6910 extends AbstractC4728 implements InterfaceC4699 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public JvmProtoBuf$JvmMethodSignature f18443;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public JvmProtoBuf$JvmMethodSignature f18444;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public JvmProtoBuf$JvmMethodSignature f18445;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public JvmProtoBuf$JvmMethodSignature f18446;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f18447;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public JvmProtoBuf$JvmFieldSignature f18448;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C6910 m12178() {
        C6910 c6910 = new C6910();
        c6910.f18448 = JvmProtoBuf$JvmFieldSignature.getDefaultInstance();
        c6910.f18444 = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        c6910.f18443 = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        c6910.f18445 = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        c6910.f18446 = JvmProtoBuf$JvmMethodSignature.getDefaultInstance();
        return c6910;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4716
    public final InterfaceC4700 build() {
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignatureM12180 = m12180();
        if (jvmProtoBuf$JvmPropertySignatureM12180.isInitialized()) {
            return jvmProtoBuf$JvmPropertySignatureM12180;
        }
        throw new UninitializedMessageException(jvmProtoBuf$JvmPropertySignatureM12180);
    }

    public final Object clone() {
        C6910 c6910M12178 = m12178();
        c6910M12178.m12179(m12180());
        return c6910M12178;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12179(JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature) {
        if (jvmProtoBuf$JvmPropertySignature == JvmProtoBuf$JvmPropertySignature.getDefaultInstance()) {
            return;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasField()) {
            JvmProtoBuf$JvmFieldSignature field = jvmProtoBuf$JvmPropertySignature.getField();
            if ((this.f18447 & 1) != 1 || this.f18448 == JvmProtoBuf$JvmFieldSignature.getDefaultInstance()) {
                this.f18448 = field;
            } else {
                C6912 c6912NewBuilder = JvmProtoBuf$JvmFieldSignature.newBuilder(this.f18448);
                c6912NewBuilder.m12183(field);
                this.f18448 = c6912NewBuilder.m12184();
            }
            this.f18447 |= 1;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasSyntheticMethod()) {
            JvmProtoBuf$JvmMethodSignature syntheticMethod = jvmProtoBuf$JvmPropertySignature.getSyntheticMethod();
            if ((this.f18447 & 2) != 2 || this.f18444 == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f18444 = syntheticMethod;
            } else {
                C6911 c6911NewBuilder = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f18444);
                c6911NewBuilder.m12181(syntheticMethod);
                this.f18444 = c6911NewBuilder.m12182();
            }
            this.f18447 |= 2;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasGetter()) {
            JvmProtoBuf$JvmMethodSignature getter = jvmProtoBuf$JvmPropertySignature.getGetter();
            if ((this.f18447 & 4) != 4 || this.f18443 == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f18443 = getter;
            } else {
                C6911 c6911NewBuilder2 = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f18443);
                c6911NewBuilder2.m12181(getter);
                this.f18443 = c6911NewBuilder2.m12182();
            }
            this.f18447 |= 4;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasSetter()) {
            JvmProtoBuf$JvmMethodSignature setter = jvmProtoBuf$JvmPropertySignature.getSetter();
            if ((this.f18447 & 8) != 8 || this.f18445 == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f18445 = setter;
            } else {
                C6911 c6911NewBuilder3 = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f18445);
                c6911NewBuilder3.m12181(setter);
                this.f18445 = c6911NewBuilder3.m12182();
            }
            this.f18447 |= 8;
        }
        if (jvmProtoBuf$JvmPropertySignature.hasDelegateMethod()) {
            JvmProtoBuf$JvmMethodSignature delegateMethod = jvmProtoBuf$JvmPropertySignature.getDelegateMethod();
            if ((this.f18447 & 16) != 16 || this.f18446 == JvmProtoBuf$JvmMethodSignature.getDefaultInstance()) {
                this.f18446 = delegateMethod;
            } else {
                C6911 c6911NewBuilder4 = JvmProtoBuf$JvmMethodSignature.newBuilder(this.f18446);
                c6911NewBuilder4.m12181(delegateMethod);
                this.f18446 = c6911NewBuilder4.m12182();
            }
            this.f18447 |= 16;
        }
        this.f13804 = this.f13804.m9411(jvmProtoBuf$JvmPropertySignature.unknownFields);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final JvmProtoBuf$JvmPropertySignature m12180() {
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = new JvmProtoBuf$JvmPropertySignature(this);
        int i = this.f18447;
        int i2 = (i & 1) != 1 ? 0 : 1;
        jvmProtoBuf$JvmPropertySignature.field_ = this.f18448;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        jvmProtoBuf$JvmPropertySignature.syntheticMethod_ = this.f18444;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        jvmProtoBuf$JvmPropertySignature.getter_ = this.f18443;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        jvmProtoBuf$JvmPropertySignature.setter_ = this.f18445;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        jvmProtoBuf$JvmPropertySignature.delegateMethod_ = this.f18446;
        jvmProtoBuf$JvmPropertySignature.bitField0_ = i2;
        return jvmProtoBuf$JvmPropertySignature;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4728
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final /* bridge */ /* synthetic */ AbstractC4728 mo9280(GeneratedMessageLite generatedMessageLite) {
        m12179((JvmProtoBuf$JvmPropertySignature) generatedMessageLite);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4716
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4716 mo9281(kotlin.reflect.jvm.internal.impl.protobuf.C4708 r3, kotlin.reflect.jvm.internal.impl.protobuf.C4725 r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子世楪哲苏兰 r1 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature.PARSER     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            java.lang.Object r3 = r1.mo9282(r3, r4)     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r3 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature) r3     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            r2.m12179(r3)
            return r2
        Ld:
            r3 = move-exception
            goto L19
        Lf:
            r3 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子世楪苏哲兰 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Ld
            kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r4 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature) r4     // Catch: java.lang.Throwable -> Ld
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m12179(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p071.C6910.mo9281(kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪世兰苏哲, kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪苏世兰哲):kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪兰哲苏世");
    }
}
