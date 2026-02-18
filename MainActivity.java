#MainActivity.java
package com.example.artspace;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    private ImageView artImage;
    private TextView artTitle, artArtist, artYear;
    private Button prevButton, nextButton, addArtworkButton;

    private static class Artwork {
        int imageResId;
        String title;
        String artist;
        String year;

        Artwork(int imageResId, String title, String artist, String year) {
            this.imageResId = imageResId;
            this.title = title;
            this.artist = artist;
            this.year = year;
        }
    }

    private final ArrayList<Artwork> artworks = new ArrayList<>();
    private int currentIndex = -1;

    // Drawable image resource names for spinner & artworks
    private final String[] drawableImageNames = {
            "art_work_1",
            "art_work_2",
            "art_work_3",
            "art_work_4",
            "art_work_5",
            "art_work_6",
            "art_work_7",
            "art_work_8",
            "art_work_9",
            "art_work_10"
    };

    @Override



    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        artImage = findViewById(R.id.artImage);
        artTitle = findViewById(R.id.artTitle);
        artArtist = findViewById(R.id.artArtist);
        artYear = findViewById(R.id.artYear);
        prevButton = findViewById(R.id.prevButton);
        nextButton = findViewById(R.id.nextButton);
        addArtworkButton = findViewById(R.id.addArtworkButton);

        // Add some default artworks
        artworks.add(new Artwork(getDrawableIdByName("art_work_1"), "Starry Night", "Van Gogh", "1889"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_2"), "Mona Lisa", "Leonardo da Vinci", "1503"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_3"), "The Scream", "Edvard Munch", "1893"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_4"), "Girl with a Pearl Earring", "Johannes Vermeer", "1665"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_5"), "The Persistence of Memory", "Salvador Dalí", "1931"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_6"), "The Last Supper", "Leonardo da Vinci", "1498"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_7"), "Guernica", "Pablo Picasso", "1937"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_8"), "The Night Watch", "Rembrandt", "1642"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_9"), "The Kiss", "Gustav Klimt", "1908"));
        artworks.add(new Artwork(getDrawableIdByName("art_work_10"), "American Gothic", "Grant Wood", "1930"));
        currentIndex = 0;
        updateArtwork();

        prevButton.setOnClickListener(v -> {
            if (artworks.isEmpty()) return;
            currentIndex--;
            if (currentIndex < 0) currentIndex = artworks.size() - 1;
            updateArtwork();
        });

        nextButton.setOnClickListener(v -> {
            if (artworks.isEmpty()) return;
            currentIndex++;
            if (currentIndex >= artworks.size()) currentIndex = 0;
            updateArtwork();
        });

        addArtworkButton.setOnClickListener(v -> showAddArtworkDialog());
    }

    private void updateArtwork() {
        if (artworks.isEmpty() || currentIndex == -1) {
            artImage.setImageResource(android.R.color.transparent);
            artTitle.setText("No artworks yet");
            artArtist.setText("");
            artYear.setText("");
            return;
        }
        Artwork art = artworks.get(currentIndex);
        artImage.setImageResource(art.imageResId);
        artTitle.setText(art.title);
        artArtist.setText(art.artist);
        artYear.setText(art.year);
    }

    private int getDrawableIdByName(String name) {
        return getResources().getIdentifier(name, "drawable", getPackageName());
    }

    private void showAddArtworkDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_artwork, null);
        builder.setView(dialogView);

        Spinner spinnerImages = dialogView.findViewById(R.id.spinnerImages);
        EditText inputTitle = dialogView.findViewById(R.id.inputTitle);
        EditText inputArtist = dialogView.findViewById(R.id.inputArtist);
        EditText inputYear = dialogView.findViewById(R.id.inputYear);
        Button addButton = dialogView.findViewById(R.id.addButton);

        // Set up spinner with drawable image names
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, drawableImageNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerImages.setAdapter(adapter);

        AlertDialog dialog = builder.create();

        addButton.setOnClickListener(v -> {
            String selectedImageName = (String) spinnerImages.getSelectedItem();
            String title = inputTitle.getText().toString().trim();
            String artist = inputArtist.getText().toString().trim();
            String year = inputYear.getText().toString().trim();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(artist) || TextUtils.isEmpty(year)) {
                Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int imageResId = getDrawableIdByName(selectedImageName);
            if (imageResId == 0) {
                Toast.makeText(MainActivity.this, "Selected image not found", Toast.LENGTH_SHORT).show();
                return;
            }

            // Add new artwork
            artworks.add(new Artwork(imageResId, title, artist, year));
            currentIndex = artworks.size() - 1; // Show the newly added artwork
            updateArtwork();

            Toast.makeText(MainActivity.this, "Artwork added", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }
}

