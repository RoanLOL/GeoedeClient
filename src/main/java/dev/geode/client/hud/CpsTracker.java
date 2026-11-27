package dev.geode.client.hud;

/** Allocation-free clicks-per-second counter using a ring buffer of click timestamps. */
public final class CpsTracker {
	private static final int CAP = 64;
	private final long[] clicks = new long[CAP];
	private int head, size;

	public void click() {
		clicks[head] = System.currentTimeMillis();
		head = (head + 1) & (CAP - 1);
		if (size < CAP) size++;
	}

	public int cps() {
		long cutoff = System.currentTimeMillis() - 1000L;
		int n = 0;
		for (int i = 1; i <= size; i++) {
			if (clicks[(head - i) & (CAP - 1)] < cutoff) break;
			n++;
		}
		size = n; // drop old entries
		return n;
	}

	public static final CpsTracker LEFT = new CpsTracker();
	public static final CpsTracker RIGHT = new CpsTracker();
}
