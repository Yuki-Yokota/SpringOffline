package common;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;

import model.SessionUser;

public class SessionUserInterceptor implements HandlerInterceptor{
	
	@Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
            Object handler) throws IOException {
		HttpSession session = request.getSession();
		SessionUser user = (SessionUser)session.getAttribute("user");
		if(user==null) {
			response.sendRedirect("hello");
			return false;
		}
        return true;
    }
}
