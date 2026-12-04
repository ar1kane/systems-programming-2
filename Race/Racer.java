// Name: Ilan Lashinker - ID: 324946839 || Name: Darii Sandalov - ID: 345975858

package Race;

public class Racer implements Runnable {
	private static int globalId = 1;
	private int id;
	private int speed;
	private Track track;

	public Racer(int speed, Track track) {
		this.id = globalId++;
		this.track = track;

		if (speed < 1 || speed > 10) {
			System.out.println("Error: speed must be between 1 and 10");
			this.speed = 1;
		} else {
			this.speed = speed;
		}
	}

	public void go() {
		Thread.currentThread().setPriority(speed);

		for (int i = 1; i <= 100; i++) {
			System.out.println("Runner " + id + " ran " + i + " meters");
		}

		synchronized (track) {
			track.setFinishedRacers(track.getFinishedRacers() + 1);
			int place = track.getFinishedRacers();

			if (place == 1) {
				System.out.println("Runner " + id + " finished 1st");
			} else if (place == 2) {
				System.out.println("Runner " + id + " finished 2nd");
			} else if (place == 3) {
				System.out.println("Runner " + id + " finished 3rd");
			} else {
				System.out.println("Runner " + id + " finished " + place + "th");
			}
		}
	}

	@Override
	public void run() {
		go();
	}
}