package PuzzleTwo;

import java.io.IOException;
import java.util.List;

import utils.FileToList;

public class PuzzleTwo implements FileToList
{
  public static void main(String[] args) throws IOException
  {
    getSolution();
  }

  public static void getSolution() throws IOException
  {
    List<String> lines = new PuzzleTwo().getFileContentAsStringList("PuzzleTwo");
    // join all lines in case the input is split across lines
    String raw = String.join("", lines).trim();
    // program should be a sequence of the letters r,o,y,g,b,v — be permissive and
    // keep only those characters (in lower case) so the file may contain trailing
    // newlines or accidental whitespace.
    StringBuilder sb = new StringBuilder();
    for (char ch : raw.toLowerCase().toCharArray())
    {
      if ("roygbv".indexOf(ch) >= 0)
      {
        sb.append(ch);
      }
    }
    String program = sb.toString();
    if (program.isEmpty())
    {
      System.out.println("No valid program found in puzzle input (expected letters r,o,y,g,b,v).");
      return;
    }

    long part1 = computeDistance(program);
    long part2 = computeMaxDistanceByRearranging(program);

    System.out.println("Part 1: " + part1);
    System.out.println("Part 2: " + part2);
  }

  // compute distance when following program in given order
  private static long computeDistance(String program)
  {
    String cycle = "roygbv";
    int cur = 0; // start at 'r' -> index 0
    long total = 0L;
    for (char c : program.toCharArray())
    {
      int target = cycle.indexOf(c);
      if (target < 0)
      {
        continue; // skip unknown chars (shouldn't happen)
      }
      int dist = (target - cur + 6) % 6;
      if (dist == 0)
      {
        dist = 6;
      }
      total += dist;
      cur = target;
    }
    return total;
  }

  // compute maximum possible distance by greedily choosing at each step the remaining
  // instruction that yields the largest forward distance from the current waypoint
  private static long computeMaxDistanceByRearranging(String program)
  {
    String cycle = "roygbv";
    int[] counts = new int[6];
    for (char c : program.toCharArray())
    {
      int idx = cycle.indexOf(c);
      if (idx >= 0) counts[idx]++;
    }
    int cur = 0; // start at 'r'
    long total = 0L;
    int remaining = program.length();
    while (remaining > 0)
    {
      int bestIdx = -1;
      int bestDist = -1;
      for (int i = 0; i < 6; i++)
      {
        if (counts[i] <= 0) continue;
        int dist = (i - cur + 6) % 6;
        if (dist == 0) dist = 6;
        if (dist > bestDist)
        {
          bestDist = dist;
          bestIdx = i;
        }
      }
      if (bestIdx < 0)
      {
        break; // no instructions left (shouldn't happen)
      }
      counts[bestIdx]--;
      remaining--;
      total += bestDist;
      cur = bestIdx;
    }
    return total;
  }
}
