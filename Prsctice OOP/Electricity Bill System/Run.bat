set "PATH_TO_FX=C:\JavaFX\lib
javac --module-path "%PATH_TO_FX%" --add-modules javafx.controls ElectricityBillApp.java
java --enable-native-access=javafx.graphics --module-path "%PATH_TO_FX%" --add-modules javafx.controls ElectricityBillApp