package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import models.Campsite;
import services.CampsiteMainSystem;
import models.CampingArea;
import models.Plot;
import models.PlotType;
import datastructure.LinkedList;
import javafx.scene.control.DatePicker;
import models.Guest;
import models.Booking;
import models.BookingPreferences;
import javafx.scene.control.TextArea;
import models.SmartFindResults;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

public class MainController{

    private CampsiteMainSystem system;

    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextField contactField;
    @FXML private ComboBox<Integer> starsBox;
    @FXML private TextField facilityField;
    @FXML private Label facilityListLabel;
    private Campsite currentCampsite;
    @FXML private Label statusLabel;
    @FXML private ComboBox<Campsite> campsiteBox;
    @FXML private TextField areaIdField;
    @FXML private TextField areaDescField;
    @FXML private Label areaStatusLabel;
    @FXML private ComboBox<CampingArea> areaBox;
    @FXML private TextField plotIdField;
    @FXML private ComboBox<PlotType> typeBox;
    @FXML private CheckBox powerCheck;
    @FXML private TextField bedroomsField;
    @FXML private TextField bedsField;
    @FXML private TextField sizeField;
    @FXML private TextField costField;
    @FXML private TextField photoField;
    @FXML private CheckBox airconCheck;
    @FXML private Label plotStatusLabel;
    @FXML private TextField guestNameField;
    @FXML private DatePicker guestDobPicker;
    @FXML private TextField guestAddressField;
    @FXML private TextField guestPhoneField;
    @FXML private TextField guestEmailField;
    @FXML private TextField guestNotesField;
    @FXML private Label guestStatusLabel;
    @FXML private ComboBox<Guest> bookGuestBox;
    @FXML private ComboBox<Campsite> bookCampsiteBox;
    @FXML private ComboBox<CampingArea> bookAreaBox;
    @FXML private DatePicker bookStartPicker;
    @FXML private DatePicker bookEndPicker;
    @FXML private ComboBox<PlotType> bookTypeBox;
    @FXML private TextField bookGuestsField;
    @FXML private CheckBox bookPowerCheck;
    @FXML private TextField bookSizeField;
    @FXML private TextField bookBedroomsField;
    @FXML private TextField bookBudgetField;
    @FXML private Label bookStatusLabel;
    @FXML private ComboBox<Booking> cancelBox;
    @FXML private Label cancelStatusLabel;
    @FXML private ComboBox<Campsite> reportCampsiteBox;
    @FXML private TextField reportGuestIdField;
    @FXML private TextArea reportArea;
    @FXML private DatePicker smartStartPicker;
    @FXML private DatePicker smartEndPicker;
    @FXML private TextField smartFlexField;
    @FXML private ComboBox<Integer> smartStarsBox;
    @FXML private ComboBox<PlotType> smartTypeBox;
    @FXML private TextField smartGuestsField;
    @FXML private CheckBox smartPowerCheck;
    @FXML private TextField smartSizeField;
    @FXML private TextField smartBedroomsField;
    @FXML private TextField smartBudgetField;
    @FXML private Label smartResultLabel;
    @FXML private Label resetStatusLabel;

    public void setSystem(CampsiteMainSystem system){
        this.system = system;
    }

    // runs after fxml loads, to fill dropdowns
    @FXML
    private void initialize(){
        starsBox.getItems().add(1);
        starsBox.getItems().add(2);
        starsBox.getItems().add(3);
        starsBox.getItems().add(4);
        starsBox.getItems().add(5);
        starsBox.setValue(3);
        typeBox.getItems().add(PlotType.STATIC_MOBILE_HOME);
        typeBox.getItems().add(PlotType.BUNGALOW);
        typeBox.getItems().add(PlotType.APARTMENT);
        typeBox.getItems().add(PlotType.EMPTY_PITCH);
        typeBox.setValue(PlotType.EMPTY_PITCH);
        typeBox.setOnAction(event -> updateTypeFields());
        updateTypeFields();
        bookTypeBox.getItems().add(PlotType.STATIC_MOBILE_HOME);
        bookTypeBox.getItems().add(PlotType.BUNGALOW);
        bookTypeBox.getItems().add(PlotType.APARTMENT);
        bookTypeBox.getItems().add(PlotType.EMPTY_PITCH);
        bookTypeBox.setValue(PlotType.EMPTY_PITCH);
        smartStarsBox.getItems().add(1);
        smartStarsBox.getItems().add(2);
        smartStarsBox.getItems().add(3);
        smartStarsBox.getItems().add(4);
        smartStarsBox.getItems().add(5);
        smartStarsBox.setValue(1);
        smartTypeBox.getItems().add(PlotType.STATIC_MOBILE_HOME);
        smartTypeBox.getItems().add(PlotType.BUNGALOW);
        smartTypeBox.getItems().add(PlotType.APARTMENT);
        smartTypeBox.getItems().add(PlotType.EMPTY_PITCH);
        smartTypeBox.setValue(PlotType.EMPTY_PITCH);
    }


