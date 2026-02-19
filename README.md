Url Shortener trying to follow my system design practice , completing most of the functionalities (excluding CDN and microservice architecture)

<img width="800" height="512" alt="image" src="https://github.com/user-attachments/assets/2f6aa423-1cf3-430c-9c6f-d894efb320f1" />

We managed to get 100M urls in the database with ~11ms of redirect time

<img width="800" height="844" alt="image" src="https://github.com/user-attachments/assets/bc369075-c433-48b1-91b8-ea143805ac26" />

Here is our current implementation 

<img width="1624" height="512" alt="image" src="https://github.com/user-attachments/assets/9b56182c-9acb-4d09-b4c3-e98d0513bd05" />

Having most of the functional requirements but lacking some of the non-functional requirements , like the traffic that was calculated for the system ,the faul tolerance we can solve these problems with the system below

<img width="1052" height="510" alt="image" src="https://github.com/user-attachments/assets/594dc1c9-e98b-471a-a820-c872bd760708" />

Here with using the auto scale from aws cloud we can ensure our system can hold up to 100M DAU which converst to around 10K predicted requests a second
