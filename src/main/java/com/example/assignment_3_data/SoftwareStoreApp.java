package com.example.assignment_3_data;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import javafx.application.Platform;
import javafx.scene.text.TextAlignment;

import java.util.List;

/**
 * SoftwareStoreApp - Main JavaFX Application for Software Store Management
 */
public class SoftwareStoreApp extends Application {
    private SoftwareBST bst;
    private TableView<Software> tableView;
    private ObservableList<Software> softwareList;
    // UI Components
    private TextField nameField, versionField, quantityField, priceField;
    private TextField searchNameField, searchVersionField, sellQuantityField;
    private TreeView<String> treeView;
    private Canvas treeCanvas;
    private Label statusLabel;
    @Override
    public void start(Stage primaryStage) {
        // Load data from file
        bst = FileManager.loadFromFile();
        softwareList = FXCollections.observableArrayList(bst.getAllSoftware());
        primaryStage.setTitle("Software Store Management System");
        // Main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #f7fafc, #edf2f7);");
        // Top - Title
        mainLayout.setTop(createTitlePane());
        // Center - Table View
        SplitPane centerPane = new SplitPane();
        centerPane.getItems().addAll(createTreePane(), createTablePane());
        centerPane.setDividerPositions(0.25);
        mainLayout.setCenter(centerPane);
        // Right - Control Panel
        mainLayout.setRight(createControlPanel());
        // Bottom - Status Bar
        mainLayout.setBottom(createStatusBar());
        Scene scene = new Scene(mainLayout, 1400, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
        applyTableHeaderColors();}
    /**
     * Creates the title pane at the top
     */
    private VBox createTitlePane() {
        VBox titlePane = new VBox();
        titlePane.setAlignment(Pos.CENTER);
        titlePane.setPadding(new Insets(20, 20, 20, 20));
        titlePane.setStyle(
                "-fx-background-color: linear-gradient(to right, #4158D0, #C850C0, #FFCC70);" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.20), 12, 0, 0, 3);");
        Label titleLabel = new Label("SOFTWARE STORE MANAGEMENT SYSTEM");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 4, 0, 0, 2);");
        Label subtitleLabel = new Label("Binary Search Tree Implementation");
        subtitleLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));
        subtitleLabel.setTextFill(Color.web("#e0e0e0"));
        titlePane.getChildren().addAll(titleLabel, subtitleLabel);
        return titlePane;}
    private void applyTableHeaderColors() {
        Platform.runLater(() -> {
            // Header background
            var headerBg = tableView.lookup(".column-header-background");
            if (headerBg != null) {
                headerBg.setStyle("-fx-background-color: linear-gradient(to right, #4158D0, #C850C0);" +
                                "-fx-background-radius: 10 10 0 0;");}
            // Header labels
            for (var n : tableView.lookupAll(".column-header .label")) {
                n.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");}
            // Selected row highlight
            tableView.setStyle(tableView.getStyle() +
                    " .table-row-cell:filled:selected { -fx-background-color: rgba(65,88,208,0.18); }");});}
    /**
     * Creates the table view to display all software
     */
    private VBox createTablePane() {
        VBox tablePane = new VBox(10);
        tablePane.setPadding(new Insets(20));
        tablePane.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-width: 2; " +
                "-fx-border-radius: 10; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian," +
                " rgba(0,0,0,0.1), 10, 0, 0, 2);");
        Label tableTitle = new Label("Software Inventory");
        tableTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        tableTitle.setTextFill(Color.web("#333333"));
        tableView = new TableView<>();
        tableView.setItems(softwareList);
        tableView.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-width: 2; -fx-border-radius: 8; " +
                "-fx-background-radius: 8;");
        // Name Column
        TableColumn<Software, String> nameCol = new TableColumn<>("Software Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(300);
        nameCol.setStyle("-fx-font-size: 13px;");
        // Version Column
        TableColumn<Software, String> versionCol = new TableColumn<>("Version");
        versionCol.setCellValueFactory(new PropertyValueFactory<>("version"));
        versionCol.setPrefWidth(100);
        versionCol.setStyle("-fx-alignment: CENTER; -fx-font-size: 13px;");
        // Quantity Column with red color for low stock
        TableColumn<Software, Integer> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        quantityCol.setPrefWidth(100);
        quantityCol.setCellFactory(column -> new TableCell<Software, Integer>() {
            @Override
            protected void updateItem(Integer qty, boolean empty) {
                super.updateItem(qty, empty);
                if (empty || qty == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(String.valueOf(qty));
                    if (qty < 5) {
                        setStyle("-fx-text-fill: #e53e3e; -fx-font-weight: bold; -fx-alignment: CENTER;");
                    } else {setStyle("-fx-alignment: CENTER;");}}}});
        // Price Column
        TableColumn<Software, Double> priceCol = new TableColumn<>("Price ($)");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setPrefWidth(120);
        priceCol.setStyle("-fx-alignment: CENTER-RIGHT; -fx-font-size: 13px;");
        tableView.getColumns().addAll(nameCol, versionCol, quantityCol, priceCol);
        // Style table header
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablePane.getChildren().addAll(tableTitle, tableView);
        VBox.setVgrow(tableView, Priority.ALWAYS);
        return tablePane;}
    /**
     * Creates the tree view to display BST structure
     */
    private VBox createTreePane() {
        VBox treePane = new VBox(10);
        treePane.setPadding(new Insets(20));
        treePane.setStyle("-fx-background-color: white;" + "-fx-border-color: #cbd5e0;" + "-fx-border-width: 2;" +
                        "-fx-border-radius: 12;" + "-fx-background-radius: 12;" + "-fx-padding: 14;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 14, 0, 0, 3);");
        Label treeTitle = new Label("BST Visualization");
        treeTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        treeTitle.setTextFill(Color.web("#333333"));
        treeCanvas = new Canvas(450, 800);drawBST(treeCanvas);
        ScrollPane scrollPane = new ScrollPane(treeCanvas);
        scrollPane.setStyle("-fx-background-color: white;");
        scrollPane.setFitToWidth(true);
        treePane.getChildren().addAll(treeTitle, scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        return treePane;}
    private void drawBST(Canvas canvas) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.web("#f0f4f8"));
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        if (!bst.isEmpty() && getBSTRoot() != null) {
            drawNode(gc, getBSTRoot(), canvas.getWidth() / 2, 40, canvas.getWidth() / 4);}}
    private void drawNode(GraphicsContext gc, BSTNode node, double x, double y, double offset) {
        if (node == null) return;
        // Draw lines to children first
        if (node.getLeft() != null) {
            gc.setStroke(Color.web("#4a5568"));
            gc.setLineWidth(2);
            gc.strokeLine(x, y, x - offset, y + 80);
            drawNode(gc, node.getLeft(), x - offset, y + 80, offset / 2);}
        if (node.getRight() != null) {
            gc.setStroke(Color.web("#4a5568"));
            gc.setLineWidth(2);
            gc.strokeLine(x, y, x + offset, y + 80);
            drawNode(gc, node.getRight(), x + offset, y + 80, offset / 2);}
        double radius = 35;
        Software sw = node.getData();
        // Beautiful gradient colors based on quantity
        if (sw.getQuantity() == 0) {gc.setFill(Color.web("#ff6b6b"));} // Bright red for 0
         else if (sw.getQuantity() < 5) {gc.setFill(Color.web("#ffd93d"));} // Golden yellow for low
         else {gc.setFill(Color.web("#6bcf7f"));} // Fresh green for good
        gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        // Draw border
        gc.setStroke(Color.web("#2d3748"));
        gc.setLineWidth(3);
        gc.strokeOval(x - radius, y - radius, radius * 2, radius * 2);
        // Draw text
        gc.setFill(Color.web("#1a202c"));
        gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        String text = sw.getName().length() > 10 ?
                sw.getName().substring(0, 10) + "..." : sw.getName();
        gc.setTextAlign(javafx.scene.text.TextAlignment.CENTER);
        gc.fillText(text, x, y - 5);
        gc.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 11));
        gc.fillText("Qty: " + sw.getQuantity(), x, y + 12);}
    /**
     * Updates the tree view to show current BST structure
     */
    private void updateTreeView() {if (treeCanvas != null) {drawBST(treeCanvas);}}
    private BSTNode getBSTRoot() {try {
            java.lang.reflect.Field field = SoftwareBST.class.getDeclaredField("root");field.setAccessible(true);
            return (BSTNode) field.get(bst);
        } catch (Exception e) {return null;}}
    private void buildTreeView(BSTNode node, TreeItem<String> treeItem) {
        if (node == null) return;
        Software sw = node.getData();
        TreeItem<String> item = new TreeItem<>(sw.getName() + " " + sw.getVersion() + " (Qty: " + sw.getQuantity() + ")");
        treeItem.getChildren().add(item);
        if (node.getLeft() != null) {
            TreeItem<String> leftItem = new TreeItem<>("L:");
            item.getChildren().add(leftItem);
            buildTreeView(node.getLeft(), leftItem);}
        if (node.getRight() != null) {
            TreeItem<String> rightItem = new TreeItem<>("R:");
            item.getChildren().add(rightItem);
            buildTreeView(node.getRight(), rightItem);}}
    /**
     * Creates the control panel on the right side
     */
    private VBox createControlPanel() {
        VBox controlPanel = new VBox(15);
        controlPanel.setPadding(new Insets(20));
        controlPanel.setPrefWidth(380);
        controlPanel.setStyle("-fx-background-color: white; -fx-border-color: #dee2e6; -fx-border-width: 0 0 0 2;");
        // Add New Software Section
        controlPanel.getChildren().add(createAddSection());
        // Separator
        Separator sep1 = new Separator();
        controlPanel.getChildren().add(sep1);
        // Search Section
        controlPanel.getChildren().add(createSearchSection());
        // Separator
        Separator sep2 = new Separator();
        controlPanel.getChildren().add(sep2);
        // Sell Section
        controlPanel.getChildren().add(createSellSection());
        // Separator
        Separator sep3 = new Separator();
        controlPanel.getChildren().add(sep3);
        // Action Buttons
        controlPanel.getChildren().add(createActionButtons());
        ScrollPane scrollPane = new ScrollPane(controlPanel);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        VBox container = new VBox(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        return container;}
    /**
     * Creates the Add Software section
     */
    private VBox createAddSection() {
        VBox addSection = new VBox(10);
        Label addTitle = new Label("Add New Software");
        addTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        addTitle.setStyle(
                "-fx-background-color: linear-gradient(to right, rgba(65,88,208,0.18), rgba(200,80,192,0.18));" +
                        "-fx-text-fill: #1a202c;" + "-fx-padding: 10 12 10 12;" + "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" + "-fx-border-color: #cbd5e0;" + "-fx-border-width: 1;");
        GridPane addGrid = new GridPane();addGrid.setHgap(10);addGrid.setVgap(10);
        Label nameLabel = new Label("Name:");
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        nameField = new TextField();
        nameField.setPromptText("Enter software name");
        styleTextField(nameField);
        Label versionLabel = new Label("Version:");
        versionLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        versionField = new TextField();
        versionField.setPromptText("e.g., 7.0");
        styleTextField(versionField);
        Label quantityLabel = new Label("Quantity:");
        quantityLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        quantityField = new TextField();
        quantityField.setPromptText("Enter quantity");
        styleTextField(quantityField);
        Label priceLabel = new Label("Price ($):");
        priceLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        priceField = new TextField();
        priceField.setPromptText("Enter price");
        styleTextField(priceField);
        addGrid.add(nameLabel, 0, 0);
        addGrid.add(nameField, 1, 0);
        addGrid.add(versionLabel, 0, 1);
        addGrid.add(versionField, 1, 1);
        addGrid.add(quantityLabel, 0, 2);
        addGrid.add(quantityField, 1, 2);
        addGrid.add(priceLabel, 0, 3);
        addGrid.add(priceField, 1, 3);
        Button addButton = new Button("Add Software");
        styleButton(addButton, "#4158D0", "#C850C0");
        addButton.setOnAction(e -> addSoftware());
        addSection.getChildren().addAll(addTitle, addGrid, addButton);
        return addSection;}
    /**
     * Creates the Search section
     */
    private VBox createSearchSection() {
        VBox searchSection = new VBox(10);
        Label searchTitle = new Label("Search Software");
        searchTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        searchTitle.setStyle(
                "-fx-background-color: linear-gradient(to right, rgba(65,88,208,0.18), rgba(200,80,192,0.18));" +
                        "-fx-text-fill: #1a202c;" +
                        "-fx-padding: 10 12 10 12;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" +
                        "-fx-border-color: #cbd5e0;" +
                        "-fx-border-width: 1;"
        );

        GridPane searchGrid = new GridPane();
        searchGrid.setHgap(10);
        searchGrid.setVgap(10);

        Label searchNameLabel = new Label("Name:");
        searchNameLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        searchNameField = new TextField();
        searchNameField.setPromptText("Enter software name");
        styleTextField(searchNameField);

        Label searchVersionLabel = new Label("Version:");
        searchVersionLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        searchVersionField = new TextField();
        searchVersionField.setPromptText("e.g., 7.0");
        styleTextField(searchVersionField);

        searchGrid.add(searchNameLabel, 0, 0);
        searchGrid.add(searchNameField, 1, 0);
        searchGrid.add(searchVersionLabel, 0, 1);
        searchGrid.add(searchVersionField, 1, 1);

        Button searchButton = new Button("Search");
        styleButton(searchButton, "#11998e", "#38ef7d");
        searchButton.setOnAction(e -> searchSoftware());

        searchSection.getChildren().addAll(searchTitle, searchGrid, searchButton);
        return searchSection;
    }

    /**
     * Creates the Sell Software section
     */
    /**
     * Creates the Sell Software section
     */
    private VBox createSellSection() {
        VBox sellSection = new VBox(10);

        Label sellTitle = new Label("Sell Software");
        sellTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sellTitle.setStyle(
                "-fx-background-color: linear-gradient(to right, rgba(65,88,208,0.18), rgba(200,80,192,0.18));" +
                        "-fx-text-fill: #1a202c;" +
                        "-fx-padding: 10 12 10 12;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" +
                        "-fx-border-color: #cbd5e0;" +
                        "-fx-border-width: 1;"
        );



        GridPane sellGrid = new GridPane();
        sellGrid.setHgap(10);
        sellGrid.setVgap(10);

        Label sellNameLabel = new Label("Name:");
        sellNameLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        TextField sellNameField = new TextField();
        sellNameField.setPromptText("Software name");
        styleTextField(sellNameField);

        Label sellVersionLabel = new Label("Version:");
        sellVersionLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        TextField sellVersionField = new TextField();
        sellVersionField.setPromptText("Version");
        styleTextField(sellVersionField);

        Label sellQtyLabel = new Label("Quantity:");
        sellQtyLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
        sellQuantityField = new TextField();
        sellQuantityField.setPromptText("Qty to sell");
        styleTextField(sellQuantityField);

        sellGrid.add(sellNameLabel, 0, 0);
        sellGrid.add(sellNameField, 1, 0);
        sellGrid.add(sellVersionLabel, 0, 1);
        sellGrid.add(sellVersionField, 1, 1);
        sellGrid.add(sellQtyLabel, 0, 2);
        sellGrid.add(sellQuantityField, 1, 2);

        Button sellButton = new Button("Sell Software");
        styleButton(sellButton, "#FC466B", "#3F5EFB");
        sellButton.setOnAction(e -> {
            String name = sellNameField.getText().trim();
            String version = sellVersionField.getText().trim();
            String qtyStr = sellQuantityField.getText().trim();

            if (name.isEmpty() || qtyStr.isEmpty()) {
                showStatus("Please enter software name and quantity to sell", false);
                return;
            }

            try {
                int quantity = Integer.parseInt(qtyStr);
                sellSoftware(name, version, quantity);
                sellNameField.clear();
                sellVersionField.clear();
                sellQuantityField.clear();
            } catch (NumberFormatException ex) {
                showStatus("Invalid quantity format", false);
            }
        });

        sellSection.getChildren().addAll(sellTitle, sellGrid, sellButton);
        return sellSection;
    }

    /**
     * Creates action buttons (Refresh, Exit)
     */
    private VBox createActionButtons() {
        VBox actionSection = new VBox(10);

        Button refreshButton = new Button("Refresh Display");
        styleButton(refreshButton, "#667eea", "#764ba2");
        refreshButton.setMaxWidth(Double.MAX_VALUE);
        refreshButton.setOnAction(e -> refreshTable());

        Button exitButton = new Button("Exit & Cleanup");
        styleButton(exitButton, "#eb3349", "#f45c43");
        exitButton.setMaxWidth(Double.MAX_VALUE);
        exitButton.setOnAction(e -> exitApplication());

        actionSection.getChildren().addAll(refreshButton, exitButton);
        return actionSection;
    }

    /**
     * Creates the status bar at the bottom
     */
    private HBox createStatusBar() {
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(10, 15, 10, 15));
        statusBar.setStyle("-fx-background-color: #2d3748;");

        statusLabel = new Label("Ready");
        statusLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 12));
        statusLabel.setTextFill(Color.web("#e2e8f0"));

        statusBar.getChildren().add(statusLabel);
        return statusBar;
    }

    // ===== BUSINESS LOGIC METHODS =====

    /**
     * Adds a new software or updates quantity if exists
     */
    private void addSoftware() {
        String name = nameField.getText().trim();
        String version = versionField.getText().trim();
        String qtyStr = quantityField.getText().trim();
        String priceStr = priceField.getText().trim();


        if (name.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()) {
            showStatus("Please fill in all fields (version is optional)", false);
            return;
        }

        try {
            int quantity = Integer.parseInt(qtyStr);
            double price = Double.parseDouble(priceStr);

            if (quantity <= 0 || price <= 0) {
                showStatus("Quantity and price must be positive", false);
                return;
            }

            // Check if software already exists
            Software existing = bst.search(name, version);

            if (existing != null) {
                // Update quantity
                int newQuantity = existing.getQuantity() + quantity;
                existing.setQuantity(newQuantity);
                FileManager.updateQuantityInFile(existing.getFilePosition(), newQuantity);
                showStatus("Updated: " + name + " " + version + " - New quantity: " +
                        newQuantity, true);
            } else {
                // Add new software
                int filePosition = FileManager.addSoftwareToFile(
                        new Software(name, version, quantity, price, 0)
                );
                Software newSoftware = new Software(name, version, quantity, price, filePosition);
                bst.insert(newSoftware);
                showStatus("Added: " + name + " " + version, true);
            }

            // Clear fields and refresh
            nameField.clear();
            versionField.clear();
            quantityField.clear();
            priceField.clear();
            refreshTable();
            updateTreeView();

        } catch (NumberFormatException e) {
            showStatus("Invalid quantity or price format", false);
        }
    }

    /**
     * Searches for a software
     */
    private void searchSoftware() {
        String name = searchNameField.getText().trim();
        String version = searchVersionField.getText().trim();

        if (name.isEmpty()) {
            showStatus("Please enter software name to search", false);
            return;
        }

        Software found = bst.search(name, version);

        if (found != null) {
            // Highlight in table
            tableView.getSelectionModel().select(found);
            tableView.scrollTo(found);
            showStatus("Found: " + found.getName() + " " + found.getVersion() +
                    " - Qty: " + found.getQuantity() + " - Price: $" + found.getPrice(), true);
        } else {
            showStatus("Software not found: " + name + " " + version, false);
        }
    }

    /**
     * Sells software and updates quantity
     */
    private void sellSoftware(String name, String version, int quantityToSell) {

        if (quantityToSell <= 0) {
            showStatus("Quantity to sell must be positive", false);
            return;
        }

        Software software = bst.search(name, version);

        if (software == null) {
            showStatus("Software not found: " + name + " " + version, false);
            return;
        }

        if (software.getQuantity() < quantityToSell) {
            showStatus("Not enough stock. Available: " + software.getQuantity(), false);
            return;
        }

        int newQuantity = software.getQuantity() - quantityToSell;

        if (newQuantity == 0) {
            // Update to 0 but DON'T delete from BST yet
            software.setQuantity(0);
            FileManager.updateQuantityInFile(software.getFilePosition(), 0);
            showStatus("Sold out: " + name + " " + version + " - Quantity is 0 (Click Refresh to remove)", true);
        } else {
            // Update quantity
            software.setQuantity(newQuantity);
            FileManager.updateQuantityInFile(software.getFilePosition(), newQuantity);
            showStatus("Sold " + quantityToSell + " units of " + name + " " + version +
                    " - Remaining: " + newQuantity, true);
        }

        // Update table WITHOUT removing 0-quantity items
        softwareList.clear();
        softwareList.addAll(bst.getAllSoftware());
        tableView.refresh();
        updateTreeView();
    }

    /**
     * Refreshes the table view
     */
    private void refreshTable() {
        // Remove all software with quantity 0 from BST
        List<Software> allSoftware = new ArrayList<>(bst.getAllSoftware());
        for (Software sw : allSoftware) {
            if (sw.getQuantity() == 0) {
                bst.delete(sw.getName(), sw.getVersion());
            }
        }
        softwareList.clear();
        softwareList.addAll(bst.getAllSoftware());
        tableView.refresh();
        updateTreeView();
        showStatus("Display refreshed - Total items: " + softwareList.size(), true);
    }
    /**
     * Exits the application and cleans up the file
     */
    private void exitApplication() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit Confirmation");
        alert.setHeaderText("Exit and Cleanup File?");
        alert.setContentText("This will remove all sold-out items from the file.");

        if (alert.showAndWait().get() == ButtonType.OK) {
            FileManager.cleanupFile();
            showStatus("File cleaned up. Exiting...", true);
            System.exit(0);
        }
    }

    /**
     * Shows status message
     */
    private void showStatus(String message, boolean success) {
        statusLabel.setText(message);
        if (success) {
            statusLabel.setTextFill(Color.web("#68d391"));
        } else {
            statusLabel.setTextFill(Color.web("#fc8181"));
        }
    }
    // ===== STYLING METHODS =====

    private void styleTextField(TextField field) {
        field.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #cbd5e0;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10;" +
                        "-fx-font-size: 13px;"
        );

        field.setOnMouseEntered(e ->
                field.setStyle(
                        "-fx-background-color: white;" +
                                "-fx-border-color: #4158D0;" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 8;" +
                                "-fx-background-radius: 8;" +
                                "-fx-padding: 10;" +
                                "-fx-font-size: 13px;"
                )
        );

        field.setOnMouseExited(e ->
                field.setStyle(
                        "-fx-background-color: white;" +
                                "-fx-border-color: #cbd5e0;" +
                                "-fx-border-width: 1.5;" +
                                "-fx-border-radius: 8;" +
                                "-fx-background-radius: 8;" +
                                "-fx-padding: 10;" +
                                "-fx-font-size: 13px;"
                )
        );

    }

    private void styleButton(Button button, String color1, String color2) {
        button.setStyle(String.format(
                "-fx-background-color: linear-gradient(to right, %s, %s); " +
                        "-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px; " +
                        "-fx-padding: 10 20 10 20; -fx-border-radius: 5; -fx-background-radius: 5; " +
                        "-fx-cursor: hand;", color1, color2));
        button.setMaxWidth(Double.MAX_VALUE);

        button.setOnMouseEntered(e ->
                button.setStyle(String.format(
                        "-fx-background-color: linear-gradient(to right, %s, %s); " +
                                "-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px; " +
                                "-fx-padding: 10 20 10 20; -fx-border-radius: 5; -fx-background-radius: 5; " +
                                "-fx-cursor: hand; -fx-scale-x: 1.02; -fx-scale-y: 1.02;", color1, color2)));

        button.setOnMouseExited(e ->
                button.setStyle(String.format(
                        "-fx-background-color: linear-gradient(to right, %s, %s); " +
                                "-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px; " +
                                "-fx-padding: 10 20 10 20; -fx-border-radius: 5; -fx-background-radius: 5; " +
                                "-fx-cursor: hand;", color1, color2)));
    }
    public static void main(String[] args) {
        launch(args);
    }
}