package Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.stream.Collectors;

public class Solution {

	public static void main( String[] args ) throws IOException {

		String program = Files.readString( Paths.get( "src/2026/Day2/input.txt" ) ).trim();
		String waypointsPattern = "roygbv";

		System.out.printf( "Part A: %d%n", partA( waypointsPattern, program ) );
		System.out.printf( "Part B: %d%n", partB( waypointsPattern, program ) );
	}

	private static int partA( String waypointsPattern, String program ) {
		int totalDistance = 0;
		char current = 'r';

		for ( int i = 0; i < program.length(); i++ ) {
			char next = program.charAt( i );

			int currentDistance = countStepsForNextWaypoint( waypointsPattern, current, next );
//			System.out.printf("Current: %s, Next: %s, Distance: %d%n", current, next, currentDistance);

			totalDistance += currentDistance;
			current = next;
		}
		return totalDistance;
	}

	private static int partB( String waypointsPattern, String program ) {
		String rearrangedWaypointsPattern = waypointsPattern.charAt( 0 )
				+ new StringBuilder( waypointsPattern.substring( 1 ) ).reverse().toString();

		Map<Character, Long> counts = program.chars()
				.mapToObj( c -> (char) c )
				.collect( Collectors.groupingBy( id -> id, Collectors.counting() ) );

		char current = 'r';
		int totalDistance = 0;
		for ( char next : rearrangedWaypointsPattern.toCharArray() ) {
			long count = counts.getOrDefault( next, 0L );
			if ( count > 0 ) {
				totalDistance += countStepsForNextWaypoint( waypointsPattern, current, next )
						+ ( (int) count - 1 ) * countStepsForNextWaypoint( waypointsPattern, next, next );
				current = next;
			}
		}
		return totalDistance;
	}

	private static int countStepsForNextWaypoint( String waypointsPattern, char current, char next ) {
		int indexOfCurrent = waypointsPattern.indexOf( current );
		int indexOfNext = waypointsPattern.indexOf( next );
		if ( indexOfNext > indexOfCurrent ) {
			return indexOfNext - indexOfCurrent;
		}
		return waypointsPattern.length() - indexOfCurrent + indexOfNext;
	}
}
