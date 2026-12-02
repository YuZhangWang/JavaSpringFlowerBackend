/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:13:31
 * @link: https://yuzhang.wang/
 */

package com.flower.core.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.flower.core.po.User;
import com.flower.core.po.Admin;

public class LoginInterceptor implements HandlerInterceptor
{

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception
    {
        // 获取请求 URL
        String url = request.getRequestURI();
        // URL：过滤登录请求，其他 URL 正常处理
        if (url.indexOf("/login.action") >= 0)
        {
            return true;
        }
        if (url.indexOf("/index.action") >= 0)
        {
            return true;
        }
        // 获取 session
        HttpSession session = request.getSession();
        User user = (User)session.getAttribute("USER_SESSION");
        Admin admin = (Admin)session.getAttribute("ADMIN_SESSION");
        // 判断 session 中是否存在用户数据，存在则继续处理
        if (user != null || admin != null)
        {
            return true;
        }
        //		if(user==null){
        //			//request.setAttribute("msg", "您还没有登录，请登录");
        //			request.getRequestDispatcher("/pages/user/login.html").forward(request, response);
        //			return false;
        //		}
        //		if(admin==null){
        //			request.setAttribute("msg", "您还没有登录，请登录");
        //			request.getRequestDispatcher("/pages/admin/login.jsp").forward(request, response);
        //			return false;
        //		}

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception e)
        throws Exception
    {
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                           ModelAndView modelAndView) throws Exception
    {
    }
}
