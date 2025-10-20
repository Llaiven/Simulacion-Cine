import javax.swing.*;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ColaRobot {
    private Queue<Robot> ListadoTransformer;


    public ColaRobot(){
        ListadoTransformer=new LinkedList<Robot>();
        ListadoTransformer.clear();
        ListadoTransformer.add(new Robot());
        ListadoTransformer.add(new Robot(48,"Optimus", "Autobot", 28,"Espionaje"));
        ListadoTransformer.add(new Robot(48,"Bombolbi", "Autobot", 100,"Pelea"));
        ListadoTransformer.add(new Robot(48,"Megatron", "Decepticon", 100,"Estrategia"));
        ListadoTransformer.add(new Robot(48,"Starfire", "Decepticon", 90,"Robo"));
    }



    public void encolar (Robot robot){
        ListadoTransformer.add(robot);
        for (Robot r : ListadoTransformer) {
            if(ListadoTransformer.equals(r)){
                JOptionPane.showMessageDialog(null, "No debe repetirse." );
            }
        }
    }

    public void calcularAtk(JTextArea text) {
        text.setText("");
        for (Robot r : ListadoTransformer) {
            double ataque = r.getPoder();
            if (r.getFaccion().equalsIgnoreCase("Autobot")) {
                ataque *= 1.25;
            } else if (r.getFaccion().equalsIgnoreCase("Decepticon")) {
                ataque *= 1.10;
            }
            text.append(r.toString() + "Valor de ataque" + ataque + "\n\n");

        }
    }

    public Robot desencolar()throws Exception{
        if(ListadoTransformer.isEmpty()) {
            throw new Exception("No hay clientes en este momento");
        }
        return ListadoTransformer.poll();
    }

    @Override
    public String toString() {
        StringBuilder acum=new StringBuilder();
        for(Robot dato:ListadoTransformer){
            acum.append(dato.toString());
        }
        return "Lista de Robots:" + "\n" +acum.toString();
    }

    public Queue<Robot> getListadoTransformer() {
        return ListadoTransformer;
    }



}