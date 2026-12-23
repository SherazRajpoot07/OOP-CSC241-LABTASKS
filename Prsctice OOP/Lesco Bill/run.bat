javac --module-path "%PATH_TO_FX%" --add-modules javafx.controls LescoBill.java BillFileHandler.java LescoGUI.java Main.java

java --enable-native-access=javafx.graphics --module-path "%PATH_TO_FX%" --add-modules javafx.controls Main