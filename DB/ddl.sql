CREATE TABLE `User` (
  `UserID` VARCHAR(255) NOT NULL,
  `UserName` VARCHAR(255),
  `Email` VARCHAR(255),
  PRIMARY KEY (`UserID`)
);

CREATE TABLE `Account` (
  `AccountID` INT NOT NULL AUTO_INCREMENT,
  `UserID` VARCHAR(255) NOT NULL,
  `AccountNumber` VARCHAR(255) NOT NULL,
  PRIMARY KEY (`AccountID`),
  FOREIGN KEY (`UserID`) REFERENCES `User`(`UserID`)
);

CREATE TABLE `Product` (
  `ProductNo` INT NOT NULL AUTO_INCREMENT,
  `ProductName` VARCHAR(255),
  `Price` DECIMAL(10, 2),
  `FeeRate` DECIMAL(5, 4),
  PRIMARY KEY (`ProductNo`)
);

CREATE TABLE `LikeList` (
  `SN` INT NOT NULL AUTO_INCREMENT,
  `OrderQuantity` INT,
  `AccountUse` INT,
  `ProductNo` INT,
  `TotalFee` DECIMAL(10, 2),
  `TotalAmount` DECIMAL(10, 2),
  PRIMARY KEY (`SN`),
  FOREIGN KEY (`AccountUse`) REFERENCES `Account`(`AccountID`),
  FOREIGN KEY (`ProductNo`) REFERENCES `Product`(`ProductNo`)
);