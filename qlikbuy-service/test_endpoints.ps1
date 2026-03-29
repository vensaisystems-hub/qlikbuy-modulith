$baseUrl = "http://localhost:8089"

function Test-Endpoint($name, $method, $path, $body = $null, $headers = @{}) {
    Write-Host "Testing $name ($method $path)..." -ForegroundColor Cyan
    try {
        $params = @{
            Uri = "$baseUrl$path"
            Method = $method
            ContentType = "application/json"
        }
        if ($body) { $params.Body = ($body | ConvertTo-Json) }
        if ($headers) { $params.Headers = $headers }

        $response = Invoke-RestMethod @params
        Write-Host "Success: $($response.message)" -ForegroundColor Green
        return $response
    } catch {
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
        if ($_.Exception.Response) {
            $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
            $errBody = $reader.ReadToEnd()
            Write-Host "Error Body: $errBody" -ForegroundColor Yellow
        }
        return $null
    }
}

# 1. Auth Module
$reg = Test-Endpoint "Auth Register" "Post" "/api/v1/auth/register" @{
    email = "admin@qlikbuy.com"
    firstName = "Admin"
    lastName = "User"
    password = "adminPassword123"
}

$login = Test-Endpoint "Auth Login" "Post" "/api/v1/auth/login" @{
    email = "admin@qlikbuy.com"
    password = "adminPassword123"
}

if ($login) {
    $token = $login.data.accessToken
    $authHeader = @{ Authorization = "Bearer $token" }

    Test-Endpoint "Auth Validate" "Get" "/api/v1/auth/validate" $null $authHeader
}

# 2. Merchants Module
$merchant = Test-Endpoint "Create Merchant" "Post" "/api/v1/merch/create" @{
    email = "merchant@qlikbuy.com"
    merchantName = "Test Merchant"
    phone = "1234567890"
    businessName = "Test Business"
    businessDescription = "Description"
    location = "New York"
}

Test-Endpoint "Get All Merchants" "Get" "/api/v1/merch/getAllMerchants"

# 3. Admins Module (Requires a Role first)
$role = Test-Endpoint "Create Role" "Post" "/api/roles" @{
    roleName = "SUPER_ADMIN"
    roleDescription = "Full Access"
}

if ($role) {
    $roleId = $role.data.roleId
    $admin = Test-Endpoint "Create Admin" "Post" "/api/admins" @{
        email = "staff@qlikbuy.com"
        firstName = "Staff"
        lastName = "Member"
        phone = "0987654321"
        roleId = $roleId
    }
}

Test-Endpoint "Get All Admins" "Get" "/api/admins"

# 4. Coupons Module
$coupon = Test-Endpoint "Create Coupon" "Post" "/api/v1/coupons" @{
    couponName = "WELCOME10"
    description = "10% Off for new users"
    discountType = "PERCENTAGE"
    discountValue = 10
    minPurchaseAmount = 50
    validFrom = (Get-Date).ToString("yyyy-MM-ddTHH:mm:ss")
    validUntil = (Get-Date).AddDays(30).ToString("yyyy-MM-ddTHH:mm:ss")
    maxUses = 100
    merchantId = 1
}

Test-Endpoint "Get All Coupons" "Get" "/api/v1/coupons"

if ($coupon) {
    $code = $coupon.data.couponCode
    Test-Endpoint "Validate Coupon" "Post" "/api/v1/coupons/redemption/validate" @{
        couponCode = $code
        userId = 1
        purchaseAmount = 100
    }
}

Write-Host "`nTesting Completed!" -ForegroundColor White
