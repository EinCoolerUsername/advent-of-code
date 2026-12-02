package PuzzleOne;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import utils.FileToList;

public class PuzzleOne
    implements FileToList
{
  public static void main( String[] args ) throws IOException
  {
    getSolution();
  }


  public static void getSolution() throws IOException
  {
    List<String> puzzleList = new PuzzleOne().getFileContentAsStringList( "PuzzleOne" );
    Map<String, Integer> puzzleMap = new HashMap<String, Integer>();
    puzzleList.forEach( line ->
    {
      if (puzzleMap.containsKey(line))
      {
        puzzleMap.put(line, puzzleMap.get(line) + 1);
      }
      else
      {
        puzzleMap.put(line, 1);
      }
    });
    printReults(puzzleMap,true);
    printReults(puzzleMap,false);
    // Result first -> 183804900
    // Result second ->
  }

  public static void printReults(Map<String, Integer> keyMap,boolean mostCommon)
  {
    List<String> top3 = getKeys( keyMap, mostCommon);
    int sum = 0;
    for (String key : top3)
    {
      if(sum == 0)
      {
        sum = Integer.parseInt( key );
      }
      else
      {
        sum *= Integer.parseInt( key );
      }
    }
    System.out.println("Result is: " + sum);
  }

  /**
   * Return up to three keys from the map which have the highest integer values.
   * Ties are broken by the key's natural ordering to keep the result deterministic.
   */
  public static List<String> getKeys(Map<String, Integer> map, boolean mostCommon)
  {
    if (mostCommon)
    {
      return map.entrySet().stream()
          .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()) )
          .limit(3)
          .map(Map.Entry::getKey)
          .collect(Collectors.toList());
    }
    else
    {
      return map.entrySet().stream()
          .sorted((e1, e2) -> Integer.compare(e1.getValue(), e2.getValue()) )
          .limit(3)
          .map(Map.Entry::getKey)
          .collect(Collectors.toList());
    }
  }

}
