//package com.virtusa.hms.jwtservices;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//import com.virtusa.hms.service.ReceiptionService;
//
//@EnableWebSecurity
//public class SecurityConfigRec extends WebSecurityConfigurerAdapter{
//
//
//
//   @Autowired
//    private ReceiptionService userService;
//    
//    @Autowired
//    JwtRequestFilterRec jwtRequestFilter;
//
//
//
//   @Override
//    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//        auth.userDetailsService(userService);
//
//
//
//   }
//    
//    
//    @Bean
//    public AuthenticationManager authenticationManagerBeanRec() throws Exception {
//
//
//
//       return super.authenticationManager();
//    }
//
//
//
//
//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        http.csrf().disable()
//        .authorizeRequests().antMatchers("/rec/login/**").permitAll()
//        
////        .antMatchers("/product/**").hasRole("ADMIN")
////        .antMatchers("/category/**").hasRole("ADMIN")
////        .antMatchers("/wishlist/**").hasRole("USER")
////        .antMatchers("/cart/**").hasRole("USER")
////        .antMatchers("/showall").hasRole("ADMIN")
//        .anyRequest().authenticated()
//        .and().sessionManagement()
//        .sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//        
//        http.addFilterBefore(jwtRequestFilter,UsernamePasswordAuthenticationFilter.class);
//    }
//
//
//
//
//    @SuppressWarnings("deprecation")
//    @Bean
//    public PasswordEncoder passwordEncoderRec() {
//        return NoOpPasswordEncoder.getInstance();
//    }
//    
//
//
//
//}
