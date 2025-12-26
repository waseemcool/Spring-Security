package com.kss.learn.springsecurity.enums;

import java.util.Set;

public enum Role {

    ADMIN(Set.of(Permission.WHEATHER_READ, Permission.WHEATHER_WRITE, Permission.WHEATHER_DELETE)),
    USER(Set.of(Permission.WHEATHER_READ));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }
}
