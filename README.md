# Lot Size Calculator (Java)

## Overview

The **Lot Size Calculator** is a simple Java console application that helps traders calculate the recommended lot size based on their account balance, risk percentage, stop-loss value, and selected trading instrument.

This calculator follows the basic principles of risk management to help traders avoid risking more than a fixed percentage of their trading account on a single trade.

---

## Features

* Calculate lot size for:

  * EUR/USD
  * GBP/USD
  * USD/JPY
  * XAU/USD (Gold)
* User-friendly console interface
* Risk-based position sizing
* Supports customizable account balance, risk percentage, and stop-loss
* Easy to modify and extend with additional currency pairs

---

## Formula Used

### Risk Amount

```
Risk Amount = Account Balance × (Risk % / 100)
```

### EUR/USD

```
Lot Size = Risk Amount / (Stop Loss × 10)
```

### GBP/USD

```
Lot Size = Risk Amount / (Stop Loss × 10)
```

### USD/JPY

```
Pip Value = 1000 / Current USDJPY Price

Lot Size = Risk Amount / (Stop Loss × Pip Value)
```

### XAU/USD (Gold)

```
Lot Size = Risk Amount / (Stop Loss Price Difference × 100)
```

> **Note:** The XAU/USD formula assumes a standard contract size of 100 ounces and a USD-denominated trading account.

---

## How to Run

1. Clone the repository.

```
git clone <repository-url>
```

2. Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, VS Code, etc.).

3. Compile the program.

```
javac LotSizeCalculator.java
```

4. Run the program.

```
java LotSizeCalculator
```

---

## Sample Output

```
Enter your currency pair
1. EUR/USD
2. GBP/USD
3. USD/JPY
4. XAU/USD
5. Exit

Enter your account balance:
10000

Enter your risk percentage:
2

Enter your stop loss:
50

Recommended Lot Size = 0.40
```
---

## Disclaimer

This project is intended for educational purposes only. The calculations are based on common assumptions used in retail forex trading and may not match the contract specifications of every broker. Always verify calculations with your broker before placing live trades.

---

## Author

**Shreyash Katiyar**

