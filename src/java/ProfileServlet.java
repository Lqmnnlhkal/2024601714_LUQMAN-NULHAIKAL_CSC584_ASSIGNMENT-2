import model.ProfileBean;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO profileDAO = new ProfileDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        ProfileBean profile = new ProfileBean();

        profile.setName(request.getParameter("name"));
        profile.setStudentId(request.getParameter("studentId"));
        profile.setProgram(request.getParameter("program"));
        profile.setEmail(request.getParameter("email"));
        profile.setIntro(request.getParameter("intro"));

        String[] selectedHobbies = request.getParameterValues("hobbies");

        if (selectedHobbies != null) {
            profile.setHobbies(String.join(", ", selectedHobbies));
        } else {
            profile.setHobbies("No hobbies selected");
        }

        try {
            profileDAO.saveProfile(profile);

            request.setAttribute("profile", profile);

            request.getRequestDispatcher("profile.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                    "Unable to save profile. Student ID may already exist.", e
            );
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        try {
            List<ProfileBean> profileList;

            if (keyword != null && !keyword.trim().isEmpty()) {
                profileList = profileDAO.searchProfiles(keyword.trim());
            } else {
                profileList = profileDAO.getAllProfiles();
            }

            request.setAttribute("profileList", profileList);

            request.getRequestDispatcher("viewProfiles.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                    "Unable to retrieve profiles.", e
            );
        }
    }
}