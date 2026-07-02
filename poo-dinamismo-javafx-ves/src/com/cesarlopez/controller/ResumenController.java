/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cesarlopez.controller;

import com.cesarlopez.model.Persona;
import com.cesarlopez.view.ResumenView;
import javafx.collections.ObservableList;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author informatica
 */
public class ResumenController {

    private final ResumenView resumenView;
    private ObservableList <Persona>listaObservablePersonas;

    public ResumenController(ResumenView instanciaResumenView) {
        this.resumenView = instanciaResumenView;
        construirColumnas();
        cargarDatos();
        construirAcciones();
    }

    public void construirColumnas() {
        this.resumenView.getColNombres().setCellValueFactory(
                new PropertyValueFactory<Persona, String>("nombres")
        );
        this.resumenView.getColApellidos().setCellValueFactory(
                new PropertyValueFactory<Persona, String>("apellidos")
        );
    }

    public void cargarDatos() {
        ArrayList <Persona> listaRegistroPersonas = RegistroController.getListaRegistroPersonas();
        listaObservablePersonas = FXCollections.observableArrayList (listaRegistroPersonas);
        this.resumenView.getTblPersona().setItems (listaObservablePersonas);
        
    }

    public void construirAcciones() {

    }

}
