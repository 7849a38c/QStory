package net.bytebuddy.utility;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public enum TypeComparator implements Comparator<Class<?>> {
    INSTANCE;

    @Override // java.util.Comparator
    public int compare(Class<?> cls, Class<?> cls2) {
        if (cls == cls2) {
            return 0;
        }
        return cls.getName().compareTo(cls2.getName());
    }
}
