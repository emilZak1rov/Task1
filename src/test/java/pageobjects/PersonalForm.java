package pageobjects;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class PersonalForm extends Form {
    public PersonalForm() {
        super(By.className("personal-details__form"), "PersonalForm");
    }
}
