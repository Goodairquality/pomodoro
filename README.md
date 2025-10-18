## Background

First time (actually) putting my projects up on github! They usually never see the light of day but I want to start doing more with them and my skills!
I'll get to uploading older projects eventually but for now ill focus on making new ones.

For starters, this is my first time using java swing on my own (beyond a tutotial). I wanted to make this pomodoro to help grow my understanding of it and i would say it was a success! While i still dont fully know how to make programs more visually appealing, I hope to use what i learned with this project and future projects to make something gorg! 

## Elapsed time & Features

This took me 6 hours and 14 minutes to create over the span of 3 days.
The pomodoros features are:
  - A start, pause and end button
  - A phase display ( Shows what round of study your in)
  - Colored background and text indicating if your in study phase or rest phase
  - And of course... A functional timer!

## Structure

I would say my stucture is a bit messy and unclear at the moment... (ʘ ͟ʖ ʘ)
Ill adjust it later! But for now here's how I (attempted) to structure my code:
  - Made a class called frame to hold basically everything
  - Declared all the variables i wanted to be accessible across the entire class at the top including labels, buttons, fonts and colors
  - Declared `` final int defTimeRest = 300`` and `` final int defTimeWork = 1500 `` so that secsLeft ( Which is used for the countdown in the timer) can be set to either rather than I having to search through the code and replacing the value of it everywhere
  - In the constructor I modified each frame, label, panel, button, etc to my liking
  - In the constructor I also added actionlisteners for each button using lambda functions <sub>(because i was lazy and didnt want to make a function outside the constructor for some reason???)</sub>
    - For the start button, I used a boolean called 'ended' and the text in the label to check wether the timer was paused or restarted
    - the end button just kinda resets everything
  - Used a timer with a delay of 1000 and a lambda function to control the actual timing
  - Created 2 functions `` public void setRed() `` and `` public void setGreen() `` to change the colors when the timer enters break or work phase
  - Created a reset function to simplify the code in the start button lambda function a bit

## Takeaways

I learned a lot about Java swing and i think i did pretty good for this being my second time using it! I also got to use the swing Timer package which was wayy simpler to use than i though it would be. Overall it was a great experience! 
