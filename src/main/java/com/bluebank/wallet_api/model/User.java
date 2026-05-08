package com.bluebank.wallet_api.model;

import com.bluebank.wallet_api.dto.UserDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import com.bluebank.wallet_api.enums.UserType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Entity(name = "users")
@Table(name = "users")
@EqualsAndHashCode(of = "id")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  private String firstName;
  private String lastName;

  @Column(unique = true)
   private String document;

  @Column(unique = true)
   private String email;
   private String password;
   private BigDecimal balance;

  @Enumerated(EnumType.STRING)
    private UserType userType;

    public User(UserDTO data) {

        this.firstName = data.firstName();
        this.lastName = data.lastName();
        this.document = data.document();
        this.email = data.email();
        this.password = data.password();
        this.balance = data.balance();
        this.userType = data.userType();
    }
    @JsonIgnore
    @Override
    public Collection<? extends GrantedAuthority>  getAuthorities() {
        if (this.userType == UserType.MERCHANT) {
            return List.of(new SimpleGrantedAuthority("ROLE_MERCHANT"),new  SimpleGrantedAuthority("ROLE_USER") );
        } else  {
            return List.of(new SimpleGrantedAuthority("ROLE_USER"));
        }
    }
    @JsonIgnore
    @Override
    public String getUsername() {
        return this.email;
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
