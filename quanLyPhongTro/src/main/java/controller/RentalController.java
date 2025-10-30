package controller;

import entity.PaymentMethod;
import entity.Rental;
import service.PaymentMethodService;
import service.RentalService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "RentalController", value = "/rentals")
public class RentalController extends HttpServlet {

    private final RentalService rentalService = new RentalService();
    private final PaymentMethodService paymentMethodService = new PaymentMethodService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                showFormAdd(req, resp);
                break;
            case "edit":
                showEditForm(req, resp);
                break;
            case "delete":
                deleteRental(req, resp);
                break;
            case "search":
                searchRental(req, resp);
                break;
            default:
                listRentals(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "add":
                addRental(req, resp);
                break;
            case "edit":
                updateRental(req, resp);
                break;
            case "deleteMany":
                deleteMany(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/rentals");
                break;
        }
    }

    // ===========================================================
    // 🔹 Hiển thị danh sách
    // ===========================================================
    private void listRentals(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Rental> rentals = rentalService.findAll();
        req.setAttribute("rentals", rentals);
        req.getRequestDispatcher("/views/rental/list.jsp").forward(req, resp);
    }

    // ===========================================================
    // 🔹 Hiển thị form thêm mới
    // ===========================================================
    private void showFormAdd(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        List<PaymentMethod> methods = paymentMethodService.findAll();
        req.setAttribute("paymentMethods", methods);
        req.getRequestDispatcher("/views/rental/add.jsp").forward(req, resp);
    }

    // ===========================================================
    // 🔹 Xử lý thêm mới
    // ===========================================================
    private void addRental(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String tenantName = req.getParameter("tenantName");
        String phone = req.getParameter("phone");
        int paymentMethodId = Integer.parseInt(req.getParameter("paymentMethodId"));
        String note = req.getParameter("note");
        String startDateStr = req.getParameter("startDate");

        Date startDate = null;
        if (startDateStr != null && !startDateStr.isEmpty()) {
            startDate = Date.valueOf(startDateStr);
        }

        Rental rental = new Rental();
        rental.setTenantName(tenantName);
        rental.setPhone(phone);
        rental.setPaymentMethodId(paymentMethodId);
        rental.setStartDate(startDate);
        rental.setNote(note);

        // ✅ Gọi service để thêm (đã tự sinh room_code)
        rentalService.add(rental);

        resp.sendRedirect(req.getContextPath() + "/rentals");
    }

    // ===========================================================
    // 🔹 Hiển thị form sửa
    // ===========================================================
    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Rental rental = rentalService.findById(id);

        if (rental == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy hợp đồng thuê");
            return;
        }

        List<PaymentMethod> methods = paymentMethodService.findAll();

        String formattedDate = rental.getStartDate() != null ? rental.getStartDate().toString() : "";

        req.setAttribute("formattedDate", formattedDate);
        req.setAttribute("rental", rental);
        req.setAttribute("paymentMethods", methods);
        req.getRequestDispatcher("/views/rental/edit.jsp").forward(req, resp);
    }

    // ===========================================================
    // 🔹 Cập nhật
    // ===========================================================
    private void updateRental(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String tenantName = req.getParameter("tenantName");
            String phone = req.getParameter("phone");
            String roomCode = req.getParameter("roomCode");
            String note = req.getParameter("note");
            int paymentMethodId = Integer.parseInt(req.getParameter("paymentMethodId"));
            Date startDate = Date.valueOf(req.getParameter("startDate"));

            Rental existing = rentalService.findById(id);
            if (existing == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy hợp đồng thuê.");
                return;
            }

            existing.setTenantName(tenantName);
            existing.setPhone(phone);
            existing.setRoomCode(roomCode);
            existing.setPaymentMethodId(paymentMethodId);
            existing.setStartDate(startDate);
            existing.setNote(note);

            rentalService.edit(id, existing);
            resp.sendRedirect(req.getContextPath() + "/rentals");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMessage", "❌ Cập nhật thất bại: " + e.getMessage());
            req.setAttribute("rental", rentalService.findById(Integer.parseInt(req.getParameter("id"))));
            req.setAttribute("paymentMethods", paymentMethodService.findAll());
            req.getRequestDispatcher("/views/rental/edit.jsp").forward(req, resp);
        }
    }

    // ===========================================================
    // 🔹 Xóa 1 bản ghi
    // ===========================================================
    private void deleteRental(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        rentalService.delete(id);
        resp.sendRedirect(req.getContextPath() + "/rentals");
    }

    // ===========================================================
    // 🔹 Xóa nhiều bản ghi
    // ===========================================================
    private void deleteMany(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String[] ids = req.getParameterValues("ids");
        if (ids != null) {
            List<Integer> idList = new ArrayList<>();
            for (String id : ids) {
                idList.add(Integer.parseInt(id));
            }
            rentalService.deleteMany(idList);
        }
        resp.sendRedirect(req.getContextPath() + "/rentals");
    }

    // ===========================================================
    // 🔹 Tìm kiếm
    // ===========================================================
    private void searchRental(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        List<Rental> results = rentalService.search(keyword);
        req.setAttribute("rentals", results);
        req.getRequestDispatcher("/views/rental/list.jsp").forward(req, resp);
    }
}
