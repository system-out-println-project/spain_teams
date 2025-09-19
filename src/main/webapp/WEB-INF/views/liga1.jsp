<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
	<head>
		<meta charset="utf-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0">
		<title>My Spring MVC Application</title>
	</head>
	<body>
		<pre>
			<h3>Teams</h3>
			<c:forEach items="${teams}" var="item">
				${item.getName()}, ${item.getFounded()}
			</c:forEach>
			
			<br />
			<br />
			
			<h3>Top 5</h3>
			<c:forEach items="${top5}" var="item">
				${item.getName()}, ${item.getFounded()}
			</c:forEach>
		</pre>
	</body>
</html>