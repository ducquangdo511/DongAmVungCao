package main.constant;

public class MessageConstant {

    public static final String ERR_INVALID_ID = "ID không hợp lệ hoặc không tồn tại.";

    // Ngăn chặn việc khởi tạo đối tượng từ class này vì nó chỉ chứa hằng số (static)
    private MessageConstant() {
    }

    // ==========================================
    // 1. THÔNG BÁO LỖI HỆ THỐNG / CƠ SỞ DỮ LIỆU
    // ==========================================
    public static final String ERR_SYSTEM = "Đã xảy ra lỗi hệ thống. Vui lòng liên hệ quản trị viên!";
    public static final String ERR_DB_CONNECTION = "Không thể kết nối đến cơ sở dữ liệu. Vui lòng kiểm tra lại mạng!";
    public static final String ERR_DB_EXECUTE = "Lỗi truy xuất dữ liệu từ hệ thống.";

    // ==========================================
    // 2. THÔNG BÁO LỖI XÁC THỰC (AUTH)
    // ==========================================
    public static final String ERR_USERNAME_EMPTY = "Tên đăng nhập không được để trống.";
    public static final String ERR_PASSWORD_WEAK = "Mật khẩu phải có ít nhất 6 ký tự.";
    public static final String ERR_EMAIL_INVALID = "Định dạng email không hợp lệ.";
    public static final String ERR_ROLE_NULL = "Vai trò (Role) không được để trống.";
    public static final String ERR_FULLNAME_EMPTY = "Họ và tên không được để trống.";
    public static final String ERR_LOGIN_FAIL = "Email hoặc mật khẩu không chính xác!";
    public static final String ERR_ROLE_INVALID = "Không tìm thấy vai trò hợp lệ cho: ";
    public static final String ERR_CAMPAIGN_TITLE_EMPTY = "Tên chiến dịch không được để trống.";
    public static final String ERR_TARGET_AMOUNT_INVALID = "Số tiền mục tiêu phải lớn hơn 0.";
    public static final String ERR_DATE_NULL = "Ngày bắt đầu và ngày kết thúc không được để trống.";
    public static final String ERR_DATE_LOGIC = "Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu.";
    public static final String ERR_STATUS_NULL = "Trạng thái chiến dịch không được để trống.";
    public static final String ERR_STATUS_INVALID = "Không tìm thấy trạng thái hợp lệ cho: ";
    public static final String ERR_DISBURSEMENT_STAGE_EMPTY = "Tên đợt giải ngân không được để trống.";
    public static final String ERR_DISBURSEMENT_AMOUNT_INVALID = "Số tiền giải ngân phải lớn hơn 0.";
    public static final String ERR_DISBURSEMENT_DATE_NULL = "Ngày giải ngân không được để trống.";
    public static final String ERR_DISBURSEMENT_EVIDENCE_EMPTY = "Bắt buộc phải có đường dẫn ảnh minh chứng giải ngân.";
    public static final String ERR_DONATION_AMOUNT_INVALID = "Số tiền quyên góp phải lớn hơn 0.";
    public static final String ERR_DONATION_DATE_NULL = "Ngày quyên góp không được để trống.";
    public static final String ERR_DONATION_TYPE_NULL = "Vui lòng chọn loại hình quyên góp.";
    public static final String ERR_DONATION_STATUS_NULL = "Trạng thái quyên góp không hợp lệ.";
    public static final String ERR_POST_TITLE_EMPTY = "Tiêu đề bài viết không được để trống.";
    public static final String ERR_POST_CONTENT_EMPTY = "Nội dung bài viết không được để trống.";
    public static final String ERR_POST_DATE_NULL = "Ngày đăng bài không được để trống.";
    public static final String ERR_FILE_READ = "Lỗi khi đọc dữ liệu từ file.";
    public static final String ERR_FILE_WRITE = "Lỗi khi ghi dữ liệu ra file.";
    public static final String ERR_DIR_CREATE = "Không thể tạo thư mục chứa dữ liệu.";
    public static final String ERR_USER_NOT_FOUND = "Không tìm thấy người dùng trong hệ thống.";
    public static final String ERR_USERNAME_EXISTS = "Tên đăng nhập đã tồn tại, vui lòng chọn tên khác.";
    public static final String ERR_CAMPAIGN_NOT_FOUND = "Không tìm thấy chiến dịch này trong hệ thống.";
    public static final String ERR_DONATION_NOT_FOUND = "Không tìm thấy thông tin lượt quyên góp.";
    public static final String ERR_DISBURSEMENT_NOT_FOUND = "Không tìm thấy thông tin đợt giải ngân.";
    public static final String ERR_POST_NOT_FOUND = "Không tìm thấy bài viết này trong hệ thống.";
    public static final String SUCCESS_CREATE_CAMPAIGN = "Tạo chiến dịch thành công!";
    public static final String SUCCESS_UPDATE_STATUS = "Cập nhật trạng thái chiến dịch thành công!";
    public static final String SUCCESS_DELETE_CAMPAIGN = "Xóa chiến dịch thành công!";
    public static final String ERR_DATE_FORMAT = "Định dạng ngày không hợp lệ. Vui lòng nhập theo định dạng yyyy-MM-dd.";
    public static final String ERR_NUMBER_FORMAT = "Dữ liệu số (tiền) không hợp lệ.";
    public static final String ERR_LOGIN_FAILED = "Tên đăng nhập hoặc mật khẩu không chính xác.";
    public static final String ERR_WRONG_OLD_PASSWORD = "Mật khẩu cũ không đúng.";
    public static final String SUCCESS_CHANGE_PASSWORD = "Đổi mật khẩu thành công!";
    public static final String ERR_EMPTY_FIELD = "Username và password không được để trống";
    public static final String ERR_CAMPAIGN_EXISTS = "Chiến dịch đã tồn tại!";
    public static final String SUCCESS_ADD_DONATION = "Ghi nhận quyên góp thành công. Vui lòng chờ Ban tổ chức xét duyệt.";
    public static final String SUCCESS_APPROVE_DONATION = "Đã duyệt quyên góp và cập nhật tiến độ chiến dịch!";
    public static final String SUCCESS_REJECT_DONATION = "Đã từ chối lượt quyên góp này.";
    public static final String ERR_DONATION_ALREADY_APPROVED = "Lỗi: Lượt quyên góp này đã được duyệt trước đó.";
    public static final String ERR_DONATION_ALREADY_REJECTED = "Lỗi: Lượt quyên góp này đã bị từ chối trước đó.";
    public static final String SUCCESS_ADD_DISBURSEMENT = "Ghi nhận đợt giải ngân thành công!";
    public static final String ERR_DISBURSEMENT_EXCEED_FUND = "Lỗi: Số tiền giải ngân vượt quá số quỹ hiện có của chiến dịch.";
    public static final String SUCCESS_ADD_POST = "Đăng bài viết thành công!";
    public static final String SUCCESS_UPDATE_POST = "Cập nhật bài viết thành công!";
    public static final String SUCCESS_DELETE_POST = "Đã xóa bài viết.";
    // ==========================================
    // 3. THÔNG BÁO THÀNH CÔNG (SUCCESS MESSAGES)
    // ==========================================
    public static final String MSG_LOGIN_SUCCESS = "Đăng nhập thành công!";
    public static final String MSG_REGISTER_SUCCESS = "Đăng ký thành công! Vui lòng đăng nhập để tiếp tục.";
    public static final String MSG_SAVE_SUCCESS = "Đã lưu dữ liệu thành công.";
    public static final String MSG_DELETE_SUCCESS = "Đã xóa dữ liệu thành công.";
    public static final String MSG_DONATE_SUCCESS = "Cảm ơn bạn đã đồng hành cùng chiến dịch. Đóng góp của bạn đã được ghi nhận!";
    public static final String MSG_LOGOUT_SUCCESS = "Đăng xuất thành công!";
    public static final String MSG_LOGOUT_CONFIRM = "Đăng xuất khỏi tài khoản?";

    // ==========================================
    // 4. CÁC TIÊU ĐỀ DIALOG (UI TITLES)
    // ==========================================
    public static final String TITLE_ERROR = "Lỗi";
    public static final String TITLE_WARNING = "Cảnh Báo";
    public static final String TITLE_INFO = "Thông Tin";
    public static final String TITLE_CONFIRM = "Xác Nhận";
}
