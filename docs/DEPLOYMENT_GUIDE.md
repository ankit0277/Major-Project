# AWS Deployment Guide

## Architecture Overview
- **EC2**: Backend Spring Boot application
- **EC2**: AI/ML Python service
- **RDS**: PostgreSQL database
- **S3**: Static assets (videos, images)
- **CloudFront**: CDN for frontend
- **Elastic Beanstalk**: Alternative for easy deployment

## Prerequisites
- AWS Account
- AWS CLI installed
- Docker (optional)

## Step 1: Database Setup (RDS)

```bash
# Create PostgreSQL RDS instance
aws rds create-db-instance \
  --db-instance-identifier eduplatform-db \
  --db-instance-class db.t3.micro \
  --engine postgres \
  --master-username admin \
  --master-user-password <password> \
  --allocated-storage 20
```

## Step 2: Backend Deployment (EC2)

```bash
# Launch EC2 instance
aws ec2 run-instances \
  --image-id ami-0c55b159cbfafe1f0 \
  --instance-type t2.micro \
  --key-name your-key-pair

# SSH into instance
ssh -i your-key.pem ec2-user@<instance-ip>

# Install Java
sudo yum install java-17-amazon-corretto

# Upload JAR file
scp -i your-key.pem target/app.jar ec2-user@<instance-ip>:~/

# Run application
java -jar app.jar
```

## Step 3: AI Service Deployment (EC2)

```bash
# Launch separate EC2 for AI service
# SSH and install Python
sudo yum install python3

# Install dependencies
pip3 install -r requirements.txt

# Run Flask app
python3 app.py
```

## Step 4: Frontend Deployment (S3 + CloudFront)

```bash
# Build React app
cd frontend
npm run build

# Create S3 bucket
aws s3 mb s3://eduplatform-frontend

# Upload build files
aws s3 sync build/ s3://eduplatform-frontend

# Enable static website hosting
aws s3 website s3://eduplatform-frontend \
  --index-document index.html

# Create CloudFront distribution
aws cloudfront create-distribution \
  --origin-domain-name eduplatform-frontend.s3.amazonaws.com
```

## Step 5: Configure Security Groups

```bash
# Backend security group
- Port 8080: Application
- Port 22: SSH

# AI Service security group
- Port 5000: Flask API
- Port 22: SSH

# RDS security group
- Port 5432: PostgreSQL (from backend only)
```

## Environment Variables

Backend (.env):
```
DB_PASSWORD=<rds-password>
JWT_SECRET=<secret-key>
AWS_S3_BUCKET=eduplatform-content
AWS_REGION=us-east-1
```

## Monitoring & Logging

- Enable CloudWatch for EC2 instances
- Set up CloudWatch Logs for application logs
- Configure SNS for alerts

## Auto Scaling (Optional)

```bash
# Create launch template
aws ec2 create-launch-template \
  --launch-template-name eduplatform-template

# Create auto scaling group
aws autoscaling create-auto-scaling-group \
  --auto-scaling-group-name eduplatform-asg \
  --min-size 1 \
  --max-size 3 \
  --desired-capacity 2
```

## Cost Optimization

- Use t2.micro/t3.micro for development
- Enable auto-scaling for production
- Use S3 lifecycle policies
- Set up billing alerts
