// Name: Ilan Lashinker - ID: 324946839 || Name: Darii Sandalov - ID: 345975858

package Race;

public class Track {
	private int finishedRacers;

	public Track() {
		this.finishedRacers = 0;
	}

	public synchronized int getFinishedRacers() {
		return finishedRacers;
	}

	public synchronized int racerFinished() {
		finishedRacers++;
		return finishedRacers;
	}
}