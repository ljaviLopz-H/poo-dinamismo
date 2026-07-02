
package com.cesarlopez.controller;

import com.cesarlopez.view.RegistroView;
import com.cesarlopez.view.VistaPrincipalView;
import com.cesarlopez.view.ResumenView;
public class VistaPrincipalController {
    private final VistaPrincipalView vistaPrincipalView;
    
    public VistaPrincipalController( VistaPrincipalView vistaPrincipal ){
        this.vistaPrincipalView = vistaPrincipal;
        construirControladores();
        construirAcciones();
    }
    
    public void construirControladores(){
        new RegistroController( RegistroView.getInstanciaRegistroView() );
        new ResumenController (ResumenView.getInstanciaResumenView() );
        
    }
    
    public void construirAcciones(){
        this.vistaPrincipalView.getTabRegistro().setContent(
            RegistroView.getInstanciaRegistroView().getInstanciaPanel()
        );
        
      this.vistaPrincipalView.getTabResumen().setContent(
               ResumenView.getInstanciaResumenView().getInstanciaPanel()
       );
    }
    
    
    
    
    
    
}
