package net.ccbluex.rapid.util;

/**
 * Created by Izuna on 09.04.2016.
 */
public class Stats {

	private int kills = 0;
	private int deaths = 0;

	public Stats(int kills, int deaths) {
		setKills(kills);
		setDeaths(deaths);
	}

	public int getKills() {
		return kills;
	}

	public int getDeaths() {
		return deaths;
	}

	public double getKD() {
		return ((double)kills/(double)deaths);
	}

	public void setKills(int kills) {
		this.kills = kills;
	}

	public void setDeaths(int deaths) {
		this.deaths = deaths;
	}

	public void addKill() {
		setKills(getKills() + 1);
	}

	public void addDeath() {
		setDeaths(getDeaths() + 1);
	}
}