package p075;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.C4669;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4720;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4728;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4700;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import net.bytebuddy.jar.asm.Opcodes;

/* JADX INFO: renamed from: 飘花落叶言世楪哲苏子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6947 extends AbstractC4720 {

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public ProtoBuf$VersionRequirementTable f18557;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public List f18558;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public List f18559;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public int f18560;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public List f18561;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public ProtoBuf$TypeTable f18562;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public List f18563;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public List f18564;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public List f18565;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public List f18566;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public List f18567;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public List f18568;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public ProtoBuf$Type f18569;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public int f18570;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public List f18571;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public List f18572;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public List f18573;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public List f18574;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f18575;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f18576;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public List f18577;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public List f18578;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f18579;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public int f18580;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static C6947 m12219() {
        C6947 c6947 = new C6947();
        c6947.f18575 = 6;
        List list = Collections.EMPTY_LIST;
        c6947.f18577 = list;
        c6947.f18578 = list;
        c6947.f18568 = list;
        c6947.f18567 = list;
        c6947.f18566 = list;
        c6947.f18565 = list;
        c6947.f18564 = list;
        c6947.f18563 = list;
        c6947.f18574 = list;
        c6947.f18573 = list;
        c6947.f18572 = list;
        c6947.f18571 = list;
        c6947.f18569 = ProtoBuf$Type.getDefaultInstance();
        c6947.f18559 = list;
        c6947.f18562 = ProtoBuf$TypeTable.getDefaultInstance();
        c6947.f18561 = list;
        c6947.f18557 = ProtoBuf$VersionRequirementTable.getDefaultInstance();
        c6947.f18558 = list;
        return c6947;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4716
    public final InterfaceC4700 build() {
        ProtoBuf$Class protoBuf$ClassM12221 = m12221();
        if (protoBuf$ClassM12221.isInitialized()) {
            return protoBuf$ClassM12221;
        }
        throw new UninitializedMessageException(protoBuf$ClassM12221);
    }

    public final Object clone() {
        C6947 c6947M12219 = m12219();
        c6947M12219.m12220(m12221());
        return c6947M12219;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C6947 m12220(ProtoBuf$Class protoBuf$Class) {
        if (protoBuf$Class == ProtoBuf$Class.getDefaultInstance()) {
            return this;
        }
        if (protoBuf$Class.hasFlags()) {
            int flags = protoBuf$Class.getFlags();
            this.f18576 |= 1;
            this.f18575 = flags;
        }
        if (protoBuf$Class.hasFqName()) {
            int fqName = protoBuf$Class.getFqName();
            this.f18576 |= 2;
            this.f18579 = fqName;
        }
        if (protoBuf$Class.hasCompanionObjectName()) {
            int companionObjectName = protoBuf$Class.getCompanionObjectName();
            this.f18576 |= 4;
            this.f18580 = companionObjectName;
        }
        if (!protoBuf$Class.typeParameter_.isEmpty()) {
            if (this.f18577.isEmpty()) {
                this.f18577 = protoBuf$Class.typeParameter_;
                this.f18576 &= -9;
            } else {
                if ((this.f18576 & 8) != 8) {
                    this.f18577 = new ArrayList(this.f18577);
                    this.f18576 |= 8;
                }
                this.f18577.addAll(protoBuf$Class.typeParameter_);
            }
        }
        if (!protoBuf$Class.supertype_.isEmpty()) {
            if (this.f18578.isEmpty()) {
                this.f18578 = protoBuf$Class.supertype_;
                this.f18576 &= -17;
            } else {
                if ((this.f18576 & 16) != 16) {
                    this.f18578 = new ArrayList(this.f18578);
                    this.f18576 |= 16;
                }
                this.f18578.addAll(protoBuf$Class.supertype_);
            }
        }
        if (!protoBuf$Class.supertypeId_.isEmpty()) {
            if (this.f18568.isEmpty()) {
                this.f18568 = protoBuf$Class.supertypeId_;
                this.f18576 &= -33;
            } else {
                if ((this.f18576 & 32) != 32) {
                    this.f18568 = new ArrayList(this.f18568);
                    this.f18576 |= 32;
                }
                this.f18568.addAll(protoBuf$Class.supertypeId_);
            }
        }
        if (!protoBuf$Class.nestedClassName_.isEmpty()) {
            if (this.f18567.isEmpty()) {
                this.f18567 = protoBuf$Class.nestedClassName_;
                this.f18576 &= -65;
            } else {
                if ((this.f18576 & 64) != 64) {
                    this.f18567 = new ArrayList(this.f18567);
                    this.f18576 |= 64;
                }
                this.f18567.addAll(protoBuf$Class.nestedClassName_);
            }
        }
        if (!protoBuf$Class.contextReceiverType_.isEmpty()) {
            if (this.f18566.isEmpty()) {
                this.f18566 = protoBuf$Class.contextReceiverType_;
                this.f18576 &= -129;
            } else {
                if ((this.f18576 & 128) != 128) {
                    this.f18566 = new ArrayList(this.f18566);
                    this.f18576 |= 128;
                }
                this.f18566.addAll(protoBuf$Class.contextReceiverType_);
            }
        }
        if (!protoBuf$Class.contextReceiverTypeId_.isEmpty()) {
            if (this.f18565.isEmpty()) {
                this.f18565 = protoBuf$Class.contextReceiverTypeId_;
                this.f18576 &= -257;
            } else {
                if ((this.f18576 & 256) != 256) {
                    this.f18565 = new ArrayList(this.f18565);
                    this.f18576 |= 256;
                }
                this.f18565.addAll(protoBuf$Class.contextReceiverTypeId_);
            }
        }
        if (!protoBuf$Class.constructor_.isEmpty()) {
            if (this.f18564.isEmpty()) {
                this.f18564 = protoBuf$Class.constructor_;
                this.f18576 &= -513;
            } else {
                if ((this.f18576 & 512) != 512) {
                    this.f18564 = new ArrayList(this.f18564);
                    this.f18576 |= 512;
                }
                this.f18564.addAll(protoBuf$Class.constructor_);
            }
        }
        if (!protoBuf$Class.function_.isEmpty()) {
            if (this.f18563.isEmpty()) {
                this.f18563 = protoBuf$Class.function_;
                this.f18576 &= -1025;
            } else {
                if ((this.f18576 & 1024) != 1024) {
                    this.f18563 = new ArrayList(this.f18563);
                    this.f18576 |= 1024;
                }
                this.f18563.addAll(protoBuf$Class.function_);
            }
        }
        if (!protoBuf$Class.property_.isEmpty()) {
            if (this.f18574.isEmpty()) {
                this.f18574 = protoBuf$Class.property_;
                this.f18576 &= -2049;
            } else {
                if ((this.f18576 & 2048) != 2048) {
                    this.f18574 = new ArrayList(this.f18574);
                    this.f18576 |= 2048;
                }
                this.f18574.addAll(protoBuf$Class.property_);
            }
        }
        if (!protoBuf$Class.typeAlias_.isEmpty()) {
            if (this.f18573.isEmpty()) {
                this.f18573 = protoBuf$Class.typeAlias_;
                this.f18576 &= -4097;
            } else {
                if ((this.f18576 & 4096) != 4096) {
                    this.f18573 = new ArrayList(this.f18573);
                    this.f18576 |= 4096;
                }
                this.f18573.addAll(protoBuf$Class.typeAlias_);
            }
        }
        if (!protoBuf$Class.enumEntry_.isEmpty()) {
            if (this.f18572.isEmpty()) {
                this.f18572 = protoBuf$Class.enumEntry_;
                this.f18576 &= -8193;
            } else {
                if ((this.f18576 & 8192) != 8192) {
                    this.f18572 = new ArrayList(this.f18572);
                    this.f18576 |= 8192;
                }
                this.f18572.addAll(protoBuf$Class.enumEntry_);
            }
        }
        if (!protoBuf$Class.sealedSubclassFqName_.isEmpty()) {
            if (this.f18571.isEmpty()) {
                this.f18571 = protoBuf$Class.sealedSubclassFqName_;
                this.f18576 &= -16385;
            } else {
                if ((this.f18576 & 16384) != 16384) {
                    this.f18571 = new ArrayList(this.f18571);
                    this.f18576 |= 16384;
                }
                this.f18571.addAll(protoBuf$Class.sealedSubclassFqName_);
            }
        }
        if (protoBuf$Class.hasInlineClassUnderlyingPropertyName()) {
            int inlineClassUnderlyingPropertyName = protoBuf$Class.getInlineClassUnderlyingPropertyName();
            this.f18576 |= 32768;
            this.f18570 = inlineClassUnderlyingPropertyName;
        }
        if (protoBuf$Class.hasInlineClassUnderlyingType()) {
            ProtoBuf$Type inlineClassUnderlyingType = protoBuf$Class.getInlineClassUnderlyingType();
            if ((this.f18576 & 65536) != 65536 || this.f18569 == ProtoBuf$Type.getDefaultInstance()) {
                this.f18569 = inlineClassUnderlyingType;
            } else {
                C4669 c4669NewBuilder = ProtoBuf$Type.newBuilder(this.f18569);
                c4669NewBuilder.m9297(inlineClassUnderlyingType);
                this.f18569 = c4669NewBuilder.m9298();
            }
            this.f18576 |= 65536;
        }
        if (protoBuf$Class.hasInlineClassUnderlyingTypeId()) {
            int inlineClassUnderlyingTypeId = protoBuf$Class.getInlineClassUnderlyingTypeId();
            this.f18576 |= 131072;
            this.f18560 = inlineClassUnderlyingTypeId;
        }
        if (!protoBuf$Class.annotation_.isEmpty()) {
            if (this.f18559.isEmpty()) {
                this.f18559 = protoBuf$Class.annotation_;
                this.f18576 &= -262145;
            } else {
                if ((this.f18576 & 262144) != 262144) {
                    this.f18559 = new ArrayList(this.f18559);
                    this.f18576 |= 262144;
                }
                this.f18559.addAll(protoBuf$Class.annotation_);
            }
        }
        if (protoBuf$Class.hasTypeTable()) {
            ProtoBuf$TypeTable typeTable = protoBuf$Class.getTypeTable();
            if ((this.f18576 & Opcodes.ASM8) != 524288 || this.f18562 == ProtoBuf$TypeTable.getDefaultInstance()) {
                this.f18562 = typeTable;
            } else {
                C6952 c6952NewBuilder = ProtoBuf$TypeTable.newBuilder(this.f18562);
                c6952NewBuilder.m12227(typeTable);
                this.f18562 = c6952NewBuilder.m12228();
            }
            this.f18576 |= Opcodes.ASM8;
        }
        if (!protoBuf$Class.versionRequirement_.isEmpty()) {
            if (this.f18561.isEmpty()) {
                this.f18561 = protoBuf$Class.versionRequirement_;
                this.f18576 &= -1048577;
            } else {
                if ((this.f18576 & 1048576) != 1048576) {
                    this.f18561 = new ArrayList(this.f18561);
                    this.f18576 |= 1048576;
                }
                this.f18561.addAll(protoBuf$Class.versionRequirement_);
            }
        }
        if (protoBuf$Class.hasVersionRequirementTable()) {
            ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Class.getVersionRequirementTable();
            if ((this.f18576 & 2097152) != 2097152 || this.f18557 == ProtoBuf$VersionRequirementTable.getDefaultInstance()) {
                this.f18557 = versionRequirementTable;
            } else {
                C6953 c6953NewBuilder = ProtoBuf$VersionRequirementTable.newBuilder(this.f18557);
                c6953NewBuilder.m12229(versionRequirementTable);
                this.f18557 = c6953NewBuilder.m12230();
            }
            this.f18576 |= 2097152;
        }
        if (!protoBuf$Class.compilerPluginData_.isEmpty()) {
            if (this.f18558.isEmpty()) {
                this.f18558 = protoBuf$Class.compilerPluginData_;
                this.f18576 &= -4194305;
            } else {
                if ((this.f18576 & 4194304) != 4194304) {
                    this.f18558 = new ArrayList(this.f18558);
                    this.f18576 |= 4194304;
                }
                this.f18558.addAll(protoBuf$Class.compilerPluginData_);
            }
        }
        m9421(protoBuf$Class);
        this.f13804 = this.f13804.m9411(protoBuf$Class.unknownFields);
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ProtoBuf$Class m12221() {
        ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(this);
        int i = this.f18576;
        int i2 = (i & 1) != 1 ? 0 : 1;
        protoBuf$Class.flags_ = this.f18575;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        protoBuf$Class.fqName_ = this.f18579;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        protoBuf$Class.companionObjectName_ = this.f18580;
        if ((this.f18576 & 8) == 8) {
            this.f18577 = Collections.unmodifiableList(this.f18577);
            this.f18576 &= -9;
        }
        protoBuf$Class.typeParameter_ = this.f18577;
        if ((this.f18576 & 16) == 16) {
            this.f18578 = Collections.unmodifiableList(this.f18578);
            this.f18576 &= -17;
        }
        protoBuf$Class.supertype_ = this.f18578;
        if ((this.f18576 & 32) == 32) {
            this.f18568 = Collections.unmodifiableList(this.f18568);
            this.f18576 &= -33;
        }
        protoBuf$Class.supertypeId_ = this.f18568;
        if ((this.f18576 & 64) == 64) {
            this.f18567 = Collections.unmodifiableList(this.f18567);
            this.f18576 &= -65;
        }
        protoBuf$Class.nestedClassName_ = this.f18567;
        if ((this.f18576 & 128) == 128) {
            this.f18566 = Collections.unmodifiableList(this.f18566);
            this.f18576 &= -129;
        }
        protoBuf$Class.contextReceiverType_ = this.f18566;
        if ((this.f18576 & 256) == 256) {
            this.f18565 = Collections.unmodifiableList(this.f18565);
            this.f18576 &= -257;
        }
        protoBuf$Class.contextReceiverTypeId_ = this.f18565;
        if ((this.f18576 & 512) == 512) {
            this.f18564 = Collections.unmodifiableList(this.f18564);
            this.f18576 &= -513;
        }
        protoBuf$Class.constructor_ = this.f18564;
        if ((this.f18576 & 1024) == 1024) {
            this.f18563 = Collections.unmodifiableList(this.f18563);
            this.f18576 &= -1025;
        }
        protoBuf$Class.function_ = this.f18563;
        if ((this.f18576 & 2048) == 2048) {
            this.f18574 = Collections.unmodifiableList(this.f18574);
            this.f18576 &= -2049;
        }
        protoBuf$Class.property_ = this.f18574;
        if ((this.f18576 & 4096) == 4096) {
            this.f18573 = Collections.unmodifiableList(this.f18573);
            this.f18576 &= -4097;
        }
        protoBuf$Class.typeAlias_ = this.f18573;
        if ((this.f18576 & 8192) == 8192) {
            this.f18572 = Collections.unmodifiableList(this.f18572);
            this.f18576 &= -8193;
        }
        protoBuf$Class.enumEntry_ = this.f18572;
        if ((this.f18576 & 16384) == 16384) {
            this.f18571 = Collections.unmodifiableList(this.f18571);
            this.f18576 &= -16385;
        }
        protoBuf$Class.sealedSubclassFqName_ = this.f18571;
        if ((i & 32768) == 32768) {
            i2 |= 8;
        }
        protoBuf$Class.inlineClassUnderlyingPropertyName_ = this.f18570;
        if ((i & 65536) == 65536) {
            i2 |= 16;
        }
        protoBuf$Class.inlineClassUnderlyingType_ = this.f18569;
        if ((i & 131072) == 131072) {
            i2 |= 32;
        }
        protoBuf$Class.inlineClassUnderlyingTypeId_ = this.f18560;
        if ((this.f18576 & 262144) == 262144) {
            this.f18559 = Collections.unmodifiableList(this.f18559);
            this.f18576 &= -262145;
        }
        protoBuf$Class.annotation_ = this.f18559;
        if ((i & Opcodes.ASM8) == 524288) {
            i2 |= 64;
        }
        protoBuf$Class.typeTable_ = this.f18562;
        if ((this.f18576 & 1048576) == 1048576) {
            this.f18561 = Collections.unmodifiableList(this.f18561);
            this.f18576 &= -1048577;
        }
        protoBuf$Class.versionRequirement_ = this.f18561;
        if ((i & 2097152) == 2097152) {
            i2 |= 128;
        }
        protoBuf$Class.versionRequirementTable_ = this.f18557;
        if ((this.f18576 & 4194304) == 4194304) {
            this.f18558 = Collections.unmodifiableList(this.f18558);
            this.f18576 &= -4194305;
        }
        protoBuf$Class.compilerPluginData_ = this.f18558;
        protoBuf$Class.bitField0_ = i2;
        return protoBuf$Class;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC4728
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final /* bridge */ /* synthetic */ AbstractC4728 mo9280(GeneratedMessageLite generatedMessageLite) {
        m12220((ProtoBuf$Class) generatedMessageLite);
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
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子世楪哲苏兰 r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.PARSER     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            java.lang.Object r3 = r1.mo9282(r3, r4)     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class) r3     // Catch: java.lang.Throwable -> Ld kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> Lf
            r2.m12220(r3)
            return r2
        Ld:
            r3 = move-exception
            goto L19
        Lf:
            r3 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子世楪苏哲兰 r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Ld
            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class) r4     // Catch: java.lang.Throwable -> Ld
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m12220(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p075.C6947.mo9281(kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪世兰苏哲, kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪苏世兰哲):kotlin.reflect.jvm.internal.impl.protobuf.飘花落叶言子楪兰哲苏世");
    }
}