    //read add campsite form and ask system to add it, facilities are added afterward
    @FXML
    private void onAddCampsite(){
        Campsite campsite = system.addCampsite(nameField.getText(),
                addressField.getText(), starsBox.getValue(), contactField.getText());
        if(campsite == null){
            statusLabel.setText("Could not add, name is null or already used.");
            return;
        }
        currentCampsite = campsite;
        statusLabel.setText("Added campsite: " + campsite.getName() + ". You can now add facilities.");
        facilityListLabel.setText("Facilities: none yet");
        nameField.clear();
        addressField.clear();
        contactField.clear();
    }

    // adds the typed facility to the campsite that was just created
    @FXML
    private void onAddFacility(){
        //if campsite wasnt added yet
        if(currentCampsite == null){
            statusLabel.setText("Add a campsite first, then add its facilities.");
            return;
        }
        String facility = facilityField.getText().trim();
        if(facility.isEmpty()){
            statusLabel.setText("Facility can't be blank.");
            return;
        }
        if(currentCampsite.hasFacility(facility)){
            statusLabel.setText(currentCampsite.getName() + " already has " + facility);
            return;
        }
        currentCampsite.addFacility(facility);
        facilityField.clear();

        StringBuilder sb = new StringBuilder("Facilities: ");
        LinkedList.Node<String> node = currentCampsite.getFacilities().getHead();
        while(node != null){
            sb.append(node.getData());
            if(node.getNext() != null){
                sb.append(", ");
            }
            node = node.getNext();
        }
        facilityListLabel.setText(sb.toString());
    }

    private void updateTypeFields(){
        boolean isStatic = typeBox.getValue() != null && typeBox.getValue().isStatic();
        bedroomsField.setDisable(!isStatic);
        bedsField.setDisable(!isStatic);
        powerCheck.setDisable(isStatic);
        if (isStatic) {
            powerCheck.setSelected(true);
        }
    }

    // refreshes by walking the linkedlist, keeping the current choice
    private void refreshCampsites(){
        Campsite previous = campsiteBox.getValue();
        campsiteBox.getItems().clear();
        LinkedList.Node<Campsite> node = system.getCampsites().getHead();
        while (node != null) {
            campsiteBox.getItems().add(node.getData());
            node = node.getNext();
        }
        if (previous != null && campsiteBox.getItems().contains(previous)) {
            campsiteBox.setValue(previous);
        }
        refreshAreas();
    }

    private void refreshAreas(){
        areaBox.getItems().clear();
        Campsite campsite = campsiteBox.getValue();
        if (campsite == null) {
            return;
        }
        LinkedList.Node<CampingArea> node = campsite.getAreas().getHead();
        while (node != null) {
            areaBox.getItems().add(node.getData());
            node = node.getNext();
        }
    }

    @FXML
    private void onAreaPlotTabSelected(){
        refreshCampsites();
    }

    @FXML
    private void onCampsiteSelected(){
        refreshAreas();
    }

    @FXML
    private void onAddArea(){
        Campsite campsite = campsiteBox.getValue();
        if (campsite == null) {
            areaStatusLabel.setText("Choose a campsite first ");
            return;
        }
        boolean added = system.addArea(campsite, areaIdField.getText(), areaDescField.getText());
        if (!added) {
            areaStatusLabel.setText("Could not add: identifier is blank or already used in this campsite");
            return;
        }
        areaStatusLabel.setText("Added area: " + areaIdField.getText().trim());
        areaIdField.clear();
        areaDescField.clear();
        refreshAreas();
    }

    //will validate number fields, add the plot to the selected area
    @FXML
    private void onAddPlot(){
        CampingArea area = areaBox.getValue();
        PlotType type = typeBox.getValue();
        if (area == null) {
            plotStatusLabel.setText("Choose a campsite and an area first");
            return;
        }
        String id = plotIdField.getText().trim();
        if (id.isEmpty()) {
            plotStatusLabel.setText("Plot identifier can't be blank");
            return;
        }

        double size;
        double cost;
        int bedrooms = 0;
        int beds = 0;
        try {
            size = Double.parseDouble(sizeField.getText().trim());
            cost = Double.parseDouble(costField.getText().trim());
            if (type.isStatic()){
                bedrooms = Integer.parseInt(bedroomsField.getText().trim());
                beds = Integer.parseInt(bedsField.getText().trim());
            }
        } catch (NumberFormatException e){
            plotStatusLabel.setText("Size, cost, bedrooms and beds have to be be valid numbers");
            return;
        }

        Plot plot = new Plot(id, type, powerCheck.isSelected(), size, bedrooms, beds,
                cost, photoField.getText().trim());
        if (airconCheck.isSelected()){
            plot.addFacility("Air conditioning");
        }

        if (!system.addPlot(area, plot)){
            plotStatusLabel.setText("Could not add: identifier already used in this area, or size and cost invalid.");
            return;
        }
        plotStatusLabel.setText("Added plot " + id + " to " + area.getAreaidentifier());
        plotIdField.clear();
        bedroomsField.clear();
        bedsField.clear();
        sizeField.clear();
        costField.clear();
        photoField.clear();
        airconCheck.setSelected(false);
    }

