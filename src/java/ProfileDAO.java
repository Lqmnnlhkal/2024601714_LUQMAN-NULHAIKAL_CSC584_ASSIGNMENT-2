import model.ProfileBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    public void saveProfile(ProfileBean profile) throws SQLException {

        String sql = "INSERT INTO APP.PROFILES "
                + "(NAME, STUDENT_ID, PROGRAM_NAME, EMAIL, HOBBIES, INTRO) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, profile.getName());
            ps.setString(2, profile.getStudentId());
            ps.setString(3, profile.getProgram());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntro());

            ps.executeUpdate();
        }
    }

    public List<ProfileBean> getAllProfiles() throws SQLException {

        List<ProfileBean> profileList = new ArrayList<>();

        String sql = "SELECT * FROM APP.PROFILES ORDER BY ID DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                profileList.add(createProfile(rs));
            }
        }

        return profileList;
    }

    public List<ProfileBean> searchProfiles(String keyword)
            throws SQLException {

        List<ProfileBean> profileList = new ArrayList<>();

        String sql = "SELECT * FROM APP.PROFILES "
                + "WHERE NAME LIKE ? OR STUDENT_ID LIKE ? "
                + "ORDER BY ID DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    profileList.add(createProfile(rs));
                }
            }
        }

        return profileList;
    }

    private ProfileBean createProfile(ResultSet rs)
            throws SQLException {

        ProfileBean profile = new ProfileBean();

        profile.setId(rs.getInt("ID"));
        profile.setName(rs.getString("NAME"));
        profile.setStudentId(rs.getString("STUDENT_ID"));
        profile.setProgram(rs.getString("PROGRAM_NAME"));
        profile.setEmail(rs.getString("EMAIL"));
        profile.setHobbies(rs.getString("HOBBIES"));
        profile.setIntro(rs.getString("INTRO"));

        return profile;
    }
}