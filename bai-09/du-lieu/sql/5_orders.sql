INSERT INTO orders(id, userId, createdAt, receiverName, phone, address, payment, shipping, shippingFee, subtotal, deletedByUser)
WITH mau(id, ten, luc, nhan, dt, dc, tt, gh, phi, tien) AS (VALUES
(1, 'minhlv', 1793585700000, 'Lương Văn Minh', '0900000001', '12 Đường số 1, Quận 10, TP.HCM', 'Cash on delivery', 'Standard delivery', 2, 117),
(2, 'lannt', 1793847600000, 'Nguyễn Thị Lan', '0900000002', '25 Đường số 2, Quận 1, TP.HCM', 'Bank transfer', 'Express delivery', 5, 944),
(3, 'hungtq', 1794109500000, 'Trần Quốc Hùng', '0900000003', '7 Đường số 3, Quận 3, TP.HCM', 'Credit card', 'Pick up at store', 0, 764),
(4, 'maipt', 1794371400000, 'Phạm Thanh Mai', '0900000004', '88 Đường số 4, Thủ Đức, TP.HCM', 'E-wallet', 'Standard delivery', 2, 16),
(5, 'dungld', 1794633300000, 'Lê Đức Dũng', '0900000005', '3 Đường số 5, Tân Bình, TP.HCM', 'Cash on delivery', 'Express delivery', 5, 194),
(6, 'thaovt', 1794895200000, 'Võ Thu Thảo', '0900000006', '41 Đường số 6, Gò Vấp, TP.HCM', 'Bank transfer', 'Pick up at store', 0, 384),
(7, 'khanhhn', 1795157100000, 'Hoàng Ngọc Khánh', '0900000007', '60 Đường số 7, Bình Thạnh, TP.HCM', 'Credit card', 'Standard delivery', 2, 60),
(8, 'anhdm', 1795419000000, 'Đặng Minh Anh', '0900000008', '19 Đường số 8, Hóc Môn, TP.HCM', 'E-wallet', 'Express delivery', 5, 180),
(9, 'minhlv', 1795680900000, 'Lương Văn Minh', '0900000001', '12 Đường số 1, Quận 10, TP.HCM', 'Cash on delivery', 'Pick up at store', 0, 708),
(10, 'lannt', 1795942800000, 'Nguyễn Thị Lan', '0900000002', '25 Đường số 2, Quận 1, TP.HCM', 'Bank transfer', 'Standard delivery', 2, 108),
(11, 'hungtq', 1796204700000, 'Trần Quốc Hùng', '0900000003', '7 Đường số 3, Quận 3, TP.HCM', 'Credit card', 'Express delivery', 5, 516),
(12, 'maipt', 1796466600000, 'Phạm Thanh Mai', '0900000004', '88 Đường số 4, Thủ Đức, TP.HCM', 'E-wallet', 'Pick up at store', 0, 348),
(13, 'dungld', 1796728500000, 'Lê Đức Dũng', '0900000005', '3 Đường số 5, Tân Bình, TP.HCM', 'Cash on delivery', 'Standard delivery', 2, 44),
(14, 'thaovt', 1796990400000, 'Võ Thu Thảo', '0900000006', '41 Đường số 6, Gò Vấp, TP.HCM', 'Bank transfer', 'Express delivery', 5, 676),
(15, 'khanhhn', 1797252300000, 'Hoàng Ngọc Khánh', '0900000007', '60 Đường số 7, Bình Thạnh, TP.HCM', 'Credit card', 'Pick up at store', 0, 300),
(16, 'anhdm', 1797514200000, 'Đặng Minh Anh', '0900000008', '19 Đường số 8, Hóc Môn, TP.HCM', 'E-wallet', 'Standard delivery', 2, 60)
)
SELECT mau.id, users.id, luc, nhan, dt, dc, tt, gh, phi, tien, 0
FROM mau JOIN users ON users.username = mau.ten;
