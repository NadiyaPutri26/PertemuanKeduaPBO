/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuankedua;

/**
 *
 * @author Huawei
 */
public class manusia {

    public manusia(String bernama, String berfikir) {
        this.bernama = bernama;
        this.berfikir = berfikir;
    }

    /**
     * @return the bernama
     */
    protected String getBernama() {
        return bernama;
    }

    /**
     * @param bernama the bernama to set
     */
    protected void setBernama(String bernama) {
        this.bernama = bernama;
    }

    /**
     * @return the berfikir
     */
    protected String getBerfikir() {
        return berfikir;
    }

    /**
     * @param berfikir the berfikir to set
     */
    protected void setBerfikir(String berfikir) {
        this.berfikir = berfikir;
    }
    private String bernama;
    private String berfikir;
    
}
