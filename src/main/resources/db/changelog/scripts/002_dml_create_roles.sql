-- Privilege initializing
INSERT INTO privilege (id, system_name, description)
VALUES (1, 'GET_USERS', 'Просмотр пользователя'),
       (2, 'EDIT_USER', 'Изменение пользователя'),
       (3, 'DELETE_USER', 'Удаление пользователя'),
       (4, 'EDIT_PRIVILEGE', 'Изменение привилегий'),
       (5, 'REMOVE_PRIVILEGE', 'Лишение привилегий'),
       (6, 'DELETE_PRIVILEGE', 'Удаление привилегий'),
       (7, 'CREATE_ORDER', 'Создание заказа'),
       (8, 'EDIT_ORDER', 'Изменение заказа'),
       (9, 'DELETE_ORDER', 'Удаление заказа'),
       (10, 'ORDER_DELIVERY', 'Доставка'),
       (11, 'GET_ORDERS', 'Просмотр заказа'),
       (12, 'CREATE_SOCKS', 'Создание носков'),
       (13, 'GET_SOCKS', 'Получение носков'),
       (14, 'EDIT_SOCKS', 'Изменение носков'),
       (15, 'DELETE_SOCKS', 'Удаление носков'),
       (16, 'GET_WAREHOUSE', 'Просмотр склада'),
       (17, 'EDIT_WAREHOUSE', 'Изменение склада'),
       (18, 'DELETE_WAREHOUSE', 'Удаление склада');


-- Role initializing
INSERT INTO role (id, name, description)
VALUES (1, 'admin', 'Администратор'),
       (2, 'user', 'Пользователь');