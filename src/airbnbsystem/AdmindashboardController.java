package airbnbsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Optional;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;

import java.net.URL;
import java.util.ResourceBundle;

public class AdmindashboardController implements Initializable {
    @FXML
    private Label username;

    @FXML
    private TextField adminSearchBar;

    @FXML
    private Button deleteUserBtn;

    @FXML
    private Button adminSignOutBtn;

    @FXML
    private TableColumn<UserData, String> email_viewUserTable;

    @FXML
    private TableColumn<UserData, Integer> id_viewUserTable;

    @FXML
    private Button undo_deleteUserBtn;

    @FXML
    private AnchorPane main_form;

    @FXML
    private AnchorPane users_form;

    @FXML
    private TableColumn<UserData, String> username_viewUserTable;

    @FXML
    private TableView<UserData> viewUser_tableView;
    
    @FXML
    private Button ListingBtn;

    @FXML
    private Button UsersBtn;

    @FXML
    private TableColumn<ListingData, String> Listings_col_DateCreated;

    @FXML
    private TableColumn<ListingData, String> Listings_col_HostID;

    @FXML
    private TableColumn<ListingData, String> Listings_col_ListingID;

    @FXML
    private TableColumn<ListingData, String> Listings_col_PropertyType;

    @FXML
    private AnchorPane Listings_form;

    @FXML
    private TextField Listings_search;

    @FXML
    private TableView<ListingData> Listings_tableView;

    @FXML
    private Button TransactionsBtn;

    @FXML
    private Button listings_ClearBtn;

    @FXML
    private TextField listings_DateCreated;

    @FXML
    private TextField listings_HostID;

    @FXML
    private TextField listings_ListingID;

    @FXML
    private TextField listings_PropertyType;

    @FXML
    private Button listings_UpdateBtn;

    @FXML
    private Button Listings_AddBtn;

    @FXML
    private Button Listings_DeleteBtn;

    @FXML
    private TextField listings_status;

    @FXML
    private TableColumn<ListingData, String> Listings_col_Status;

    @FXML
    private AnchorPane navBar;

    @FXML
    private TableColumn<?, ?> transactions_col_Amount;

    @FXML
    private TableColumn<?, ?> transactions_col_CID;

    @FXML
    private TableColumn<?, ?> transactions_col_COD;

    @FXML
    private TableColumn<?, ?> transactions_col_HostID;

    @FXML
    private TableColumn<?, ?> transactions_col_PaymentMethod;

    @FXML
    private TableColumn<?, ?> transactions_col_RefundAmount;

    @FXML
    private TableColumn<?, ?> transactions_col_TransactionsID;

    @FXML
    private TableColumn<?, ?> transactions_col_UserID;

    @FXML
    private ComboBox<?> transactions_comboBox;

    @FXML
    private AnchorPane transactions_form;

    @FXML
    private TableView<TransactionData> transactions_tableView;
    

    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;

    private static final String LISTINGS_FILE = "txt Files/listings.txt";
    private static final String USERS_FILE = "txt Files/users.txt";

    public void addListingAdd() {
        String dateCreated = LocalDate.now().toString();

        try {
            Alert alert;
            if (listings_ListingID.getText().isEmpty()
                    || listings_HostID.getText().isEmpty()
                    || listings_PropertyType.getText().isEmpty()
                    || listings_status.getText().isEmpty()) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all blank fields");
                alert.showAndWait();
                return;
            } else {
                ObservableList<ListingData> list = addListingListData();
                int newId = Integer.parseInt(listings_ListingID.getText());
                boolean exists = list.stream().anyMatch(l -> l.getListingID().equals(newId));

                if (exists) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Listing ID already exists");
                    alert.showAndWait();
                    return;
                }

                File file = new File(LISTINGS_FILE);
                File parentDir = file.getParentFile();
                if (parentDir != null && !parentDir.exists()) {
                    parentDir.mkdirs();
                }

                if (!file.exists()) {
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                        bw.write("listingID,hostID,propertyType,price,location,guests,availability,dateCreated");
                        bw.newLine();
                    }
                }

                try (BufferedWriter bw = new BufferedWriter(new FileWriter(LISTINGS_FILE, true))) {
                    bw.write(listings_ListingID.getText() + "," + listings_HostID.getText() + "," + 
                             listings_PropertyType.getText() + ",,," + listings_status.getText() + "," + dateCreated);
                    bw.newLine();
                }

                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("New Listing Added Successfully");
                alert.showAndWait();

