package org.apache.commons.io.filefilter;

import bsh.C2663;
import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import p359.AbstractC8922;
import p359.C8919;
import p359.C8920;
import p359.C8921;
import p359.InterfaceC8918;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class OrFileFilter extends AbstractC8922 implements Serializable {
    private static final long serialVersionUID = 5767770777065432721L;
    private final List<InterfaceC8918> fileFilters;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrFileFilter(InterfaceC8918... interfaceC8918Arr) {
        this(interfaceC8918Arr.length);
        Objects.requireNonNull(interfaceC8918Arr, "fileFilters");
        addFileFilter(interfaceC8918Arr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$accept$0(File file, InterfaceC8918 interfaceC8918) {
        return interfaceC8918.accept(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$accept$1(File file, String str, InterfaceC8918 interfaceC8918) {
        return interfaceC8918.accept(file, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$accept$2(Path path, BasicFileAttributes basicFileAttributes, InterfaceC8918 interfaceC8918) {
        return interfaceC8918.accept(path, basicFileAttributes) == FileVisitResult.CONTINUE;
    }

    @Override // p359.InterfaceC8918
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return AbstractC8922.toDefaultFileVisitResult(this.fileFilters.stream().anyMatch(new C8921(path, basicFileAttributes, 1)));
    }

    public void addFileFilter(InterfaceC8918... interfaceC8918Arr) {
        Objects.requireNonNull(interfaceC8918Arr, "fileFilters");
        Stream.of((Object[]) interfaceC8918Arr).forEach(new C2663(this, 6));
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 and(InterfaceC8918 interfaceC8918) {
        return new AndFileFilter(this, interfaceC8918);
    }

    public List<InterfaceC8918> getFileFilters() {
        return Collections.unmodifiableList(this.fileFilters);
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

    public boolean removeFileFilter(InterfaceC8918 interfaceC8918) {
        return this.fileFilters.remove(interfaceC8918);
    }

    public void setFileFilters(List<InterfaceC8918> list) {
        this.fileFilters.clear();
        List<InterfaceC8918> list2 = this.fileFilters;
        Objects.requireNonNull(list, "fileFilters");
        list2.addAll(list);
    }

    @Override // p359.AbstractC8922
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(");
        append(this.fileFilters, sb);
        sb.append(")");
        return sb.toString();
    }

    private OrFileFilter(ArrayList<InterfaceC8918> arrayList) {
        Objects.requireNonNull(arrayList, "initialList");
        this.fileFilters = arrayList;
    }

    private OrFileFilter(int i) {
        this((ArrayList<InterfaceC8918>) new ArrayList(i));
    }

    public OrFileFilter() {
        this(0);
    }

    public OrFileFilter(InterfaceC8918 interfaceC8918, InterfaceC8918 interfaceC89182) {
        this(2);
        addFileFilter(interfaceC8918);
        addFileFilter(interfaceC89182);
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.fileFilters.stream().anyMatch(new C8919(str, file, 1));
    }

    public void addFileFilter(InterfaceC8918 interfaceC8918) {
        List<InterfaceC8918> list = this.fileFilters;
        Objects.requireNonNull(interfaceC8918, "fileFilter");
        list.add(interfaceC8918);
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FileFilter
    public boolean accept(File file) {
        return this.fileFilters.stream().anyMatch(new C8920(file, 1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrFileFilter(List<InterfaceC8918> list) {
        this((ArrayList<InterfaceC8918>) new ArrayList(list));
        Objects.requireNonNull(list, "fileFilters");
    }
}
