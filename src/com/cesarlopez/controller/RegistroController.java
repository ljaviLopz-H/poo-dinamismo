/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;
// buen trabajo 
import com.cesarlopez.view.RegistroView;
import java.util.ArrayList;
import com.cesarlopez.model.Persona;
import com.cesarlopez.model.Estudiante;
import com.cesarlopez.model.Maestro;
import javafx.collections.FXCollections;
import javax.swing.JOptionPane;
import com.cesarlopez.view.ResumenView;
public class RegistroController {

    private final RegistroView registroView;
    private ArrayList<Persona> listaPersonas;
    private static ArrayList<Persona> listaRegistroPersonas;

    public RegistroController(RegistroView registroView) {
        this.registroView = registroView;
        cargarDatos();
        construirComboBox();
        construirAcciones();
    }

    public void cargarDatos() {
        Estudiante objetoEstudiante = new Estudiante();
        Maestro objetoMaestro = new Maestro();

        listaPersonas = new ArrayList<>();

        listaPersonas.add(objetoEstudiante);
        listaPersonas.add(objetoMaestro);

        listaRegistroPersonas = new ArrayList<>();

        listaRegistroPersonas.add(new Estudiante("4to", 123, true, "JUANITO", "panchito")
        );

    }

    public void construirComboBox() {
        this.registroView.getCmbTipoPersona().setItems(
                FXCollections.observableArrayList(listaPersonas)
        );
    }

    public void construirAcciones() { 
        this.registroView.getCmbTipoPersona().setOnAction(
                (evento) -> {
                    validarCampos(this.registroView.getCmbTipoPersona().getValue());

                }
        );

        this.registroView.getBtnGuardar().setOnAction(
                (evento) -> {
                 guardarPersona();      
                }
    

    );
                
                
    }
    
    public void guardarPersona(){
        if(this.registroView.getCmbTipoPersona().getValue() == null){
            JOptionPane.showMessageDialog(null, "TIENES QU ELEGIR EL OBJETO  A REGISTRAR");
            return;
            
        }
        if (this.registroView.getCmbTipoPersona().getValue()instanceof Estudiante){
            Estudiante nuevoEstudiante = new  Estudiante ();
            nuevoEstudiante.setNombres(this.registroView.getTxtNombres().getText());
            nuevoEstudiante.setApellidos(this.registroView.getTxtApellidos().getText());
            nuevoEstudiante.setAprobado(this.registroView.getRbAprobado().isSelected());
            nuevoEstudiante.setNumeroCarne(Integer.parseInt(this.registroView.getTxtNumeroCarne().getText() ) );
            nuevoEstudiante.setGrado(this.registroView.getTxtGradoEstudiante().getText());
            listaRegistroPersonas.add(nuevoEstudiante);
            
        }else{
            Maestro nuevoMaestro = new  Maestro ();
            nuevoMaestro.setNombres(this.registroView.getTxtNombres().getText());
            nuevoMaestro.setApellidos(this.registroView.getTxtApellidos().getText());
            nuevoMaestro.setActivo(this.registroView.getCbActivo().isSelected());
            nuevoMaestro.setCurso(this.registroView.getTxtCurso().getText() );
            nuevoMaestro.setGrado(this.registroView.getTxtGradoEstudiante().getText());
            listaRegistroPersonas.add(nuevoMaestro);
        } 
           new ResumenController(ResumenView.getInstanciaResumenView()).cargarDatos();
    }
    
    public void validarCampos(Persona objetoSeleccionado) {
        String claseSeleccionada = objetoSeleccionado.toString();
        if (claseSeleccionada.equals("Estudiante")) {
            this.registroView.getLblGradoMaestro().setVisible(false);
            this.registroView.getLblCurso().setVisible(false);
            this.registroView.getLblActivo().setVisible(false);

            //TEXTFIELD 
            this.registroView.getTxtGradoMaestro().setVisible(false);
            this.registroView.getTxtCurso().setVisible(false);
            //chekbox
        } else {
            this.registroView.getLblGradoEstudiante().setVisible(false);
            this.registroView.getLblnumeroCarne().setVisible(false);
            this.registroView.getLblAprobado().setVisible(false);

            //TEXTFIELD 
            this.registroView.getTxtGradoEstudiante().setVisible(false);
            this.registroView.getTxtNumeroCarne().setVisible(false);

            this.registroView.getRbAprobado().setVisible(false);
        }
    }

    public static ArrayList<Persona> getListaRegistroPersonas() {
        return listaRegistroPersonas;
    }

}
