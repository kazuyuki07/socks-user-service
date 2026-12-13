-- Privilege initializing
INSERT INTO privilege (system_name, description)
VALUES ('GET_USERS', 'Просмотр пользователя'),
       ('EDIT_USER', 'Изменение пользователя'),
       ('DELETE_USER', 'Удаление пользователя'),
       ('EDIT_PRIVILEGE', 'Изменение привилегий'),
       ('REMOVE_PRIVILEGE', 'Лишение привилегий'),
       ('DELETE_PRIVILEGE', 'Удаление привилегий'),
       ('CREATE_ORDER', 'Создание заказа'),
       ('EDIT_ORDER', 'Изменение заказа'),
       ('DELETE_ORDER', 'Удаление заказа'),
       ('ORDER_DELIVERY', 'Доставка'),
       ('GET_ORDERS', 'Просмотр заказа'),
       ('CREATE_SOCKS', 'Создание носков'),
       ('GET_SOCKS', 'Получение носков'),
       ('EDIT_SOCKS', 'Изменение носков'),
       ('DELETE_SOCKS', 'Удаление носков'),
       ('GET_WAREHOUSE', 'Просмотр склада'),
       ('EDIT_WAREHOUSE', 'Изменение склада'),
       ('DELETE_WAREHOUSE', 'Удаление склада');


-- Role initializing
INSERT INTO role (name, description)
VALUES ('admin', 'Администратор'),
       ('user', 'Пользователь');