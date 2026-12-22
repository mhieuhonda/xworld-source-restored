package com.reown.android.internal.common.explorer.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/ProjectListingDTO;", "", "projects", "", "", "Lcom/reown/android/internal/common/explorer/data/network/model/ProjectDTO;", "count", "", "total", "<init>", "(Ljava/util/Map;II)V", "getProjects", "()Ljava/util/Map;", "getCount", "()I", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProjectListingDTO {
    private final int count;

    @NotNull
    private final Map<String, ProjectDTO> projects;
    private final int total;

    public ProjectListingDTO(@Json(name = "projects") @NotNull Map<String, ProjectDTO> projects, @Json(name = "count") int i10, @Json(name = "total") int i11) {
        Intrinsics.checkNotNullParameter(projects, "projects");
        this.projects = projects;
        this.count = i10;
        this.total = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProjectListingDTO copy$default(ProjectListingDTO projectListingDTO, Map map, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            map = projectListingDTO.projects;
        }
        if ((i12 & 2) != 0) {
            i10 = projectListingDTO.count;
        }
        if ((i12 & 4) != 0) {
            i11 = projectListingDTO.total;
        }
        return projectListingDTO.copy(map, i10, i11);
    }

    @NotNull
    public final Map<String, ProjectDTO> component1() {
        return this.projects;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final ProjectListingDTO copy(@Json(name = "projects") @NotNull Map<String, ProjectDTO> projects, @Json(name = "count") int count, @Json(name = "total") int total) {
        Intrinsics.checkNotNullParameter(projects, "projects");
        return new ProjectListingDTO(projects, count, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProjectListingDTO)) {
            return false;
        }
        ProjectListingDTO projectListingDTO = (ProjectListingDTO) other;
        return Intrinsics.areEqual(this.projects, projectListingDTO.projects) && this.count == projectListingDTO.count && this.total == projectListingDTO.total;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final Map<String, ProjectDTO> getProjects() {
        return this.projects;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((this.projects.hashCode() * 31) + this.count) * 31) + this.total;
    }

    @NotNull
    public String toString() {
        return "ProjectListingDTO(projects=" + this.projects + ", count=" + this.count + ", total=" + this.total + ")";
    }
}
