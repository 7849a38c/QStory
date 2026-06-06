package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.enums.AbstractC4363;
import kotlin.enums.InterfaceC4364;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
final class AbstractBinaryClassAnnotationLoader$PropertyRelatedElement {
    private static final /* synthetic */ InterfaceC4364 $ENTRIES;
    private static final /* synthetic */ AbstractBinaryClassAnnotationLoader$PropertyRelatedElement[] $VALUES;
    public static final AbstractBinaryClassAnnotationLoader$PropertyRelatedElement PROPERTY = new AbstractBinaryClassAnnotationLoader$PropertyRelatedElement("PROPERTY", 0);
    public static final AbstractBinaryClassAnnotationLoader$PropertyRelatedElement BACKING_FIELD = new AbstractBinaryClassAnnotationLoader$PropertyRelatedElement("BACKING_FIELD", 1);
    public static final AbstractBinaryClassAnnotationLoader$PropertyRelatedElement DELEGATE_FIELD = new AbstractBinaryClassAnnotationLoader$PropertyRelatedElement("DELEGATE_FIELD", 2);

    private static final /* synthetic */ AbstractBinaryClassAnnotationLoader$PropertyRelatedElement[] $values() {
        return new AbstractBinaryClassAnnotationLoader$PropertyRelatedElement[]{PROPERTY, BACKING_FIELD, DELEGATE_FIELD};
    }

    static {
        AbstractBinaryClassAnnotationLoader$PropertyRelatedElement[] abstractBinaryClassAnnotationLoader$PropertyRelatedElementArr$values = $values();
        $VALUES = abstractBinaryClassAnnotationLoader$PropertyRelatedElementArr$values;
        $ENTRIES = AbstractC4363.m8876(abstractBinaryClassAnnotationLoader$PropertyRelatedElementArr$values);
    }

    private AbstractBinaryClassAnnotationLoader$PropertyRelatedElement(String str, int i) {
    }

    public static AbstractBinaryClassAnnotationLoader$PropertyRelatedElement valueOf(String str) {
        return (AbstractBinaryClassAnnotationLoader$PropertyRelatedElement) Enum.valueOf(AbstractBinaryClassAnnotationLoader$PropertyRelatedElement.class, str);
    }

    public static AbstractBinaryClassAnnotationLoader$PropertyRelatedElement[] values() {
        return (AbstractBinaryClassAnnotationLoader$PropertyRelatedElement[]) $VALUES.clone();
    }
}
