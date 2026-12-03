package Day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Solution {

	public static void main( String[] args ) throws IOException {

		List<String> ids = Files.readAllLines( Paths.get( "src/2026/Day1/input.txt" ) );

		Map<String, Long> counts = ids.stream()
				.collect( Collectors.groupingBy( id -> id, Collectors.counting() ) );

		List<Map.Entry<String, Long>> top3 = sortedEntries( counts, SortOrder.DESC );
		List<Map.Entry<String, Long>> bottom3 = sortedEntries( counts, SortOrder.ASC );

		System.out.printf( "Part A: %d%n", multiplyIds( top3 ) );
		System.out.printf( "Part B: %d%n", multiplyIds( bottom3 ) );
	}

	private static List<Map.Entry<String, Long>> sortedEntries( Map<String, Long> counts, SortOrder order ) {
		Comparator<Map.Entry<String, Long>> comparator = Map.Entry.comparingByValue();
		if ( order == SortOrder.DESC ) {
			comparator = comparator.reversed();
		}

		return counts.entrySet().stream()
				.sorted( comparator )
				.limit( 3 )
				.toList();
	}

	private static Long multiplyIds( List<Map.Entry<String, Long>> ids ) {
		return ids.stream()
				.map( Map.Entry::getKey )
				.mapToLong( Long::parseLong )
				.reduce( 1L, ( a, b ) -> a * b );
	}

	enum SortOrder {
		ASC,
		DESC
	}
}
