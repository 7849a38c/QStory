package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import p359.AbstractC8922;
import p359.InterfaceC8918;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class NotFileFilter extends AbstractC8922 implements Serializable {
    private static final long serialVersionUID = 6131563330944994230L;
    private final InterfaceC8918 filter;

    public NotFileFilter(InterfaceC8918 interfaceC8918) {
        Objects.requireNonNull(interfaceC8918, "filter");
        this.filter = interfaceC8918;
    }

    private FileVisitResult not(FileVisitResult fileVisitResult) {
        FileVisitResult fileVisitResult2 = FileVisitResult.CONTINUE;
        return fileVisitResult == fileVisitResult2 ? FileVisitResult.TERMINATE : fileVisitResult2;
    }

    @Override // p359.InterfaceC8918
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return not(this.filter.accept(path, basicFileAttributes));
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 and(InterfaceC8918 interfaceC8918) {
        return new AndFileFilter(this, interfaceC8918);
    }

    @Override // p359.InterfaceC8918, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 negate() {
        return new NotFileFilter(this);
    }

    public InterfaceC8918 or(InterfaceC8918 interfaceC8918) {
        return new OrFileFilter(this, interfaceC8918);
    }

    @Override // p359.AbstractC8922
    public String toString() {
        return "NOT (" + this.filter.toString() + ")";
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return !this.filter.accept(file, str);
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FileFilter
    public boolean accept(File file) {
        return !this.filter.accept(file);
    }
}
