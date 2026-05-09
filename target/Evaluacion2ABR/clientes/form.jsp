<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${modo eq 'editar' ? 'Editar' : 'Nuevo'} Cliente - TechGlobal CRM</title>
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
            --radius:  9px;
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
            max-width: 500px;
            background: var(--card);
            border: 1px solid var(--border);
            border-radius: 14px;
            padding: 32px;
            box-shadow: 0 8px 32px rgba(0,0,0,.07);
        }

        .card-header {
            display: flex;
            align-items: center;
            gap: 10px;
            margin-bottom: 24px;
            padding-bottom: 16px;
            border-bottom: 1px solid var(--border);
        }
        .card-header .icon {
            width: 36px; height: 36px;
            background: linear-gradient(135deg, var(--accent), var(--accent2));
            border-radius: 8px;
            display: flex; align-items: center; justify-content: center;
            font-size: 16px;
            box-shadow: 0 4px 12px rgba(79,142,247,.2);
        }
        .card-header small {
            display: block;
            font-size: 11px;
            font-family: 'DM Mono', monospace;
            color: var(--accent);
            letter-spacing: .08em;
            text-transform: uppercase;
        }
        .card-header h2 { font-size: 17px; font-weight: 600; }

        .alert-error {
            background: #fff5f5;
            border: 1px solid #fecaca;
            border-radius: var(--radius);
            padding: 10px 14px;
            margin-bottom: 18px;
            color: #dc2626;
            font-size: 13px;
        }

        .fuente-info {
            background: var(--bg);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            padding: 10px 14px;
            margin-bottom: 18px;
            font-size: 13px;
            color: var(--muted);
        }
        .fuente-info strong { color: var(--text); font-family: 'DM Mono', monospace; }

        .fields { display: flex; flex-direction: column; gap: 16px; }

        .field label {
            display: block;
            font-size: 11px;
            font-weight: 500;
            text-transform: uppercase;
            letter-spacing: .07em;
            color: var(--label);
            margin-bottom: 5px;
        }

        input[type="text"],
        input[type="date"],
        select {
            width: 100%;
            background: var(--bg);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            color: var(--text);
            font-family: 'DM Sans', sans-serif;
            font-size: 14px;
            padding: 10px 13px;
            outline: none;
            transition: border-color .2s, box-shadow .2s;
            appearance: none;
        }
        input[type="text"]:focus,
        input[type="date"]:focus,
        select:focus {
            border-color: var(--accent);
            box-shadow: 0 0 0 3px rgba(79,142,247,.12);
            background: #fff;
        }
        input[readonly] { opacity: .55; cursor: not-allowed; }

        .select-wrap { position: relative; }
        .select-wrap::after {
            content: '▾';
            position: absolute;
            right: 12px; top: 50%;
            transform: translateY(-50%);
            color: var(--label);
            pointer-events: none;
            font-size: 11px;
        }
        .select-wrap select { padding-right: 32px; }

        .actions {
            display: flex;
            gap: 10px;
            margin-top: 8px;
            padding-top: 16px;
            border-top: 1px solid var(--border);
        }

        .btn-save {
            flex: 1;
            padding: 11px;
            background: linear-gradient(135deg, var(--accent), var(--accent2));
            color: #fff;
            border: none;
            border-radius: var(--radius);
            font-family: 'DM Sans', sans-serif;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: opacity .2s;
            box-shadow: 0 4px 14px rgba(79,142,247,.25);
        }
        .btn-save:hover { opacity: .88; }

        .btn-cancel {
            padding: 11px 18px;
            background: transparent;
            color: var(--muted);
            border: 1px solid var(--border);
            border-radius: var(--radius);
            font-family: 'DM Sans', sans-serif;
            font-size: 14px;
            text-decoration: none;
            transition: color .2s, border-color .2s;
        }
        .btn-cancel:hover { color: var(--text); border-color: var(--muted); }
    </style>
</head>
<body>
<div class="card">

    <div class="card-header">
        <div class="icon">👤</div>
        <div>
            <small>TechGlobal CRM</small>
            <h2>${modo eq 'editar' ? 'Editar' : 'Nuevo'} Cliente</h2>
        </div>
    </div>

    <c:if test="${not empty error}">
        <div class="alert-error"><strong>Error:</strong> ${error}</div>
    </c:if>

    <c:if test="${modo eq 'editar'}">
        <div class="fuente-info">
            🔒 Fuente: <strong>${cliente.fuente}</strong> — no editable
        </div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/cliente">
        <input type="hidden" name="modo" value="${modo}">
        <c:if test="${modo eq 'editar'}">
            <input type="hidden" name="fuente" value="${cliente.fuente}">
        </c:if>

        <div class="fields">

            <div class="field">
                <label for="ruc">RUC</label>
                <input type="text" id="ruc" name="ruc" maxlength="11"
                       value="${cliente.ruc}"
                       placeholder="Ej: 20123456789"
                       ${modo eq 'editar' ? 'readonly' : ''}
                       required>
            </div>

            <div class="field">
                <label for="razonSocial">Razón Social</label>
                <input type="text" id="razonSocial" name="razonSocial"
                       value="${cliente.razonSocial}"
                       placeholder="Nombre o razón social completa"
                       required>
            </div>

            <div class="field">
                <label for="fechaRegistro">Fecha de Registro</label>
                <input type="date" id="fechaRegistro" name="fechaRegistro"
                       value="${cliente.fechaRegistro}" required>
            </div>

            <div class="field">
                <label for="idRubro">ID Rubro</label>
                <input type="text" id="idRubro" name="idRubro"
                       value="${cliente.idRubro}"
                       placeholder="Código del rubro"
                       required>
            </div>

            <c:if test="${modo ne 'editar'}">
            <div class="field">
                <label for="fuente">Fuente de Datos</label>
                <div class="select-wrap">
                    <select id="fuente" name="fuente">
                        <option value="TXT">Histórica (TXT)</option>
                        <option value="MONGO">Anterior (MongoDB)</option>
                        <option value="MYSQL">Actual (MySQL)</option>
                    </select>
                </div>
            </div>
            </c:if>

            <div class="actions">
                <button type="submit" class="btn-save">Guardar</button>
                <a href="${pageContext.request.contextPath}/cliente?action=listar" class="btn-cancel">Cancelar</a>
            </div>

        </div>
    </form>

</div>
</body>
</html>
