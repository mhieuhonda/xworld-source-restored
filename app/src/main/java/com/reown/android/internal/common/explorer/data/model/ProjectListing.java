package com.reown.android.internal.common.explorer.data.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/ProjectListing;", "", "projects", "", "Lcom/reown/android/internal/common/explorer/data/model/Project;", "count", "", "<init>", "(Ljava/util/List;I)V", "getProjects", "()Ljava/util/List;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProjectListing {
    private final int count;

    @NotNull
    private final List<Project> projects;

    public ProjectListing(@NotNull List<Project> projects, int i10) {
        Intrinsics.checkNotNullParameter(projects, "projects");
        this.projects = projects;
        this.count = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProjectListing copy$default(ProjectListing projectListing, List list, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = projectListing.projects;
        }
        if ((i11 & 2) != 0) {
            i10 = projectListing.count;
        }
        return projectListing.copy(list, i10);
    }

    @NotNull
    public final List<Project> component1() {
        return this.projects;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final ProjectListing copy(@NotNull List<Project> projects, int count) {
        Intrinsics.checkNotNullParameter(projects, "projects");
        return new ProjectListing(projects, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProjectListing)) {
            return false;
        }
        ProjectListing projectListing = (ProjectListing) other;
        return Intrinsics.areEqual(this.projects, projectListing.projects) && this.count == projectListing.count;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<Project> getProjects() {
        return this.projects;
    }

    public int hashCode() {
        return (this.projects.hashCode() * 31) + this.count;
    }

    @NotNull
    public String toString() {
        return "ProjectListing(projects=" + this.projects + ", count=" + this.count + ")";
    }
}
