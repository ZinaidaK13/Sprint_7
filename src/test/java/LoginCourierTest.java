import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.core.IsEqual.equalTo;
import io.qameta.allure.junit4.DisplayName;
public class LoginCourierTest extends BaseAPITest {

    @Before
    public void CourierCreation(){
        CreateCourierRequest request = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));}


    @Test
    @DisplayName("Курьер может авторизоваться")
    public void testLoginCourierWithValidCredentials () {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Обязательные поля для авторизации")
    public void testLoginCourierWithValidCredentialsReturn200 () {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }
    @Test
    @DisplayName("Ошибка при неверном логине")
    public void testLoginCourierWithNonExistentLoginReturns404()  {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_GUEST_LOGIN, Data.COURIER_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));;
    }
    @Test
    @DisplayName("Ошибка при неверном пароле")
    public void testLoginCourierWithWrongPasswordReturns404()  {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_LOGIN, Data.COURIER_GUEST_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Ошибка если нет логина")
    public void testLoginCourierWithEmptyFieldsReturn400()  {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.EMPTY_LOGIN, Data.COURIER_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));;
    }
    @Test
    @DisplayName("Ошибка если нет пароля")
    public void testPasswordCourierWithEmptyFieldsReturn400()  {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_LOGIN, Data.EMPTY_PASSWORD );
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));;
    }
    @Test
    @DisplayName("Несущетсующий пользователь")
    public void testLoginCourierWithNonExistentLogin_returns404()  {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_GUEST_LOGIN, Data.COURIER_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    @Test
    @DisplayName("Успешный запрос возвращает id")
    public void testCreateCourierReturnsIdOnSuccess () {
        LoginCourierRequest Loginrequest = new LoginCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD);
        given()
                .header("Content-type", "application/json")
                .body(Loginrequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @After
    public void cleanUpCourier () {
        LoginCourierRequest loginRequest = new LoginCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD);
        Response loginResponse = given()
                .header("Content-type", "application/json")
                .body(loginRequest)
                .when()
                .post(Data.COURIER_LOGIN_ENDPOINT)
                .then()
                .extract()
                .response();

        int statusCode = loginResponse.getStatusCode();

        if (statusCode == 200) {
            int id = loginResponse.jsonPath().getInt("id");
            given()
                    .pathParam("id", id)
                    .when()
                    .delete(Data.COURIER_DELETE_ENDPOINT)
                    .then()
                    .statusCode(200)
                    .body("ok", equalTo(true));


        }
    }
}