    // system will give guest the next free id
    @FXML
    private void onAddGuest(){
        Guest guest = system.addGuest(guestNameField.getText(), guestDobPicker.getValue(),
                guestAddressField.getText(), guestPhoneField.getText(),
                guestEmailField.getText(), guestNotesField.getText());
        if (guest == null) {
            guestStatusLabel.setText("Could not add because name is blank, date of birth is missing or in the future.");
            return;
        }
        guestStatusLabel.setText("Added guest " + guest.getGuestIdentifier() + ": " + guest.getName());
        guestNameField.clear();
        guestDobPicker.setValue(null);
        guestAddressField.clear();
        guestPhoneField.clear();
        guestEmailField.clear();
        guestNotesField.clear();
    }

    private void refreshBookGuests(){
        Guest previous = bookGuestBox.getValue();
        bookGuestBox.getItems().clear();
        LinkedList.Node<Guest> node = system.getGuests().getHead();
        while (node != null) {
            bookGuestBox.getItems().add(node.getData());
            node = node.getNext();
        }
        if (previous != null && bookGuestBox.getItems().contains(previous)) {
            bookGuestBox.setValue(previous);
        }
    }

    private void refreshBookCampsites(){
        Campsite previous = bookCampsiteBox.getValue();
        bookCampsiteBox.getItems().clear();
        LinkedList.Node<Campsite> node = system.getCampsites().getHead();
        while (node != null) {
            bookCampsiteBox.getItems().add(node.getData());
            node = node.getNext();
        }
        if (previous != null && bookCampsiteBox.getItems().contains(previous)) {
            bookCampsiteBox.setValue(previous);
        }
        refreshBookAreas();
    }

    private void refreshBookAreas(){
        bookAreaBox.getItems().clear();
        Campsite campsite = bookCampsiteBox.getValue();
        if (campsite == null) {
            return;
        }
        LinkedList.Node<CampingArea> node = campsite.getAreas().getHead();
        while (node != null) {
            bookAreaBox.getItems().add(node.getData());
            node = node.getNext();
        }
    }

    private void refreshCancelList(){
        cancelBox.getItems().clear();
        Guest guest = bookGuestBox.getValue();
        if (guest == null) {
            return;
        }
        LinkedList.Node<Booking> node = guest.getBookings().getHead();
        while (node != null) {
            if (node.getData().isPending()) {
                cancelBox.getItems().add(node.getData());
            }
            node = node.getNext();
        }
    }

    @FXML
    private void onBookingTabSelected(){
        refreshBookGuests();
        refreshBookCampsites();
        refreshCancelList();
    }

    @FXML
    private void onBookCampsiteSelected(){
        refreshBookAreas();
    }

    @FXML
    private void onBookGuestSelected(){
        refreshCancelList();
    }

    // builds booking preferences, asks system to find a plot and book it
    @FXML
    private void onMakeBooking(){
        Guest guest = bookGuestBox.getValue();
        CampingArea area = bookAreaBox.getValue();
        PlotType type = bookTypeBox.getValue();
        if (guest == null || area == null){
            bookStatusLabel.setText("Choose a guest, campsite and area first");
            return;
        }
        if (bookStartPicker.getValue() == null || bookEndPicker.getValue() == null){
            bookStatusLabel.setText("Choose check-in and check-out dates.");
            return;
        }

        int numGuests;
        double minSize;
        int minBedrooms = 0;
        double budget;
        try{
            numGuests = Integer.parseInt(bookGuestsField.getText().trim());
            minSize = Double.parseDouble(bookSizeField.getText().trim());
            if (type.isStatic()){
                minBedrooms = Integer.parseInt(bookBedroomsField.getText().trim());
            }
            budget = Double.parseDouble(bookBudgetField.getText().trim());
        } catch (NumberFormatException e){
            bookStatusLabel.setText("Guests, size, bedrooms and budget must be valid numbers.");
            return;
        }

        BookingPreferences prefs = new BookingPreferences(type, numGuests, bookPowerCheck.isSelected(), minSize, minBedrooms, budget);
        Booking booking = system.addBooking(guest, area, bookStartPicker.getValue(),
                bookEndPicker.getValue(), prefs);

        if (booking == null){
            bookStatusLabel.setText("No suitable plot found in this area for those dates and preferences");
            return;
        }
        bookStatusLabel.setText("Booked plot " + booking.getPlot().getPlotIdentifier()
                + " for " + booking.getNights() + " nights, total euro " + booking.getTotalCost());
        refreshCancelList();
    }

