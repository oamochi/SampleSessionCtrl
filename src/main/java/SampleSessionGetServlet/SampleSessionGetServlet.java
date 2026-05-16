package SampleSessionGetServlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class SampleSessionGetServlet
 */
@WebServlet("/SampleSessionGetServlet")
public class SampleSessionGetServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SampleSessionGetServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	response.setContentType("text/html; charset=UTF-8");
    	
    	PrintWriter out = response.getWriter();
    	HttpSession session = request.getSession();
    	
    	out.println("<html>");
    	out.println("<head>");
    	out.println("<title>セッションIDの取得</title>");
    	out.println("</head>");
    	out.println("<body>");
    	out.println("<h1>セッションIDの取得（ページ2）</h1>");
    	out.println("<p>セッションID:" + session.getId() + "です。</p>");
    	out.println("<a href=\"SampleSessionCtrl\">前のサーブレットに戻る</a>");
    	out.println("</body>");
    	out.println("</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
