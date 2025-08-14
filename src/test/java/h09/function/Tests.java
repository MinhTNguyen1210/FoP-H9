package h09.function;

import static org.tudalgo.algoutils.student.Student.crash;

import h09.TUDa;
import h09.room.LectureHall;
import h09.room.SeminarRoom;
import h09.stack.StackOfObjects;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Tests {

    @Test
    public void testFilter() {
        StackOfObjects<LectureHall> lectureHalls = TUDa.stackOfLectureHalls();
        Predicate<LectureHall> largeHallsPredicate = lectureHall ->  lectureHall.numberOfSeats() >= 372;
        StackOfObjects<LectureHall> filteredHalls = StackOfObjectsOperations.filter(lectureHalls, largeHallsPredicate);
        Assertions.assertEquals(5, filteredHalls.numberOfObjects());

        String[] expectedNames = {"L402/1", "S101/A1", "S105/122", "S206/030", "S311/08"};
        for (int i = 0; i < expectedNames.length; i++) {
            LectureHall hall = filteredHalls.get(i);
            Assertions.assertEquals(expectedNames[i], hall.name());

        }
    }

    @Test
  public void testMap() {
        StackOfObjects<SeminarRoom> seminarRooms = TUDa.stackOfSeminarRooms();
        StackOfObjects<Integer> seatCounts = StackOfObjectsOperations.map(seminarRooms, SeminarRoom::numberOfSeats);
        Assertions.assertEquals(seminarRooms.numberOfObjects(), seatCounts.numberOfObjects());
        StackOfObjects<SeminarRoom> seminarRoomsForComparison = TUDa.stackOfSeminarRooms();

        for (int i=0; i< seminarRoomsForComparison.numberOfObjects(); i++) {
            Assertions.assertEquals(seminarRoomsForComparison.get(i).numberOfSeats(), (int) seatCounts.get(i));
        }
    }
}
