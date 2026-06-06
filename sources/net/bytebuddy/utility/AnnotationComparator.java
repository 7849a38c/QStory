package net.bytebuddy.utility;

import java.lang.annotation.Annotation;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public enum AnnotationComparator implements Comparator<Annotation> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(Annotation annotation, Annotation annotation2) {
        if (annotation == annotation2) {
            return 0;
        }
        return annotation.annotationType().getName().compareTo(annotation2.annotationType().getName());
    }
}
