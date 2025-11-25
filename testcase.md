# Test Case: Inventory Functionality - SauceDemo

## Objective
To verify the login functionality of the SauceDemo website (https://www.saucedemo.com/) with various valid and invalid credentials.

## Pre-conditions
- A web browser is installed and accessible.
- Internet connection is stable.
- The SauceDemo website is accessible at `https://www.saucedemo.com/`.

## Test Data

| Username       | Password     | Expected Result                               |
| :------------- | :----------- | :-------------------------------------------- |
| `standard_user`| `secret_sauce` | Successful login, redirected to products page |
| `locked_out_user`| `secret_sauce` | Error message: "Epic sadface: Sorry, this user has been locked out." |
| `problem_user` | `secret_sauce` | Successful login, redirected to products page (with visual issues) |
| `performance_glitch_user` | `secret_sauce` | Successful login, redirected to products page (with performance delay) |
| `invalid_user` | `secret_sauce` | Error message: "Epic sadface: Username and password do not match any user in this service" |
| `standard_user`| `invalid_password` | Error message: "Epic sadface: Username and password do not match any user in this service" |
| (empty)        | `secret_sauce` | Error message: "Epic sadface: Username is required" |
| `standard_user`| (empty)        | Error message: "Epic sadface: Password is required" |
| (empty)        | (empty)        | Error message: "Epic sadface: Username is required" |

## Test Scenarios

### TC_INV_003 : Verifikasi Fungsi "Add to cart"

**Description:** Memastikan bahwa tombol "Add to Cart" menambahkan produk ke keranjang

**Steps:**
1. Login ke aplikasi
2. Klik tombol "Add to Cart" pada produk pertama

**Test Data:**
username : `standard_user`
password : `secret_sauce`

**Pre Condition:**
- User berhasil login dan berada di halaman inventory

**Expected Result:**
- The button text for "Sauce Labs Backpack" changes from "Add to cart" to "Remove".
- The shopping cart icon in the top-right corner displays a badge with the number "1".
