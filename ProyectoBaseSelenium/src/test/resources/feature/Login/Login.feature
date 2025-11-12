# new feature
# Tags: optional
# mvn clean verify -D cucumber.options="--tags @TestOk"

@Login
Feature: Login SIGES y selección de centro

@Id0001 @TestOk
Scenario: Iniciar sesión y seleccionar centro por defecto
  Given que el usuario abre la aplicación de Siges
  When ingresa las credenciales válidas
  Then debe ver la pantalla de confirmación de login
  And selecciona el centro "CA PRINCIPAL" y acepta
  And cierro el navegador
