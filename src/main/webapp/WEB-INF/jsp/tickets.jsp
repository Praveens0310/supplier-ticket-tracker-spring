<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html><head><title>Supplier Tickets</title></head>
<body>
<h1>Supplier Tickets</h1>
<p><a href="${pageContext.request.contextPath}/dashboard.xhtml">JSF dashboard</a></p>
<table border="1" cellpadding="4">
  <tr><th>ID</th><th>Title</th><th>Supplier</th><th>Priority</th><th>Status</th><th>Assignee</th><th>SLA due</th><th>Overdue</th></tr>
  <c:forEach var="t" items="${tickets}">
    <tr>
      <td>${t.id}</td><td><c:out value="${t.title}"/></td><td><c:out value="${t.supplierName}"/></td>
      <td>${t.priority}</td><td>${t.status}</td><td><c:out value="${t.assignee}"/></td>
      <td>${t.slaDueAt}</td><td>${t.overdue}</td>
    </tr>
  </c:forEach>
</table>
<h2>New ticket</h2>
<form:form method="post" modelAttribute="newTicket" action="${pageContext.request.contextPath}/tickets">
  <label>Title <form:input path="title"/></label><form:errors path="title"/><br/>
  <label>Supplier <form:input path="supplierName"/></label><form:errors path="supplierName"/><br/>
  <label>Priority
    <form:select path="priority">
      <form:options items="${priorities}"/>
    </form:select>
  </label><br/>
  <label>Assignee <form:input path="assignee"/></label><br/>
  <button type="submit">Create ticket</button>
</form:form>
<form method="post" action="${pageContext.request.contextPath}/logout">
  <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
  <button type="submit">Log out</button>
</form>
</body></html>
