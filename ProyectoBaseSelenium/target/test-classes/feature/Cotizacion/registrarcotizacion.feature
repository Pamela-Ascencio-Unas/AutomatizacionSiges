Feature: Registro y gestión de cotizaciones en SIGES
  Como usuario del sistema SIGES
  Quiero registrar, validar y administrar cotizaciones
  Para asegurar el correcto funcionamiento del módulo de cotizaciones

  Background:
    Given que el usuario inicia sesion correctamente en SIGES
    And selecciona el centro "CA PRINCIPAL"
    And accede al modulo de Cotizacion

  @TestOk @Cotizacion001
  Scenario: Crear una nueva cotización sin agregar productos
    When el usuario hace clic en "Nueva Cotización"
    And deja el carrito vacio
    And el usuario hace clic en "Guardar"
    Then el sistema muestra mensaje de error "Es necesario seleccionar al menos un producto."

  @TestOk @Cotizacion002
  Scenario: Crear cotización sin fecha de vencimiento
    When el usuario hace clic en "Nueva Cotización"
    And selecciona un producto valido como "5705 | BOTON DE ACCIONAMIENTO LATERAL CUAD. BREMEN NSAF"
    And deja la fecha de vencimiento vacia
    And el usuario hace clic en "Guardar"
    Then el sistema muestra mensaje de error "Es necesario ingresar la fecha de cotización."

  @TestOk @Cotizacion003
  Scenario: Crear cotización sin cliente
    When el usuario hace clic en "Nueva Cotización"
    And selecciona un producto valido como "5705 | BOTON DE ACCIONAMIENTO LATERAL CUAD. BREMEN NSAF"
    And no selecciona cliente
    And llena la fecha de vencimiento "05/11/2025"
    And el usuario hace clic en "Guardar"
    Then el sistema muestra mensaje de error "Es necesario ingresar un cliente válido."

  @TestOk @Cotizacion004
  Scenario: Crear cotización con importe total igual a 0
    When el usuario hace clic en "Nueva Cotización"
    And selecciona producto "5868 | CANDADO CUERPO DE HIERRO 30 MM COLOR LATON TRUPER" con cantidad 0
    And llena la fecha de vencimiento "05/11/2025"
    And el usuario hace clic en "Guardar"
    Then el sistema muestra mensaje de error "El importe total debe ser mayor a 0.00."

  @TestOk @Cotizacion005
  Scenario: Crear cotización válida con un producto y cliente
    When el usuario hace clic en "Nueva Cotización"
    And selecciona cliente "000000000"
    And selecciona producto "1083037501 | LATEX ALMENDRA 1 GL FAST" con cantidad 2
    And llena la fecha de vencimiento "05/11/2025"
    And el usuario hace clic en "Guardar"
    Then el sistema muestra mensaje "Cotización registrada exitosamente."

  @TestOk @Cotizacion006
  Scenario: Verificar que la cotización creada se muestre en la bandeja
    Given existe una cotización registrada
    When el usuario regresa a la bandeja de cotizaciones
    Then la cotizacion se muestra en la lista con estado "Confirmado"

  @TestOk @Cotizacion007
  Scenario: Buscar cotización por cliente
    Given existen varias cotizaciones registradas
    When el usuario ingresa el nombre del cliente en el campo "Buscar"
    Then el sistema muestra solo las cotizaciones del cliente indicado

  @TestOk @Cotizacion008
  Scenario: Filtrar cotizaciones por rango de fechas
    Given existen cotizaciones registradas en distintas fechas
    When el usuario selecciona rango del "01/11/2025" al "05/11/2025"
    Then el sistema muestra solo las cotizaciones dentro del rango

  @TestOk @Cotizacion009
  Scenario: Editar una cotización existente
    Given el usuario visualiza la bandeja de cotizaciones
    When el usuario hace clic en "Editar"
    And modifica la cantidad de un producto
    And el usuario hace clic en "Guardar"
    Then el sistema muestra mensaje "La operación se realizó con éxito."

  @TestOk @Cotizacion010
  Scenario: Eliminar una cotización existente
    Given el usuario visualiza la bandeja de cotizaciones
    When el usuario hace clic en "Eliminar"
    Then el sistema solicita confirmacion y elimina el registro

  @TestOk @Cotizacion011
  Scenario: Intentar eliminar una cotización inexistente
    When el usuario intenta eliminar un registro no disponible
    Then el sistema muestra mensaje "No se encontró la cotización."

  @TestOk @Cotizacion012
  Scenario: Crear cotización con varios productos
    When el usuario hace clic en "Nueva Cotización"
    And agrega tres productos validos
    And llena los campos obligatorios
    And el usuario hace clic en "Guardar"
    Then el sistema registra la cotizacion con el importe total correcto

  @TestOk @Cotizacion013
  Scenario: Crear cotización sin seleccionar alias
    When el usuario crea una cotización sin ingresar alias
    And selecciona un producto valido como "1083037501 | LATEX ALMENDRA 1 GL FAST"
    And llena la fecha de vencimiento "05/11/2025"
    Then el sistema permite continuar y registra la cotización correctamente

  @TestOk @Cotizacion014
  Scenario: Verificar que el monto total se actualiza al cambiar cantidades
    When el usuario cambia la cantidad del producto "VT03004 | INTERRUPTOR DOBLE 2/S PLATA VETO" de 1 a 3 unidades
    Then el sistema recalcula automaticamente el importe total

  @TestOk @Cotizacion015
  Scenario: Intentar guardar cotización con producto sin stock
    When el usuario selecciona un producto sin stock disponible como "9900400337 | LATEX BEIGE (4L) INTERPAINTS"
    Then el sistema muestra mensaje de error "No hay stock suficiente para este producto."

  @TestOk @Cotizacion016
  Scenario: Verificar cotización con y sin IGV
    When el usuario marca la opcion "Cotización con IGV"
    Then el sistema recalcula el total incluyendo IGV

  @TestOk @Cotizacion017
  Scenario: Validar formato de fecha incorrecto
    When el usuario ingresa una fecha invalida "32/13/2025"
    Then el sistema muestra mensaje de error "Formato de fecha incorrecto."

  @TestOk @Cotizacion018
  Scenario: Cancelar registro de cotización
    When el usuario hace clic en "Nueva Cotización"
    And el usuario hace clic en "Cerrar"
    Then el sistema regresa a la bandeja sin guardar cambios

  @TestOk @Cotizacion019
  Scenario: Verificar persistencia tras refrescar página
    Given el usuario tiene cotizaciones registradas
    When refresca la bandeja
    Then las cotizaciones siguen visibles

  @TestOk @Cotizacion020
  Scenario: Exportar cotizaciones a Excel
    Given existen cotizaciones registradas
    When el usuario hace clic en el boton de exportar
    Then el sistema descarga el archivo Excel con la informacion de cotizaciones
