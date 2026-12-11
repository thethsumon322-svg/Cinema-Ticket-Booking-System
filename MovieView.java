package cinema.view;

import cinema.controller.MovieController;
import cinema.model.Genre;
import cinema.model.Movie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MovieView extends JFrame {

    private MovieController controller;

    private JTextField txtMovieId;
    private JTextField txtTitle;
    private JTextField txtDirector;
    private JTextField txtYear;
    private JTextField txtSearch;

    private JComboBox<Genre> cmbGenre;

    private JTable movieTable;
    private DefaultTableModel tableModel;

    public MovieView() {

        controller = new MovieController();

        setTitle("Cinema Movie Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();

        // Sample Genres
        controller.addGenre(1, "Action");
        controller.addGenre(2, "Comedy");
        controller.addGenre(3, "Drama");
        controller.addGenre(4, "Horror");
        controller.addGenre(5, "Romance");

        loadGenres();
        loadMovies();
    }

    private void createGUI() {

        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(
                BorderFactory.createTitledBorder("Movie Information")
        );

        txtMovieId = new JTextField();
        txtTitle = new JTextField();
        txtDirector = new JTextField();
        txtYear = new JTextField();

        cmbGenre = new JComboBox<>();

        formPanel.add(new JLabel("Movie ID:"));
        formPanel.add(txtMovieId);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Director:"));
        formPanel.add(txtDirector);

        formPanel.add(new JLabel("Release Year:"));
        formPanel.add(txtYear);

        formPanel.add(new JLabel("Genre:"));
        formPanel.add(cmbGenre);

        JButton btnAddGenre = new JButton("Add Genre");
        JButton btnViewGenres = new JButton("View Genres");

        formPanel.add(btnAddGenre);
        formPanel.add(btnViewGenres);

        add(formPanel, BorderLayout.NORTH);

        String[] columns = {
                "Movie ID",
                "Title",
                "Director",
                "Release Year",
                "Genre"
        };

        tableModel = new DefaultTableModel(columns, 0);

        movieTable = new JTable(tableModel);

        JScrollPane scrollPane =
                new JScrollPane(movieTable);

        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel =
                new JPanel(new BorderLayout());

        JPanel searchPanel =
                new JPanel(new FlowLayout());

        txtSearch = new JTextField(20);

        JButton btnSearch =
                new JButton("Search");

        JButton btnViewAll =
                new JButton("View All");

        searchPanel.add(new JLabel("Search Movie:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnViewAll);

        bottomPanel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        JPanel buttonPanel =
                new JPanel(new FlowLayout());

        JButton btnAdd =
                new JButton("Add Movie");

        JButton btnUpdate =
                new JButton("Update");

        JButton btnDelete =
                new JButton("Delete");

        JButton btnSelect =
                new JButton("Select");

        JButton btnClear =
                new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSelect);
        buttonPanel.add(btnClear);

        bottomPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(bottomPanel, BorderLayout.SOUTH);

       
        btnAdd.addActionListener(e -> addMovie());

        
        btnUpdate.addActionListener(e -> updateMovie());

        
        btnDelete.addActionListener(e -> deleteMovie());

      
        btnSearch.addActionListener(e -> searchMovie());

     
        btnViewAll.addActionListener(e -> loadMovies());

       
        btnSelect.addActionListener(e -> selectMovie());

      
        btnClear.addActionListener(e -> clearFields());

        
        btnAddGenre.addActionListener(e -> addGenre());

      
        btnViewGenres.addActionListener(e -> viewGenres());

        
        movieTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        fillFormFromTable();
                    }

                });
    }

    private void addMovie() {

        try {

            int movieId =
                    Integer.parseInt(txtMovieId.getText());

            String title =
                    txtTitle.getText();

            String director =
                    txtDirector.getText();

            int year =
                    Integer.parseInt(txtYear.getText());

            Genre genre =
                    (Genre) cmbGenre.getSelectedItem();

            if (genre == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a genre."
                );
                return;
            }

            boolean success =
                    controller.addMovie(
                            movieId,
                            title,
                            director,
                            year,
                            genre.getGenreId()
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Movie added successfully."
                );

                loadMovies();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to add movie."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Movie ID and Release Year must be numbers."
            );
        }
    }

    private void updateMovie() {

        try {

            int movieId =
                    Integer.parseInt(txtMovieId.getText());

            String title =
                    txtTitle.getText();

            String director =
                    txtDirector.getText();

            int year =
                    Integer.parseInt(txtYear.getText());

            Genre genre =
                    (Genre) cmbGenre.getSelectedItem();

            if (genre == null) {
                return;
            }

            boolean success =
                    controller.updateMovie(
                            movieId,
                            title,
                            director,
                            year,
                            genre.getGenreId()
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Movie updated successfully."
                );

                loadMovies();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Movie not found."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid information."
            );
        }
    }

    private void deleteMovie() {

        try {

            int movieId =
                    Integer.parseInt(txtMovieId.getText());

            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to delete this movie?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION
                    );

            if (confirm == JOptionPane.YES_OPTION) {

                boolean success =
                        controller.deleteMovie(movieId);

                if (success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Movie deleted successfully."
                    );

                    loadMovies();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Movie not found."
                    );
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a movie first."
            );
        }
    }

    private void searchMovie() {

        String keyword =
                txtSearch.getText();

        ArrayList<Movie> movies =
                controller.searchMovie(keyword);

        displayMovies(movies);
    }

    private void selectMovie() {

        int row =
                movieTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a movie."
            );

            return;
        }

        int movieId =
                Integer.parseInt(
                        tableModel
                                .getValueAt(row, 0)
                                .toString()
                );

        Movie movie =
                controller.selectMovie(movieId);

        if (movie != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Movie Selected:\n\n"
                            + "Title: "
                            + movie.getTitle()
                            + "\nDirector: "
                            + movie.getDirector()
                            + "\nYear: "
                            + movie.getReleaseYear()
                            + "\nGenre: "
                            + movie.getGenre().getGenreName()
            );
        }
    }

    private void addGenre() {

        String idText =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Genre ID:"
                );

        if (idText == null) {
            return;
        }

        String genreName =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Genre Name:"
                );

        if (genreName == null ||
                genreName.trim().isEmpty()) {

            return;
        }

        try {

            int genreId =
                    Integer.parseInt(idText);

            controller.addGenre(
                    genreId,
                    genreName
            );

            loadGenres();

            JOptionPane.showMessageDialog(
                    this,
                    "Genre added successfully."
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Genre ID must be a number."
            );
        }
    }

    private void viewGenres() {

        ArrayList<Genre> genres =
                controller.viewGenres();

        StringBuilder message =
                new StringBuilder();

        for (Genre genre : genres) {

            message.append(
                    genre.getGenreId()
            );

            message.append(" - ");

            message.append(
                    genre.getGenreName()
            );

            message.append("\n");
        }

        JOptionPane.showMessageDialog(
                this,
                message.toString(),
                "Genre List",
                JOptionPane.INFORMATION_MESSAGE
        );
        private void loadGenres() {

            cmbGenre.removeAllItems();

            ArrayList<Genre> genres =
                    controller.viewGenres();

            for (Genre genre : genres) {

                cmbGenre.addItem(genre);
            }
        }

        private void loadMovies() {

            displayMovies(
                    controller.viewMovies()
            );
        }

        private void displayMovies(
                ArrayList<Movie> movies) {

            tableModel.setRowCount(0);

            for (Movie movie : movies) {

                Object[] row = {

                        movie.getMovieId(),

                        movie.getTitle(),

                        movie.getDirector(),

                        movie.getReleaseYear(),

                        movie.getGenre()
                                .getGenreName()
                };

                tableModel.addRow(row);
            }
        }

        private void fillFormFromTable() {

            int row =
                    movieTable.getSelectedRow();

            if (row == -1) {
                return;
            }

            txtMovieId.setText(
                    tableModel
                            .getValueAt(row, 0)
                            .toString()
            );

            txtTitle.setText(
                    tableModel
                            .getValueAt(row, 1)
                            .toString()
            );

            txtDirector.setText(
                    tableModel
                            .getValueAt(row, 2)
                            .toString()
            );

            txtYear.setText(
                    tableModel
                            .getValueAt(row, 3)
                            .toString()
            );

            String genreName =
                    tableModel
                            .getValueAt(row, 4)
                            .toString();

            for (int i = 0;
                 i < cmbGenre.getItemCount();
                 i++) {

                Genre genre =
                        cmbGenre.getItemAt(i);

                if (genre.getGenreName()
                        .equals(genreName)) {

                    cmbGenre.setSelectedIndex(i);
                    break;
                }
            }
        }

        private void clearFields() {

            txtMovieId.setText("");
            txtTitle.setText("");
            txtDirector.setText("");
            txtYear.setText("");

            if (cmbGenre.getItemCount() > 0) {
                cmbGenre.setSelectedIndex(0);
            }
        }

        public static void main(String[] args) {

            SwingUtilities.invokeLater(() -> {

                MovieView view =
                        new MovieView();

                view.setVisible(true);
            });
        
    }
    }
