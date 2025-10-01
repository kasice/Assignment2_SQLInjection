<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration Form</title>
</head>
<style>
        .required { color: red; }
       
        
    </style>
<body background="images/space1.jpg">

<h2>Registration Form</h2>
    <!-- form action ="SignupServlet" method="post"> -->
		<form action="<%=request.getContextPath()%>/SignupServlet"
			method="post" autocomplete="off">
        <label for="userid">User Id:</label><br>
        <input type="text" id="userid" name="userid" required minlength="5" maxlength="12">
        <span class="required">Required and must be of length 5 to 12.</span><br><br>

        <label for="password">Password:</label><br>
        <input type="password" id="password" name="password" required minlength="7" maxlength="12">
        <span class="required">Required and must be of length 7 to 12.</span><br><br>

        <label for="name">Name:</label><br>
        <input type="text" id="name" name="name" required pattern="[A-Za-z]+">
        <span class="required">Required and alphabets only.</span><br><br>

        <label for="address">Address:</label><br>
        <input type="text" id="address" name="address" placeholder="Optional">
        <br><br>

        <label for="country">Country:</label><br>
        <select id="country" name="country" required>
            <option value="">Please select a country</option>
            <option value="South Africa">South Africa</option>
            <option value="Malawi">Malawi</option>
            <option value="Cameroon">Cameroon</option>
        </select>
        <span class="required">Required. Must select a country.</span><br><br>

        <label for="zipcode">ZIP Code:</label><br>
        <input type="text" id="zipcode" name="zipcode" required pattern="\d+">
        <span class="required">Required. Must be numeric only.</span><br><br>

        <label for="email">Email:</label><br>
        <input type="email" id="email" name="email" required>
        <span class="required">Required. Must be a valid email.</span><br><br>

        <label for="sex">Sex:</label><br>
        <input type="radio" id="male" name="sex" value="male" required> Male
        <input type="radio" id="female" name="sex" value="female" required> Female
        <span class="required">Required.</span><br><br>

        <label for="language">Language:</label><br>
        <input type="checkbox" id="english" name="language" value="english" required> English
        <input type="checkbox" id="nonenglish" name="language" value="nonenglish"> Non English
        <span class="required">Required. Select one.</span><br><br>

        <label for="about">About:</label><br>
        <textarea id="about" name="about" placeholder="optional"></textarea >
            <br><br>
            <img alt="" src="images/kacher.jpg" width="10%"height="10%">
             <br><br>

        <button type="submit">Submit</button>
    </form>
</body>

</html>
