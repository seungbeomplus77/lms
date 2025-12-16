<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>로그인</title>
<script src="https://cdn.tailwindcss.com"></script>
<link rel="icon" href="data:;base64,iVBORw0KGgo=">
</head>
<body class="bg-gray-50 min-h-screen flex items-center justify-center">

    <div class="bg-white p-8 rounded shadow-md w-96">

        <h2 class="text-2xl font-bold text-center mb-6 text-gray-800">로그인</h2>

        <!-- 에러 메시지 -->
        <c:if test="${param.error != null}">
            <div class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
                ${sessionScope.loginError != null ? sessionScope.loginError : '아이디 또는 비밀번호가 올바르지 않습니다.'}
            </div>
        </c:if>

        <!-- 로그아웃 메시지 -->
        <c:if test="${param.logout != null}">
            <div class="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4">
                로그아웃 되었습니다.
            </div>
        </c:if>

        <!-- 로그인 폼 -->
        <form action="${pageContext.request.contextPath}/login" method="post">

            <div class="mb-4">
                <label for="loginId" class="block text-gray-700 mb-2">아이디</label>
                <input
                    type="text"
                    id="loginId"
                    name="loginId"
                    value="${cookie.savedLoginId.value}"
                    required
                    autofocus
                    class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-green-400"
                >
            </div>

            <div class="mb-4">
                <label for="password" class="block text-gray-700 mb-2">비밀번호</label>
                <input
                    type="password"
                    id="password"
                    name="password"
                    required
                    class="w-full px-3 py-2 border border-gray-300 rounded focus:outline-none focus:border-green-400"
                >
            </div>

            <!-- 아이디 저장 체크박스 -->
            <div class="mb-6">
                <label class="flex items-center">
                    <input 
                        type="checkbox" 
                        name="saveId" 
                        ${cookie.savedLoginId.value != null ? 'checked' : ''}
                        class="mr-2"
                    >
                    <span class="text-gray-700">아이디 저장</span>
                </label>
            </div>

            <button
                type="submit"
                class="w-full bg-green-400 text-white py-2 rounded hover:bg-green-500"
            >
                로그인
            </button>

        </form>

    </div>
</body>
</html>