    //cancels booking removing it from plot and guest
    @FXML
    private void onCancelBooking(){
        Booking booking = cancelBox.getValue();
        if (booking == null){
            cancelStatusLabel.setText("Choose a booking to cancel ");
            return;
        }
        if (system.cancelBooking(booking)){
            cancelStatusLabel.setText("Booking cancelled");
        } else {
            cancelStatusLabel.setText("This booking could not be cancelled");
        }
        refreshCancelList();
    }
    @FXML
    private void onReportsTabSelected(){
        Campsite previous = reportCampsiteBox.getValue();
        reportCampsiteBox.getItems().clear();
        LinkedList.Node<Campsite> node = system.getCampsites().getHead();
        while (node != null){
            reportCampsiteBox.getItems().add(node.getData());
            node = node.getNext();
        }
        if (previous != null && reportCampsiteBox.getItems().contains(previous)){
            reportCampsiteBox.setValue(previous);
        }
    }

    @FXML
    private void onShowCampsiteReport(){
        Campsite campsite = reportCampsiteBox.getValue();
        if (campsite == null){
            reportArea.setText("Choose a campsite first.");
            return;
        }
        reportArea.setText(system.getPendingBookingsReport(campsite));
    }

    @FXML
    private void onShowSystemReport(){
        reportArea.setText(system.getAllPendingBookingsReport());
    }

    @FXML
    private void onShowGuestRecord(){
        int id;
        try{
            id = Integer.parseInt(reportGuestIdField.getText().trim());
        } catch (NumberFormatException e) {
            reportArea.setText("Guest id must be a whole number.");
            return;
        }
        String record = system.getGuestRecord(id);
        if (record == null){
            reportArea.setText("No guest with id " + id + ".");
            return;
        }
        reportArea.setText(record);
    }

    // reads the requirements given by guest runs smart find and shows the cheapest suitable option
    @FXML
    private void onSmartFind(){
        PlotType type = smartTypeBox.getValue();
        if(smartStartPicker.getValue() == null || smartEndPicker.getValue() == null){
            smartResultLabel.setText("Choose check-in and checkout dates");
            return;
        }

        int numGuests;
        double minSize;
        int minBedrooms = 0;
        double budget;
        int flex;
        try{
            numGuests = Integer.parseInt(smartGuestsField.getText().trim());
            minSize = Double.parseDouble(smartSizeField.getText().trim());
            if(type.isStatic()){
                minBedrooms = Integer.parseInt(smartBedroomsField.getText().trim());
            }
            budget = Double.parseDouble(smartBudgetField.getText().trim());
            flex = Integer.parseInt(smartFlexField.getText().trim());
        }catch(NumberFormatException e){
            smartResultLabel.setText("Guests, size bedrooms, budget and flexibility must be valid numbers");
            return;
        }

        BookingPreferences prefs = new BookingPreferences(type, numGuests, smartPowerCheck.isSelected(),
                minSize, minBedrooms, budget);
        SmartFindResults result = system.smartFind(prefs, smartStarsBox.getValue(),
                smartStartPicker.getValue(), smartEndPicker.getValue(),
                null, null, flex);

        if(result == null){
            smartResultLabel.setText("Nothing suitable was found");
            return;
        }
        smartResultLabel.setText("Found: " + result.getCampsite().getName()
                + ", " + result.getArea().getAreaidentifier()
                + ", plot " + result.getPlot().getPlotIdentifier()
                + ", " + result.getStart() + " to " + result.getEnd()
                + ", total EURO " + result.getTotalCost());
    }

    // asks for confirmation, then clears all system data
    @FXML
    private void onReset(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Reset system");
        alert.setHeaderText("Delete all data?");
        alert.setContentText("Every campsite, area, plot, guest and booking WILL be removed");
        Optional<ButtonType> choice = alert.showAndWait();
        if(choice.isPresent() && choice.get() == ButtonType.OK){
            system.reset();
            currentCampsite = null;
            facilityListLabel.setText("");
            resetStatusLabel.setText("All data has been cleared from the system");
        }else{
            resetStatusLabel.setText("Reset cancelled");
        }
    }

    // loads the sample campsites, plots, guests and bookings
    @FXML
    private void onLoadDemo(){
        system.loadData();
        currentCampsite = null;
        facilityListLabel.setText("");
        resetStatusLabel.setText("data loaded");
    }

}