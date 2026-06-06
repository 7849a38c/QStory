package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import p359.AbstractC8922;
import p359.InterfaceC8918;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class SymbolicLinkFileFilter extends AbstractC8922 implements Serializable {
    public static final SymbolicLinkFileFilter INSTANCE = new SymbolicLinkFileFilter();
    private static final long serialVersionUID = 1;

    public SymbolicLinkFileFilter() {
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FileFilter
    public boolean accept(File file) {
        return isSymbolicLink(file.toPath());
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 and(InterfaceC8918 interfaceC8918) {
        return new AndFileFilter(this, interfaceC8918);
    }

    public boolean isSymbolicLink(Path path) {
        return Files.isSymbolicLink(path);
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

    public SymbolicLinkFileFilter(FileVisitResult fileVisitResult, FileVisitResult fileVisitResult2) {
        super(fileVisitResult, fileVisitResult2);
    }

    @Override // p359.InterfaceC8918
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return toFileVisitResult(isSymbolicLink(path));
    }
}
