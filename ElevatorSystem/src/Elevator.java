import java.util.*;

public class Elevator {
	private final int elevatorId;
	private final int capacity;
	private int currentFloor;
	private Direction currDirection;
	private final List<Request> requests;

	public Elevator(int elevatorId, int capcity) {
		this.elevatorId = elevatorId;
		this.capacity = capcity;
		this.currentFloor = 1;
		this.currDirection = Direction.UP;
		this.requests = new ArrayList<>();
	}

	synchronized public void addRequest(Request request) {
		if (requests.size() < capacity) {
			requests.add(request);
			System.out.println("Elevator " + elevatorId + " added request: " + request);
			notifyAll();
		}
	}

	synchronized public Request getNextRequest() {
		while (requests.isEmpty()) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		return requests.remove(0);
	}

	synchronized public void processRequest() {
		while (true) {
			while (!requests.isEmpty()) {
				Request currRequest = getNextRequest();
				processRequest(currRequest);
			}
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

		}
	}

	public void processRequest(Request request) {
		int startFloor = currentFloor;
		int endFloor = request.getDestinationFloor();

		if (startFloor < endFloor) {
			currDirection = Direction.UP;
			for (int i = startFloor; i <= endFloor; i++) {
				currentFloor = i;
				System.out.println("Elevator " + elevatorId + " reached floor " + currentFloor);
				try {
					Thread.sleep(1000); // Simulating elevator movement
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		} else if (startFloor > endFloor) {
			currDirection = Direction.DOWN;
			for (int i = startFloor; i >= endFloor; i--) {
				currentFloor = i;
				System.out.println("Elevator " + elevatorId + " reached floor " + currentFloor);
				try {
					Thread.sleep(1000); // Simulating elevator movement
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public int getCurrentFloor() {
		return currentFloor;
	}

	public void run() {
		processRequest();
	}
}
