package org.example.State;

import org.example.Elevator;
import org.example.Model.Request;
import org.example.enums.Direction;

public interface ElevatorState {
    void move(Elevator elevator);
    void addRequest(Elevator elevator, Request request);
    Direction getDirection();
}
