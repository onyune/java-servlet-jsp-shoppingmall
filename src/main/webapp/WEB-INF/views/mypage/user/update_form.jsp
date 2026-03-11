<%@ page contentType="text/html;charset=UTF-8" language="java" session="false" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>회원 정보 수정</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5" style="max-width: 540px;">
    <h3 class="mb-4 fw-bold">회원 정보 수정</h3>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <form action="/mypage/update.do" method="post">

        <div class="mb-3">
            <label class="form-label fw-semibold">아이디</label>
            <input type="text" class="form-control bg-light" value="${user.userId}" readonly disabled>
        </div>

        <div class="mb-3">
            <label for="user_name" class="form-label fw-semibold">이름 <span class="text-danger">*</span></label>
            <input type="text"
                   id="user_name"
                   name="user_name"
                   class="form-control"
                   value="${user.userName}"
                   maxlength="50"
                   required>
        </div>

        <div class="mb-3">
            <label for="current_password" class="form-label fw-semibold">현재 비밀번호 <span class="text-danger">*</span></label>
            <input type="password"
                   id="current_password"
                   name="current_password"
                   class="form-control"
                   placeholder="현재 비밀번호를 입력하세요"
                   required>
        </div>

        <div class="mb-3">
            <label for="new_password" class="form-label fw-semibold">새 비밀번호</label>
            <input type="password"
                   id="new_password"
                   name="new_password"
                   class="form-control"
                   placeholder="변경할 비밀번호를 입력하세요 (변경 없으면 공란)">
            <div class="form-text">변경하지 않으려면 비워두세요.</div>
        </div>

        <div class="mb-3">
            <label for="new_password_confirm" class="form-label fw-semibold">새 비밀번호 확인</label>
            <input type="password"
                   id="new_password_confirm"
                   name="new_password_confirm"
                   class="form-control"
                   placeholder="새 비밀번호를 다시 입력하세요">
            <div id="passwordMatchMsg" class="form-text text-danger d-none">비밀번호가 일치하지 않습니다.</div>
        </div>

        <div class="mb-4">
            <label for="user_birth" class="form-label fw-semibold">생년월일 <span class="text-danger">*</span></label>
            <input type="text"
                   id="user_birth"
                   name="user_birth"
                   class="form-control"
                   value="${user.userBirth}"
                   maxlength="8"
                   placeholder="예) 19990101"
                   pattern="[0-9]{8}"
                   required>
            <div class="form-text">8자리 숫자로 입력하세요. 예) 19990101</div>
        </div>

        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary w-100">수정 완료</button>
            <a href="/mypage/index.do" class="btn btn-outline-secondary w-100">취소</a>
        </div>

    </form>

    <hr class="my-4">
    <div class="text-end">
        <button type="button" class="btn btn-outline-danger btn-sm" data-bs-toggle="modal" data-bs-target="#withdrawModal">
            회원 탈퇴
        </button>
    </div>
</div>

<div class="modal fade" id="withdrawModal" tabindex="-1" aria-labelledby="withdrawModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title text-danger fw-bold" id="withdrawModalLabel">회원 탈퇴</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <p class="text-muted mb-3">탈퇴 시 모든 정보가 삭제되며 복구할 수 없습니다.<br>비밀번호를 입력하여 본인 확인 후 탈퇴해 주세요.</p>

                <c:if test="${not empty withdrawErrorMessage}">
                    <div class="alert alert-danger py-2">${withdrawErrorMessage}</div>
                </c:if>

                <form id="withdrawForm" action="/mypage/withdraw.do" method="post">
                    <div class="mb-3">
                        <label for="withdraw_password" class="form-label fw-semibold">비밀번호 <span class="text-danger">*</span></label>
                        <input type="password"
                               id="withdraw_password"
                               name="withdraw_password"
                               class="form-control"
                               placeholder="현재 비밀번호를 입력하세요"
                               required>
                    </div>
                </form>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">취소</button>
                <button type="submit" form="withdrawForm" class="btn btn-danger">탈퇴하기</button>
            </div>
        </div>
    </div>
</div>

<script>
    const newPw = document.getElementById('new_password');
    const newPwConfirm = document.getElementById('new_password_confirm');
    const matchMsg = document.getElementById('passwordMatchMsg');

    function checkPasswordMatch() {
        if (newPwConfirm.value === '') {
            matchMsg.classList.add('d-none');
            return;
        }
        if (newPw.value !== newPwConfirm.value) {
            matchMsg.classList.remove('d-none');
        } else {
            matchMsg.classList.add('d-none');
        }
    }

    newPw.addEventListener('input', checkPasswordMatch);
    newPwConfirm.addEventListener('input', checkPasswordMatch);

    document.querySelector('form').addEventListener('submit', function (e) {
        if (newPw.value !== '' && newPw.value !== newPwConfirm.value) {
            e.preventDefault();
            matchMsg.classList.remove('d-none');
            newPwConfirm.focus();
        }
    });

    <c:if test="${not empty withdrawErrorMessage}">
    const withdrawModal = new bootstrap.Modal(document.getElementById('withdrawModal'));
    withdrawModal.show();
    </c:if>
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
