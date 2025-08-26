-- Add OTP field
ALTER TABLE ration.users ADD COLUMN IF NOT EXISTS otp VARCHAR(10);

-- Add OTP expiry timestamp
ALTER TABLE ration.users ADD COLUMN IF NOT EXISTS otp_expiry TIMESTAMP;

-- Add email verified flag
ALTER TABLE ration.users ADD COLUMN IF NOT EXISTS email_verified BOOLEAN DEFAULT false;

-- Add Aadhaar authenticated flag
ALTER TABLE ration.users ADD COLUMN IF NOT EXISTS aadhar_authenticated BOOLEAN DEFAULT false;
