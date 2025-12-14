package locators;

import org.openqa.selenium.By;

public class locators {
	
public static void main(String[] args) {
	
//8)Xpath:
        //1)tagname and attribute--syntax--//tagname[@attribute="value"]

//NOTES:(//script[@type="text/javascript"])[5]

        //2)tagname and multi attribute--syntax--//tagname[@attribute1="value"][@attribute2="value2"]

driver.findElement(By.xpath("//div[@ id=\"dealsGridLinkAnchor\"][@class=\"discounts-react-app\" ]"));

        //3)tagname and attribute with and--syntax--//tagname[@attribute1="value"and @attribute2="value"]

//div[@ id="dealsGridLinkAnchor"and@class="discounts-react-app" ]

        //4)tagname multiple attribute with or--syntax--//tagname[@attribute1="value" or @attribute2="value"]

//div[@ id="dealsGridLinkAnchor"and@class="discounts-react-app" ]

      //5)contains--syntax: //tagname[contains(@attribute,"value"] 
 driver.findElements(By.xpath("//script[contains(@ type,\"text/javascript\")]))  



}	
	
	
	
	
	
	
	
	
	
	
}
