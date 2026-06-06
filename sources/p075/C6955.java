package p075;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.C4669;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4720;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4728;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4700;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: renamed from: 飘花落叶言世楪哲苏子兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6955 extends AbstractC4720 {

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public List f18601;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public List f18602;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public List f18603;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public List f18604;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public int f18605;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public ProtoBuf$Type f18606;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public List f18607;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public List f18608;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public List f18609;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public ProtoBuf$Contract f18610;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public List f18611;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public ProtoBuf$TypeTable f18612;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public List f18613;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f18614;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f18615;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public ProtoBuf$Type f18616;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public int f18617;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f18618;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public int f18619;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static C6955 m12240() {
        C6955 c6955 = new C6955();
        c6955.f18614 = 6;
        c6955.f18618 = 6;
        c6955.f18616 = ProtoBuf$Type.getDefaultInstance();
        List list = Collections.EMPTY_LIST;
        c6955.f18607 = list;
        c6955.f18606 = ProtoBuf$Type.getDefaultInstance();
        c6955.f18604 = list;
        c6955.f18603 = list;
        c6955.f18602 = list;
        c6955.f18613 = list;
        c6955.f18612 = ProtoBuf$TypeTable.getDefaultInstance();
        c6955.f18611 = list;
        c6955.f18610 = ProtoBuf$Contract.getDefaultInstance();
        c6955.f18609 = list;
        c6955.f18608 = list;
        c6955.f18601 = list;
        return c6955;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4716
    public final InterfaceC4700 build() {
        ProtoBuf$Function protoBuf$FunctionM12242 = m12242();
        if (protoBuf$FunctionM12242.isInitialized()) {
            return protoBuf$FunctionM12242;
        }
        throw new UninitializedMessageException(protoBuf$FunctionM12242);
    }

    public final Object clone() {
        C6955 c6955M12240 = m12240();
        c6955M12240.m12241(m12242());
        return c6955M12240;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m12241(ProtoBuf$Function protoBuf$Function) {
        if (protoBuf$Function == ProtoBuf$Function.getDefaultInstance()) {
            return;
        }
        if (protoBuf$Function.hasFlags()) {
            int flags = protoBuf$Function.getFlags();
            this.f18615 |= 1;
            this.f18614 = flags;
        }
        if (protoBuf$Function.hasOldFlags()) {
            int oldFlags = protoBuf$Function.getOldFlags();
            this.f18615 |= 2;
            this.f18618 = oldFlags;
        }
        if (protoBuf$Function.hasName()) {
            int name = protoBuf$Function.getName();
            this.f18615 |= 4;
            this.f18619 = name;
        }
        if (protoBuf$Function.hasReturnType()) {
            ProtoBuf$Type returnType = protoBuf$Function.getReturnType();
            if ((this.f18615 & 8) != 8 || this.f18616 == ProtoBuf$Type.getDefaultInstance()) {
                this.f18616 = returnType;
            } else {
                C4669 c4669NewBuilder = ProtoBuf$Type.newBuilder(this.f18616);
                c4669NewBuilder.m9297(returnType);
                this.f18616 = c4669NewBuilder.m9298();
            }
            this.f18615 |= 8;
        }
        if (protoBuf$Function.hasReturnTypeId()) {
            int returnTypeId = protoBuf$Function.getReturnTypeId();
            this.f18615 |= 16;
            this.f18617 = returnTypeId;
        }
        if (!protoBuf$Function.typeParameter_.isEmpty()) {
            if (this.f18607.isEmpty()) {
                this.f18607 = protoBuf$Function.typeParameter_;
                this.f18615 &= -33;
            } else {
                if ((this.f18615 & 32) != 32) {
                    this.f18607 = new ArrayList(this.f18607);
                    this.f18615 |= 32;
                }
                this.f18607.addAll(protoBuf$Function.typeParameter_);
            }
        }
        if (protoBuf$Function.hasReceiverType()) {
            ProtoBuf$Type receiverType = protoBuf$Function.getReceiverType();
            if ((this.f18615 & 64) != 64 || this.f18606 == ProtoBuf$Type.getDefaultInstance()) {
                this.f18606 = receiverType;
            } else {
                C4669 c4669NewBuilder2 = ProtoBuf$Type.newBuilder(this.f18606);
                c4669NewBuilder2.m9297(receiverType);
                this.f18606 = c4669NewBuilder2.m9298();
            }
            this.f18615 |= 64;
        }
        if (protoBuf$Function.hasReceiverTypeId()) {
            int receiverTypeId = protoBuf$Function.getReceiverTypeId();
            this.f18615 |= 128;
            this.f18605 = receiverTypeId;
        }
        if (!protoBuf$Function.contextReceiverType_.isEmpty()) {
            if (this.f18604.isEmpty()) {
                this.f18604 = protoBuf$Function.contextReceiverType_;
                this.f18615 &= -257;
            } else {
                if ((this.f18615 & 256) != 256) {
                    this.f18604 = new ArrayList(this.f18604);
                    this.f18615 |= 256;
                }
                this.f18604.addAll(protoBuf$Function.contextReceiverType_);
            }
        }
        if (!protoBuf$Function.contextReceiverTypeId_.isEmpty()) {
            if (this.f18603.isEmpty()) {
                this.f18603 = protoBuf$Function.contextReceiverTypeId_;
                this.f18615 &= -513;
            } else {
                if ((this.f18615 & 512) != 512) {
                    this.f18603 = new ArrayList(this.f18603);
                    this.f18615 |= 512;
                }
                this.f18603.addAll(protoBuf$Function.contextReceiverTypeId_);
            }
        }
        if (!protoBuf$Function.contextParameter_.isEmpty()) {
            if (this.f18602.isEmpty()) {
                this.f18602 = protoBuf$Function.contextParameter_;
                this.f18615 &= -1025;
            } else {
                if ((this.f18615 & 1024) != 1024) {
                    this.f18602 = new ArrayList(this.f18602);
                    this.f18615 |= 1024;
                }
                this.f18602.addAll(protoBuf$Function.contextParameter_);
            }
        }
        if (!protoBuf$Function.valueParameter_.isEmpty()) {
            if (this.f18613.isEmpty()) {
                this.f18613 = protoBuf$Function.valueParameter_;
                this.f18615 &= -2049;
            } else {
                if ((this.f18615 & 2048) != 2048) {
                    this.f18613 = new ArrayList(this.f18613);
                    this.f18615 |= 2048;
                }
                this.f18613.addAll(protoBuf$Function.valueParameter_);
            }
        }
        if (protoBuf$Function.hasTypeTable()) {
            ProtoBuf$TypeTable typeTable = protoBuf$Function.getTypeTable();
            if ((this.f18615 & 4096) != 4096 || this.f18612 == ProtoBuf$TypeTable.getDefaultInstance()) {
                this.f18612 = typeTable;
            } else {
                C6952 c6952NewBuilder = ProtoBuf$TypeTable.newBuilder(this.f18612);
                c6952NewBuilder.m12227(typeTable);
                this.f18612 = c6952NewBuilder.m12228();
            }
            this.f18615 |= 4096;
        }
        if (!protoBuf$Function.versionRequirement_.isEmpty()) {
            if (this.f18611.isEmpty()) {
                this.f18611 = protoBuf$Function.versionRequirement_;
                this.f18615 &= -8193;
            } else {
                if ((this.f18615 & 8192) != 8192) {
                    this.f18611 = new ArrayList(this.f18611);
                    this.f18615 |= 8192;
                }
                this.f18611.addAll(protoBuf$Function.versionRequirement_);
            }
        }
        if (protoBuf$Function.hasContract()) {
            ProtoBuf$Contract contract = protoBuf$Function.getContract();
            if ((this.f18615 & 16384) != 16384 || this.f18610 == ProtoBuf$Contract.getDefaultInstance()) {
                this.f18610 = contract;
            } else {
                C6944 c6944NewBuilder = ProtoBuf$Contract.newBuilder(this.f18610);
                c6944NewBuilder.m12213(contract);
                this.f18610 = c6944NewBuilder.m12214();
            }
            this.f18615 |= 16384;
        }
        if (!protoBuf$Function.compilerPluginData_.isEmpty()) {
            if (this.f18609.isEmpty()) {
                this.f18609 = protoBuf$Function.compilerPluginData_;
                this.f18615 &= -32769;
            } else {
                if ((this.f18615 & 32768) != 32768) {
                    this.f18609 = new ArrayList(this.f18609);
                    this.f18615 |= 32768;
                }
                this.f18609.addAll(protoBuf$Function.compilerPluginData_);
            }
        }
        if (!protoBuf$Function.annotation_.isEmpty()) {
            if (this.f18608.isEmpty()) {
                this.f18608 = protoBuf$Function.annotation_;
                this.f18615 &= -65537;
            } else {
                if ((this.f18615 & 65536) != 65536) {
                    this.f18608 = new ArrayList(this.f18608);
                    this.f18615 |= 65536;
                }
                this.f18608.addAll(protoBuf$Function.annotation_);
            }
        }
        if (!protoBuf$Function.extensionReceiverAnnotation_.isEmpty()) {
            if (this.f18601.isEmpty()) {
                this.f18601 = protoBuf$Function.extensionReceiverAnnotation_;
                this.f18615 &= -131073;
            } else {
                if ((this.f18615 & 131072) != 131072) {
                    this.f18601 = new ArrayList(this.f18601);
                    this.f18615 |= 131072;
                }
                this.f18601.addAll(protoBuf$Function.extensionReceiverAnnotation_);
            }
        }
        m9421(protoBuf$Function);
        this.f13804 = this.f13804.m9411(protoBuf$Function.unknownFields);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ProtoBuf$Function m12242() {
        ProtoBuf$Function protoBuf$Function = new ProtoBuf$Function(this);
        int i = this.f18615;
        int i2 = (i & 1) != 1 ? 0 : 1;
        protoBuf$Function.flags_ = this.f18614;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        protoBuf$Function.oldFlags_ = this.f18618;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        protoBuf$Function.name_ = this.f18619;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        protoBuf$Function.returnType_ = this.f18616;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        protoBuf$Function.returnTypeId_ = this.f18617;
        if ((this.f18615 & 32) == 32) {
            this.f18607 = Collections.unmodifiableList(this.f18607);
            this.f18615 &= -33;
        }
        protoBuf$Function.typeParameter_ = this.f18607;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        protoBuf$Function.receiverType_ = this.f18606;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        protoBuf$Function.receiverTypeId_ = this.f18605;
        if ((this.f18615 & 256) == 256) {
            this.f18604 = Collections.unmodifiableList(this.f18604);
            this.f18615 &= -257;
        }
        protoBuf$Function.contextReceiverType_ = this.f18604;
        if ((this.f18615 & 512) == 512) {
            this.f18603 = Collections.unmodifiableList(this.f18603);
            this.f18615 &= -513;
        }
        protoBuf$Function.contextReceiverTypeId_ = this.f18603;
        if ((this.f18615 & 1024) == 1024) {
            this.f18602 = Collections.unmodifiableList(this.f18602);
            this.f18615 &= -1025;
        }
        protoBuf$Function.contextParameter_ = this.f18602;
        if ((this.f18615 & 2048) == 2048) {
            this.f18613 = Collections.unmodifiableList(this.f18613);
            this.f18615 &= -2049;
        }
        protoBuf$Function.valueParameter_ = this.f18613;
        if ((i & 4096) == 4096) {
            i2 |= 128;
        }
        protoBuf$Function.typeTable_ = this.f18612;
        if ((this.f18615 & 8192) == 8192) {
            this.f18611 = Collections.unmodifiableList(this.f18611);
            this.f18615 &= -8193;
        }
        protoBuf$Function.versionRequirement_ = this.f18611;
        if ((i & 16384) == 16384) {
            i2 |= 256;
        }
        protoBuf$Function.contract_ = this.f18610;
        if ((this.f18615 & 32768) == 32768) {
            this.f18609 = Collections.unmodifiableList(this.f18609);
            this.f18615 &= -32769;
        }
        protoBuf$Function.compilerPluginData_ = this.f18609;
        if ((this.f18615 & 65536) == 65536) {
            this.f18608 = Collections.unmodifiableList(this.f18608);
            this.f18615 &= -65537;
        }
        protoBuf$Function.annotation_ = this.f18608;
        if ((this.f18615 & 131072) == 131072) {
            this.f18601 = Collections.unmodifiableList(this.f18601);
            this.f18615 &= -131073;
        }
        protoBuf$Function.extensionReceiverAnnotation_ = this.f18601;
        protoBuf$Function.bitField0_ = i2;
        return protoBuf$Function;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4728
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final /* bridge */ /* synthetic */ AbstractC4728 mo9280(GeneratedMessageLite generatedMessageLite) {
        m12241((ProtoBuf$Function) generatedMessageLite);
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
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子世楪哲苏兰 r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function.PARSER     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            java.lang.Object r3 = r1.mo9282(r3, r4)     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function) r3     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            r2.m12241(r3)
            return r2
        Ld:
            r3 = move-exception
            goto L19
        Lf:
            r3 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子世楪苏哲兰 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Ld
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function) r4     // Catch: java.lang.Throwable -> Ld
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m12241(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p075.C6955.mo9281(kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪世兰苏哲, kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪苏世兰哲):kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪兰哲苏世");
    }
}
