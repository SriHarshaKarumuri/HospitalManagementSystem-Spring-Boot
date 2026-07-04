package com.virtusa.hms.jwtservices;

import java.util.Collection;
import java.util.HashSet;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.virtusa.hms.entity.Doctor;

public class DocDetailsImpl implements UserDetails {

	
	private static final long serialVersionUID = 1L;
    private Doctor doc;



   
    public DocDetailsImpl(Doctor doc) {
        this.doc = doc;
    }



   @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        
        HashSet<SimpleGrantedAuthority> set = new HashSet<>();
        set.add(new SimpleGrantedAuthority(doc.getDocname()));
        
        return set;



   }



   @Override
    public String getPassword() {
        return doc.getPwd();
    }



   @Override
    public String getUsername() {
        return doc.getDocname();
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
