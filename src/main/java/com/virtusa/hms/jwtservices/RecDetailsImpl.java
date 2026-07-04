package com.virtusa.hms.jwtservices;

import java.util.Collection;
import java.util.HashSet;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.virtusa.hms.entity.Receiptionist;

	public class RecDetailsImpl implements UserDetails {

		
		private static final long serialVersionUID = 1L;
	    private Receiptionist rec;



	   
	    public RecDetailsImpl(Receiptionist rec) {
	        this.rec = rec;
	    }



	   @Override
	    public Collection<? extends GrantedAuthority> getAuthorities() {
	        
	        HashSet<SimpleGrantedAuthority> set = new HashSet<>();
	        set.add(new SimpleGrantedAuthority(rec.getRecname()));
	        
	        return set;



	   }



	   @Override
	    public String getPassword() {
	        return rec.getPwd();
	    }



	   @Override
	    public String getUsername() {
	        return rec.getRecname();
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
