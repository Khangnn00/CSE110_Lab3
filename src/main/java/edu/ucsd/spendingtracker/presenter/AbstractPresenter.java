package edu.ucsd.spendingtracker.presenter;

import edu.ucsd.spendingtracker.model.Model;
import javafx.scene.Scene;
import javafx.scene.layout.Region;

public abstract class AbstractPresenter<V extends Region> {
    protected final Model model;
    protected final V view;
    protected final Scene scene;

    public AbstractPresenter(Model model, V view) {
        this.model = model;
        this.view = view;
        this.scene = new Scene(view);
    }

    public abstract String getViewTitle();

    public Scene getView() {
        return this.scene;
    }

    
}
