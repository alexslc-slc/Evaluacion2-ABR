<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TechGlobal CRM</title>
    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600&family=DM+Mono:wght@400&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

        :root {
            --bg:      #f5f6f9;
            --card:    #ffffff;
            --border:  #e2e6ef;
            --accent:  #4f8ef7;
            --accent2: #7c5cfc;
            --text:    #1a1f2e;
            --muted:   #6b7490;
            --label:   #8892aa;
            --radius:  10px;
        }

        body {
            font-family: 'DM Sans', sans-serif;
            background: var(--bg);
            color: var(--text);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 32px 16px;
        }

        .card {
            width: 100%;
            max-width: 460px;
            background: var(--card);
            border: 1px solid var(--border);
            border-radius: 16px;
            padding: 36px 32px;
            box-shadow: 0 8px 32px rgba(0,0,0,.07);
        }

        /* Header */
        .header {
            display: flex;
            align-items: center;
            gap: 12px;
            margin-bottom: 8px;
        }
        .logo {
            width: 40px; height: 40px;
            background: linear-gradient(135deg, var(--accent), var(--accent2));
            border-radius: 10px;
            display: flex; align-items: center; justify-content: center;
            font-size: 18px;
            flex-shrink: 0;
            box-shadow: 0 4px 14px rgba(79,142,247,.25);
        }
        .header-text small {
            display: block;
            font-size: 11px;
            font-family: 'DM Mono', monospace;
            color: var(--accent);
            letter-spacing: .1em;
            text-transform: uppercase;
            margin-bottom: 2px;
        }
        .header-text h1 {
            font-size: 18px;
            font-weight: 600;
            color: var(--text);
        }

        .subtitle {
            font-size: 13px;
            color: var(--muted);
            margin-bottom: 28px;
            padding-left: 52px;
        }

        /* Nav links */
        .nav { display: flex; flex-direction: column; gap: 10px; margin-bottom: 24px; }

        .nav-link {
            display: flex;
            align-items: center;
            gap: 12px;
            padding: 14px 16px;
            background: var(--bg);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            text-decoration: none;
            color: var(--text);
            font-size: 14px;
            font-weight: 500;
            transition: border-color .2s, box-shadow .2s, background .2s;
        }
        .nav-link:hover {
            border-color: var(--accent);
            background: #fff;
            box-shadow: 0 2px 12px rgba(79,142,247,.12);
        }
        .nav-link .nav-icon {
            font-size: 20px;
            width: 28px;
            text-align: center;
        }
        .nav-link .nav-arrow {
            margin-left: auto;
            color: var(--label);
            font-size: 13px;
        }
        .nav-link:hover .nav-arrow { color: var(--accent); }

        /* Footer */
        .footer {
            border-top: 1px solid var(--border);
            padding-top: 16px;
            font-size: 12px;
            color: var(--label);
            font-family: 'DM Mono', monospace;
            text-align: center;
            line-height: 1.6;
        }
        .footer span {
            display: inline-block;
            padding: 2px 8px;
            background: var(--bg);
            border: 1px solid var(--border);
            border-radius: 6px;
            margin: 2px;
            font-size: 11px;
        }
    </style>
</head>
<body>
<div class="card">

    <div class="header">
        <div class="logo">⚡</div>
        <div class="header-text">
            <small>TechGlobal SAC</small>
            <h1>CRM Multi-Fuente</h1>
        </div>
    </div>

    <p class="subtitle">Sistema de gestión distribuido en tres fuentes de datos.</p>

    <div class="nav">
        <a href="${pageContext.request.contextPath}/cliente?action=listar" class="nav-link">
            <span class="nav-icon">👤</span>
            Gestionar Clientes
            <span class="nav-arrow">›</span>
        </a>
        <a href="${pageContext.request.contextPath}/rubro?action=listar" class="nav-link">
            <span class="nav-icon">📦</span>
            Gestionar Rubros
            <span class="nav-arrow">›</span>
        </a>
    </div>

    <div class="footer">
        Fuentes de datos:<br>
        <span>TXT Histórica</span>
        <span>MongoDB</span>
        <span>MySQL</span>
    </div>

</div>
</body>
</html>