                addListingShowListData();
                addListingReset();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addListingsUpdate() {
        try {
            Alert alert;
            if (listings_ListingID.getText().isEmpty()
                    || listings_HostID.getText().isEmpty()
                    || listings_PropertyType.getText().isEmpty()
                    || listings_status.getText().isEmpty()
                    || listings_DateCreated.getText().isEmpty()) {
                alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all blank fields");
                alert.showAndWait();
                return;
            } else {
                alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to update listing ID " + listings_ListingID.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {
                    ObservableList<ListingData> list = addListingListData();
                    int id = Integer.parseInt(listings_ListingID.getText());
                    boolean found = false;

                    // Use stream to find and update the listing
                    list.stream()
                        .filter(l -> l.getListingID().equals(id))
                        .findFirst()
                        .ifPresent(l -> {
                            int index = list.indexOf(l);
                            list.set(index, new ListingData(id, Integer.parseInt(listings_HostID.getText()), 
                                                           listings_PropertyType.getText(), "", "", "", 
                                                           listings_status.getText(), listings_DateCreated.getText()));
                        });
                    found = list.stream().anyMatch(l -> l.getListingID().equals(id));

                    if (!found) {
                        alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Error Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Listing ID not found");
                        alert.showAndWait();
                        return;
                    }

                    writeListingsToFile(list);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Listing ID " + listings_ListingID.getText() + " has been updated successfully");
                    alert.showAndWait();

                    addListingShowListData();
                    addListingReset();
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addListingDelete() {
        try {
            Alert alert;
            if (listings_ListingID.getText().isEmpty()
                    || listings_HostID.getText().isEmpty()
                    || listings_PropertyType.getText().isEmpty()
                    || listings_status.getText().isEmpty()
                    || listings_DateCreated.getText().isEmpty()) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all blank fields");
                alert.showAndWait();
                return;
            } else {
                alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to delete listing ID " + listings_ListingID.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {
                    ObservableList<ListingData> list = addListingListData();
                    int id = Integer.parseInt(listings_ListingID.getText());
                    boolean removed = list.removeIf(l -> l.getListingID().equals(id));

                    if (!removed) {
                        alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Error Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Listing ID not found");
                        alert.showAndWait();
                        return;
                    }

                    writeListingsToFile(list);

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Listing ID " + listings_ListingID.getText() + " has been deleted successfully");
                    alert.showAndWait();

                    addListingShowListData();
                    addListingReset();
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* TRANSACTIONS PAGE */

    public class TransactionData {
        private int transactionID;
        private int userID;
        private int hostID;
        private double amount;
        private String paymentMethod;
        private java.sql.Date checkInDate;
        private java.sql.Date checkOutDate;
        private double refundAmount;

        public TransactionData(int transactionID, int userID, int hostID, double amount, String paymentMethod,
                              java.sql.Date checkInDate, java.sql.Date checkOutDate, double refundAmount) {
            this.transactionID = transactionID;
            this.userID = userID;
            this.hostID = hostID;
            this.amount = amount;
            this.paymentMethod = paymentMethod;
            this.checkInDate = checkInDate;
            this.checkOutDate = checkOutDate;
            this.refundAmount = refundAmount;
        }

        public int getTransactionID() { return transactionID; }
        public int getUserID() { return userID; }
        public int getHostID() { return hostID; }
        public double getAmount() { return amount; }
        public String getPaymentMethod() { return paymentMethod; }
        public java.sql.Date getCheckInDate() { return checkInDate; }
        public java.sql.Date getCheckOutDate() { return checkOutDate; }
        public double getRefundAmount() { return refundAmount; }
    }

    public ObservableList<TransactionData> getTransactionListData() {
        ObservableList<TransactionData> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM transactions";

        connect = database.connectDb();

        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            TransactionData transactionD;
            while (result.next()) {
                transactionD = new TransactionData(
                    result.getInt("transactionID"),
                    result.getInt("userID"),
                    result.getInt("hostID"),
                    result.getDouble("amount"),
                    result.getString("paymentMethod"),
                    result.getDate("checkInDate"),
                    result.getDate("checkOutDate"),
                    result.getDouble("refundAmount")
                );
                list.add(transactionD);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private ObservableList<TransactionData> transactionDataList;
    public void showTransactionData() {
        transactionDataList = getTransactionListData();

        transactions_col_TransactionsID.setCellValueFactory(new PropertyValueFactory<>("transactionID"));
        transactions_col_UserID.setCellValueFactory(new PropertyValueFactory<>("userID"));
        transactions_col_HostID.setCellValueFactory(new PropertyValueFactory<>("hostID"));
        transactions_col_Amount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        transactions_col_PaymentMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        transactions_col_CID.setCellValueFactory(new PropertyValueFactory<>("checkInDate"));
        transactions_col_COD.setCellValueFactory(new PropertyValueFactory<>("checkOutDate"));
        transactions_col_RefundAmount.setCellValueFactory(new PropertyValueFactory<>("refundAmount"));

        transactions_tableView.setItems(transactionDataList);
    }

    /* USERS PAGE */

    public class UserData {
        private int id;
        private String username;
        private String email;
        private String password;

        public UserData(int id, String username, String email, String password) {
            this.id = id;
            this.username = username;
            this.email = email;
            this.password = password;
        }

        public int getId() { return id; }
        public String getUsername() { return username; }
        public String getEmail() { return email; }
        public String getPassword() { return password; }
    }

    public ObservableList<UserData> getUserListData() {
        ObservableList<UserData> list = FXCollections.observableArrayList();

        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    int id = Integer.parseInt(parts[0]);
                    String username = parts[1];
                    String email = parts[2];
                    String password = (parts.length > 3) ? parts[3] : "";
                    list.add(new UserData(id, username, email, password));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return list;
    }

    private ObservableList<UserData> userDataList;
    public void showUserData() {
        userDataList = getUserListData();

        id_viewUserTable.setCellValueFactory(new PropertyValueFactory<>("id"));
        username_viewUserTable.setCellValueFactory(new PropertyValueFactory<>("username"));
        email_viewUserTable.setCellValueFactory(new PropertyValueFactory<>("email"));

        viewUser_tableView.setItems(userDataList);
        addUserSearch();
    }

    public void addUserSearch() {
        FilteredList<UserData> filter = new FilteredList<>(userDataList, b -> true);
        // Lambda expression for admin search bar text change event
        adminSearchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            filter.setPredicate(userData -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return String.valueOf(userData.getId()).toLowerCase().contains(lowerCaseFilter) ||
                       userData.getUsername().toLowerCase().contains(lowerCaseFilter) ||
                       userData.getEmail().toLowerCase().contains(lowerCaseFilter);
            });
        });
        viewUser_tableView.setItems(filter);
    }

    private UserData lastDeletedUser;

    public void deleteUser() {
        UserData selectedUser = viewUser_tableView.getSelectionModel().getSelectedItem();
        if (selectedUser == null) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please select a user to delete.");
            alert.showAndWait();
            return;
        }

        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Message");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to delete user " + selectedUser.getUsername() + "?");
        Optional<ButtonType> option = alert.showAndWait();

        if (option.get().equals(ButtonType.OK)) {
            try {
                ObservableList<UserData> list = getUserListData();
                boolean removed = list.removeIf(u -> u.getId() == selectedUser.getId());

                if (removed) {
                    lastDeletedUser = selectedUser;
                    writeUsersToFile(list);

                    alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("User " + selectedUser.getUsername() + " has been deleted successfully.");
                    alert.showAndWait();

                    showUserData();
                } else {
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("User not found.");
                    alert.showAndWait();
                }
            } catch (Exception e) {
                e.printStackTrace();
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Failed to delete user.");
                alert.showAndWait();
            }
        }
    }

    public void undoDeleteUser() {
        if (lastDeletedUser == null) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Warning Message");
            alert.setHeaderText(null);
            alert.setContentText("No user to undo delete.");
            alert.showAndWait();
            return;
        }

        Alert alert;
        try {
            ObservableList<UserData> list = getUserListData();
            boolean exists = list.stream().anyMatch(u -> u.getId() == lastDeletedUser.getId());
            if (exists) {
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("User ID already exists.");
                alert.showAndWait();
                return;
            }

            list.add(lastDeletedUser);
            writeUsersToFile(list);

            alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Information Message");
            alert.setHeaderText(null);
            alert.setContentText("User " + lastDeletedUser.getUsername() + " has been restored successfully.");
            alert.showAndWait();

            lastDeletedUser = null;
            showUserData();
        } catch (Exception e) {
            e.printStackTrace();
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Failed to restore user.");
            alert.showAndWait();
        }
    }

    private void writeUsersToFile(ObservableList<UserData> list) {
        File file = new File(USERS_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("id,username,email,password");
            bw.newLine();
            for (UserData ud : list) {
                bw.write(ud.getId() + "," + ud.getUsername() + "," + ud.getEmail() + "," + ud.getPassword());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addListingReset() {
        listings_ListingID.setText("");
        listings_HostID.setText("");
        listings_PropertyType.setText("");
        listings_status.setText("");
        listings_DateCreated.setText("");
    }

    public ObservableList<ListingData> addListingListData() {
        ObservableList<ListingData> list = FXCollections.observableArrayList();

        File file = new File(LISTINGS_FILE);
        if (!file.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 8) {
                    Integer listingID = Integer.parseInt(parts[0]);
                    Integer hostID = Integer.parseInt(parts[1]);
                    String propertyType = parts[2];
                    String price = parts[3];
                    String location = parts[4];
                    String guests = parts[5];
                    String availability = parts[6];
                    String dateCreated = parts[7];
                    list.add(new ListingData(listingID, hostID, propertyType, price, location, guests, availability, dateCreated));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addListingSearch() {
        FilteredList<ListingData> filter = new FilteredList<>(addListingDataList, b -> true);
        // Lambda expression for listings search text change event
        Listings_search.textProperty().addListener((observable, oldValue, newValue) -> {
            filter.setPredicate(listingData -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return String.valueOf(listingData.getListingID()).toLowerCase().contains(lowerCaseFilter) ||
                       String.valueOf(listingData.getHostID()).toLowerCase().contains(lowerCaseFilter) ||
                       listingData.getPropertyType().toLowerCase().contains(lowerCaseFilter) ||
                       listingData.getAvailability().toLowerCase().contains(lowerCaseFilter) ||
                       listingData.getPrice().toLowerCase().contains(lowerCaseFilter) ||
                       listingData.getLocation().toLowerCase().contains(lowerCaseFilter) ||
                       listingData.getGuests().toLowerCase().contains(lowerCaseFilter);
            });
        });
        Listings_tableView.setItems(filter);
    }

    private ObservableList<ListingData> addListingDataList;
    public void addListingShowListData() {
        addListingDataList = addListingListData();

        Listings_col_ListingID.setCellValueFactory(new PropertyValueFactory<>("listingID"));
        Listings_col_HostID.setCellValueFactory(new PropertyValueFactory<>("hostID"));
        Listings_col_PropertyType.setCellValueFactory(new PropertyValueFactory<>("propertyType"));
        Listings_col_Status.setCellValueFactory(new PropertyValueFactory<>("availability"));
        Listings_col_DateCreated.setCellValueFactory(new PropertyValueFactory<>("imagePath"));

        Listings_tableView.setItems(addListingDataList);
        addListingSearch();
    }

    public void addListingSelect() {
        ListingData listingD = Listings_tableView.getSelectionModel().getSelectedItem();
        int num = Listings_tableView.getSelectionModel().getSelectedIndex();

        if ((num - 1) < -1) {
            return;
        }

        listings_ListingID.setText(String.valueOf(listingD.getListingID()));
        listings_HostID.setText(String.valueOf(listingD.getHostID()));
        listings_PropertyType.setText(listingD.getPropertyType());
        listings_status.setText(listingD.getAvailability());
        listings_DateCreated.setText(listingD.getImagePath());
    }

    public void displayUsername() {
        username.setText(getData.username);
    }

    public void switchFrom(ActionEvent event) {
        if (event.getSource() == UsersBtn) {
            users_form.setVisible(true);
            Listings_form.setVisible(false);
            transactions_form.setVisible(false);
            showUserData();
        } else if (event.getSource() == ListingBtn) {
            Listings_form.setVisible(true);
            users_form.setVisible(false);
            transactions_form.setVisible(false);
        } else if (event.getSource() == TransactionsBtn) {
            users_form.setVisible(false);
            Listings_form.setVisible(false);
            transactions_form.setVisible(true);
            showTransactionData();
        }
    }

    private double x = 0;
    private double y = 0;

    public void close() {
        System.exit(0);
    }

    public void minimize() {
        Stage stage = (Stage) main_form.getScene().getWindow();
        stage.setIconified(true);
    }

    private void writeListingsToFile(ObservableList<ListingData> list) {
        File file = new File(LISTINGS_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("listingID,hostID,propertyType,price,location,guests,availability,dateCreated");
            bw.newLine();
            for (ListingData ld : list) {
                bw.write(ld.getListingID() + "," + ld.getHostID() + "," + ld.getPropertyType() + "," +
                         ld.getPrice() + "," + ld.getLocation() + "," + ld.getGuests() + "," +
                         ld.getAvailability() + "," + ld.getImagePath());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Admin Sign Out Method
    @FXML
    private void adminSignOut(ActionEvent event) {
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Sign Out");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to sign out?");
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                // Close the current admin dashboard window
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
                    
                    System.out.println("Admin successfully signed out and returned to welcome page");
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

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        displayUsername();
        showUserData();
        addListingShowListData();
        showTransactionData();
    }
}