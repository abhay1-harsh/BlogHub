package in.scalive.interceptors;

import java.io.PrintWriter;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionAuthIntercepor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		HttpSession session = request.getSession(false);

		System.out.println("Path : " + request.getRequestURI());
		System.out.println("Method : " + request.getMethod());
		System.out.println("Session Present : " + (session != null));

		if (session != null) {
			System.out.println("session id : " + session.getId());
			System.out.println("userId : " + session.getAttribute("userId"));
		}

		if (session == null || session.getAttribute("userId") == null) {
			response.setStatus(401);
			response.setContentType("application/json");
			PrintWriter pw = response.getWriter();
			pw.write("{\"error\":\"Please Login First\"}");
			return false;
		}

		Long userId = (Long) session.getAttribute("userId");
		String userRole = (String) session.getAttribute("userRole");

		request.setAttribute("currentUserId", userId);
		request.setAttribute("currentUserRole", userRole);

		String path = request.getRequestURI();
		if (path.startsWith("/api/categories")) {
			if (!request.getMethod().equals("GET") && !userRole.equals("ADMIN")) {
				response.setStatus(403); // forbidden
				response.setContentType("application/json");
				PrintWriter pw = response.getWriter();
				pw.write("{\"error\":\"UnAuthorized Routes - No Permission \"}");
				return false;
			}
		}
		return true;
	}

}
