package PuzzleFour;

import java.io.IOException;
import java.util.List;

import utils.FileToList;

public class PuzzleFour
    implements FileToList
{
  private static final char PLACEHOLDER = '?';
  private static final String COLOR_CHARACTERS = "roygbv";

  public static void main( String[] args ) throws IOException
  {
    List<String> puzzleLines = new PuzzleFour().getFileContentAsStringList( "PuzzleFour" );
    System.out.println( "Result is: " + getCounter( puzzleLines ) );
    System.out.println( "Result Part Two is: " + getCombinedPatternLength( puzzleLines ) );
  }

  /**
   * Reads the PuzzleFour puzzle input and returns the counter over all lines.
   */
  public static long getCounter() throws IOException
  {
    return getCounter( new PuzzleFour().getFileContentAsStringList( "PuzzleFour" ) );
  }

  /**
   * Sums the pattern length of every puzzle line. Lines without a placeholder
   * contribute the length of their shortest repeatable pattern as well.
   */
  public static long getCounter( List<String> puzzleLines )
  {
    long counter = 0;
    for ( String line : puzzleLines )
    {
      int temp = getPatternLength( line );
      counter += temp;
      System.out.println("Temp: " + temp);
    }
    return counter;
  }

  /**
   * Reads the PuzzleFour puzzle input, builds one combined string from all
   * lines and returns the length of the shortest pattern that tiles it.
   */
  public static int getCombinedPatternLength( List<String> puzzleLines )
  {
    return getPatternLength( buildCombinedString( puzzleLines ) );
  }

  /**
   * Builds one string that contains all puzzle lines in one, in their order
   * in the input file. The string is trimmed of every whitespace character
   * it might contain, so it holds only color characters and placeholders.
   */
  public static String buildCombinedString( List<String> puzzleLines )
  {
    if ( puzzleLines == null )
    {
      return "";
    }

    StringBuilder combined = new StringBuilder();
    for ( String line : puzzleLines )
    {
      if ( line == null )
      {
        continue;
      }
      combined.append( line );
    }
    return combined.toString().trim().replaceAll( "\\s+", "" );
  }

  /**
   * Returns the length of the shortest pattern that tiles the whole line after
   * every placeholder is replaced by a color character. The last repetition of
   * the pattern may be cut off at the end of the line. Characters that are
   * neither color characters nor placeholders replace no placeholder and never
   * become part of a pattern. An empty line contributes 0.
   */
  public static int getPatternLength( String line )
  {
    if ( line == null )
    {
      return 0;
    }

    char[] chars = toPuzzleCharacters( line );
    if ( chars.length == 0 )
    {
      return 0;
    }

    for ( int length = 1;
        length <= chars.length;
        length++ )
    {
      if ( tiles( chars, length ) )
      {
        return length;
      }
    }
    return chars.length;
  }

  /**
   * Reduces the line to its puzzle characters, keeping only color characters
   * and placeholders. Line endings and other stray characters are dropped, so
   * they replace no placeholder and never become pattern characters.
   */
  private static char[] toPuzzleCharacters( String line )
  {
    StringBuilder puzzleCharacters = new StringBuilder( line.length() );
    for ( int i = 0;
        i < line.length();
        i++ )
    {
      char current = line.charAt( i );
      if ( current == PLACEHOLDER || isColorCharacter( current ) )
      {
        puzzleCharacters.append( current );
      }
    }
    return puzzleCharacters.toString().toCharArray();
  }

  private static boolean isColorCharacter( char character )
  {
    return COLOR_CHARACTERS.indexOf( character ) >= 0;
  }

  /**
   * Returns true if the line is the pattern of the given length repeated from
   * the first character to the end, where the last repetition may be cut off.
   * A pattern slot is fixed by the first color character that lands on it; a
   * placeholder is replaced by the color character of its slot, and a slot
   * that no color character pins is replaced by any color character.
   */
  private static boolean tiles( char[] chars,
      int length )
  {
    char[] pattern = new char[ length ];
    for ( int i = 0;
        i < chars.length;
        i++ )
    {
      int slot = i % length;
      if ( chars[ i ] == PLACEHOLDER )
      {
        continue;
      }
      if ( pattern[ slot ] == 0 )
      {
        pattern[ slot ] = chars[ i ];
      }
      else if ( pattern[ slot ] != chars[ i ] )
      {
        return false;
      }
    }
    return true;
  }
}