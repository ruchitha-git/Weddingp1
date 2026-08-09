package teamwedding.Weddingp1;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

public class UserDetails1 implements UserDetails {
    private Users obj2;
    public UserDetails1(Users obj2)
    {
        this.obj2=obj2;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities()                         {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return obj2.getPassword();
    }

    @Override
    public String getUsername() {
        return obj2.getUsername();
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

