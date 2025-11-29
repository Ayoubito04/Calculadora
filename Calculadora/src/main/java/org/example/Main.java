package org.example;

import javax.swing.*;
import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
        final double[]num1={0};
        final Boolean[]inicio={false};
        final String[]operador={null};
        JFrame jf = new JFrame("Mi primera Calculadora");//Creamos la calculadora
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(400, 400);//Tamaño de la ventana
        //Ahora creamos los botones,que por cierto los almacenariamos en una lista
        int[] datos = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0,};
        //Ahoora crearemos los botones de suma,resta,multiplicacion y division
        String[] operaciones = {"+", "-", "*", "/", "=","C"};
        //Creamos los botones
        JButton botones[] = new JButton[datos.length];
        JButton bontonesoperaciones[] = new JButton[operaciones.length];
        for (int i = 0; i < botones.length; i++) {
            botones[i] = new JButton();
            botones[i].setText(String.valueOf(datos[i]));

        }
        for (int i = 0; i < bontonesoperaciones.length; i++) {
            bontonesoperaciones[i] = new JButton();
            bontonesoperaciones[i].setText(operaciones[i]);
        }
        //Una vez los tenemos creados los añadimos en la ventana
        JPanel jp = new JPanel();
        for (int i = 0; i < botones.length; i++) {
            jp.add(botones[i]);

        }
        for (int i = 0; i < bontonesoperaciones.length; i++) {
            jp.add(jp.add(bontonesoperaciones[i]));
        }
        jf.add(jp);
        //Los ordenamos mediante un grid layout para que quede como una calculadorea de verdad
        jp.setLayout(new GridLayout(6, 4, 10, 10));
        //Una vez hecho los gaps,tocaría crear el JTextField para que se vea el resultado
        JTextField resultado = new JTextField();
        jf.add(resultado, BorderLayout.NORTH);
        //Ahora vamos a hacerlo más grande
        resultado.setFont(new Font("Arial", Font.BOLD, 24));

        jf.setVisible(true);//Hacemos visible la ventana
        //Ahora que ya tenemos la calculadora distribuida y hecha tocaría crear la lógica
        JButton sumar = bontonesoperaciones[0];
        JButton restar = bontonesoperaciones[1];
        JButton multiplicar = bontonesoperaciones[2];
        JButton dividir = bontonesoperaciones[3];
        JButton igual = bontonesoperaciones[4];
        JButton limpiar = bontonesoperaciones[5];
        //Una vez creado todo esto tocaría crear la lógica de la calculadora
        //Primero vamos a hacer la lógica de los botones númericos
        for (int i = 0; i < botones.length ; i++) {
            botones[i].addActionListener(
                    e ->{
                        String digito=((JButton)e.getSource()).getText();
                        if(!resultado.getText().equals(0)||inicio[0]){
                            resultado.setText(digito);
                            inicio[0]=false;


                        }
                        else{
                            num1[0]=Double.parseDouble(resultado.getText());
                            resultado.setText("");
                        }
                    }

            );


        }
        for (int i = 0; i <4 ; i++) { //Solo los primeros 4 botones de operaciones excluyendo el igual
            bontonesoperaciones[i].addActionListener(
                    e -> {
                        num1[0]=Double.parseDouble(resultado.getText());//Almacenamos el primer número
                        operador[0]=((JButton)e.getSource()).getText();//Almacenamos el operador
                        resultado.setText("");//Limpiamos el JTextField para que el usuario pueda introducir el segundo número

                    }
            );

        }
        igual.addActionListener(
                e ->{
                    if(operador[0]!=null){
                        double num2=Double.parseDouble(resultado.getText());
                        double res=0;
                        switch (operador[0]){
                            case "+":
                                res=num1[0]+num2;
                                System.out.println(res);
                                break;
                            case "-":
                                res=num1[0]-num2;
                                break;
                            case "*":
                                res=num1[0]*num2;
                                break;
                            case "/":
                                 if(num2!=0){
                                     res=num1[0]/num2;

                                 }else{
                                       resultado.setText("Syntax Error");
                                 }

                        }
                        resultado.setText(String.valueOf(res));
                        num1[0]=res;
                        operador[0]=null;
                        inicio[0]=true;

                    }




                }        );
                limpiar.addActionListener(
                        e ->{
                             resultado.setText("");
                             num1[0]=0;
                                operador[0]=null;

                        }



                );

    }
}

