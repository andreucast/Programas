/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teoriaooampollesvasos;

import maquinaPlenarGots.Botella;
import maquinaPlenarGots.Got;

/**
 *
 * @author aca4354
 */
public class TeoriaPOOAmpollesVasos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int nume;
        boolean cierto;
        Botella bottle = new Botella();
        Got glass = new Got();
        Botella plasticBottle = new Botella(1500, "Plastic");
        int liquidoBotella;

        //pruebas(bottle, glass, plasticBottle);
        
        //tirar líquido hasta vaciar la botella
        bottle.omplir();
        while(!bottle.isVacia())
        {
            if(!glass.isLleno())
            {
                liquidoBotella = bottle.verterLiquidoEstandar();
                System.out.println("Estoy llenando vaso se derrama..." + glass.omplir(liquidoBotella));
            }
            else
            {
                System.out.println("Sigo vaciando la botella..." + bottle.verterLiquidoEstandar());
            }
            //liquidoBotella = bottle.vertiendoLiquido();
            System.out.println("Vaso contiene : " + glass.getMlActual());
            System.out.println("mlActual botella: " + bottle.getLiquidActual());
            System.out.println("Estoy virtiendo: " + bottle.verterLiquidoEstandar());
            System.out.println("mlActual botella: " + bottle.getLiquidActual());
        }
        
    }

    private static void pruebas(Botella bottle, Got glass, Botella plasticBottle) {
        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("material botella " + bottle.getMaterial());
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        System.out.println("tapon " + bottle.isCerrada());
        
        bottle.setLiquidActual(800);
        System.out.println("Le pongo 800 ml");
        System.out.println("capacitat botella " + bottle.getMlCapacitatTotal());
        System.out.println("material botella " + bottle.getMaterial());
        System.out.println("mlActual botella " + bottle.getLiquidActual());
        System.out.println("tapon " + bottle.isCerrada());
        
        System.out.println("Plastic botle");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("material botella " + plasticBottle.getMaterial());
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        System.out.println("tapon " + plasticBottle.isCerrada());
        
        plasticBottle.setLiquidActual(800);
        System.out.println("Le pongo 800 ml");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());
        System.out.println("material botella " + plasticBottle.getMaterial());
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        System.out.println("tapon " + plasticBottle.isCerrada());    
        plasticBottle.omplir();
        System.out.println("omplo la botella");
        System.out.println("capacitat botella " + plasticBottle.getMlCapacitatTotal());        
        System.out.println("mlActual botella " + plasticBottle.getLiquidActual());
        
       
        System.out.println("Got creat");
        System.out.println("tamanyo " + glass.getTamanyo());
        System.out.println("Material " + glass.getMaterial());
        System.out.println("CapacitatTotal " + glass.getMlCapacitatTotal());
        System.out.println("getMlActual " + glass.getMlActual());
        System.out.println("omplo el got");
        glass.omplir();
        System.out.println("getMlActual " + glass.getMlActual());
        System.out.println("me'l bec");
        glass.beure();
        System.out.println("getMlActual " + glass.getMlActual());
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
