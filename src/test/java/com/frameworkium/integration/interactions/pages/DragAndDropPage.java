package com.frameworkium.integration.interactions.pages;

import com.frameworkium.lite.ui.annotations.Visible;
import com.frameworkium.lite.ui.pages.BasePage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Simple test of the HTML5 Drag and Drop functionality.
 * <p>
 * <a href="https://github.com/seleniumhq/selenium-google-code-issue-archive/issues/3604">
 * Not currently natively supported by Selenium
 * </a>
 */
public class DragAndDropPage extends BasePage<DragAndDropPage> {

    @Visible
    @FindBy(css = "header")
    private List<WebElement> boxes;

    // https://gist.githubusercontent.com/rcorreia/2362544/raw/3319e506e204af262d27f7ff9fca311e693dc342/drag_and_drop_helper.js
    private static final String dragDropHelperJS = "!function(t){t.fn.simulateDragDrop=function(a)"
            + "{return this.each(function(){new t.simulateDragDrop(this,a)})},"
            + "t.simulateDragDrop=function(t,a){this.options=a,this.simulateEvent(t,a)},"
            + "t.extend(t.simulateDragDrop.prototype,{simulateEvent:function(a,e){var "
            + "n=\"dragstart\",r=this.createEvent(n);this.dispatchEvent(a,n,r),"
            + "n=\"drop\";var i=this.createEvent(n,{});i.dataTransfer=r.dataTransfer,"
            + "this.dispatchEvent(t(e.dropTarget)[0],n,i),n=\"dragend\";"
            + "var s=this.createEvent(n,{});s.dataTransfer=r.dataTransfer,this."
            + "dispatchEvent(a,n,s)},createEvent:function(t){var a=document."
            + "createEvent(\"CustomEvent\");return a.initCustomEvent(t,!0,!0,null),"
            + "a.dataTransfer={data:{},setData:function(t,a){this.data[t]=a},"
            + "getData:function(t){return this.data[t]}},a},dispatchEvent:"
            + "function(t,a,e){t.dispatchEvent?t.dispatchEvent(e):t.fireEvent&&t.fireEvent(\"on\"+a,e)}})}(jQuery);";

    /**
     * @param from the jQuery selector for the element to initially click and then drag
     * @param to   the jQuery selector for the target element where the "from" element will be dropped
     */
    private void simulateDragAndDrop(String from, String to) {
        executeJS(dragDropHelperJS);
        executeJS("$('" + from + "').simulateDragDrop({ dropTarget: '" + to + "'});");
    }

    public DragAndDropPage dragAontoB() {
        simulateDragAndDrop("#column-a", "#column-b");
        return this;
    }

    public List<String> getListOfHeadings() {
        return boxes.stream().map(WebElement::getText).collect(Collectors.toList());
    }
}
