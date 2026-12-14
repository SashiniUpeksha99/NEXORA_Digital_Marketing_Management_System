package lk.ijse.nexora.controller;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

/** Applies the selected theme to the login, dashboard and module views. */
public final class ThemeManager {
    private static final String LIGHT=ThemeManager.class.getResource("/css/lightTheme.css").toExternalForm();
    private static final String DARK=ThemeManager.class.getResource("/css/darkTheme.css").toExternalForm();
    private static final String BACKEND=ThemeManager.class.getResource("/css/backend.css").toExternalForm();
    private static final String BACKEND_DARK=ThemeManager.class.getResource("/css/backendDark.css").toExternalForm();
    private static boolean dark;

    private ThemeManager() {}
    public static boolean isDark() {return dark;}

    public static void apply(Scene scene) {
        scene.getStylesheets().removeAll(LIGHT,DARK);
        scene.getStylesheets().add(dark?DARK:LIGHT);
        applyBackendStyle(scene.getRoot());
        for(Node node:scene.getRoot().lookupAll(".theme-toggle"))
            if(node instanceof Button button)button.setText(dark?"Light mode":"Dark mode");
    }

    public static void applyWorkspace(Parent view) {
        view.getStylesheets().remove(BACKEND_DARK);
        if(dark)view.getStylesheets().add(BACKEND_DARK);
    }

    private static void applyBackendStyle(Parent parent) {
        if(parent.getStylesheets().contains(BACKEND) || parent.getStyleClass().contains("database-workspace"))
            applyWorkspace(parent);
        for(Node child:parent.getChildrenUnmodifiable())
            if(child instanceof Parent nested)applyBackendStyle(nested);
    }

    public static void styleDialog(Dialog<?> dialog) {
        dialog.getDialogPane().getStylesheets().add(BACKEND);
        if(dark)dialog.getDialogPane().getStylesheets().add(BACKEND_DARK);
    }

    public static void install(TextField anchor) {
        anchor.sceneProperty().addListener((observable,oldScene,newScene)->{
            if(newScene!=null)Platform.runLater(()->installOnScene(newScene));
        });
        if(anchor.getScene()!=null)Platform.runLater(()->installOnScene(anchor.getScene()));
    }

    private static void installOnScene(Scene scene) {
        if(!(scene.getRoot().lookup(".top-bar") instanceof HBox bar))return;
        if(bar.lookup(".theme-toggle")!=null)return;
        Button toggle=new Button();
        toggle.getStyleClass().add("theme-toggle");
        toggle.setPrefHeight(34);
        toggle.setMinWidth(100);
        toggle.setOnAction(event->{dark=!dark;apply(scene);});
        int index=bar.getChildren().size();
        for(int i=0;i<bar.getChildren().size();i++)
            if(bar.getChildren().get(i).getStyleClass().contains("notification-button")){index=i;break;}
        bar.getChildren().add(index,toggle);
        apply(scene);
    }
}
