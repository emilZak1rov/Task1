package pageobjects;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class PersonalPage extends Form {
    public PersonalPage() {
        super(By.className("personal-details__form"), "PersonalForm");
    }
}
