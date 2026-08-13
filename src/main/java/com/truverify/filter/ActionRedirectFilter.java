package com.truverify.filter;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class ActionRedirectFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String context = req.getContextPath();

        // Remove context path
        String path = uri.substring(context.length());

        System.out.println("FILTER HIT: " + path);

        // FIX 1: ROOT URL
        if (path.equals("/") || path.equals("")) {
            res.sendRedirect(context + "/home");
            return;
        }

        // FIX 2: Skip static resources
        if (path.startsWith("/css") ||
            path.startsWith("/js") ||
            path.startsWith("/images") ||
            path.startsWith("/models")) {

            chain.doFilter(request, response);
            return;
        }

        // FIX 3: Already .action → allow
        if (path.endsWith(".action")) {
            chain.doFilter(request, response);
            return;
        }

        // FIX 4: Clean URL → convert
        res.sendRedirect(context + path + ".action");
    }
}