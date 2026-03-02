package com.sistema.gestao.loja.bs.utils;

import java.awt.Component;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.TableModel;

public class Utils {
   
    public void resetFields(JPanel container) {
        Component components[] = container.getComponents();
        
        for(Component component : components) {
            if(component instanceof JTextField) {
                ((JTextField)component).setText(null);
            }
            if(component instanceof JComboBox) {
                ((JComboBox)component).setSelectedIndex(-1);
            }
            if(component instanceof TableModel) {
                ((TableModel)component).setValueAt(this, -1, -1);
            }
        }
    }
}
