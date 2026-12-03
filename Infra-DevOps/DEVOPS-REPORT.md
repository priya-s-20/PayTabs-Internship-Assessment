# PayTabs DevOps Assessment Report

## 1. Project Overview
Configured an Ubuntu-based server environment using WSL2. Installed and configured Nginx, SSH, UFW firewall rules, Node Exporter monitoring and Docker.

## 2. User Management
Created two Linux users:
- adminuser – administrative user with sudo privileges.
- appuser – application user.

Configured password aging:
- Maximum password age: 90 days
- Minimum password age: 1 day
- Warning period: 7 days

## 3. SSH Security
- Installed and started OpenSSH server.
- Disabled root SSH login using PermitRootLogin no.
- Generated an Ed25519 SSH key pair.
- Configured and verified key-based login for adminuser.
- Validated SSH configuration using sshd -t.

## 4. Firewall Configuration
Added UFW rules allowing:
- Port 22 – SSH
- Port 80 – HTTP
- Port 443 – HTTPS

UFW was left inactive because the environment runs inside WSL2. The rules are configured, but firewall enforcement should be enabled and tested in a dedicated Linux server environment.

## 5. Nginx Web Server
- Installed and started Nginx.
- Created a custom PayTabs welcome page.
- Configured a virtual host named paytabs.local.
- Configured separate access and error logs.
- Verified the website using curl.
- Confirmed successful HTTP 200 responses in the access log.

## 6. Monitoring
Installed Prometheus Node Exporter.

Verified metrics for:
- CPU usage
- Memory
- Filesystem and disk space
- Network traffic
- System uptime

Verified the following services were active:
- Nginx
- SSH
- rsyslog

Node Exporter metrics were accessible at http://localhost:9100/metrics.

## 7. Health Check Script
Created healthcheck.sh to display:
- Server hostname
- System uptime
- Memory usage
- Disk usage
- Top five memory-consuming processes
- Nginx service status

Executed the script successfully.

## 8. Troubleshooting
Performed a controlled Nginx failure simulation:
1. Stopped the Nginx service.
2. Tested the website using curl.
3. Observed connection failure.
4. Checked service status and system logs.
5. Identified the stopped Nginx service as the cause.
6. Restarted Nginx.
7. Verified the website was accessible again.

## 9. Docker Deployment
- Installed Docker Engine.
- Started the Docker service.
- Pulled the official Nginx image.
- Created a container named nginx.
- Mapped host port 8080 to container port 80.
- Configured restart policy as unless-stopped.
- Verified the running container using docker ps.
- Accessed the container website using http://localhost:8080.
- Inspected container logs and configuration.

## 10. Conclusion
Successfully completed the DevOps setup and configuration tasks in an Ubuntu WSL2 environment. Implemented user management, SSH hardening, Nginx virtual hosting, monitoring, health checks, troubleshooting and Docker deployment.

The environment demonstrates practical knowledge of Linux administration, server security, monitoring and containerization.
