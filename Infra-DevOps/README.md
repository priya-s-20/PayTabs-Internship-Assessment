# PayTabs Infra / DevOps Assessment

## 1. Overview
This project demonstrates Linux server administration, server security, Nginx configuration, monitoring, troubleshooting and Docker deployment.

Environment: Ubuntu on WSL2.

## 2. Prerequisites
- Ubuntu Linux
- sudo privileges
- Internet connection
- Docker
- Nginx
- OpenSSH Server
- Prometheus Node Exporter

## 3. Installation

Update packages:

    sudo apt update

Install required packages:

    sudo apt install nginx openssh-server ufw curl wget git htop net-tools rsyslog prometheus-node-exporter docker.io -y

## 4. Run Services

    sudo service nginx start
    sudo service ssh start
    sudo service rsyslog start
    sudo service prometheus-node-exporter start
    sudo service docker start

Check service status:

    systemctl is-active nginx ssh rsyslog

## 5. Nginx Configuration

The custom virtual host configuration is available in:

    configs/paytabs-nginx.conf

The virtual host uses:

- Hostname: paytabs.local
- Port: 80
- Web root: /var/www/paytabs
- Access log: /var/log/nginx/paytabs_access.log
- Error log: /var/log/nginx/paytabs_error.log

Validate configuration:

    sudo nginx -t

Test the website:

    curl -H "Host: paytabs.local" http://localhost

## 6. Security Configuration

- Created adminuser and appuser.
- Granted sudo privileges to adminuser.
- Configured password aging (90 days maximum, 1 day minimum, 7 days warning).
- Disabled root SSH login.
- Configured and tested Ed25519 SSH key authentication.
- Added UFW rules for ports 22, 80 and 443.

Note: UFW was left inactive in the WSL2 environment to avoid disrupting networking. The firewall rules were configured but not enforced.

## 7. Monitoring

Prometheus Node Exporter exposes metrics at:

    http://localhost:9100/metrics

Verified metrics include CPU, memory, filesystem, network and system uptime.

## 8. Health Check Script

Script location:

    scripts/healthcheck.sh

Run:

    bash scripts/healthcheck.sh

The script displays hostname, uptime, memory usage, disk usage, top five memory-consuming processes and Nginx status.

## 9. Troubleshooting

Test Nginx:

    curl http://localhost

Check service:

    sudo service nginx status

View logs:

    sudo journalctl -u nginx -n 10 --no-pager

Restart Nginx:

    sudo service nginx start

## 10. Docker Deployment

Run the Nginx container:

    sudo docker run -d --name nginx -p 8080:80 --restart unless-stopped nginx

Check container:

    sudo docker ps

View logs:

    sudo docker logs nginx

Verify restart policy:

    sudo docker inspect -f '{{.HostConfig.RestartPolicy.Name}}' nginx

Access:

    http://localhost:8080

## 11. Project Structure

    Infra-DevOps/
    |-- configs/
    |   |-- paytabs-nginx.conf
    |-- scripts/
    |   |-- healthcheck.sh
    |-- screenshots/
    |-- DEVOPS-REPORT.md
    |-- README.md

## 12. Conclusion

Successfully configured an Ubuntu-based DevOps environment with Linux user management, SSH security, Nginx virtual hosting, monitoring, health checks, troubleshooting and Docker container deployment.
