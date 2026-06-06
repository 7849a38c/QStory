package p070;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC4344;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import p015.C6227;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世楪哲兰子苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6905 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final ProtoBuf$Type m12158(ProtoBuf$Type protoBuf$Type, C6227 c6227) {
        protoBuf$Type.getClass();
        c6227.getClass();
        if (protoBuf$Type.hasFlexibleUpperBound()) {
            return protoBuf$Type.getFlexibleUpperBound();
        }
        if (protoBuf$Type.hasFlexibleUpperBoundId()) {
            return c6227.m11685(protoBuf$Type.getFlexibleUpperBoundId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final ProtoBuf$Type m12159(ProtoBuf$TypeAlias protoBuf$TypeAlias, C6227 c6227) {
        c6227.getClass();
        if (protoBuf$TypeAlias.hasExpandedType()) {
            ProtoBuf$Type expandedType = protoBuf$TypeAlias.getExpandedType();
            expandedType.getClass();
            return expandedType;
        }
        if (protoBuf$TypeAlias.hasExpandedTypeId()) {
            return c6227.m11685(protoBuf$TypeAlias.getExpandedTypeId());
        }
        C5880.m11233("No expandedType in ProtoBuf.TypeAlias");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final List m12160(ProtoBuf$Property protoBuf$Property, C6227 c6227) {
        protoBuf$Property.getClass();
        c6227.getClass();
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Property.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Property.getContextReceiverTypeIdList();
            contextReceiverTypeIdList.getClass();
            contextReceiverTypeList = new ArrayList<>(AbstractC4344.m8832(contextReceiverTypeIdList, 10));
            for (Integer num : contextReceiverTypeIdList) {
                num.getClass();
                contextReceiverTypeList.add(c6227.m11685(num.intValue()));
            }
        }
        return contextReceiverTypeList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final List m12161(ProtoBuf$Function protoBuf$Function, C6227 c6227) {
        protoBuf$Function.getClass();
        c6227.getClass();
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Function.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Function.getContextReceiverTypeIdList();
            contextReceiverTypeIdList.getClass();
            contextReceiverTypeList = new ArrayList<>(AbstractC4344.m8832(contextReceiverTypeIdList, 10));
            for (Integer num : contextReceiverTypeIdList) {
                num.getClass();
                contextReceiverTypeList.add(c6227.m11685(num.intValue()));
            }
        }
        return contextReceiverTypeList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final List m12162(ProtoBuf$Class protoBuf$Class, C6227 c6227) {
        protoBuf$Class.getClass();
        c6227.getClass();
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Class.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Class.getContextReceiverTypeIdList();
            contextReceiverTypeIdList.getClass();
            contextReceiverTypeList = new ArrayList<>(AbstractC4344.m8832(contextReceiverTypeIdList, 10));
            for (Integer num : contextReceiverTypeIdList) {
                num.getClass();
                contextReceiverTypeList.add(c6227.m11685(num.intValue()));
            }
        }
        return contextReceiverTypeList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ProtoBuf$Type m12163(ProtoBuf$Type protoBuf$Type, C6227 c6227) {
        protoBuf$Type.getClass();
        c6227.getClass();
        if (protoBuf$Type.hasAbbreviatedType()) {
            return protoBuf$Type.getAbbreviatedType();
        }
        if (protoBuf$Type.hasAbbreviatedTypeId()) {
            return c6227.m11685(protoBuf$Type.getAbbreviatedTypeId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final ProtoBuf$Type m12164(ProtoBuf$Type.Argument argument, C6227 c6227) {
        c6227.getClass();
        if (argument.hasType()) {
            return argument.getType();
        }
        if (argument.hasTypeId()) {
            return c6227.m11685(argument.getTypeId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final List m12165(ProtoBuf$Class protoBuf$Class, C6227 c6227) {
        protoBuf$Class.getClass();
        c6227.getClass();
        List<ProtoBuf$Type> supertypeList = protoBuf$Class.getSupertypeList();
        if (supertypeList.isEmpty()) {
            supertypeList = null;
        }
        if (supertypeList == null) {
            List<Integer> supertypeIdList = protoBuf$Class.getSupertypeIdList();
            supertypeIdList.getClass();
            supertypeList = new ArrayList<>(AbstractC4344.m8832(supertypeIdList, 10));
            for (Integer num : supertypeIdList) {
                num.getClass();
                supertypeList.add(c6227.m11685(num.intValue()));
            }
        }
        return supertypeList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final List m12166(ProtoBuf$TypeParameter protoBuf$TypeParameter, C6227 c6227) {
        protoBuf$TypeParameter.getClass();
        c6227.getClass();
        List<ProtoBuf$Type> upperBoundList = protoBuf$TypeParameter.getUpperBoundList();
        if (upperBoundList.isEmpty()) {
            upperBoundList = null;
        }
        if (upperBoundList == null) {
            List<Integer> upperBoundIdList = protoBuf$TypeParameter.getUpperBoundIdList();
            upperBoundIdList.getClass();
            upperBoundList = new ArrayList<>(AbstractC4344.m8832(upperBoundIdList, 10));
            for (Integer num : upperBoundIdList) {
                num.getClass();
                upperBoundList.add(c6227.m11685(num.intValue()));
            }
        }
        return upperBoundList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final ProtoBuf$Type m12167(ProtoBuf$ValueParameter protoBuf$ValueParameter, C6227 c6227) {
        c6227.getClass();
        if (protoBuf$ValueParameter.hasVarargElementType()) {
            return protoBuf$ValueParameter.getVarargElementType();
        }
        if (protoBuf$ValueParameter.hasVarargElementTypeId()) {
            return c6227.m11685(protoBuf$ValueParameter.getVarargElementTypeId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final ProtoBuf$Type m12168(ProtoBuf$ValueParameter protoBuf$ValueParameter, C6227 c6227) {
        c6227.getClass();
        if (protoBuf$ValueParameter.hasType()) {
            ProtoBuf$Type type = protoBuf$ValueParameter.getType();
            type.getClass();
            return type;
        }
        if (protoBuf$ValueParameter.hasTypeId()) {
            return c6227.m11685(protoBuf$ValueParameter.getTypeId());
        }
        C5880.m11233("No type in ProtoBuf.ValueParameter");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final ProtoBuf$Type m12169(ProtoBuf$TypeAlias protoBuf$TypeAlias, C6227 c6227) {
        c6227.getClass();
        if (protoBuf$TypeAlias.hasUnderlyingType()) {
            ProtoBuf$Type underlyingType = protoBuf$TypeAlias.getUnderlyingType();
            underlyingType.getClass();
            return underlyingType;
        }
        if (protoBuf$TypeAlias.hasUnderlyingTypeId()) {
            return c6227.m11685(protoBuf$TypeAlias.getUnderlyingTypeId());
        }
        C5880.m11233("No underlyingType in ProtoBuf.TypeAlias");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final ProtoBuf$Type m12170(ProtoBuf$Type protoBuf$Type, C6227 c6227) {
        protoBuf$Type.getClass();
        c6227.getClass();
        if (protoBuf$Type.hasOuterType()) {
            return protoBuf$Type.getOuterType();
        }
        if (protoBuf$Type.hasOuterTypeId()) {
            return c6227.m11685(protoBuf$Type.getOuterTypeId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final ProtoBuf$Type m12171(ProtoBuf$Class protoBuf$Class, C6227 c6227) {
        protoBuf$Class.getClass();
        c6227.getClass();
        if (protoBuf$Class.hasInlineClassUnderlyingType()) {
            return protoBuf$Class.getInlineClassUnderlyingType();
        }
        if (protoBuf$Class.hasInlineClassUnderlyingTypeId()) {
            return c6227.m11685(protoBuf$Class.getInlineClassUnderlyingTypeId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final ProtoBuf$Type m12172(ProtoBuf$Function protoBuf$Function, C6227 c6227) {
        protoBuf$Function.getClass();
        c6227.getClass();
        if (protoBuf$Function.hasReturnType()) {
            ProtoBuf$Type returnType = protoBuf$Function.getReturnType();
            returnType.getClass();
            return returnType;
        }
        if (protoBuf$Function.hasReturnTypeId()) {
            return c6227.m11685(protoBuf$Function.getReturnTypeId());
        }
        C5880.m11233("No returnType in ProtoBuf.Function");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final ProtoBuf$Type m12173(ProtoBuf$Property protoBuf$Property, C6227 c6227) {
        protoBuf$Property.getClass();
        c6227.getClass();
        if (protoBuf$Property.hasReturnType()) {
            ProtoBuf$Type returnType = protoBuf$Property.getReturnType();
            returnType.getClass();
            return returnType;
        }
        if (protoBuf$Property.hasReturnTypeId()) {
            return c6227.m11685(protoBuf$Property.getReturnTypeId());
        }
        C5880.m11233("No returnType in ProtoBuf.Property");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final ProtoBuf$Type m12174(ProtoBuf$Function protoBuf$Function, C6227 c6227) {
        protoBuf$Function.getClass();
        c6227.getClass();
        if (protoBuf$Function.hasReceiverType()) {
            return protoBuf$Function.getReceiverType();
        }
        if (protoBuf$Function.hasReceiverTypeId()) {
            return c6227.m11685(protoBuf$Function.getReceiverTypeId());
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final ProtoBuf$Type m12175(ProtoBuf$Property protoBuf$Property, C6227 c6227) {
        protoBuf$Property.getClass();
        c6227.getClass();
        if (protoBuf$Property.hasReceiverType()) {
            return protoBuf$Property.getReceiverType();
        }
        if (protoBuf$Property.hasReceiverTypeId()) {
            return c6227.m11685(protoBuf$Property.getReceiverTypeId());
        }
        return null;
    }
}
