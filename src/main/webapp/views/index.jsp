<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Citizen Plan Search</title>
</head>
<body>

    <h2>Search Citizen Plans</h2>
    
    <!-- Form for Search -->
    <form:form action="search" method="post" modelAttribute="search">
        <table>
            <tr>
                <td>Plan Name:</td>
                <td>
                    <form:select path="planName">
                        <form:option value="" label="--Select--"/>
                        <form:options items="${planName}"/>
                    </form:select>
                </td>
            </tr>
            <tr>
                <td>Plan Status:</td>
                <td>
                    <form:select path="planStatus">
                        <form:option value="" label="--Select--"/>
                        <form:options items="${planStatus}"/>
                    </form:select>
                </td>
            </tr>
            <tr>
                <td>Gender:</td>
                <td>
                    <form:select path="gender">
                        <form:option value="" label="--Select--"/>
                        <form:option value="Male" label="Male"/>
                        <form:option value="Female" label="Female"/>
                    </form:select>
                </td>
            </tr>
            <tr>
                <td>Start Date:</td>
                <td><form:input path="startDate" type="date"/></td>
            </tr>
            <tr>
                <td>End Date:</td>
                <td><form:input path="endDate" type="date"/></td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="Search"/>
                </td>
            </tr>
        </table>
    </form:form>

    <hr/>

    <h3>Search Results</h3>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Plan Name</th>
                <th>Plan Status</th>
                <th>Gender</th>
                <th>Benefit Amount</th>
                <th>Denial Reason</th>
                <th>Start Date</th>
                <th>End Date</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="plan" items="${plans}">
                <tr>
                    <td>${plan.id}</td>
                    <td>${plan.name}</td>
                    <td>${plan.planName}</td>
                    <td>${plan.planStatus}</td>
                    <td>${plan.gender}</td>
                    <td>${plan.benifitAmt}</td>
                    <td>${plan.denialReason}</td>
                    <td>${plan.startDate}</td>
                    <td>${plan.endDate}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <br>
    <a href="excel">Excel</a>
    <a href="pdf">Pdf</a>

</body>
</html>
