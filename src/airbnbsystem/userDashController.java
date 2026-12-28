package airbnbsystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class userDashController {

    @FXML
    private TableView<ListingData> tableView;

    @FXML
    private TableColumn<ListingData, Integer> hostIdCol;

    @FXML
    private TableColumn<ListingData, String> propertyTypeCol;

    @FXML
    private TableColumn<ListingData, String> priceCol;

    @FXML
    private TableColumn<ListingData, String> guestsCol;

    @FXML
    private TableColumn<ListingData, String> availabilityCol;

    @FXML
    private TextField hostIdField;

    @FXML
    private TextField propertyTypeField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField guestsField;

    @FXML
    private TextField availabilityField;

    @FXML
    private Button importButton;

    @FXML
    private TextField searchField;

    @FXML
    private Button dashboard_close;

    @FXML
    private Button dashboard_minimize;

    @FXML
    private Button clearBtn;

    @FXML
    private Button deleteBtn;

    @FXML
    private Button insertBtn;

    @FXML
    private Button updateBtn;

    @FXML
    private AnchorPane Booking_form;

    @FXML
    private AnchorPane host_form;

    @FXML
    private TextField Bookings_CheckInDateTextField;

    @FXML
    private TextField Bookings_CheckOutDateTextField;

    @FXML
    private ImageView Bookings_imageview;

    @FXML
    private Spinner<Integer> Bookings_spinner;

    @FXML
    private TableView<ListingData> Bookings_tableView;

    @FXML
    private Label booking_TotalLabel;

    @FXML
    private Button booking_bookBtn;

    @FXML
    private Button booking_clearBtn;

    @FXML
    private Label booking_listingLabel;

    @FXML
    private Label booking_locationLabel;

    @FXML
    private Label booking_propertyTypeLabel;

    @FXML
    private ImageView imageView;



    // Missing table columns for Bookings_tableView
    @FXML
    private TableColumn<ListingData, String> Bookings_propertyTypeCol;

    @FXML
    private TableColumn<ListingData, String> Bookings_priceCol;

    @FXML
    private TableColumn<ListingData, String> Bookings_locationCol;

    @FXML
    private Button receiptBtn;

    @FXML
    private Button booking_selectPlaceBtn;


     @FXML
    private Button NavBookingsBtn;

    @FXML
    private Button NavHomeBtn;

    @FXML
    private Button NavHostBtn;

    @FXML
    private Button NavReviewsBtn;

    @FXML
    private AnchorPane Reviews_form;

    @FXML
    private AnchorPane Home_form;

    @FXML
    private AnchorPane Chat_form;

    @FXML
    private Button NavChatBtn;

    @FXML
    private Label Nav_Username;

    @FXML
    private Label welcomeLabel;

    // Review UI Components
    @FXML
    private Button latestReviewsBtn;
    @FXML
    private Button recentReviewsBtn;
    @FXML
    private Button allReviewsBtn;
    @FXML
    private ScrollPane reviewsScrollPane;
    @FXML
    private VBox reviewsContainer;
    @FXML
    private Label totalReviewsLabel;
    @FXML
    private Label averageRatingLabel;

    // Home Form UI Components
    @FXML
    private Label welcomeMessageLabel;
    @FXML
    private ScrollPane homeBookingsScrollPane;
    @FXML
    private VBox homeBookingsContainer;
    @FXML
    private Label totalBookingsLabel;
    @FXML
    private Label upcomingBookingsLabel;
    @FXML
    private Label totalSpentLabel;

    // Chat UI Components
    @FXML
    private Label chatStatusLabel;
    @FXML
    private ScrollPane chatScrollPane;
    @FXML
    private VBox chatMessagesContainer;
    @FXML
    private TextField messageInputField;
    @FXML
    private Button sendMessageBtn;
    @FXML
    private Button clearChatBtn;
    @FXML
    private Button refreshChatBtn;
    @FXML
    private Label messageCountLabel;

    private ObservableList<ListingData> listingData = FXCollections.observableArrayList();
    private ObservableList<BookingData> bookingData = FXCollections.observableArrayList();
    private ObservableList<ReviewData> reviewData = FXCollections.observableArrayList();
    private ObservableList<MessageData> chatMessages = FXCollections.observableArrayList();
    private BookingData lastBooking = null; // Track the last booking made
    private String currentReviewTab = "latest"; // Track current review tab
    private String currentUser = "User"; // Current user for chat

    private final String FILE_PATH = "txt Files/listings.txt";
    private final String BOOKINGS_FILE = "txt Files/bookings.txt";
    private final String REVIEWS_FILE = "txt Files/reviews.txt";
    private final String CHAT_FILE = "txt Files/chat.txt";
    private final String IMAGE_DIR = "images";

    @FXML
    public void initialize() {
        try {
            if (Bookings_spinner != null) {
                Bookings_spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
            }

        // Ensure TableColumns are properly initialized
        if (hostIdCol != null) hostIdCol.setCellValueFactory(new PropertyValueFactory<>("hostID"));
        if (propertyTypeCol != null) propertyTypeCol.setCellValueFactory(new PropertyValueFactory<>("propertyType"));
        if (priceCol != null) priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        if (guestsCol != null) guestsCol.setCellValueFactory(new PropertyValueFactory<>("guests"));
        if (availabilityCol != null) availabilityCol.setCellValueFactory(new PropertyValueFactory<>("availability"));

        tableView.setItems(listingData);

        Bookings_tableView.setItems(listingData);
        
        // Setup table columns for Bookings_tableView
        if (Bookings_propertyTypeCol != null) Bookings_propertyTypeCol.setCellValueFactory(new PropertyValueFactory<>("propertyType"));
        if (Bookings_priceCol != null) Bookings_priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        if (Bookings_locationCol != null) Bookings_locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        
        loadListings();

        // Lambda expression for table selection event handling
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                hostIdField.setText(newSelection.getHostID() != null ? newSelection.getHostID().toString() : "");
                propertyTypeField.setText(newSelection.getPropertyType());
                priceField.setText(newSelection.getPrice());
                guestsField.setText(newSelection.getGuests());
                availabilityField.setText(newSelection.getAvailability());
                if (newSelection.getImagePath() != null && !newSelection.getImagePath().isEmpty()) {
                    imageView.setImage(new Image("file:" + newSelection.getImagePath()));
                } else {
                    imageView.setImage(null);
                }
            }
        });

        // Lambda expression for search field text change event
        searchField.textProperty().addListener((observable, oldValue, newValue) -> filterTable(newValue));

        loadBookings();
        
        // Initialize form visibility - ensure Booking_form is visible by default
        if (Booking_form != null) {
            Booking_form.setVisible(true);
        }
        if (host_form != null) {
            host_form.setVisible(false);
        }
        if (Reviews_form != null) {
            Reviews_form.setVisible(false);
        }
        if (Home_form != null) {
            Home_form.setVisible(false);
        }
        if (Chat_form != null) {
            Chat_form.setVisible(false);
        }
        
        // Initialize reviews
        loadReviews();
        updateReviewStatistics();
        
        // Initialize home page
        updateHomePage();
        
        // Initialize chat
        loadChatMessages();
        updateChatDisplay();
        
        // Initialize username display
        updateUsernameDisplay();

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error initializing userDashController: " + e.getMessage());
        }
    }

    private void loadListings() {
        listingData.clear();
        File file = new File(FILE_PATH);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            if (!parentDir.mkdirs()) {
                System.err.println("Failed to create directory: " + parentDir.getAbsolutePath());
                return;
            }
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }

        boolean hasData = false;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 8) {
                    Integer listingID = parts[0].trim().isEmpty() ? null : Integer.parseInt(parts[0].trim());
                    Integer hostID = parts[1].trim().isEmpty() ? null : Integer.parseInt(parts[1].trim());
                    String propertyType = parts[2].trim();
                    String price = parts[3].trim();
                    String location = parts[4].trim();
                    String guests = parts[5].trim();
                    String availability = parts[6].trim();
                    String imagePath = parts[7].trim();
                    listingData.add(new ListingData(listingID, hostID, propertyType, price, location, guests, availability, imagePath));
                    hasData = true;
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }

        if (!hasData) {
            // Add sample listings with images
            listingData.add(new ListingData(1, 1, "Apartment", "100", "New York", "4", "Yes", "images/image_1760188834677_bb50703d-faec-4570-ae62-ce2e39cb8e9b.jpg"));
            listingData.add(new ListingData(2, 2, "House", "150", "Los Angeles", "6", "Yes", "images/image_1760282767721_output (2).jpg"));
            listingData.add(new ListingData(3, 1, "Condo", "120", "Miami", "2", "Yes", "images/image_1760282789322_output (2).jpg"));
            listingData.add(new ListingData(4, 3, "Villa", "200", "San Francisco", "8", "Yes", ""));
            listingData.add(new ListingData(5, 2, "Studio", "80", "Chicago", "2", "Yes", ""));
            saveListings();
        }
    }

    private void saveListings() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (ListingData listing : listingData) {
                bw.write((listing.getListingID() != null ? listing.getListingID().toString() : "") + "," +
                         (listing.getHostID() != null ? listing.getHostID().toString() : "") + "," +
                         listing.getPropertyType() + "," +
                         listing.getPrice() + "," +
                         listing.getLocation() + "," +
                         listing.getGuests() + "," +
                         listing.getAvailability() + "," +
                         (listing.getImagePath() != null ? listing.getImagePath() : ""));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleInsert() {
        String hostIdStr = hostIdField.getText().trim();
        String propertyType = propertyTypeField.getText().trim();
        String price = priceField.getText().trim().isEmpty() ? "0.0" : priceField.getText().trim();
        String guests = guestsField.getText().trim().isEmpty() ? "1" : guestsField.getText().trim();
        String availability = availabilityField.getText().trim().isEmpty() ? "Yes" : availabilityField.getText().trim();

        Integer hostID = hostIdStr.isEmpty() ? null : Integer.parseInt(hostIdStr);

        if (propertyType.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Property Type is required.");
            alert.showAndWait();
            return;
        }

        int newListingID = getNextListingID();
        ListingData newListing = new ListingData(newListingID, hostID, propertyType, price, "", guests, availability, "");
        listingData.add(newListing);
        saveListings();
        clearFields();
        tableView.refresh();
    }

    private int getNextListingID() {
        return listingData.stream()
            .filter(listing -> listing.getListingID() != null)
            .mapToInt(ListingData::getListingID)
            .max()
            .orElse(0) + 1;
    }

    @FXML
    private void handleUpdate() {
        ListingData selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            String hostIdStr = hostIdField.getText().trim();
            Integer hostID = hostIdStr.isEmpty() ? null : Integer.parseInt(hostIdStr);
            selected.setHostID(hostID);
            selected.setPropertyType(propertyTypeField.getText().trim());
            selected.setPrice(priceField.getText().trim().isEmpty() ? selected.getPrice() : priceField.getText().trim());
            selected.setGuests(guestsField.getText().trim().isEmpty() ? selected.getGuests() : guestsField.getText().trim());
            selected.setAvailability(availabilityField.getText().trim().isEmpty() ? selected.getAvailability() : availabilityField.getText().trim());
            saveListings();
            clearFields();
            tableView.refresh();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("No listing selected.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleDelete() {
        ListingData selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            listingData.remove(selected);
            saveListings();
            clearFields();
            tableView.refresh();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("No listing selected.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleClear() {
        clearFields();
    }

    private void clearFields() {
        hostIdField.clear();
        propertyTypeField.clear();
        priceField.clear();
        guestsField.clear();
        availabilityField.clear();
        imageView.setImage(null);
    }

    @FXML
    private void handleImport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Image of Your Place");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));

        File selectedFile = fileChooser.showOpenDialog(importButton.getScene().getWindow());
        if (selectedFile != null) {
            File dir = new File(IMAGE_DIR);
            if (!dir.exists()) dir.mkdirs();

            String fileName = "image_" + System.currentTimeMillis() + "_" + selectedFile.getName();
            File destFile = new File(dir, fileName);
            try {
                copyFile(selectedFile, destFile);
                System.out.println("Image saved to: " + destFile.getAbsolutePath());

                ListingData selected = tableView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    selected.setImagePath(destFile.getPath());
                    saveListings();
                    imageView.setImage(new Image("file:" + destFile.getPath()));
                } else {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Warning");
                    alert.setHeaderText(null);
                    alert.setContentText("Please select a listing to associate the image with.");
                    alert.showAndWait();
                }
            } catch (IOException e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Failed to save image.");
                alert.showAndWait();
            }
        }
    }

    private void copyFile(File source, File dest) throws IOException {
        try (InputStream is = new FileInputStream(source); OutputStream os = new FileOutputStream(dest)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) os.write(buffer, 0, length);
        }
    }

    private void filterTable(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            tableView.setItems(listingData);
        } else {
            String lowerSearchText = searchText.toLowerCase();
            ObservableList<ListingData> filtered = listingData.stream()
                .filter(listing -> {
                    String hostIdStr = listing.getHostID() != null ? listing.getHostID().toString() : "";
                    return hostIdStr.toLowerCase().contains(lowerSearchText) ||
                           listing.getPropertyType().toLowerCase().contains(lowerSearchText) ||
                           listing.getPrice().toLowerCase().contains(lowerSearchText) ||
                           listing.getGuests().toLowerCase().contains(lowerSearchText) ||
                           listing.getAvailability().toLowerCase().contains(lowerSearchText);
                })
                .collect(java.util.stream.Collectors.toCollection(FXCollections::observableArrayList));
            tableView.setItems(filtered);
        }
        tableView.refresh();
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) dashboard_close.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void handleMinimize() {
        Stage stage = (Stage) dashboard_minimize.getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    private void handleSelectPlace() {
        try {
            if (Bookings_tableView == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Booking table is not available.");
                alert.showAndWait();
                return;
            }
            
            ListingData selected = Bookings_tableView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please select a place from the table.");
                alert.showAndWait();
                return;
            }

        booking_propertyTypeLabel.setText(selected.getPropertyType());
        booking_locationLabel.setText(selected.getLocation());
        booking_listingLabel.setText("Listing ID: " + selected.getListingID());
        String imagePath = selected.getImagePath();
        if (imagePath != null && !imagePath.isEmpty()) {
            Bookings_imageview.setImage(new Image("file:" + imagePath));
        } else {
            Bookings_imageview.setImage(null);
        }
        booking_TotalLabel.setText("");
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error selecting place: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleBook() {
        try {
            if (Bookings_tableView == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Booking table is not available.");
                alert.showAndWait();
                return;
            }
            
            ListingData selected = Bookings_tableView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please select a place to book.");
                alert.showAndWait();
                return;
            }

            String checkInStr = Bookings_CheckInDateTextField.getText().trim();
            String checkOutStr = Bookings_CheckOutDateTextField.getText().trim();
            if (checkInStr.isEmpty() || checkOutStr.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please enter check-in and check-out dates.");
                alert.showAndWait();
                return;
            }

            LocalDate checkInDate = LocalDate.parse(checkInStr, DateTimeFormatter.ISO_LOCAL_DATE);
            LocalDate checkOutDate = LocalDate.parse(checkOutStr, DateTimeFormatter.ISO_LOCAL_DATE);
            if (checkInDate.isAfter(checkOutDate) || checkInDate.isBefore(LocalDate.now())) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Check-in date must be before check-out date and not in the past.");
                alert.showAndWait();
                return;
            }

            int guests = Bookings_spinner.getValue();
            double pricePerNight;
            try {
                pricePerNight = Double.parseDouble(selected.getPrice());
            } catch (NumberFormatException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Invalid price format for the selected listing.");
                alert.showAndWait();
                return;
            }
            long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
            if (nights <= 0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Check-out date must be after check-in date.");
                alert.showAndWait();
                return;
            }
            double total = pricePerNight * nights * guests;

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Booking");
            alert.setHeaderText(null);
            alert.setContentText(String.format("Booking for %s\nTotal Cost: $%.2f\nConfirm?", selected.getPropertyType(), total));
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                try {
                    selected.setAvailability("No");
                    saveListings();
                    BookingData newBooking = new BookingData(selected.getListingID(), checkInStr, checkOutStr, guests, total);
                    bookingData.add(newBooking);
                    lastBooking = newBooking; // Store the last booking for receipt
                    saveBookings();
                    booking_TotalLabel.setText(String.format("$%.2f", total));
                    
                    // Update home page if it's currently visible
                    if (Home_form != null && Home_form.isVisible()) {
                        updateHomePage();
                    }

                    Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                    successAlert.setContentText("Booking successful!");
                    successAlert.showAndWait();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                    errorAlert.setContentText("An error occurred after confirming booking: " + ex.getMessage());
                    errorAlert.showAndWait();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("An error occurred while processing the booking: " + e.getMessage());
            alert.showAndWait();
        }
    }

    private void saveBookings() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            for (BookingData booking : bookingData) {
                bw.write(booking.getListingId() + "," +
                         booking.getCheckInDate() + "," +
                         booking.getCheckOutDate() + "," +
                         booking.getGuests() + "," +
                         booking.getTotal());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadBookings() {
        bookingData.clear();
        File file = new File(BOOKINGS_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            if (!parentDir.mkdirs()) {
                System.err.println("Failed to create directory: " + parentDir.getAbsolutePath());
                return;
            }
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    Integer listingId = Integer.parseInt(parts[0].trim());
                    String checkInDate = parts[1].trim();
                    String checkOutDate = parts[2].trim();
                    Integer guests = Integer.parseInt(parts[3].trim());
                    Double total = Double.parseDouble(parts[4].trim());
                    bookingData.add(new BookingData(listingId, checkInDate, checkOutDate, guests, total));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void handleReceipt() {
        try {
            if (lastBooking == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("No booking found. Please make a booking first.");
                alert.showAndWait();
                return;
            }
            
            BookingData selected = lastBooking;

            // Get current date and time
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a");
            String receiptDateTime = now.format(formatter);

            // Find the listing details for better receipt information
            String propertyType = "Unknown";
            String location = "Unknown";
            for (ListingData listing : listingData) {
                if (listing.getListingID().equals(selected.getListingId())) {
                    propertyType = listing.getPropertyType();
                    location = listing.getLocation();
                    break;
                }
            }

            // Calculate number of nights
            LocalDate checkIn = LocalDate.parse(selected.getCheckInDate());
            LocalDate checkOut = LocalDate.parse(selected.getCheckOutDate());
            long nights = ChronoUnit.DAYS.between(checkIn, checkOut);

            String receiptContent = String.format(
                "═══════════════════════════════════════\n" +
                "            BOOKING RECEIPT\n" +
                "═══════════════════════════════════════\n\n" +
                "Receipt Date: %s\n" +
                "Booking ID: %d\n\n" +
                "PROPERTY DETAILS:\n" +
                "Property Type: %s\n" +
                "Location: %s\n\n" +
                "BOOKING DETAILS:\n" +
                "Check-In: %s\n" +
                "Check-Out: %s\n" +
                "Number of Nights: %d\n" +
                "Number of Guests: %d\n\n" +
                "PAYMENT:\n" +
                "Total Amount: $%.2f\n\n" +
                "Thank you for choosing our service!\n" +
                "═══════════════════════════════════════",
                receiptDateTime, selected.getListingId(), propertyType, location,
                selected.getCheckInDate(), selected.getCheckOutDate(), nights,
                selected.getGuests(), selected.getTotal()
            );

            Alert receiptAlert = new Alert(Alert.AlertType.INFORMATION);
            receiptAlert.setTitle("Booking Receipt");
            receiptAlert.setHeaderText("Your Booking Confirmation");
            receiptAlert.getDialogPane().setPrefSize(400, 300);
            receiptAlert.getDialogPane().setContent(new Label(receiptContent));
            receiptAlert.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error generating receipt: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleBookingClear() {
        Bookings_CheckInDateTextField.clear();
        Bookings_CheckOutDateTextField.clear();
        Bookings_spinner.getValueFactory().setValue(1); // Reset spinner to default value
        booking_TotalLabel.setText("");
        Bookings_imageview.setImage(null);
        Bookings_tableView.getSelectionModel().clearSelection();
        booking_listingLabel.setText("");
        booking_locationLabel.setText("");
        booking_propertyTypeLabel.setText("");
    }

   

    @FXML
    private void switchForm(ActionEvent event) {
        try {
            if (event.getSource() == NavHostBtn) {
                // Show Host form (property management)
                host_form.setVisible(true);
                Booking_form.setVisible(false);
                Reviews_form.setVisible(false);
                Home_form.setVisible(false);
                Chat_form.setVisible(false);
                System.out.println("Switched to Host form");
            } else if (event.getSource() == NavBookingsBtn) {
                // Show Bookings form
                host_form.setVisible(false);
                Booking_form.setVisible(true);
                Reviews_form.setVisible(false);
                Home_form.setVisible(false);
                Chat_form.setVisible(false);
                System.out.println("Switched to Bookings form");
            } else if (event.getSource() == NavHomeBtn) {
                // Show Home form with user's bookings
                host_form.setVisible(false);
                Booking_form.setVisible(false);
                Reviews_form.setVisible(false);
                Home_form.setVisible(true);
                Chat_form.setVisible(false);
                updateHomePage();
                System.out.println("Switched to Home form");
            } else if (event.getSource() == NavReviewsBtn) {
                // Show Reviews form
                host_form.setVisible(false);
                Booking_form.setVisible(false);
                Reviews_form.setVisible(true);
                Home_form.setVisible(false);
                Chat_form.setVisible(false);
                displayReviews(currentReviewTab);
                System.out.println("Switched to Reviews form");
            } else if (event.getSource() == NavChatBtn) {
                // Show Chat form
                host_form.setVisible(false);
                Booking_form.setVisible(false);
                Reviews_form.setVisible(false);
                Home_form.setVisible(false);
                Chat_form.setVisible(true);
                refreshChatMessages();
                System.out.println("Switched to Chat form");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error switching forms: " + e.getMessage());
            alert.showAndWait();
        }
    }

    // Review Management Methods
    @FXML
    private void switchReviewTab(ActionEvent event) {
        try {
            if (event.getSource() == latestReviewsBtn) {
                currentReviewTab = "latest";
                displayReviews("latest");
            } else if (event.getSource() == recentReviewsBtn) {
                currentReviewTab = "recent";
                displayReviews("recent");
            } else if (event.getSource() == allReviewsBtn) {
                currentReviewTab = "all";
                displayReviews("all");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error switching review tab: " + e.getMessage());
            alert.showAndWait();
        }
    }

    private void loadReviews() {
        reviewData.clear();
        File file = new File(REVIEWS_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            if (!parentDir.mkdirs()) {
                System.err.println("Failed to create directory: " + parentDir.getAbsolutePath());
                return;
            }
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
                createSampleReviews();
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 8) {
                    Integer reviewId = Integer.parseInt(parts[0].trim());
                    Integer listingId = Integer.parseInt(parts[1].trim());
                    String guestName = parts[2].trim();
                    Integer rating = Integer.parseInt(parts[3].trim());
                    String reviewText = parts[4].trim();
                    LocalDate reviewDate = LocalDate.parse(parts[5].trim());
                    String propertyType = parts[6].trim();
                    String location = parts[7].trim();
                    reviewData.add(new ReviewData(reviewId, listingId, guestName, rating, reviewText, reviewDate, propertyType, location));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void createSampleReviews() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysAgo = today.minusDays(30);
        LocalDate sixtyDaysAgo = today.minusDays(60);
        
        reviewData.add(new ReviewData(1, 1, "John Smith", 5, "Amazing apartment with great views! The location was perfect and the host was very responsive.", today.minusDays(2), "Apartment", "New York"));
        reviewData.add(new ReviewData(2, 2, "Sarah Johnson", 4, "Beautiful house with a lovely garden. Very clean and comfortable. Would definitely stay again!", today.minusDays(5), "House", "Los Angeles"));
        reviewData.add(new ReviewData(3, 3, "Mike Wilson", 5, "Perfect condo for a weekend getaway. The amenities were excellent and the location was ideal.", today.minusDays(8), "Condo", "Miami"));
        reviewData.add(new ReviewData(4, 4, "Emily Davis", 4, "Stunning villa with incredible architecture. The pool was amazing and the views were breathtaking.", today.minusDays(12), "Villa", "San Francisco"));
        reviewData.add(new ReviewData(5, 5, "David Brown", 3, "Nice studio apartment, good for short stays. The location was convenient but could be quieter.", today.minusDays(15), "Studio", "Chicago"));
        reviewData.add(new ReviewData(6, 1, "Lisa Anderson", 5, "Second time staying here and it's still perfect! The apartment has everything you need.", thirtyDaysAgo.minusDays(3), "Apartment", "New York"));
        reviewData.add(new ReviewData(7, 2, "Tom Miller", 4, "Great house for families. The kids loved the backyard and the kitchen was well-equipped.", thirtyDaysAgo.minusDays(7), "House", "Los Angeles"));
        reviewData.add(new ReviewData(8, 3, "Anna Taylor", 5, "Excellent condo with modern amenities. The host provided great recommendations for local restaurants.", thirtyDaysAgo.minusDays(10), "Condo", "Miami"));
        reviewData.add(new ReviewData(9, 4, "Chris Lee", 4, "Beautiful villa with amazing views. The architecture is stunning and the location is perfect.", thirtyDaysAgo.minusDays(15), "Villa", "San Francisco"));
        reviewData.add(new ReviewData(10, 5, "Maria Garcia", 3, "Decent studio for the price. Clean and functional, though a bit small for longer stays.", thirtyDaysAgo.minusDays(20), "Studio", "Chicago"));
        reviewData.add(new ReviewData(11, 1, "Robert Kim", 5, "Fantastic apartment! The views of the city are incredible and the host was very helpful.", sixtyDaysAgo.minusDays(5), "Apartment", "New York"));
        reviewData.add(new ReviewData(12, 2, "Jennifer White", 4, "Lovely house with a great atmosphere. Perfect for a relaxing vacation.", sixtyDaysAgo.minusDays(10), "House", "Los Angeles"));
        
        saveReviews();
    }

    private void saveReviews() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(REVIEWS_FILE))) {
            for (ReviewData review : reviewData) {
                bw.write(review.getReviewId() + "," +
                         review.getListingId() + "," +
                         review.getGuestName() + "," +
                         review.getRating() + "," +
                         review.getReviewText() + "," +
                         review.getReviewDate() + "," +
                         review.getPropertyType() + "," +
                         review.getLocation());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void displayReviews(String tab) {
        if (reviewsContainer == null) return;
        
        reviewsContainer.getChildren().clear();
        
        ObservableList<ReviewData> filteredReviews = FXCollections.observableArrayList();
        LocalDate thirtyDaysAgo = LocalDate.now().minusDays(30);
        
        switch (tab) {
            case "latest":
                // Show latest 10 reviews
                filteredReviews = reviewData.stream()
                    .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                    .limit(10)
                    .collect(java.util.stream.Collectors.toCollection(FXCollections::observableArrayList));
                break;
            case "recent":
                // Show reviews from last 30 days
                filteredReviews = reviewData.stream()
                    .filter(review -> review.getReviewDate().isAfter(thirtyDaysAgo) || review.getReviewDate().isEqual(thirtyDaysAgo))
                    .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                    .collect(java.util.stream.Collectors.toCollection(FXCollections::observableArrayList));
                break;
            case "all":
                // Show all reviews
                filteredReviews = reviewData.stream()
                    .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                    .collect(java.util.stream.Collectors.toCollection(FXCollections::observableArrayList));
                break;
        }
        
        for (ReviewData review : filteredReviews) {
            AnchorPane reviewCard = createReviewCard(review);
            reviewsContainer.getChildren().add(reviewCard);
        }
    }

    private AnchorPane createReviewCard(ReviewData review) {
        AnchorPane card = new AnchorPane();
        card.setPrefHeight(120.0);
        card.setPrefWidth(880.0);
        card.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 8; -fx-border-color: #dee2e6; -fx-border-radius: 8; -fx-padding: 10;");
        
        // Guest name and rating
        Label guestLabel = new Label(review.getGuestName());
        guestLabel.setLayoutX(10.0);
        guestLabel.setLayoutY(10.0);
        guestLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        Label ratingLabel = new Label(review.getRatingStars() + " (" + review.getRating() + "/5)");
        ratingLabel.setLayoutX(10.0);
        ratingLabel.setLayoutY(35.0);
        ratingLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #ffc107;");
        
        // Property info
        Label propertyLabel = new Label(review.getPropertyType() + " in " + review.getLocation());
        propertyLabel.setLayoutX(10.0);
        propertyLabel.setLayoutY(55.0);
        propertyLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #6c757d;");
        
        // Review text
        Label reviewTextLabel = new Label(review.getReviewText());
        reviewTextLabel.setLayoutX(10.0);
        reviewTextLabel.setLayoutY(75.0);
        reviewTextLabel.setPrefWidth(700.0);
        reviewTextLabel.setWrapText(true);
        reviewTextLabel.setStyle("-fx-font-size: 12px;");
        
        // Date
        Label dateLabel = new Label(review.getFormattedDate());
        dateLabel.setLayoutX(750.0);
        dateLabel.setLayoutY(10.0);
        dateLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #6c757d;");
        
        card.getChildren().addAll(guestLabel, ratingLabel, propertyLabel, reviewTextLabel, dateLabel);
        return card;
    }

    private void updateReviewStatistics() {
        if (totalReviewsLabel != null) {
            totalReviewsLabel.setText("Total Reviews: " + reviewData.size());
        }
        
        if (averageRatingLabel != null && !reviewData.isEmpty()) {
            double averageRating = reviewData.stream()
                .mapToInt(ReviewData::getRating)
                .average()
                .orElse(0.0);
            averageRatingLabel.setText(String.format("Average Rating: %.1f", averageRating));
        }
    }

    // Home Page Methods
    private void updateHomePage() {
        if (homeBookingsContainer == null) return;
        
        homeBookingsContainer.getChildren().clear();
        
        if (bookingData.isEmpty()) {
            // Show message when no bookings exist
            Label noBookingsLabel = new Label("You haven't made any bookings yet.\nClick 'Bookings' to start exploring properties!");
            noBookingsLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #6c757d; -fx-alignment: center;");
            noBookingsLabel.setPrefWidth(880.0);
            noBookingsLabel.setPrefHeight(100.0);
            homeBookingsContainer.getChildren().add(noBookingsLabel);
        } else {
            // Sort bookings by check-in date (upcoming first)
            ObservableList<BookingData> sortedBookings = bookingData.stream()
                .sorted((b1, b2) -> LocalDate.parse(b1.getCheckInDate()).compareTo(LocalDate.parse(b2.getCheckInDate())))
                .collect(java.util.stream.Collectors.toCollection(FXCollections::observableArrayList));
            
            for (BookingData booking : sortedBookings) {
                AnchorPane bookingCard = createBookingCard(booking);
                homeBookingsContainer.getChildren().add(bookingCard);
            }
        }
        
        updateHomeStatistics();
    }

    private AnchorPane createBookingCard(BookingData booking) {
        AnchorPane card = new AnchorPane();
        card.setPrefHeight(150.0);
        card.setPrefWidth(880.0);
        
        // Find the listing details for this booking
        ListingData listing = findListingById(booking.getListingId());
        if (listing == null) {
            // Fallback if listing not found
            listing = new ListingData(booking.getListingId(), null, "Unknown Property", "0", "Unknown Location", "1", "No", "");
        }
        
        // Determine card style based on booking status
        LocalDate checkInDate = LocalDate.parse(booking.getCheckInDate());
        LocalDate today = LocalDate.now();
        String cardStyle;
        String statusText;
        String statusColor;
        
        if (checkInDate.isAfter(today)) {
            // Upcoming booking
            cardStyle = "-fx-background-color: #e8f5e8; -fx-background-radius: 8; -fx-border-color: #28a745; -fx-border-radius: 8; -fx-padding: 15;";
            statusText = "Upcoming";
            statusColor = "#28a745";
        } else if (checkInDate.isEqual(today)) {
            // Today's booking
            cardStyle = "-fx-background-color: #fff3cd; -fx-background-radius: 8; -fx-border-color: #ffc107; -fx-border-radius: 8; -fx-padding: 15;";
            statusText = "Check-in Today";
            statusColor = "#ffc107";
        } else {
            // Past booking
            cardStyle = "-fx-background-color: #f8f9fa; -fx-background-radius: 8; -fx-border-color: #6c757d; -fx-border-radius: 8; -fx-padding: 15;";
            statusText = "Completed";
            statusColor = "#6c757d";
        }
        
        card.setStyle(cardStyle);
        
        // Property image
        ImageView propertyImageView = new ImageView();
        propertyImageView.setLayoutX(10.0);
        propertyImageView.setLayoutY(10.0);
        propertyImageView.setFitWidth(120.0);
        propertyImageView.setFitHeight(120.0);
        propertyImageView.setPreserveRatio(true);
        propertyImageView.setStyle("-fx-background-radius: 8; -fx-background-color: #f0f0f0;");
        
        // Try to load the property image
        boolean imageLoaded = false;
        if (listing.getImagePath() != null && !listing.getImagePath().isEmpty()) {
            try {
                File imageFile = new File(listing.getImagePath());
                if (imageFile.exists()) {
                    propertyImageView.setImage(new Image("file:" + listing.getImagePath()));
                    imageLoaded = true;
                }
            } catch (Exception e) {
                System.err.println("Error loading property image: " + e.getMessage());
            }
        }
        
        // If no image loaded, show a placeholder with property type
        if (!imageLoaded) {
            Label placeholderLabel = new Label("📷\n" + listing.getPropertyType());
            placeholderLabel.setLayoutX(10.0);
            placeholderLabel.setLayoutY(10.0);
            placeholderLabel.setPrefWidth(120.0);
            placeholderLabel.setPrefHeight(120.0);
            placeholderLabel.setStyle("-fx-background-color: #e0e0e0; -fx-background-radius: 8; -fx-alignment: center; -fx-font-size: 12px; -fx-text-alignment: center;");
            card.getChildren().add(placeholderLabel);
        }
        
        // Property details
        Label propertyTypeLabel = new Label(listing.getPropertyType());
        propertyTypeLabel.setLayoutX(150.0);
        propertyTypeLabel.setLayoutY(10.0);
        propertyTypeLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label locationLabel = new Label("📍 " + listing.getLocation());
        locationLabel.setLayoutX(150.0);
        locationLabel.setLayoutY(35.0);
        locationLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #6c757d;");
        
        // Booking dates
        Label checkInLabel = new Label("Check-in: " + booking.getCheckInDate());
        checkInLabel.setLayoutX(150.0);
        checkInLabel.setLayoutY(60.0);
        checkInLabel.setStyle("-fx-font-size: 12px;");
        
        Label checkOutLabel = new Label("Check-out: " + booking.getCheckOutDate());
        checkOutLabel.setLayoutX(150.0);
        checkOutLabel.setLayoutY(80.0);
        checkOutLabel.setStyle("-fx-font-size: 12px;");
        
        // Guests and total
        Label guestsLabel = new Label("👥 " + booking.getGuests() + " guest" + (booking.getGuests() > 1 ? "s" : ""));
        guestsLabel.setLayoutX(150.0);
        guestsLabel.setLayoutY(100.0);
        guestsLabel.setStyle("-fx-font-size: 12px;");
        
        Label totalLabel = new Label("$" + String.format("%.2f", booking.getTotal()));
        totalLabel.setLayoutX(150.0);
        totalLabel.setLayoutY(120.0);
        totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #28a745;");
        
        // Status badge
        Label statusLabel = new Label(statusText);
        statusLabel.setLayoutX(750.0);
        statusLabel.setLayoutY(10.0);
        statusLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: " + statusColor + "; -fx-background-color: white; -fx-background-radius: 4; -fx-padding: 4 8 4 8;");
        
        // Days until check-in (for upcoming bookings)
        if (checkInDate.isAfter(today)) {
            long daysUntil = ChronoUnit.DAYS.between(today, checkInDate);
            Label daysLabel = new Label(daysUntil + " day" + (daysUntil != 1 ? "s" : "") + " until check-in");
            daysLabel.setLayoutX(750.0);
            daysLabel.setLayoutY(35.0);
            daysLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #6c757d;");
            card.getChildren().add(daysLabel);
        }
        
        // Add image view only if image was loaded, otherwise placeholder is already added
        if (imageLoaded) {
            card.getChildren().addAll(propertyImageView, propertyTypeLabel, locationLabel, 
                                     checkInLabel, checkOutLabel, guestsLabel, totalLabel, statusLabel);
        } else {
            card.getChildren().addAll(propertyTypeLabel, locationLabel, 
                                     checkInLabel, checkOutLabel, guestsLabel, totalLabel, statusLabel);
        }
        return card;
    }

    private ListingData findListingById(Integer listingId) {
        return listingData.stream()
            .filter(listing -> listing.getListingID() != null && listing.getListingID().equals(listingId))
            .findFirst()
            .orElse(null);
    }

    private void updateHomeStatistics() {
        if (totalBookingsLabel != null) {
            totalBookingsLabel.setText("Total Bookings: " + bookingData.size());
        }
        
        if (upcomingBookingsLabel != null) {
            LocalDate today = LocalDate.now();
            long upcomingCount = bookingData.stream()
                .filter(booking -> LocalDate.parse(booking.getCheckInDate()).isAfter(today))
                .count();
            upcomingBookingsLabel.setText("Upcoming: " + upcomingCount);
        }
        
        if (totalSpentLabel != null) {
            double totalSpent = bookingData.stream()
                .mapToDouble(BookingData::getTotal)
                .sum();
            totalSpentLabel.setText("Total Spent: $" + String.format("%.2f", totalSpent));
        }
    }

    // Chat Management Methods
    @FXML
    private void sendMessage(ActionEvent event) {
        try {
            String messageText = messageInputField.getText().trim();
            if (messageText.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Please enter a message.");
                alert.showAndWait();
                return;
            }

            // Create new message
            LocalDateTime now = LocalDateTime.now();
            String messageId = "msg_" + System.currentTimeMillis();
            MessageData newMessage = new MessageData(currentUser, messageText, now, messageId);
            
            // Add to chat messages
            chatMessages.add(newMessage);
            
            // Save to file
            saveChatMessages();
            
            // Update display
            updateChatDisplay();
            
            // Clear input field
            messageInputField.clear();
            
            // Auto-scroll to bottom
            scrollToBottom();
            
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error sending message: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void clearChat(ActionEvent event) {
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Clear Chat");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to clear all chat messages?");
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                chatMessages.clear();
                saveChatMessages();
                updateChatDisplay();
                
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setContentText("Chat cleared successfully!");
                successAlert.showAndWait();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error clearing chat: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void refreshChat(ActionEvent event) {
        try {
            loadChatMessages();
            updateChatDisplay();
            scrollToBottom();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error refreshing chat: " + e.getMessage());
            alert.showAndWait();
        }
    }

    private void refreshChatMessages() {
        try {
            loadChatMessages();
            updateChatDisplay();
            scrollToBottom();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadChatMessages() {
        chatMessages.clear();
        File file = new File(CHAT_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            if (!parentDir.mkdirs()) {
                System.err.println("Failed to create directory: " + parentDir.getAbsolutePath());
                return;
            }
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
                createWelcomeMessage();
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 4) {
                    String messageId = parts[0].trim();
                    String username = parts[1].trim();
                    String message = parts[2].trim();
                    LocalDateTime timestamp = LocalDateTime.parse(parts[3].trim());
                    chatMessages.add(new MessageData(username, message, timestamp, messageId));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void createWelcomeMessage() {
        LocalDateTime now = LocalDateTime.now();
        String messageId = "welcome_" + System.currentTimeMillis();
        MessageData welcomeMessage = new MessageData("System", "Welcome to the chat! Start a conversation with other users.", now, messageId);
        chatMessages.add(welcomeMessage);
        saveChatMessages();
    }

    private void saveChatMessages() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CHAT_FILE))) {
            for (MessageData message : chatMessages) {
                bw.write(message.getMessageId() + "|" +
                         message.getUsername() + "|" +
                         message.getMessage() + "|" +
                         message.getTimestamp());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateChatDisplay() {
        if (chatMessagesContainer == null) return;
        
        chatMessagesContainer.getChildren().clear();
        
        for (MessageData message : chatMessages) {
            AnchorPane messageCard = createMessageCard(message);
            chatMessagesContainer.getChildren().add(messageCard);
        }
        
        updateMessageCount();
    }

    private AnchorPane createMessageCard(MessageData message) {
        AnchorPane card = new AnchorPane();
        card.setPrefHeight(60.0);
        card.setPrefWidth(880.0);
        
        // Determine if this is the current user's message
        boolean isCurrentUser = message.getUsername().equals(currentUser);
        boolean isSystemMessage = message.getUsername().equals("System");
        
        String cardStyle;
        String textColor;
        double messageX;
        
        if (isSystemMessage) {
            // System messages in center with different styling
            cardStyle = "-fx-background-color: #e3f2fd; -fx-background-radius: 8; -fx-border-color: #2196f3; -fx-border-radius: 8; -fx-padding: 8;";
            textColor = "#1976d2";
            messageX = 20.0;
        } else if (isCurrentUser) {
            // Current user's messages on the right
            cardStyle = "-fx-background-color: #e8f5e8; -fx-background-radius: 8; -fx-border-color: #4caf50; -fx-border-radius: 8; -fx-padding: 8;";
            textColor = "#2e7d32";
            messageX = 200.0;
        } else {
            // Other users' messages on the left
            cardStyle = "-fx-background-color: #f5f5f5; -fx-background-radius: 8; -fx-border-color: #9e9e9e; -fx-border-radius: 8; -fx-padding: 8;";
            textColor = "#424242";
            messageX = 20.0;
        }
        
        card.setStyle(cardStyle);
        
        // Username and timestamp
        Label userLabel = new Label(message.getUsername());
        userLabel.setLayoutX(messageX);
        userLabel.setLayoutY(5.0);
        userLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: " + textColor + ";");
        
        Label timeLabel = new Label(message.getFormattedTimestamp());
        timeLabel.setLayoutX(messageX);
        timeLabel.setLayoutY(25.0);
        timeLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: #666;");
        
        // Message text
        Label messageLabel = new Label(message.getMessage());
        messageLabel.setLayoutX(messageX);
        messageLabel.setLayoutY(40.0);
        messageLabel.setPrefWidth(650.0);
        messageLabel.setWrapText(true);
        messageLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: " + textColor + ";");
        
        card.getChildren().addAll(userLabel, timeLabel, messageLabel);
        return card;
    }

    private void updateMessageCount() {
        if (messageCountLabel != null) {
            messageCountLabel.setText("Messages: " + chatMessages.size());
        }
    }

    private void scrollToBottom() {
        if (chatScrollPane != null) {
            chatScrollPane.setVvalue(1.0);
        }
    }

    // Sign Out Method
    @FXML
    private void signOut(ActionEvent event) {
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Sign Out");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to sign out?");
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                // Close the current dashboard window
                Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                currentStage.close();

                // Load and show the welcome page
                try {
                    Parent welcomeParent = FXMLLoader.load(getClass().getResource("Welcome.fxml"));
                    Scene welcomeScene = new Scene(welcomeParent);
                    
                    Stage welcomeStage = new Stage();
                    welcomeStage.setScene(welcomeScene);
                    welcomeStage.setTitle("Airbnb System - Welcome");
                    welcomeStage.show();
                    
                    System.out.println("Successfully signed out and returned to welcome page");
                } catch (IOException e) {
                    e.printStackTrace();
                    Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                    errorAlert.setTitle("Error");
                    errorAlert.setHeaderText(null);
                    errorAlert.setContentText("Failed to load welcome page: " + e.getMessage());
                    errorAlert.showAndWait();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Error during sign out: " + e.getMessage());
            alert.showAndWait();
        }
    }

    // Username Display Method
    private void updateUsernameDisplay() {
        try {
            // Get the username from getData class (set during login)
            String username = getData.username;
            if (username != null && !username.isEmpty()) {
                // Update username display
                if (Nav_Username != null) {
                    Nav_Username.setText(username);
                }
                
                // Update welcome message with personalized greeting
                if (welcomeLabel != null) {
                    welcomeLabel.setText("Welcome " + username + "!");
                }
                
                // Also update the current user for chat
                currentUser = username;
                
                System.out.println("Welcome message updated: Welcome " + username + "!");
            } else {
                // Fallback to default values
                if (Nav_Username != null) {
                    Nav_Username.setText("User");
                }
                if (welcomeLabel != null) {
                    welcomeLabel.setText("Welcome Back!");
                }
                currentUser = "User";
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error updating username display: " + e.getMessage());
        }
    }
}