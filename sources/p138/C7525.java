package p138;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: 飘花落叶言子兰哲苏楪世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7525 extends ClassLoader {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ConcurrentHashMap f20409;

    public C7525(ClassLoader classLoader) {
        super(classLoader);
        this.f20409 = new ConcurrentHashMap();
    }

    @Override // java.lang.ClassLoader
    public final Class findClass(String str) throws ClassNotFoundException {
        Class cls = (Class) this.f20409.get(str);
        if (cls != null) {
            return cls;
        }
        throw new ClassNotFoundException(str);
    }
}
