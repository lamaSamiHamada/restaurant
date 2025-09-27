/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package restrant;

/**
 *
 * @author HP
 */
public class statitOrder {

    public static final int ORDER_JUST_ORDERD = 0;
    public static final int ORDER_IN_PROCESS = 1;
    public static final int ORDERD_DELVEREL = 2;

    public static String getOrderStatusString(int state) {
        switch (state) {
            case ORDER_JUST_ORDERD:
                return "Just orderd";
            case ORDER_IN_PROCESS:
                return "IN Process";
            case ORDERD_DELVEREL:
                return "Ordeed delverel";
        }
        return " ";
    }
}
