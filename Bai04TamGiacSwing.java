<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml"
      xmlns:h="http://xmlns.jcp.org/jsf/html"
      xmlns:f="http://xmlns.jcp.org/jsf/core">
<h:head>
    <title>Lab 08 - Quản Lý &amp; Tính Điểm Sinh Viên</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 30px;
            display: flex;
            justify-content: center;
        }
        .container {
            width: 100%;
            max-width: 600px;
            background: #ffffff;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            padding: 25px 30px;
        }
        h2 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 25px;
            border-bottom: 2px solid #3498db;
            padding-bottom: 10px;
        }
        .form-group {
            margin-bottom: 18px;
        }
        .form-group label {
            display: block;
            font-weight: 600;
            margin-bottom: 6px;
            color: #34495e;
        }
        .form-control {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .form-control:focus {
            border-color: #3498db;
            outline: none;
            box-shadow: 0 0 5px rgba(52, 152, 219, 0.5);
        }
        .error-msg {
            color: #e74c3c;
            font-size: 13px;
            margin-top: 4px;
            display: block;
        }
        .btn-group {
            display: flex;
            gap: 15px;
            margin-top: 20px;
        }
        .btn {
            flex: 1;
            padding: 12px;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.3s;
        }
        .btn-primary {
            background-color: #27ae60;
            color: white;
        }
        .btn-primary:hover {
            background-color: #219150;
        }
        .btn-secondary {
            background-color: #95a5a6;
            color: white;
        }
        .btn-secondary:hover {
            background-color: #7f8c8d;
        }
        .result-card {
            margin-top: 30px;
            padding: 20px;
            background-color: #eaf2f8;
            border-left: 5px solid #2980b9;
            border-radius: 5px;
        }
        .result-card h3 {
            margin-top: 0;
            color: #2980b9;
        }
        .result-row {
            display: flex;
            justify-content: space-between;
            margin-bottom: 8px;
            font-size: 15px;
        }
        .grade-badge {
            font-weight: bold;
            font-size: 18px;
            padding: 2px 10px;
            border-radius: 4px;
        }
        .grade-A { background: #2ecc71; color: white; }
        .grade-B { background: #3498db; color: white; }
        .grade-C { background: #f1c40f; color: black; }
        .grade-D { background: #e67e22; color: white; }
        .grade-F { background: #e74c3c; color: white; }
    </style>
</h:head>
<h:body>
    <div class="container">
        <h2>BẢNG TÍNH ĐIỂM SINH VIÊN</h2>

        <h:form id="studentForm">
            <!-- Mã Sinh Viên -->
            <div class="form-group">
                <label for="studentId">Mã Sinh Viên (*):</label>
                <h:inputText id="studentId" value="#{studentBean.studentId}" class="form-control"
                             required="true" requiredMessage="Vui lòng nhập Mã sinh viên!" />
                <h:message for="studentId" class="error-msg" />
            </div>

            <!-- Họ và Tên -->
            <div class="form-group">
                <label for="fullName">Họ và Tên (*):</label>
                <h:inputText id="fullName" value="#{studentBean.fullName}" class="form-control"
                             required="true" requiredMessage="Vui lòng nhập Họ và tên!" />
                <h:message for="fullName" class="error-msg" />
            </div>

            <!-- Điểm Chuyên Cần -->
            <div class="form-group">
                <label for="attendanceScore">Điểm Chuyên Cần (10%) (*):</label>
                <h:inputText id="attendanceScore" value="#{studentBean.attendanceScore}" class="form-control"
                             required="true" requiredMessage="Vui lòng nhập Điểm chuyên cần!"
                             converterMessage="Điểm chuyên cần phải là số hợp lệ!"
                             validatorMessage="Điểm chuyên cần phải nằm trong khoảng từ 0.0 đến 10.0!">
                    <f:validateDoubleRange minimum="0.0" maximum="10.0" />
                </h:inputText>
                <h:message for="attendanceScore" class="error-msg" />
            </div>

            <!-- Điểm Giữa Kỳ -->
            <div class="form-group">
                <label for="midtermScore">Điểm Giữa Kỳ (30%) (*):</label>
                <h:inputText id="midtermScore" value="#{studentBean.midtermScore}" class="form-control"
                             required="true" requiredMessage="Vui lòng nhập Điểm giữa kỳ!"
                             converterMessage="Điểm giữa kỳ phải là số hợp lệ!"
                             validatorMessage="Điểm giữa kỳ phải nằm trong khoảng từ 0.0 đến 10.0!">
                    <f:validateDoubleRange minimum="0.0" maximum="10.0" />
                </h:inputText>
                <h:message for="midtermScore" class="error-msg" />
            </div>

            <!-- Điểm Cuối Kỳ -->
            <div class="form-group">
                <label for="finalScore">Điểm Cuối Kỳ (60%) (*):</label>
                <h:inputText id="finalScore" value="#{studentBean.finalScore}" class="form-control"
                             required="true" requiredMessage="Vui lòng nhập Điểm cuối kỳ!"
                             converterMessage="Điểm cuối kỳ phải là số hợp lệ!"
                             validatorMessage="Điểm cuối kỳ phải nằm trong khoảng từ 0.0 đến 10.0!">
                    <f:validateDoubleRange minimum="0.0" maximum="10.0" />
                </h:inputText>
                <h:message for="finalScore" class="error-msg" />
            </div>

            <!-- Nút bấm -->
            <div class="btn-group">
                <h:commandButton value="Tính Điểm" action="#{studentBean.calculate}" class="btn btn-primary" />
                <h:commandButton value="Nhập Lại" action="#{studentBean.reset}" class="btn btn-secondary" immediate="true" />
            </div>

            <!-- Kết Quả -->
            <h:panelGroup rendered="#{studentBean.submitted}">
                <div class="result-card">
                    <h3>KẾT QUẢ HỌC TẬP</h3>
                    <div class="result-row">
                        <span><strong>Mã Sinh Viên:</strong></span>
                        <span>#{studentBean.studentId}</span>
                    </div>
                    <div class="result-row">
                        <span><strong>Họ và Tên:</strong></span>
                        <span>#{studentBean.fullName}</span>
                    </div>
                    <div class="result-row">
                        <span><strong>Điểm Chuyên Cần (10%):</strong></span>
                        <span>#{studentBean.attendanceScore}</span>
                    </div>
                    <div class="result-row">
                        <span><strong>Điểm Giữa Kỳ (30%):</strong></span>
                        <span>#{studentBean.midtermScore}</span>
                    </div>
                    <div class="result-row">
                        <span><strong>Điểm Cuối Kỳ (60%):</strong></span>
                        <span>#{studentBean.finalScore}</span>
                    </div>
                    <hr/>
                    <div class="result-row" style="font-size: 16px;">
                        <span><strong>Điểm Tổng Kết:</strong></span>
                        <span><strong>#{studentBean.averageScore}</strong></span>
                    </div>
                    <div class="result-row" style="font-size: 16px; align-items: center;">
                        <span><strong>Xếp Loại:</strong></span>
                        <span class="grade-badge grade-#{studentBean.grade}">#{studentBean.grade}</span>
                    </div>
                </div>
            </h:panelGroup>
        </h:form>
    </div>
</h:body>
</html>
