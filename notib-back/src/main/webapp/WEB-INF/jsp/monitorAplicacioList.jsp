<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib tagdir="/WEB-INF/tags/notib" prefix="not"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%
	es.caib.notib.back.config.scopedata.SessionScopedContext ssc = (es.caib.notib.back.config.scopedata.SessionScopedContext)request.getAttribute("sessionScopedContext");
	pageContext.setAttribute("isRolActualAdministrador", es.caib.notib.back.helper.RolHelper.isUsuariActualAdministrador(ssc.getRolActual()));
	pageContext.setAttribute("isRolActualAdministradorLectura", es.caib.notib.back.helper.RolHelper.isUsuariActualAdministradorLectura(ssc.getRolActual()));
%>
<html>
<head>
	<title><spring:message code="monitor.aplicacio.list.titol"/></title>
	<script src="<c:url value="/webjars/datatables.net/1.10.19/js/jquery.dataTables.min.js"/>"></script>
	<script src="<c:url value="/webjars/datatables.net-bs/1.10.19/js/dataTables.bootstrap.min.js"/>"></script>
	<link href="<c:url value="/webjars/datatables.net-bs/1.10.19/css/dataTables.bootstrap.min.css"/>" rel="stylesheet"></link>
	<link href="<c:url value="/webjars/datatables.net-bs/1.10.19/css/dataTables.bootstrap.min.css"/>" rel="stylesheet"></link>
	<script src="<c:url value="/webjars/datatables.net-select/1.1.2/js/dataTables.select.min.js"/>"></script>
	<link href="<c:url value="/webjars/datatables.net-select-bs/1.1.2/css/select.bootstrap.min.css"/>" rel="stylesheet"></link>
	<link href="<c:url value="/webjars/select2/4.0.5/dist/css/select2.min.css"/>" rel="stylesheet"/>
	<link href="<c:url value="/webjars/select2-bootstrap-theme/0.1.0-beta.4/dist/select2-bootstrap.min.css"/>" rel="stylesheet"/>
	<script src="<c:url value="/webjars/select2/4.0.5/dist/js/select2.min.js"/>"></script>
	<script src="<c:url value="/webjars/select2/4.0.5/dist/js/i18n/${requestLocale}.js"/>"></script>
	<link href="<c:url value="/webjars/bootstrap-datepicker/1.6.1/dist/css/bootstrap-datepicker.min.css"/>" rel="stylesheet"/>
	<script src="<c:url value="/webjars/bootstrap-datepicker/1.6.1/dist/js/bootstrap-datepicker.min.js"/>"></script>
	<script src="<c:url value="/webjars/bootstrap-datepicker/1.6.1/dist/locales/bootstrap-datepicker.${requestLocale}.min.js"/>"></script>
	<script src="<c:url value="/webjars/jsrender/1.0.0-rc.70/jsrender.min.js"/>"></script>
	<script src="<c:url value="/js/webutil.common.js"/>"></script>
	<script src="<c:url value="/js/webutil.datatable.js"/>"></script>
	<link href="<c:url value="/css/entitatusuari.css"/>" rel="stylesheet" type="text/css">
</head>
<body>
	<form:form id="form-filtre" action="" method="post" cssClass="well" modelAttribute="monitorAplicacioFiltreCommand">
		<div class="row">
			<div class="col-md-3">
				<not:inputText name="aplicacio" inline="true"  placeholderKey="monitor.aplicacio.list.filtre.aplicacio"/>
			</div>
			<div class="col-md-4">
				<not:inputText name="url" inline="true"  placeholderKey="monitor.aplicacio.list.filtre.url"/>
			</div>
			<div class="col-md-2">
				<not:inputText name="numCrides" inline="true"  placeholderKey="monitor.aplicacio.list.filtre.numCrides"/>
			</div>
			<div class="col-md-2">
				<not:inputSelect id="versioApi" name="versioApi" optionItems="${versionsApi}" optionValueAttribute="value"
								 optionTextKeyAttribute="text" emptyOption="true" placeholderKey="monitor.aplicacio.list.filtre.versioApi" inline="true"/>
			</div>
		</div>
		<div class="row">
			<div class="col-md-3">
				<not:inputDate name="createdDateInici" placeholderKey="monitor.aplicacio.list.filtre.createdDateInici" inline="true" required="false" />
			</div>
			<div class="col-md-3">
				<not:inputDate name="createdDateFinal" placeholderKey="monitor.aplicacio.list.filtre.createdDateFinal" inline="true" required="false" />
			</div>
			<div class="col-md-3">
				<not:inputDate name="lastModifiedDateInici" placeholderKey="monitor.aplicacio.list.filtre.lastModifiedDateInici" inline="true" required="false" />
			</div>
			<div class="col-md-3">
				<not:inputDate name="lastModifiedDateFinal" placeholderKey="monitor.aplicacio.list.filtre.lastModifiedDateFinal" inline="true" required="false" />
			</div>
		</div>
		<div class="col-md-2 pull-right form-buttons"  style="text-align: right;">
			<button id="btn-netejar-filtre" type="submit" name="netejar" value="netejar" class="btn btn-default"><spring:message code="comu.boto.netejar"/></button>
			<button type="submit" name="accio" value="filtrar" class="btn btn-primary"><span class="fa fa-filter"></span> <spring:message code="comu.boto.filtrar"/></button>
		</div>
	</form:form>
	<script id="botonsTemplate" type="text/x-jsrender">
		<div class="text-right">
        	<div class="btn-group">
				<a class="btn btn-success" href="<c:url value="/entitat/${entitat.id}/aplicacio/diagnostic"/>" data-toggle="modal" style="margin-right:10px"><span class="fa fa-list"></span>&nbsp;<spring:message code="integracio.diagnostic"/></a>
			</div>
		</div>
	</script>
	<table
		id="taulaMonitorAplicacions"
		data-toggle="datatable"
		data-url="<c:url value="/monitorAplicacions/datatable"/>"
		data-search-enabled="false"
		data-selection-enabled="false"
		data-default-order="0"
		data-default-dir="asc"
		data-botons-template="#botonsTemplate"
		class="table table-bordered table-striped"
		style="width:100%">
		<thead>
			<tr>

				<th data-col-name="aplicacio" data-template="#cellAplicacioTemplate"><spring:message code="monitor.aplicacio.list.aplicacio"/>
					<script id="cellAplicacioTemplate" type="text/x-jsrender">
						{{:aplicacio.usuariCodi}}
					</script>
				</th>
				<th data-col-name="url"><spring:message code="monitor.aplicacio.list.url"/></th>
				<th data-col-name="createdDate" data-converter="datetime" ><spring:message code="monitor.aplicacio.list.createdDate"/></th>
				<th data-col-name="lastModifiedDate" data-converter="datetime" ><spring:message code="monitor.aplicacio.list.lastModifiedDate"/></th>
				<th data-col-name="versioApi"><spring:message code="monitor.aplicacio.list.versioApi"/></th>
				<th data-col-name="numCrides"><spring:message code="monitor.aplicacio.list.numCrides"/></th>
			</tr>
		</thead>
	</table>

<script>
	$(document).ready(() =>   {
		$('#btn-netejar-filtre').click(() => {
			$(':input', $('#form-filtre')).each((x, y) => {
				let type = y.type, tag = y.tagName.toLowerCase();
				if (type === 'text') {
					y.value = '';
				}
				if (tag === 'select') {
					y.selectedIndex = 0;
				}
			});
			$('#form-filtre').submit();
		});
	});
</script>
</body>
