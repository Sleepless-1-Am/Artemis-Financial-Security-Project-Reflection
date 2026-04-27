# Artemis-Financial-Security-Project-Reflection
CS-305 Assignment
## Artemis Financial Security Project Reflection

Artemis Financial is a company that works with financial plans like savings, investments, and insurance. They needed help improving the security of their web application to better protect sensitive data. The main problem I worked on was securing communication and making sure the data being sent could be verified using a checksum.
I think I did a good job using the tools provided to find vulnerabilities and understand what they meant. I took time to review the results instead of just running the tools and moving on. Coding securely is important because it helps protect user data and prevents security issues like data breaches. It also helps companies build trust and avoid losing money or damaging their reputation.
One part that was a little challenging was working with the dependency-check tool. Some of the errors came from external services, which made it confusing at first. But it was still helpful because it showed how real-world tools can detect known vulnerabilities in software dependencies.
To improve security, I added HTTPS using a self-signed certificate and used SHA-256 to create a checksum for data verification. In the future, I would keep using tools like dependency-check and also look into more static analysis tools to catch problems earlier.
I made sure everything worked by testing the application after making changes. I ran the program, checked that HTTPS was working, and confirmed that the checksum was being generated correctly. I also used dependency-check to make sure I didn’t introduce any new issues while refactoring.
Some tools that helped me were Eclipse, Maven, Java Keytool, and OWASP Dependency-Check. These will definitely be useful in future projects. I also learned the importance of following secure coding practices, like using encryption and validating data.
If I had to show this to a future employer, I would use this project as an example of how I can secure a web application. It shows that I can find vulnerabilities, apply security fixes, and test my work to make sure everything is still working properly.
