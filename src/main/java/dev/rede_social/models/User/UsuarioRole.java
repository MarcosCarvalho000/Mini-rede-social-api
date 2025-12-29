package dev.rede_social.models.User;

public enum UsuarioRole {

    ADMIN("admin"),
    USER("user");
    private String role;

    UsuarioRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
