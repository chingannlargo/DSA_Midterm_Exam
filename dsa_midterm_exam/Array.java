/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Array {
    

    Object[] lists;
    int count;

    public Array(Object[] lists) {
        this.lists = lists;
        count = 0;

    }
    
    public void addElement(Object o){
        lists[count] = o;
        count += 1;
        
    }

   
 public void addElementAfter(Object o, int i) {
        shifToRight(i);
        lists[i + 1] = o;
        count += 1;
 
 }
    public void delete() {
        count--;
        lists[count] = null;
    }
        
    {
    }

    public void deleteElementAt(int i) {
        lists[i] = null;
        shiftToLeft(i);
    }

    public int findElement(Object o) {
        for (int i = 0; i < count; i++) {
            if (o == lists[i]) {
                return i;
            }

        }
        return -1;
    }

    public void showElement() {
        for (Object list : lists) {
            if (list != null) {
                System.out.println(list);
            }
        }
    }

    private void shiftToLeft(int index) {
        for (int i = index; i < count; i++) {
            lists[i] = lists[i + 1];

        }
        lists[count] = null;
    }

    private void shifToRight(int index) {
        for (int i = count; i <= index; i--) {
            System.out.println("count + 1:" + lists);
            lists[i + 1] = lists[i];

        }
    }
}


