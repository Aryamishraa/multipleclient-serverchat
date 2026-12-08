# Java Networking Mini Project — LAN Client-Server Chat

## Overview
A two-way chat application using Java TCP sockets. Two computers can exchange
messages when they are connected to the same local network (same Wi-Fi or LAN).
The server listens on TCP port `5000`; the client connects using the server
computer's LAN IPv4 address.

This version is not limited to `localhost`.

## Files
- `ChatServer.java` — starts a TCP server and waits for one client.
- `ChatClient.java` — connects to the server computer using its IP address.
- `README.md` — setup and instructions.

## Requirements
- JDK 8 or later on both computers
- Both computers connected to the same Wi-Fi/router or LAN
- Allow incoming Java connections through the server computer's firewall
- TCP port `5000` must be available
- No external libraries or internet connection required

## Step 1: Find the server computer's LAN IP address

The computer running `ChatServer` is the server computer.

### macOS
Open Terminal and run:
```bash
ipconfig getifaddr en0
```
If that prints nothing, check the active network interface in System Settings
or try:
```bash
ipconfig getifaddr en1
```

### Windows
Open Command Prompt and run:
```bat
ipconfig
```
Find the active Wi-Fi or Ethernet adapter and note its **IPv4 Address**.

Example IP only: `192.168.1.10`. Use the actual address shown on your server PC.

## Step 2: Compile and start the server

On the server computer, open the `javanetmini` folder in VS Code or Terminal.

```bash
javac ChatServer.java
java ChatServer
```

Wait for:
```text
Starting chat server on port 5000...
Server waiting for a client...
```

Keep this terminal open. Do not close the server.

## Step 3: Compile and connect the client

On the other computer, copy the `ChatClient.java` file (or the whole project folder).
Open a terminal in the folder containing it and run:

```bash
javac ChatClient.java
java ChatClient SERVER_IP
```

Replace `SERVER_IP` with the server computer's actual LAN IPv4 address.

Example:
```bash
java ChatClient 192.168.1.10
```

Do not type the example IP unless it is actually the server computer's address.

## Step 4: Chat
Type a message in either terminal and press Enter. Messages can be sent in both
directions. Type `/exit` and press Enter to end the chat.

## How it works
1. `ChatServer` creates a `ServerSocket` on port `5000`.
2. The server listens on all network interfaces, not just `localhost`.
3. `ChatClient` opens a TCP `Socket` to the server's LAN IP and port `5000`.
4. `BufferedReader` receives messages and `PrintWriter` sends messages.
5. A receiver thread on each side lets incoming messages appear while the user types.

## Troubleshooting

**Connection refused**
- Start the server first.
- Verify the client uses the server PC's current LAN IP.
- Check that both computers are on the same network.

**Connection timed out**
- Check firewall settings on the server computer and allow incoming TCP connections
  for Java or TCP port `5000` on a trusted private network.
- Check that the router does not have client/AP isolation enabled.
- Some school, office, or public Wi-Fi networks block communication between devices.
  Use an approved private network instead.

**Address already in use**
- Stop an earlier server with `Ctrl + C`, then restart it.

**IP address changed**
- Run the IP lookup command again on the server PC and reconnect using the new address.

**Security**
- This is a learning demo: messages are plain text and are not encrypted or authenticated.
- Use only on a trusted network. Do not expose port `5000` to the public internet.
- The simple server accepts one client at a time.

## Practical demonstration
1. Connect both computers to the same trusted Wi-Fi/LAN.
2. Start `ChatServer` on computer 1.
3. Find and share computer 1's LAN IPv4 address.
4. Run `ChatClient` on computer 2 with that IP.
5. Exchange messages in both directions.
6. Type `/exit` to close the chat.
