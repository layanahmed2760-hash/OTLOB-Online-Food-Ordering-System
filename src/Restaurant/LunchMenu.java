/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Restaurant;

/**
 *
 * @author hP
 */

public class LunchMenu extends Menu {

    public LunchMenu() {
        super();

        setMenuType("LunchMenu");
        setMenuName("Lunch");
        setStartTime("11:00");
        setEndTime("16:00");
        setActive(true);
    }

    public LunchMenu(int menuId, String menuName,
            String startTime, String endTime, boolean active) {

        super(menuId, menuName, startTime, endTime, active);

        setMenuType("LunchMenu");
    }
}
