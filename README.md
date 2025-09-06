# ⚡ SysGuard – Real-Time System Monitor

A **Java-based console Task Manager** that tracks **CPU, Memory, Disk usage**, and shows **Top 5 running processes** in real-time. Built using plain Java, no external frameworks.

---

## 🚀 Features

### Core Functionality
* 🖥 **CPU Monitor** – View live CPU usage with ASCII progress bar
* 💾 **Memory Monitor** – Track used/total RAM in real-time with progress bar
* 📂 **Disk Monitor** – Check disk space usage (used/total/free)
* ⚡ **Top 5 Processes** – Displays PID and command of most active processes
* 📜 **Logging System** – Logs all output with timestamps to `sysguard_output.txt`

### Technical Features
* ⚡ **Console-based UI** – Lightweight, no GUI overhead
* ⏱ **Real-Time Refresh** – Updates every 2 seconds
* 🔢 **Threaded Display** – Non-blocking monitoring with graceful stop
* 🖋 **Timestamped Logging** – Every metric saved with real date & time

---

## 🛠 Technologies Used

| Technology | Purpose |
|------------|---------|
| ☕ Java 17+ | Core language |
| 📊 `OperatingSystemMXBean` | CPU & Memory stats |
| 📂 `File` API | Disk usage |
| ⚙️ `ProcessHandle` API | Process monitoring |
| 🖋 Logger class | Console + File logging |

---

## 📂 Project Structure

```
SysGuard/
├── src/main/java/org/example/
│   ├── Main.java         # Entry point (menu + monitoring loop)
│   ├── Logger.java       # Handles log printing with timestamps
│   └── SystemStats.java  # Collects system stats & top processes
└── README.md             # Project documentation
```

---

## 🖥 How It Works

1. Run `Main.java` → Menu appears
2. Choose "View System Stats" → Real-time monitoring starts
3. See CPU/Memory/Disk with ASCII bars + Top 5 processes
4. Press ENTER to stop → All data logged to `sysguard_output.txt`

---

## 📸 Sample Output

```
--- SysGuard ---
1. View System Stats (Real-Time)
2. Exit
Enter choice: 1

Monitoring... press ENTER to stop.
2025-09-06 15:20:10 | CPU [#######-------------] 34.5%
2025-09-06 15:20:10 | MEM [############--------] 65.0% (5200MB / 8192MB)
2025-09-06 15:20:10 | DISK C:\: 123456MB / 250000MB
2025-09-06 15:20:10 | Top 5 Processes:
2025-09-06 15:20:10 |   PID 1204 - C:\Windows\System32\java.exe
2025-09-06 15:20:10 |   PID 5408 - C:\Program Files\chrome.exe
2025-09-06 15:20:10 |   PID 8120 - explorer.exe
2025-09-06 15:20:10 |   PID 9552 - idea64.exe
2025-09-06 15:20:10 |   PID 1240 - svchost.exe
2025-09-06 15:20:10 | -----------------------------------
```

---

## 🎯 Perfect For

| User Type | Use Case |
|-----------|----------|
| 🎓 Students | Understanding system monitoring concepts |
| 🖥 Developers | Quick system resource checking |
| 💼 Interview Prep | Demonstrating Java system programming |
| 📚 System Admins | Lightweight monitoring tool |
