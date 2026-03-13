<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>관리자 - 상품 관리</title>
</head>
<body>
<h2>${empty product ? '신규 상품 등록' : '기존 상품 수정'}</h2>
<c:choose>
<c:when test="${empty product}">
<form action="/admin/product/register.do" method="post" enctype="multipart/form-data" onsubmit="return validateForm();">
    </c:when>
    <c:otherwise>
    <<form action="/admin/product/updateAction.do?productId=${product.productId}" method="post" enctype="multipart/form-data" onsubmit="return validateForm();">
        </c:otherwise>
        </c:choose>

        <div>
            <label>상품명:</label>
            <input type="text" name="productName" value="${product.productName}" required>
        </div>
        <div>
            <label>가격:</label>
            <input type="number" name="productPrice" value="${product.productPrice}" min="0" required>
        </div>
        <div>
            <label>재고:</label>
            <input type="number" name="productStock" value="${product.productStock}" min="0" required>
        </div>
        <div>
            <div class="mb-3">
                <label for="categorySelect" class="form-label">카테고리 선택 (최대 3개)</label>
                <select class="form-select" id="categorySelect">
                    <option value="" selected disabled>어떤 카테고리에 넣으실까요?</option>
                    <c:forEach var="cat" items="${categories}">
                        <option value="${cat.categoryId}" data-name="${cat.categoryName}">${cat.categoryName}</option>
                    </c:forEach>
                </select>
            </div>

            <div id="selectedCategoriesContainer" style="display: flex; gap: 10px; margin-bottom: 20px; flex-wrap: wrap;">
                <c:if test="${not empty product and not empty product.categories}">
                    <c:forEach var="myCat" items="${product.categories}">
                        <div style="padding: 5px 10px; background-color: #f0f0f0; border: 1px solid #ccc; border-radius: 5px; display: flex; align-items: center; gap: 5px;">
                            <span>${myCat.categoryName}</span>
                            <button type="button" style="border: none; background: none; color: red; cursor: pointer; font-weight: bold;" onclick="removeCategory(this, '${myCat.categoryId}')">X</button>
                            <input type="hidden" name="categoryIds" value="${myCat.categoryId}">
                        </div>
                    </c:forEach>
                </c:if>
            </div>
        </div>
        <div>
            <label>상품 이미지:</label>
            <c:if test="${not empty product}">
                <p>현재 이미지: <img src="${product.displayImage}" width="50"></p>
            </c:if>
            <input type="file" name="productImage" accept="image/*">
        </div>
        <hr>
        <button type="submit">${empty product ? '등록' : '수정 내용 저장'}</button>
    </form>

</body>
<script>

    function validateForm() {
        const hiddenInputs = document.querySelectorAll('input[name="categoryIds"]');
        if (hiddenInputs.length === 0) {
            alert("카테고리를 최소 1개 이상 선택해야 합니다.");
            return false;
        }
        return true;
    }
    document.addEventListener("DOMContentLoaded", function() {
        const categorySelect = document.getElementById('categorySelect');
        const container = document.getElementById('selectedCategoriesContainer');

        let selectedIds = [];

        <c:if test="${not empty product and not empty product.categories}">
        <c:forEach var="myCat" items="${product.categories}">
        selectedIds.push('${myCat.categoryId}');
        </c:forEach>
        </c:if>

        categorySelect.addEventListener('change', function() {
            const selectedOption = this.options[this.selectedIndex];
            const catId = selectedOption.value;
            const catName = selectedOption.getAttribute('data-name');

            if (selectedIds.includes(catId)) {
                alert("이미 선택된 카테고리입니다.");
                this.value = "";
                return;
            }

            if (selectedIds.length >= 3) {
                alert("카테고리는 최대 3개까지만 선택할 수 있습니다.");
                this.value = "";
                return;
            }

            selectedIds.push(catId);

            const tagDiv = document.createElement('div');
            tagDiv.style.cssText = "padding: 5px 10px; background-color: #f0f0f0; border: 1px solid #ccc; border-radius: 5px; display: flex; align-items: center; gap: 5px;";
            tagDiv.innerHTML = `
                <span>\${catName}</span>
                <button type="button" style="border: none; background: none; color: red; cursor: pointer; font-weight: bold;" onclick="removeCategory(this, '\${catId}')">X</button>
                <input type="hidden" name="categoryIds" value="\${catId}">
            `;

            container.appendChild(tagDiv);
            this.value = "";
        });

        window.removeCategory = function(button, idToRemove) {
            selectedIds = selectedIds.filter(id => id !== idToRemove);
            button.parentElement.remove();
        };
    });
</script>
</html>