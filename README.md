# WESTERN GOVERNORS UNIVERSITY 
## D308 – MOBILE APPLICATION DEVELOPMENT (ANDROID)
### Title and Purpose
Title: D308 Vacation

Purpose: The purpose (or function) of the app itself is to provide users with a vacation tracker application. Users are able to add any future vacations into the app and will see a list of these vacations. Additionally, users are able to add excursions to be associated with vacations.

The purpose on the development side was to gain experience fully building a simple android application, familiarizing myself with CRUD operations as well as passing information between different application components (Adapters, the database, and between pages of the application through button clicks). 


### Directions For Use

Upon launch, users will land on the homescreen with a simple welcome message and enter button, click enter to be taken to the vacation list page. Any existing vacations will be visible here.

If you click the 3 dots in the upper right corner some generic sample data can be added (2 vacations with 1 associated excursion each). To refresh the list page, navigate back to the homescreen and back into the vacation list page.

To add a vacation click the + button in the bottom right hand corner of the vacation list page, where users can input a title for the vacation, hotel they will be staying at, as well as a start and end date for their trip through a pop out calendar. Validation that date formats are valid as well as end dates coming after start dates is present.
To edit an existing vacation, simply tap the name of an existing vacation on the vacation list page. Users will see the current information in the form fields as well as a list of associated excursions below.
After editing, click the triple dot button in the top right and select save, users will then be taken back to the vacation list page automatically. Users are also able to delete an existing vacation through this triple dot menu by selecting delete vacation.
Additionally, users can select "Notify" or "Share" in order to set an alert for the start and end dates for a vacation as well as sharing app options using androids built in sharing applications (SMS/Clipboard/Etc..).

Moving along to excursions, as has likely been seen at this point, there is a list of excursions associated with a given vacation. To edit an existing excursion, simply click on the name of the excursion. Here users are able to change the title or date of an excursion and finalizing any changes by selecting the triple dot menu in the upper right and clicking "Save".
Additionally, much like with vacations, users are able to delete and set an alert that will notify users of the excursion on the day the excursion is scheduled to take place.
To create a new excursion, click on + button while on the vacation details page. This brings users to a blank form where they can provide a title as well as the date an excursion is to take place. Again, to finalize the addition of this new excursion, select the triple dot menu and click "Save".
Much like vacations, validation that the date format of the excursion is valid is present. This validation also extends to checking that an excursion takes place within the start and end date of a vacation.


### APK Version
Per the requirements outlined in the rubric, this application targets AT MINIMUM SDK 26 (Android 8.0) and up to SDK36(Android 16).

### Repository Link
https://gitlab.com/wgu-gitlab-environment/student-repos/mcourti/d308-mobile-application-development-android/-/tree/working_branch?ref_type=heads