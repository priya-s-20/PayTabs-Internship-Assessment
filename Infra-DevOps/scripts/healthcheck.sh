#!/bin/bash

echo "=================================="
echo "       PAYTABS SERVER HEALTH"
echo "=================================="

echo ""
echo "Hostname:"
hostname

echo ""
echo "System Uptime:"
uptime

echo ""
echo "Memory Usage:"
free -h

echo ""
echo "Disk Usage:"
df -h /

echo ""
echo "Top 5 Memory-Consuming Processes:"
ps aux --sort=-%mem | head -n 6

echo ""
echo "Nginx Service Status:"
systemctl is-active nginx

echo ""
echo "=================================="
echo "       HEALTH CHECK COMPLETED"
echo "=================================="
