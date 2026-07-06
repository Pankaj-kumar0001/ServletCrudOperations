package in.PankajKumar.Servlet;

import in.PankajKumar.Service.UserService;
import in.PankajKumar.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (idParam == null || name == null || email == null || mobile == null
                || idParam.isBlank() || name.isBlank()
                || email.isBlank() || mobile.isBlank()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("""
        {
            "message":"Some parameters are missing!"
        }
        """);

            return;
        }

        int id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("""
        {
            "message":"Invalid id!"
        }
        """);

            return;
        }

        User user = new User(id, name, email, mobile);
        User createdUser = userService.createUser(user);

        response.setStatus(HttpServletResponse.SC_CREATED);
        response.setContentType("application/json");

        response.getWriter().write("""
    {
        "message":"User Created Successfully"
    }
    """);
    }
    @Override
    public void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {

        String idparam = httpServletRequest.getParameter("id");

        if(idparam==null){
            List<User> user = userService.getAllUsers();

            httpServletResponse.setStatus(200);
            httpServletResponse.setContentType("application/json");

            httpServletResponse.getWriter().write(userstojson(user));
            return;
        }

        Integer id = Integer.parseInt(idparam);
        User user = userService.getUserById(id);

        if(user==null){
            httpServletResponse.setStatus(400);

        }

       // return 202
        httpServletResponse.setStatus(200);
        httpServletResponse.setContentType("application/json");

        httpServletResponse.getWriter().write(usertojson(user));

    }


    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        // Validate parameters
        if (idParam == null || name == null || email == null || mobile == null
                || idParam.isBlank() || name.isBlank()
                || email.isBlank() || mobile.isBlank()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("""
        {
            "message":"Some parameters are missing!"
        }
        """);
            return;
        }

        int id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("""
        {
            "message":"Invalid id!"
        }
        """);
            return;
        }

        User user = new User(id, name, email, mobile);

        User updatedUser = userService.updateUser(user);

        if (updatedUser == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.setContentType("application/json");

            response.getWriter().write("""
        {
            "message":"User not found!"
        }
        """);
            return;
        }

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");

        response.getWriter().write("""
    {
        "message":"User updated successfully!"
    }
    """);
    }
    @Override
    public void doDelete(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){

    }

    public String usertojson(User user){

        return "{"
                + "\"id\":" + user.getId() + ","
                + "\"name\":\"" + user.getName() + "\","
                + "\"email\":\"" + user.getEmail() + "\","
                + "\"mobile\":\"" + user.getMobile() + "\""
                + "}";

    }

    public String userstojson(List<User> user){
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("[");

        for(int i=0;i<user.size();i++){
            stringBuilder.append(usertojson(user.get(i)));

            if(i< user.size()){
                stringBuilder.append(",");
            }
        }

        stringBuilder.append("]");

        return stringBuilder.toString();


    }
}
