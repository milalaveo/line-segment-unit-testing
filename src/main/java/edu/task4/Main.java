package edu.task4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1 y1: ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.print("Enter x2 y2: ");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        SegmentRelation relation =
                LineRelationService.segmentRelation(x1, y1, x2, y2);

        System.out.println("Relative position: " + relation);

        if (relation == SegmentRelation.INTERSECTS) {
            System.out.println("Perpendicular: " +
                    LineRelationService.isPerpendicular(x1, y1, x2, y2));

            System.out.println("Endpoint belongs to line: " +
                    (LineRelationService.endpointOnLine(x1, y1)
                            || LineRelationService.endpointOnLine(x2, y2)));
        }
    }
}
