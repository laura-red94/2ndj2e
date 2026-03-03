package secondj2e;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

//creer une route ou déployer une servlet par annotation
@WebServlet("/affichelog")
public class LoginServlet extends HttpServlet{
	
		@Override
		protected void doPost(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {
			
			//récuperer les donnees du formulaire
			String mail = request.getParameter("mail");
			String mdp = request.getParameter("mdp");
			
			PrintWriter out = response.getWriter();
			out.println("<!DOCTYPE html><html><head><meta charset = 'utf-8'><title>Affichage contact</title></head><body>");
			out.println("<h2>Mail : "+mail+"<h2>");
			out.println("<h2>Telephone : "+mdp+"<h2>");
			out.println("</body></html>");
		}
	}

