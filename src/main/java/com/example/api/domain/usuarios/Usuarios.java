    package com.example.api.domain.usuarios;


    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.EqualsAndHashCode;
    import org.springframework.security.core.GrantedAuthority;
    import org.springframework.security.core.authority.SimpleGrantedAuthority;
    import org.springframework.security.core.userdetails.UserDetails;

    import java.util.Collection;
    import java.util.List;

    @AllArgsConstructor
    @EqualsAndHashCode( of = "id") //2 objetos son iguales si el id son iguales
    @Table(name = "usuarios")
    @Entity(name = "Usuario")
    public class Usuarios implements UserDetails {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String login;
        private String contrasena;

        public Long getId() {
            return id;
        }

        public String getLogin() {
            return login;
        }

        public String getContrasena() {
            return contrasena;
        }

        public Usuarios() {
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            return List.of(new SimpleGrantedAuthority("ROLE_USER"));
        }

        @Override
        public String getPassword() {
            return contrasena;
        }

        @Override
        public String getUsername() {
            return login;
        }

        @Override
        public boolean isAccountNonExpired() {
            return true;
        }

        @Override
        public boolean isAccountNonLocked() {
            return true;
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return true;
        }

        @Override
        public boolean isEnabled() {
            return true;
        }
    }
