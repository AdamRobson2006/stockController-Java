public class partsInterfaceCRUD {
    
    public static void main(String args[]) {

        partsInterfaceCRUD newInterface = new partsInterfaceCRUD();

        brakeDisc exampleBrakeDisc = new brakeDisc();
        pushrod examplePushrod = new pushrod();
        wheelStud exampleWheelStud = new wheelStud();


        // ADAM IN THE FUTURE - YOU CURRENTLY NEED TO SET THE MANUFACTURE DATE FOR EACH COMPONENT BEFORE RUNNING THE FILE



        // Test brake disc class

        exampleBrakeDisc.setPartNumber(1);
        exampleBrakeDisc.setMaterial("Carbon Composite");
        exampleBrakeDisc.setThickness(200.00);
        exampleBrakeDisc.setInnerDiameter(10.00);
        exampleBrakeDisc.setOuterDiameter(20.00);
        exampleBrakeDisc.setManufactureDate();

        System.out.println(exampleBrakeDisc.getPartNumber());
        System.out.println(exampleBrakeDisc.getMaterial());
        System.out.println(exampleBrakeDisc.getThickness());
        System.out.println(exampleBrakeDisc.getInnerDiameter());
        System.out.println(exampleBrakeDisc.getOuterDiameter());
        System.out.println(exampleBrakeDisc.getManufactureDate());

        System.out.println("-----------------------------------------------------");



        // Test pushrod class

        examplePushrod.setPartNumber(2);
        examplePushrod.setMaterial("Carbon Fibre");
        examplePushrod.setLength(650.00);
        examplePushrod.setInnerDiameter(4.00);
        examplePushrod.setOuterDiameter(6.50);
        examplePushrod.setManufactureDate();

        System.out.println(examplePushrod.getPartNumber());
        System.out.println(examplePushrod.getMaterial());
        System.out.println(examplePushrod.getLength());
        System.out.println(examplePushrod.getInnerDiameter());
        System.out.println(examplePushrod.getOuterDiameter());
        System.out.println(examplePushrod.getManufactureDate());


        System.out.println("-----------------------------------------------------");

        // Test wheel stud class

        exampleWheelStud.setPartNumber(3);
        exampleWheelStud.setMaterial("Titanium Alloy");
        exampleWheelStud.setThread("M45x3mm");
        exampleWheelStud.setDiameter(88.00);
        exampleWheelStud.setManufactureDate();

        System.out.println(exampleWheelStud.getPartNumber());
        System.out.println(exampleWheelStud.getMaterial());
        System.out.println(exampleWheelStud.getThread());
        System.out.println(exampleWheelStud.getDiameter());
        System.out.println(exampleWheelStud.getManufactureDate());


        System.out.println("-----------------------------------------------------");



        // To-Do List:

        /*
        
        1. Add manufacture date to test data  -Done

        2. Add each component to a list of components

        3. Create a loop to iterate over this list for reading the data

        4. Create a scanner instance to take inputs

        5. Create a function which allows the user to create a component
           and add them to the list
        
        */










    }


}
