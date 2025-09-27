/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package raven.manager;

import com.formdev.flatlaf.extras.FlatAnimatedLafChange;
import raven.main.MainCust;

import javax.swing.*;
import java.awt.*;

public class FormManagerCust {
    private MainCust application;
    private static FormManagerCust instance;

    public static FormManagerCust getInstance() {
        if (instance == null) {
            instance = new FormManagerCust();
        }
        return instance;
    }

    private FormManagerCust() {

    }

    public void initApplication(MainCust application) {
        this.application = application;
    }

    public void showForm(JComponent form) {
        EventQueue.invokeLater(() -> {
            FlatAnimatedLafChange.showSnapshot();
            application.setContentPane(form);
            application.revalidate();
            application.repaint();
            FlatAnimatedLafChange.hideSnapshotWithAnimation();
        });
    }
}
