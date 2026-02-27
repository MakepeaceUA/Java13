<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Калькулятор JSP</title>
</head>
<body>

    <form action="calculate" method="post">

        <p>Введите числа:</p>
    
        1. <input type="number" name="num1" step="any" required value="${n1}"><br><br>
        2. <input type="number" name="num2" step="any" required value="${n2}"><br><br>
        3. <input type="number" name="num3" step="any" required value="${n3}"><br><br>

        <p>Выберите действие:</p>

        <label>
            <input type="radio" name="operation" value="max" ${op == null || op == 'max' ? 'checked' : ''}>
            Максимум
        </label>
        <br>

        <label>
            <input type="radio" name="operation" value="min" ${op == 'min' ? 'checked' : ''}>
            Минимум
        </label>
        <br>

        <label>
            <input type="radio" name="operation" value="avg" ${op == 'avg' ? 'checked' : ''}>
            Среднее арифметическое
        </label>
        <br><br>

        <input type="submit" value="Получить результат">
    </form>

    <br><hr><br>

    <% if (request.getAttribute("resultVal") != null) { %>

        <p>Результат операции (<b>${resultLabel}</b>):</p>

        <input type="text" value="${resultVal}" readonly size="20">

    <% } %>

</body>
</html>