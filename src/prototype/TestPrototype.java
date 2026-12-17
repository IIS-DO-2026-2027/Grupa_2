package prototype;

import java.awt.Color;

import mvc.Point;

public class TestPrototype {

	public static void main(String[] args) {
		//Testiranje 1. načina (shallow)
		LineShallow line = new LineShallow(new Point(10, 10, Color.BLACK), new Point(20, 20, Color.BLACK), Color.BLACK);
		LineShallow lineClone = line.clone();
		
		System.out.println(lineClone);
		
		line.getStartPoint().setX(55);
		System.out.println(lineClone); //--> 55
		
		
		//Testiranje 2. načina (deep)
		LineDeep lineDeep = new LineDeep(new Point(50, 50, Color.BLACK), new Point(60, 60, Color.BLACK), Color.BLACK);
		LineDeep lineDeepClone = lineDeep.clone();
		
		lineDeep.getStartPoint().setX(1052);
		System.out.println(lineDeepClone); //--> 50

	}

}
