# Learning community app
This app gets members of the learning community from backend, store them locally and display them in a list. The user can click the like button on a member to connect with that member. The connection status is stored locally only. 

## Technology used
This ap was written in kotlin, with the MVVM pattern using jetpack compose and coroutines. I use Koin for dependency injection, retrofit and okhttp for nettwork calls to the backend, Arrow for most of the error handling and kotlin serialization

### What was I familiar with already, what was new and what challenges did I face along the way
I am familiar with connection to a backend to get data from my daily work. I normally don't have to deal with pagination or databases, so both those concepts were new to me. It's not there in the final result, but in the git history there is a paging source.

Lucky for me, Google has good documentation on both paging and databases and how to keep them in sync. Claude code was also a good sparring partner when I stepped into unknown territory. For storing connections/likes locally I had two ideas, saving a list of community member ids in either shared preferences or a database. Shared preferencec would have worked, but I feel like it wasn't intended for this use, and there is more limited space there than in a database. So I went with storing it in a database. I wasn't sure how I should combine the connection status and the other member data and went through a few iterations. At one point claude wrote me a query that combined both the table for members and connections to get object that had both. When learning about how a system like this that has backend data stored locally saves the data in the database and then reads that to send to the front, I realised I needed a table to store the next page associated with each member id. There are probably other options such as storing only the last item in a page and then the next page associated with that. But this is the direction I chose to go with.

The query that returned the combined objects turned out to have some performance issues. every time the user would click the like button, the screen flickered as if it was realoading the data. And that was exactly what was happening. Even though the rest was the same, it counted as a new object and would cause recompositions. In the end I settled with sending the whole list of connections to the composables to compare on each item if the member id is in the lisst of connections. It got rid of the performance issues for now, but I'm unsure of how well it scales.

## Potential next steps
- In this app I only used default theming from material design. In the next iterations I could have made a theme for the app to make it more personal.
- Better error handling checking for for example network issues and with clear visual feedback presented to the user when something goes wrong. There is nothing of that now. I would use arrow more extensively to gather and propagate the errors. Now there are some try/catch sections similar to what was in the documentation.
- add animations and small touches
- snapshot tests

## Other considerations
 Storing the whole list of users with pagination is not ideal if the list changes. What if member items swap positions or some are deleted. In that case it would be better to only store the list of connections/likes locally. 

 ## Use of AI when making this app
 I wrote all of the app code in this repository myself. I had Claude code write tests for me before I looked them over. I used Claude as a sparring partner on new topics and to get feedback on the code I had written and the structure. 
