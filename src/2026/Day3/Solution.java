package Day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Solution {

	public static void main( String[] args ) throws IOException {

		List<List<String>> map = Files.readAllLines( Paths.get( "src/2026/Day3/input.txt" ) )
				.stream()
				.map( line -> Arrays.stream( line.split( "" ) ).toList() )
				.toList();

		System.out.printf( "Part A: %d%n", partA( map ) );
		System.out.printf( "Part B: %d%n", partB( map ) );
	}

	private static int partA( List<List<String>> map ) {
		int totalSquares = 0;
		for ( int row = 0; row < map.size() - 1; row++ ) {
			for ( int pointerA = 0; pointerA < map.getFirst().size() - 1; pointerA++ ) {
				if ( !isATree( map, new Coordinate( row, pointerA ) ) ) {
					continue;
				}

				for ( int pointerB = pointerA + 1; pointerB < map.getFirst().size(); pointerB++ ) {
					int bottomRow = row + ( pointerB - pointerA );
					if ( bottomRow >= map.size() ) {
						break;
					}
					if ( isATree( map, new Coordinate( row, pointerB ) ) && isATree( map,
							new Coordinate( bottomRow, pointerA ) ) && isATree( map,
							new Coordinate( bottomRow, pointerB ) ) ) {
						totalSquares++;
					}
				}
			}
		}
		return totalSquares;
	}

	private static int partB( List<List<String>> map ) {
		int mapHeight = map.size();
		int mapWidth = map.getFirst().size();

		HashSet<Square> foundSquares = new HashSet<>();
		for ( int rowPointerA = 0; rowPointerA < mapHeight  - 1; rowPointerA++ ) {
			for ( int colPointerA = 0; colPointerA < mapWidth - 1; colPointerA++ ) {
				Coordinate verticeA = new Coordinate( rowPointerA, colPointerA );
				if ( !isATree( map, verticeA ) ) {
					continue;
				}

				for ( int rowPointerB = rowPointerA; rowPointerB < mapHeight - 1; rowPointerB++ ) {
					for ( int colPointerB = rowPointerB == rowPointerA ? colPointerA + 1 : 0; colPointerB < mapWidth; colPointerB++ ) {
						Coordinate verticeB = new Coordinate( rowPointerB, colPointerB );
						if ( !isATree( map, verticeB ) ) {
							continue;
						}

						List<Coordinate> verticesCD = getCoordsForVerticesCD( verticeA, verticeB );
						if ( isATree( map, verticesCD.get(0) ) && isATree( map, verticesCD.get(1) ) ) {
							foundSquares.add( new Square( Set.of( verticeA, verticeB, verticesCD.get(0), verticesCD.get(1) ) ) );
						}
					}
				}
			}
		}
		return foundSquares.size();
	}

	private static boolean isATree( List<List<String>> map, Coordinate coord ) {
		return isInBounds( map, coord ) && map.get( coord.row ).get( coord.col ).equals( "#" );
	}

	private static List<Coordinate> getCoordsForVerticesCD( Coordinate verticeA,  Coordinate verticeB ) {
		int rowDelta = verticeB.row - verticeA.row;
		int colDelta = verticeB.col - verticeA.col;
		// A step (row, col) has two 90° rotations: (col, -row) and (-col, row).
		int downwardDirection = colDelta >= 0 ? 1 : -1;
		int perpendicularRowDelta = downwardDirection * colDelta;
		int perpendicularColDelta = -downwardDirection * rowDelta;

		Coordinate verticeC = new Coordinate( verticeB.row + perpendicularRowDelta, verticeB.col + perpendicularColDelta );
		Coordinate verticeD = new Coordinate( verticeA.row + perpendicularRowDelta, verticeA.col + perpendicularColDelta );
		return List.of( verticeC, verticeD );
	}

	private static boolean isInBounds( List<List<String>> map, Coordinate coord ) {
		return coord.row >= 0 && coord.row < map.size()
				&& coord.col >= 0 && coord.col < map.getFirst().size();
	}

	record Coordinate( int row, int col ) {}

	record Square( Set<Coordinate> vertices ) {}
}
