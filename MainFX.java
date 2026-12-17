import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainFX extends Application {

    BookingSystem system = new BookingSystem(5, 5);
    CityGraph graph = new CityGraph();

    public void start(Stage stage) {

        TextField nameField = new TextField();

        ComboBox<String> sourceBox = new ComboBox<>();
        ComboBox<String> destBox = new ComboBox<>();
        sourceBox.getItems().addAll(graph.getCities());
        destBox.getItems().addAll(graph.getCities());

        ComboBox<String> classBox = new ComboBox<>();
        classBox.getItems().addAll("Sleeper", "AC");
        classBox.setValue("Sleeper");

        VBox form = new VBox(10,
                new Label("Name"), nameField,
                new Label("Source"), sourceBox,
                new Label("Destination"), destBox,
                new Label("Class"), classBox
        );
        form.setPadding(new Insets(20));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Label ticketArea = new Label("Ticket will appear here");
        ticketArea.setStyle("-fx-border-color: black; -fx-padding: 20;");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                Button btn = new Button("0");
                btn.setPrefSize(50, 50);
                btn.setStyle("-fx-background-color: green;");

                int r = i;
                int c = j;

                btn.setOnAction(e -> {
                    try {
                        String source = sourceBox.getValue();
                        String dest = destBox.getValue();
                        String selectedClass = classBox.getValue();

                        if (source == null || dest == null) {
                            ticketArea.setText("Select cities!");
                            return;
                        }
                        if (source.equals(dest)) {
                            ticketArea.setText("Source and Destination cannot be same!");
                            return;
                        }

                        Seat seat = system.getSeat(r, c);

                        if (seat.isBooked()) {
                            ticketArea.setText("Already booked!");
                            return;
                        }

                        if (selectedClass.equals("AC") && !(seat instanceof ACSeat)) {
                            ticketArea.setText("Select AC seats only!");
                            return;
                        }
                        if (selectedClass.equals("Sleeper") && !(seat instanceof SleeperSeat)) {
                            ticketArea.setText("Select Sleeper seats only!");
                            return;
                        }

                        int distance = graph.getShortestDistance(source, dest);
                        Journey journey = new Journey(source, dest, distance);

                        Ticket t = system.bookSeat(seat, journey, selectedClass);

                        btn.setStyle("-fx-background-color: red;");
                        btn.setText("X");

                        ticketArea.setText(
                                t.generateTicket() +
                                "\nDistance: " + distance + " km" +
                                "\nClass: " + selectedClass
                        );

                    } catch (Exception ex) {
                        ticketArea.setText(ex.getMessage());
                    }
                });

                grid.add(btn, j, i);
            }
        }

        HBox root = new HBox(20, form, grid, ticketArea);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 900, 400);
        stage.setTitle("Ticket Booking System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}