<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><title>Supplier Ticket Tracker - Login</title></head>
<body>
<h1>Supplier Ticket Tracker</h1>
<c:if test="${param.error != null}"><p style="color:red">Invalid username or password.</p></c:if>
<c:if test="${param.logout != null}"><p>You have been logged out.</p></c:if>
<form method="post" action="${pageContext.request.contextPath}/login">
  <label>Username <input type="text" name="username" required/></label><br/>
  <label>Password <input type="password" name="password" required/></label><br/>
  <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
  <button type="submit">Sign in</button>
</form>
<p>Demo users (local lab only): admin/admin123, praveen/user123</p>
</body></html>
