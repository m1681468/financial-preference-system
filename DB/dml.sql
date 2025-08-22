INSERT INTO `User` (`UserID`, `UserName`, `Email`) VALUES ('A1236456789', '王明', 'test@email.com');
INSERT INTO `User` (`UserID`, `UserName`, `Email`) VALUES ('B9876543210', '林美', 'lin@email.com');

INSERT INTO `Account` (`UserID`, `AccountNumber`) VALUES ('A1236456789', '1111999666');
INSERT INTO `Account` (`UserID`, `AccountNumber`) VALUES ('A1236456789', '2222888777');
INSERT INTO `Account` (`UserID`, `AccountNumber`) VALUES ('B9876543210', '3333111222');

INSERT INTO `Product` (`ProductName`, `Price`, `FeeRate`) VALUES ('股票A', 100.00, 0.01);
INSERT INTO `Product` (`ProductName`, `Price`, `FeeRate`) VALUES ('基金B', 500.00, 0.02);

-- 這筆資料代表使用者A1236456789用帳號ID 1購買了產品ID 1的股票
INSERT INTO `LikeList` (`OrderQuantity`, `AccountUse`, `ProductNo`, `TotalFee`, `TotalAmount`) VALUES (2, 1, 1, 2.00, 200.00);
-- 這筆資料代表使用者A1236456789用帳號ID 2購買了產品ID 2的基金
INSERT INTO `LikeList` (`OrderQuantity`, `AccountUse`, `ProductNo`, `TotalFee`, `TotalAmount`) VALUES (5, 2, 2, 50.00, 2500.00);
