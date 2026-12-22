package com.google.auth.oauth2;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class CredentialAccessBoundary {
    private static final int RULES_SIZE_LIMIT = 10;
    private final List<AccessBoundaryRule> accessBoundaryRules;

    public static final class AccessBoundaryRule {
        private final AvailabilityCondition availabilityCondition;
        private final List<String> availablePermissions;
        private final String availableResource;

        public static final class AvailabilityCondition {
            private final String description;
            private final String expression;
            private final String title;

            public static final class Builder {
                private String description;
                private String expression;
                private String title;

                public AvailabilityCondition build() {
                    return new AvailabilityCondition(this.expression, this.title, this.description);
                }

                public Builder setDescription(String str) {
                    this.description = str;
                    return this;
                }

                public Builder setExpression(String str) {
                    this.expression = str;
                    return this;
                }

                public Builder setTitle(String str) {
                    this.title = str;
                    return this;
                }

                private Builder() {
                }
            }

            public AvailabilityCondition(String str, String str2, String str3) {
                this.expression = (String) Preconditions.checkNotNull(str);
                this.title = str2;
                this.description = str3;
                Preconditions.checkArgument(!str.isEmpty(), "The provided expression is empty.");
            }

            public static Builder newBuilder() {
                return new Builder();
            }

            public String getDescription() {
                return this.description;
            }

            public String getExpression() {
                return this.expression;
            }

            public String getTitle() {
                return this.title;
            }
        }

        public static class Builder {
            private AvailabilityCondition availabilityCondition;
            private List<String> availablePermissions;
            private String availableResource;

            public Builder addAvailablePermission(String str) {
                if (this.availablePermissions == null) {
                    this.availablePermissions = new ArrayList();
                }
                this.availablePermissions.add(str);
                return this;
            }

            public AccessBoundaryRule build() {
                return new AccessBoundaryRule(this.availableResource, this.availablePermissions, this.availabilityCondition);
            }

            public Builder setAvailabilityCondition(AvailabilityCondition availabilityCondition) {
                this.availabilityCondition = availabilityCondition;
                return this;
            }

            public Builder setAvailablePermissions(List<String> list) {
                this.availablePermissions = new ArrayList((Collection) Preconditions.checkNotNull(list));
                return this;
            }

            public Builder setAvailableResource(String str) {
                this.availableResource = str;
                return this;
            }

            private Builder() {
            }
        }

        public AccessBoundaryRule(String str, List<String> list, AvailabilityCondition availabilityCondition) {
            this.availableResource = (String) Preconditions.checkNotNull(str);
            this.availablePermissions = new ArrayList((Collection) Preconditions.checkNotNull(list));
            this.availabilityCondition = availabilityCondition;
            Preconditions.checkArgument(!str.isEmpty(), "The provided availableResource is empty.");
            Preconditions.checkArgument(!list.isEmpty(), "The list of provided availablePermissions is empty.");
            for (String str2 : list) {
                if (str2 == null) {
                    throw new IllegalArgumentException("One of the provided available permissions is null.");
                }
                if (str2.isEmpty()) {
                    throw new IllegalArgumentException("One of the provided available permissions is empty.");
                }
            }
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public AvailabilityCondition getAvailabilityCondition() {
            return this.availabilityCondition;
        }

        public List<String> getAvailablePermissions() {
            return this.availablePermissions;
        }

        public String getAvailableResource() {
            return this.availableResource;
        }
    }

    public static class Builder {
        private List<AccessBoundaryRule> accessBoundaryRules;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder addRule(AccessBoundaryRule accessBoundaryRule) {
            if (this.accessBoundaryRules == null) {
                this.accessBoundaryRules = new ArrayList();
            }
            this.accessBoundaryRules.add(Preconditions.checkNotNull(accessBoundaryRule));
            return this;
        }

        public CredentialAccessBoundary build() {
            return new CredentialAccessBoundary(this.accessBoundaryRules);
        }

        public Builder setRules(List<AccessBoundaryRule> list) {
            this.accessBoundaryRules = new ArrayList((Collection) Preconditions.checkNotNull(list));
            return this;
        }

        private Builder() {
        }
    }

    public CredentialAccessBoundary(List<AccessBoundaryRule> list) {
        Preconditions.checkNotNull(list);
        Preconditions.checkArgument(!list.isEmpty(), "At least one access boundary rule must be provided.");
        Preconditions.checkArgument(list.size() < 10, String.format("The provided list has more than %s access boundary rules.", 10));
        this.accessBoundaryRules = list;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public List<AccessBoundaryRule> getAccessBoundaryRules() {
        return this.accessBoundaryRules;
    }

    public String toJson() {
        ArrayList arrayList = new ArrayList();
        for (AccessBoundaryRule accessBoundaryRule : this.accessBoundaryRules) {
            GenericJson genericJson = new GenericJson();
            JsonFactory jsonFactory = OAuth2Utils.JSON_FACTORY;
            genericJson.setFactory(jsonFactory);
            genericJson.put("availableResource", (Object) accessBoundaryRule.getAvailableResource());
            genericJson.put("availablePermissions", (Object) accessBoundaryRule.getAvailablePermissions());
            AccessBoundaryRule.AvailabilityCondition availabilityCondition = accessBoundaryRule.getAvailabilityCondition();
            if (availabilityCondition != null) {
                GenericJson genericJson2 = new GenericJson();
                genericJson2.setFactory(jsonFactory);
                genericJson2.put("expression", (Object) availabilityCondition.getExpression());
                if (availabilityCondition.getTitle() != null) {
                    genericJson2.put("title", (Object) availabilityCondition.getTitle());
                }
                if (availabilityCondition.getDescription() != null) {
                    genericJson2.put("description", (Object) availabilityCondition.getDescription());
                }
                genericJson.put("availabilityCondition", (Object) genericJson2);
            }
            arrayList.add(genericJson);
        }
        GenericJson genericJson3 = new GenericJson();
        JsonFactory jsonFactory2 = OAuth2Utils.JSON_FACTORY;
        genericJson3.setFactory(jsonFactory2);
        genericJson3.put("accessBoundaryRules", (Object) arrayList);
        GenericJson genericJson4 = new GenericJson();
        genericJson4.setFactory(jsonFactory2);
        genericJson4.put("accessBoundary", (Object) genericJson3);
        return genericJson4.toString();
    }
}
