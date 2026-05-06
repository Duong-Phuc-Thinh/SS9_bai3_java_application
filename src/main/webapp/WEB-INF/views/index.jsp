<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>RikkeiMall Theme</title>
    <style>
        :root {
            color-scheme: ${darkMode ? 'dark' : 'light'};
            font-family: Arial, sans-serif;
        }

        body {
            margin: 0;
            min-height: 100vh;
            background: ${darkMode ? '#111827' : '#f8fafc'};
            color: ${darkMode ? '#f9fafb' : '#111827'};
            display: grid;
            place-items: center;
        }

        main {
            width: min(92vw, 560px);
            padding: 32px;
            border: 1px solid ${darkMode ? '#374151' : '#d1d5db'};
            border-radius: 8px;
            background: ${darkMode ? '#1f2937' : '#ffffff'};
            box-shadow: 0 12px 30px rgba(15, 23, 42, 0.12);
        }

        h1 {
            margin: 0 0 12px;
            font-size: 28px;
        }

        p {
            margin: 0 0 24px;
            line-height: 1.5;
        }

        form {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
        }

        button {
            min-width: 132px;
            padding: 12px 18px;
            border: 1px solid ${darkMode ? '#6b7280' : '#9ca3af'};
            border-radius: 6px;
            background: ${darkMode ? '#111827' : '#f3f4f6'};
            color: inherit;
            cursor: pointer;
            font-weight: 700;
        }

        button.active {
            background: ${darkMode ? '#f9fafb' : '#111827'};
            color: ${darkMode ? '#111827' : '#ffffff'};
        }
    </style>
</head>
<body>
<main>
    <h1>RikkeiMall</h1>
    <p>Giao diện hiện tại: <strong>${theme}</strong></p>
    <form action="${pageContext.request.contextPath}/change-theme" method="post">
        <button class="${theme == 'light' ? 'active' : ''}" type="submit" name="theme" value="light">
            Light Mode
        </button>
        <button class="${theme == 'dark' ? 'active' : ''}" type="submit" name="theme" value="dark">
            Dark Mode
        </button>
    </form>
</main>
</body>
</html>
