package array.math;

// LeetCode 223. Rectangle Area

/*

Given the coordinates of two rectilinear rectangles in a 2D plane,
return the total area covered by the two rectangles.

The first rectangle is defined by its
 bottom-left corner (ax1, ay1) and its top-right corner (ax2, ay2).

The second rectangle is defined by its
 bottom-left corner (bx1, by1) and its top-right corner (bx2, by2).

 Input: ax1 = -3, ay1 = 0, ax2 = 3, ay2 = 4, bx1 = 0, by1 = -1, bx2 = 9, by2 = 2
Output: 45

Input: ax1 = -2, ay1 = -2, ax2 = 2, ay2 = 2, bx1 = -2, by1 = -2, bx2 = 2, by2 = 2
Output: 16

* */

public class RectangleArea {

    static int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {

        int length1 = ax2 - ax1;
        int breadth1 = ay2 - ay1;

        int area1 = length1 * breadth1;

        int length2 = bx2 - bx1;
        int breadth2 = by2 - by1;

        int area2 = length2 * breadth2;

        int overlap = 0;

        if(ax1 < bx2 && bx1 < ax2 && ay1 < by2 && by1 < ay2) {

            int startX = Math.max(ax1, bx1);
            int startY = Math.max(ay1, by1);

            int endX = Math.min(ax2, bx2);
            int endY = Math.min(ay2, by2);

            overlap = (endX - startX) * (endY - startY);
        }

        return (area1 + area2) - overlap;
    }

    public static void main(String[] args) {
        int ax1 = -3, ay1 = 0, ax2 = 3, ay2 = 4, bx1 = 0, by1 = -1, bx2 = 9, by2 = 2;

        int area = computeArea(ax1, ay1, ax2, ay2, bx1, by1, bx2, by2);

        System.out.print(area);
    }
}
