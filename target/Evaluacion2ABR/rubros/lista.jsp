<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rubros - TechGlobal CRM</title>
    <link href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600&family=DM+Mono:wght@400&display=swap" rel="stylesheet">
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

        :root {
            --bg:      #f5f6f9;
            --card:    #ffffff;
            --border:  #e2e6ef;
            --accent:  #4f8ef7;
            --accent2: #7c5cfc;
            --danger:  #f05252;
            --text:    #1a1f2e;
            --muted:   #6b7490;
            --label:   #8892aa;
            --mongo:   #16a34a;
            --mysql:   #d97706;
            --txt:     #4f8ef7;
            --radius:  9px;
        }

        body {
            font-family: 'DM Sans', sans-serif;
            background: var(--bg);
            color: var(--text);
            min-height: 100vh;
            padding: 32px 24px 64px;
        }

        .page { max-width: 960px; margin: 0 auto; }

        .topbar {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 24px;
            flex-wrap: wrap;
            gap: 12px;
        }

        .topbar-left { display: flex; align-items: center; gap: 10px; }

        .logo {
            width: 36px; height: 36px;
            background: linear-gradient(135deg, var(--accent), var(--accent2));
            border-radius: 8px;
            display: flex; align-items: center; justify-content: center;
            font-size: 15px;
            flex-shrink: 0;
            box-shadow: 0 4px 12px rgba(79,142,247,.2);
        }
        .topbar-left small {
            display: block;
            font-size: 11px;
            font-family: 'DM Mono', monospace;
            color: var(--accent);
            letter-spacing: .08em;
            text-transform: uppercase;
        }
        .topbar-left h1 { font-size: 17px; font-weight: 600; }

        .topbar-actions { display: flex; gap: 8px; }

        .btn-new {
            padding: 9px 16px;
            background: linear-gradient(135deg, var(--accent), var(--accent2));
            color: #fff;
            border-radius: var(--radius);
            text-decoration: none;
            font-size: 13px;
            font-weight: 600;
            transition: opacity .2s;
            box-shadow: 0 4px 12px rgba(79,142,247,.22);
        }
        .btn-new:hover { opacity: .88; }

        .btn-home {
            padding: 9px 14px;
            background: var(--card);
            color: var(--muted);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            text-decoration: none;
            font-size: 13px;
            transition: color .2s, border-color .2s;
        }
        .btn-home:hover { color: var(--text); border-color: var(--muted); }

        .alert-error {
            background: #fff5f5;
            border: 1px solid #fecaca;
            border-radius: var(--radius);
            padding: 10px 14px;
            margin-bottom: 16px;
            color: #dc2626;
            font-size: 13px;
        }

        .table-card {
            background: var(--card);
            border: 1px solid var(--border);
            border-radius: 14px;
            overflow: hidden;
            box-shadow: 0 4px 20px rgba(0,0,0,.06);
        }

        table { width: 100%; border-collapse: collapse; }

        thead tr {
            background: var(--bg);
            border-bottom: 1px solid var(--border);
        }
        thead th {
            padding: 12px 14px;
            text-align: left;
            font-size: 11px;
            font-family: 'DM Mono', monospace;
            letter-spacing: .1em;
            text-transform: uppercase;
            color: var(--label);
            font-weight: 500;
        }
        thead th:last-child { text-align: center; }

        tbody tr {
            border-bottom: 1px solid var(--border);
            transition: background .15s;
        }
        tbody tr:last-child { border-bottom: none; }
        tbody tr:hover { background: #f8f9ff; }

        tbody td {
            padding: 12px 14px;
            font-size: 13px;
            vertical-align: middle;
        }

        .mono { font-family: 'DM Mono', monospace; font-size: 12px; color: var(--muted); }

        /* Nivel riesgo */
        .riesgo {
            display: inline-block;
            padding: 2px 9px;
            border-radius: 10px;
            font-size: 11px;
            font-family: 'DM Mono', monospace;
            font-weight: 500;
        }
        .riesgo.alto  { background: #fff5f5; color: #dc2626; border: 1px solid #fecaca; }
        .riesgo.medio { background: #fffbeb; color: #d97706; border: 1px solid #fde68a; }
        .riesgo.bajo  { background: #f0fdf4; color: #16a34a; border: 1px solid #bbf7d0; }

        /* Fuente */
        .fuente {
            display: inline-block;
            padding: 2px 9px;
            border-radius: 10px;
            font-size: 11px;
            font-family: 'DM Mono', monospace;
        }
        .fuente.MONGO { background: #f0faf0; color: var(--mongo); border: 1px solid #b7edb0; }
        .fuente.MYSQL { background: #fff8f0; color: var(--mysql); border: 1px solid #fdd9a0; }
        .fuente.TXT   { background: #f0f5ff; color: var(--txt);   border: 1px solid #b8d0fb; }

        /* Actions */
        .actions-cell { text-align: center; }
        .action-btn {
            display: inline-block;
            padding: 4px 11px;
            border-radius: 6px;
            font-size: 12px;
            font-weight: 500;
            text-decoration: none;
            margin: 0 2px;
            transition: background .15s;
        }
        .action-btn.edit   { color: var(--accent); background: #eef4ff; border: 1px solid #c3d9fd; }
        .action-btn.edit:hover { background: #dceafe; }
        .action-btn.delete { color: var(--danger); background: #fff5f5; border: 1px solid #fecaca; }
        .action-btn.delete:hover { background: #fee2e2; }

        .empty-state {
            text-align: center;
            padding: 48px 24px;
            color: var(--label);
            font-size: 14px;
        }
    </style>
</head>
<body>
<div class="page">

    <div class="topbar">
        <div class="topbar-left">
            <div class="logo">📦</div>
            <div>
                <small>TechGlobal CRM</small>
                <h1>Rubros Consolidados</h1>
            </div>
        </div>
        <div class="topbar-actions">
            <a href="${pageContext.request.contextPath}/rubro?action=nuevo" class="btn-new">+ Nuevo Rubro</a>
            <a href="${pageContext.request.contextPath}/index.jsp" class="btn-home">⌂ Inicio</a>
        </div>
    </div>

    <c:if test="${not empty error}">
        <div class="alert-error"><strong>Error:</strong> ${error}</div>
    </c:if>

    <div class="table-card">
        <table>
            <thead>
                <tr>
                    <th>ID Rubro</th>
                    <th>Descripción</th>
                    <th>Sector</th>
                    <th>Nivel Riesgo</th>
                    <th>Fuente</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty rubros}">
                        <tr>
                            <td colspan="6">
                                <div class="empty-state">📂 No hay registros disponibles.</div>
                            </td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="r" items="${rubros}">
                        <tr>
                            <td class="mono">${r.idRubro}</td>
                            <td style="font-weight:500">${r.descripcion}</td>
                            <td style="color:var(--muted)">${r.sector}</td>
                            <td><span class="riesgo ${r.nivelRiesgo}">${r.nivelRiesgo}</span></td>
                            <td><span class="fuente ${r.fuente}">${r.fuente}</span></td>
                            <td class="actions-cell">
                                <a href="${pageContext.request.contextPath}/rubro?action=editar&idRubro=${r.idRubro}&fuente=${r.fuente}"
                                   class="action-btn edit">Editar</a>
                                <a href="${pageContext.request.contextPath}/rubro?action=eliminar&idRubro=${r.idRubro}&fuente=${r.fuente}"
                                   class="action-btn delete"
                                   onclick="return confirm('¿Eliminar rubro ${r.idRubro}?')">Eliminar</a>
                            </td>
                        </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>

</div>
</body>
</html>
