-- User privilegeIds
INSERT INTO role_privilege (role_id, privilege_id)
VALUES (2, 7),   -- CREATE_ORDER
       (2, 11),  -- GET_ORDERS
       (2, 13),  -- GET_SOCKS
       (2, 16);  -- GET_WAREHOUSE

-- Admin privilegeIds
INSERT INTO role_privilege (role_id, privilege_id)
VALUES (1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6),
       (1, 7), (1, 8), (1, 9), (1, 10), (1, 11), (1, 12),
       (1, 13), (1, 14), (1, 15), (1, 16), (1, 17), (1, 18);