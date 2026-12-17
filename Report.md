SMART LED CONTROLLER USING ARDUINO AND JAVA SWING
Project Report
Student Name: Krishnapriya Assariveetil Unnikrishnan
Group: 4240Z
University: Riga Nordic University (RNU)
Study Programme: Information Systems
Project: Smart LED Controller
Date: December 2026
1. Introduction
The Smart LED Controller is a project that demonstrates communication between an Arduino microcontroller and a Java Swing desktop application.
The system allows an LED to be controlled using a physical pushbutton and a computer application. The Arduino prototype was first designed and tested using the Wokwi online simulator. After simulation, the physical circuit was assembled and demonstrated.
The Java Swing application provides a graphical interface, while USB Serial communication connects the computer and Arduino.
2. Project Objectives
•	Design and test an Arduino prototype using Wokwi.
•	Control an LED using a physical pushbutton.
•	Develop a desktop application using Java Swing.
•	Establish USB Serial communication between Java and Arduino.
•	Demonstrate the complete working system.
3. Hardware Components
•	Arduino UNO R3
•	LED module
•	Digital pushbutton module
•	Breadboard
•	Jumper wires
•	USB cable
•	Computer or laptop
4. Software and Tools
•	Wokwi Arduino Simulator
•	Arduino programming environment
•	Java Development Kit (JDK)
•	Java Swing
•	jSerialComm library
•	GitHub
5. System Design
The system consists of three main parts:
1.	Arduino hardware circuit.
2.	Java Swing desktop application.
3.	USB Serial communication.
The Arduino receives input from the pushbutton and controls the LED. The Java application provides additional control through a graphical user interface.
The USB cable connects the Arduino to the computer and allows serial data to be exchanged.
6. Wokwi Simulation
The Arduino prototype was designed and tested using the Wokwi online simulator.
An Arduino UNO was connected to an LED and a digital pushbutton. Digital pin D8 was used for LED control, and digital pin D2 was used for pushbutton input.
The program reads the pushbutton state and changes the LED state when the button is pressed.
The simulation was tested by pressing and releasing the button. The LED responded correctly, and status messages appeared in the Serial Monitor.
7. Physical Implementation
After testing the virtual prototype, the circuit was assembled using the physical Arduino UNO and the required components.
The LED module and pushbutton were connected using jumper wires. The Arduino was connected to the computer through a USB cable.
The physical circuit was tested, and the working hardware was demonstrated to the professor.
8. Java Swing Application
A desktop application was developed using Java Swing.
The graphical interface includes:
•	Serial port selection.
•	Refresh Ports button.
•	Connect Arduino button.
•	LED ON button.
•	LED OFF button.
•	Connection status display.
•	Message area.
The jSerialComm library is used to access serial ports and support communication with the Arduino.
9. USB Serial Communication
The Java application and Arduino communicate through a USB Serial connection.
The Arduino is connected to the computer using a USB cable. The Java application selects the available COM port and uses a baud rate of 9600.
The application sends control commands to the Arduino. The Arduino processes the commands and changes the LED state.
The Arduino can also send status messages back to the Java application, which can display them in the message area.
10. Testing and Results
The project was tested in different stages.
•	The Wokwi circuit simulation was tested successfully.
•	The physical pushbutton and LED operation were demonstrated.
•	The Java Swing application was tested.
•	The USB Serial communication was tested.
•	The complete system was demonstrated.
The expected result was achieved: the LED changed its state in response to control input.
11. Conclusion
The Smart LED Controller project demonstrates the integration of hardware and software using Arduino and Java Swing.
The Arduino prototype was designed and tested in Wokwi before physical implementation. The physical circuit demonstrated LED control using a pushbutton.
The Java Swing application provides a graphical interface, and USB Serial communication connects the computer and Arduino.
This project improved practical understanding of microcontrollers, digital input and output, Java GUI development, and serial communication.
12. GitHub Repository
Smart LED Controller – GitHub Repository
13. References
1.	Wokwi Arduino Simulator
2.	Arduino Documentation
3.	Oracle Java Documentation
4.	jSerialComm Library
GitHub Documentation
