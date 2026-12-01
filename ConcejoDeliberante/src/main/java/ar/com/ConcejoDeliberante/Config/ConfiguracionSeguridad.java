
package ar.com.ConcejoDeliberante.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ConfiguracionSeguridad {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain cadenaFiltrosSeguridad(HttpSecurity http) throws Exception {

		http.authorizeHttpRequests(autorizacion -> autorizacion

				.requestMatchers("/login", "/resources/**", "/css/**", "/altaConcejal", "/guardarConcejal",
						"/altaSecretaria", "/guardar", "/guardarSecretaria", "/altaRol", "/js/**", "/img/**")
				.permitAll()

				.requestMatchers("/").hasAnyAuthority("concejal", "secretaria", "presidente")

				.requestMatchers("/altaArchivo", "/guardarArchivo")
				.hasAnyAuthority("concejal", "secretaria", "presidente")

				.requestMatchers("/altaDetalle").hasAnyAuthority("secretaria", "concejal", "presidente")

				.requestMatchers("/guardarDetalle", "/eliminarArchivoDetalle")
				.hasAnyAuthority("secretaria", "presidente")

				.requestMatchers("/listarSesiones").hasAnyAuthority("secretaria", "presidente", "concejal")

				.requestMatchers("/iniciarSesion", "/finalizarSesion").hasAuthority("presidente")

				.requestMatchers("/resolverEmpate").hasAuthority("presidente")

				.requestMatchers("/altaConcejal", "/guardarConcejal", "/altaSecretaria", "/guardarSecretaria",
						"/altaRol", "/AltaActividad", "/altaTipo", "/altaComision", "/asistencias")
				.hasAuthority("secretaria")

				.anyRequest().authenticated())

				.formLogin(formulario -> formulario.loginPage("/login").loginProcessingUrl("/login")
						.defaultSuccessUrl("/", true).failureUrl("/login?error").permitAll())

				.logout(cierre -> cierre.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll());

		return http.build();
	}
}
