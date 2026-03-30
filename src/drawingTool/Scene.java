package drawingTool;

import java.awt.Graphics;
import java.awt.Color;
import java.util.ArrayList;

import drawingTool.Alligator.AlligatorSize;

public class Scene {
	private static final int MARGIN = 50;
	private static final int MIN_X_POSITION = 50;
	private static final int MAX_X_POSITION = 1000;
	private static final int MIN_Y_POSITION = 50;
	private static final int MAX_Y_POSITION = 500;
	private static final int DEFAULT_ALLIGATOR_COUNT = 5;
	private static final int MAX_PLACEMENT_ATTEMPTS = 100;

	private ArrayList<Alligator> alligators;
	private int alligatorCount;

	private boolean currentScales = false;
	private boolean currentSmiling = false;
	private boolean currentStripes = false;
	private boolean currentSleeping = false;
	private boolean currentSpots = false;
	private Alligator.AlligatorSize currentSize = Alligator.AlligatorSize.MEDIUM;
	private Color currentColor = null;

	public Scene() {
		this(DEFAULT_ALLIGATOR_COUNT);
	}

	public Scene(int alligatorCount) {
		this.alligatorCount = alligatorCount;
		alligators = new ArrayList<>();
		generateAlligators();
	}

	private void generateAlligators() {
		alligators.clear();

		for (int i = 0; i < alligatorCount; i++) {
			boolean hasScales = RandomNumber.between(0, 1) == 1;
			boolean isSmiling = RandomNumber.between(0, 1) == 1;
			boolean hasStripes = RandomNumber.between(0, 1) == 1;
			boolean isSleeping = RandomNumber.between(0, 1) == 1;
			boolean hasSpots = RandomNumber.between(0, 1) == 1;

			Alligator.AlligatorSize size = Alligator.AlligatorSize.values()[RandomNumber.between(0, 2)];
			addAlligator(hasScales, isSmiling, hasStripes, isSleeping, hasSpots, size, currentColor);
		}
	}

	private void addAlligator(boolean hasScales, boolean isSmiling, boolean hasStripes, boolean isSleeping,
			boolean hasSpots, AlligatorSize size, Color customColor) {

		// Create
		Alligator newAlligator = new Alligator(hasScales, isSmiling, hasStripes, isSleeping, hasSpots, size,
				customColor);

		// find a valid position
		int attempts = 0;
		boolean placed = false;

		while (!placed && attempts < MAX_PLACEMENT_ATTEMPTS) {
			int maxX = MAX_X_POSITION - newAlligator.width() - MARGIN;
			int maxY = MAX_Y_POSITION - newAlligator.height() - MARGIN;

			int x = RandomNumber.between(MIN_X_POSITION + MARGIN, maxX);
			int y = RandomNumber.between(MIN_Y_POSITION + MARGIN, maxY);

			newAlligator.setPosition(x, y);

			if (vacantProperty(newAlligator)) {
				alligators.add(newAlligator);
				placed = true;
			}

			attempts++;
		}

		if (!placed) {
			System.out
					.println("Could not place alligator without overlap after " + MAX_PLACEMENT_ATTEMPTS + " attempts");
		}
	}

	private boolean vacantProperty(Alligator newAlligator) {
		boolean anyIntersection = false;
		for (Alligator existingAlligator : alligators) {
			anyIntersection = anyIntersection || existingAlligator.intersects(newAlligator);
		}
		return !anyIntersection;
	}

	public void draw() {
		for (Alligator alligator : alligators) {
			alligator.draw();
		}
	}

	public void applyCurrentSettings() {
		for (Alligator alligator : alligators) {
			alligator.setHasScales(currentScales);
			alligator.setIsSmiling(currentSmiling);
			alligator.setHasStripes(currentStripes);
			alligator.setIsSleeping(currentSleeping);
			alligator.setHasSpots(currentSpots);
			alligator.setSize(currentSize);
			alligator.setCustomColor(currentColor);
		}
	}

	public void setScales(boolean hasScales) {
		currentScales = hasScales;
		for (Alligator alligator : alligators) {
			alligator.setHasScales(hasScales);
		}
	}

	public void setSmiling(boolean isSmiling) {
		currentSmiling = isSmiling;
		for (Alligator alligator : alligators) {
			alligator.setIsSmiling(isSmiling);
		}
	}

	public void setStripes(boolean hasStripes) {
		currentStripes = hasStripes;
		for (Alligator alligator : alligators) {
			alligator.setHasStripes(hasStripes);
		}
	}

	public void setSleeping(boolean isSleeping) {
		currentSleeping = isSleeping;
		for (Alligator alligator : alligators) {
			alligator.setIsSleeping(isSleeping);
		}
	}

	public void setSpots(boolean hasSpots) {
		currentSpots = hasSpots;
		for (Alligator alligator : alligators) {
			alligator.setHasSpots(hasSpots);
		}
	}

	public void setSize(Alligator.AlligatorSize size) {
		currentSize = size;
		for (Alligator alligator : alligators) {
			alligator.setSize(size);
		}
	}

	public void setCustomColor(Color color) {
		currentColor = color;
		for (Alligator alligator : alligators) {
			alligator.setCustomColor(color);
		}
	}

	public void regenerateScene(int count) {
		this.alligatorCount = count;
		generateAlligators();
	}

	public void clearAll() {
		alligators.clear();
	}

	public int getAlligatorCount() {
		return alligators.size();
	}
}