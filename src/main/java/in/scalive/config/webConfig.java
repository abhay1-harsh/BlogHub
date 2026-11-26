package in.scalive.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import in.scalive.interceptors.SessionAuthIntercepor;
@Configuration
public class webConfig implements WebMvcConfigurer{

	private SessionAuthIntercepor sessionAuthIntercepor;
	@Autowired
	public webConfig(SessionAuthIntercepor sessionAuthIntercepor) {
		this.sessionAuthIntercepor = sessionAuthIntercepor;
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
	
		registry.addInterceptor(sessionAuthIntercepor)
		.addPathPatterns("/api/**","**.html")
		.excludePathPatterns("/api/auth/**","/error","favicon.ico");
		
	}

}
