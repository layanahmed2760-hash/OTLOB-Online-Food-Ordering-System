/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Restaurant;

/**
 *
 * @author hP
 */

public class DinnerMenu extends Menu {

    public DinnerMenu() {
        super();

        setMenuType("DinnerMenu");
        setMenuName("Dinner");
        setStartTime("16:00");
        setEndTime("23:59");
        setActive(true);
    }

    public DinnerMenu(int menuId, String menuName,
            String startTime, String endTime, boolean active) {

        super(menuId, menuName, startTime, endTime, active);

        setMenuType("DinnerMenu");
    }
}
