package com.virtusa.hms.controller.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.virtusa.hms.jwtservices.JwtRequestFilter;
import com.virtusa.hms.jwtservices.JwtRequestFilterAdmin;
import com.virtusa.hms.jwtservices.JwtRequestFilterRec;
import com.virtusa.hms.service.AdminService;
import com.virtusa.hms.service.DoctorService;
import com.virtusa.hms.service.ReceiptionService;



@SuppressWarnings("deprecation")
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter{



   @Autowired
    private DoctorService userService;
   
   @Autowired
   private ReceiptionService recService;
   
   @Autowired
   private AdminService adminService;
    
    @Autowired
    JwtRequestFilter jwtRequestFilter;
    
    @Autowired
    JwtRequestFilterRec jwtRequestFilterRec;
    
    @Autowired
    JwtRequestFilterAdmin jwtRequestFilterAdmin;



   @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userService);
        auth.userDetailsService(recService);
        auth.userDetailsService(adminService);



   }
    
    
    @Override
    @Bean
    public AuthenticationManager authenticationManagerBean() throws Exception {

       return super.authenticationManagerBean();
    }
    
//    @Bean
//   private UserDetailsManager users(DataSource dataSource) {
//    	UserDetails user = User.builder()
//    		.username("user")
//    		.password("{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW")
//    		.roles("USER")
//    		.build();
//    	UserDetails admin = User.builder()
//    		.username("admin")
//    		.password("{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW")
//    		.roles("USER", "ADMIN")
//    		.build();
////    	JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
////    	users.createUser(user);
////    	users.createUser(admin);
//    	return users;
//    }
//    
    
    //String s = AdminController.antmatcher;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
//    	http
//		.csrf().disable()
//		.authorizeRequests()
//		.antMatchers("/admin/login").permitAll()
//		.anyRequest()
//		.authenticated()
//		.and()
//		.httpBasic();
    	
        http.csrf().disable()
        .authorizeRequests().antMatchers("/rec/login","/doctor/login","/admin/**","/doctor/forgot","/doctor/validate-otp").permitAll()
        .antMatchers("/api/v3/api-docs", "/api/v2/api-docs", "/swagger-resources/**", "/swagger-ui/**").permitAll()
        .antMatchers("/spring-security-rest/api/v2/api-docs").permitAll()
        
//        .logout(logout -> logout.logoutUrl("/doctor/logout")
//        .addLogoutHandler((request,response,auth) -> { 
//        try {
//        	request.logout();
//        }
//        catch(ServletException e) {
//        	e.printStackTrace();
//        }
//        }))
//        .antMatchers("/category/**").hasRole("ADMIN")
//        .antMatchers("/wishlist/**").hasRole("USER")
//        .antMatchers("/cart/**").hasRole("USER")
//        .antMatchers("/showall").hasRole("ADMIN")
        .anyRequest().authenticated()
        .and().sessionManagement()
        .sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        
        
        http.addFilterBefore(jwtRequestFilter,UsernamePasswordAuthenticationFilter.class);
        http.addFilterBefore(jwtRequestFilterRec,UsernamePasswordAuthenticationFilter.class);
        http.addFilterBefore(jwtRequestFilterAdmin,UsernamePasswordAuthenticationFilter.class);
    }
    
    




    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
    



}