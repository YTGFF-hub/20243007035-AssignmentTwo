package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * One of the nine mole holes in the game grid.
 * Remembers whether a mole is showing in the hole and shows the matching image.
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * Creates a mole hole. The layout shows every hole empty at the start,
     * so the mole starts hidden.
     *
     * @param index     position of the hole in the grid, from 0 (top left) to 8 (bottom right)
     * @param imageView the ImageView that shows this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    /** @return position of the hole in the grid, from 0 to 8 */
    public int getIndex() {
        return index;
    }

    /** @return the ImageView that shows this hole */
    public ImageView getImageView() {
        return imageView;
    }

    /** @return true while a mole is showing in this hole */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole by switching between the hole image with and without a mole.
     *
     * @param visible true to show the mole, false to show an empty hole
     */
    public void setVisible(boolean visible) {
        isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
    }
}
