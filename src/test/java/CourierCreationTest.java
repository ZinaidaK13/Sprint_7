import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;
import io.qameta.allure.junit4.DisplayName;

public class CourierCreationTest extends BaseAPITest {

    @Test
    @DisplayName("Курьера можно создать")
    public void testCreateCourierSuccessfully() {
        CreateCourierRequest request = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Нельзя создать двух одинковых курьеров")
    public void testCreateCourierWithDuplicateLogin() {
        CreateCourierRequest firstRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                 .body(firstRequest)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .body("ok", equalTo(true));

        CreateCourierRequest secondRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(secondRequest)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then().statusCode(409)
                .log().all();
    }

    @Test
    @DisplayName("Нет поля логин")
    public void testCreateCourierFieldLoginNull() {
        CreateCourierRequest request = new CreateCourierRequest(null, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(400);
    }

    @Test
    @DisplayName("Нет поля пароль")
    public void testCreateCourierFieldPasswordNull() {
        CreateCourierRequest request = new CreateCourierRequest(Data.COURIER_LOGIN, null, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(400);
    }

    @Test
    @DisplayName("Код ответа 201")
    public void testCreateCourierReturn201() {
        CreateCourierRequest request = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Код ответа 400")
    public void testCreateCourierReturn400() {
        CreateCourierRequest request = new CreateCourierRequest(Data.COURIER_LOGIN, null,  Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Код ответа 409")
    public void testCreateCourierReturn409() {
        CreateCourierRequest firstRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(firstRequest)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .body("ok", equalTo(true));

        CreateCourierRequest secondRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_GUEST_PASSWORD , Data.COURIER_GUEST_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(secondRequest)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then().statusCode(409)
                .log().all()
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Успешный запрос возвращает ок: true")
    public void testSuccessfulRequestReturnsOkTrue() {
        CreateCourierRequest request = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .body("ok", equalTo(true));

    }

    @Test
    @DisplayName("Ошибка 400, если не передать поле логин")
    public void testCreateCourierWithMissingRequiredFieldRreturn400 () {
        CreateCourierRequest request = new CreateCourierRequest(null, Data.COURIER_PASSWORD,  Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(request)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(400);
    }
    @Test
    @DisplayName("Ошибка если создать пользователя с логином, который уже есть")
    public void testCreateCourierWithDuplicateLogiRreturn409() {
        CreateCourierRequest firstRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, Data.COURIER_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(firstRequest)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .body("ok", equalTo(true));

        CreateCourierRequest secondRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_GUEST_PASSWORD , Data.COURIER_GUEST_FIRST_NAME);
        given()
                .header("Content-type", "application/json")
                .body(secondRequest)
                .when()
                .post(Data.COURIER_CREATE_ENDPOINT)
                .then().statusCode(409)
                .log().all();
    }
        @After
        public void cleanUpCourier () {
            CreateCourierRequest loginRequest = new CreateCourierRequest(Data.COURIER_LOGIN, Data.COURIER_PASSWORD, null);
            Response loginResponse = given()
                    .header("Content-type", "application/json")
                    .body(loginRequest)
                    .when()
                    .post(Data.COURIER_LOGIN_ENDPOINT)
                    .then()
                    .log().all()
                    .extract()
                    .response();

            int statusCode = loginResponse.getStatusCode();

            if (statusCode == 200) {
                int id = loginResponse.jsonPath().getInt("id");
                given()
                        .pathParam("id", id)
                        .when()
                        .log().all()
                        .delete(Data.COURIER_DELETE_ENDPOINT)
                        .then()
                        .statusCode(200)
                        .body("ok", equalTo(true));


        }
    }
}