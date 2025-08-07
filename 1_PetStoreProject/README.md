## PetStore API Automation Tests
### Проект автотестов для API сервиса PetStore (https://petstore.swagger.io)

**Технологический стек**:  
Java | JUnit | REST Assured | Maven | JSON | Lombok

### Реализованный функционал
В проекте реализованы классы для работы с тремя основными группами API:

#### 1. Класс `PetApiRequests`
Работа с эндпоинтами питомцев:
- `addNewPet()`: POST-запрос для добавления нового питомца
- `deletePet()`: DELETE-запрос для удаления питомца (с обязательным API-ключом)
- `getPetById()`: GET-запрос для получения информации о питомце по ID
- `updatePet()`: PUT-запрос для обновления данных питомца

#### 2. Класс `StoreApiRequests`
Управление заказами в магазине:
- `createStore()`: POST-запрос для создания нового заказа
- `deleteStore()`: DELETE-запрос для удаления заказа по ID
- `getOrderById()`: GET-запрос для получения заказа по ID
- `getInventory()`: GET-запрос для получения информации о текущих запасах

#### 3. Класс `UserApiRequests`
Операции с пользователями:
- `createUser()`: POST-запрос для регистрации нового пользователя
- `createUsersWithArray()`: POST-запрос для массового создания пользователей через массив
- `getUserByUsername()`: GET-запрос для получения данных пользователя по логину
- `loginUser()`: GET-запрос для авторизации (с передачей username/password в query params)
- `deleteUser()`: DELETE-запрос для удаления пользователя по имени


### Используемые аннотации JUnit: 
- @DisplayName()
- @ParameterizedTest()
- @MethodSource()
- @Test()
- @Execution(ExecutionMode.SAME_THREAD)
- @BeforeEach()
- @AfterEach()
- @RepeatedTest()
- @Tag()