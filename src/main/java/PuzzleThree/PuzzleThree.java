package PuzzleThree;

import java.io.IOException;

import utils.FileToList;

public class PuzzleThree
    implements FileToList
{

  private final char TREECHAR = '#';
  public static void main( String[] args ) throws IOException
  {
    PuzzleThree puzzle = new PuzzleThree();
    char[][] map = puzzle.toCharMatrix( puzzle.getFileContentAsStringList( "PuzzleThree" ) );
    puzzle.getSolutionImproved( map );
    puzzle.getSolutionAnyRotation( map );
  }

  public void getSolution( char[][] map )
  {
    int countSquares = 0;
    for ( int rowCount = 0;
        rowCount < map.length - 2;
        rowCount++ )
    {
      for ( int columnCount = 0;
          columnCount < map[ rowCount ].length - 2;
          columnCount++ )
      {
        if ( map[ rowCount ][ columnCount ] != TREECHAR )
        {
          continue;
        }
        for ( int i = columnCount + 1;
            i < map[ rowCount ].length - 1;
            i++ )
        {
          if ( map[ rowCount ].length - 1 < ( columnCount + i ) || map[ rowCount ][ columnCount + i ] != TREECHAR )
          {
            continue;
          }
          if ( map.length - 1 < ( rowCount + i ) || map[ rowCount + i ][ columnCount ] != TREECHAR )
          {
            continue;
          }
          if ( ( map.length - 1 < ( rowCount + i ) || map[ rowCount + i ].length - 1 < ( columnCount + i ) )
              || map[ rowCount + i ][ columnCount + i ] != TREECHAR )
          {
            continue;
          }

          countSquares++;
        }
      }
    }
    System.out.println( "Part 1: " + countSquares );
  }

  /**
   * Improved implementation of the same task as getSolution:
   * Counts all squares (of any size >= 2) whose four corner characters are
   * the treeChar ('#').
   *
   * Improvements over the original getSolution():
   * - Explicitly requires the top-left corner to be a tree before attempting
   * further checks (same as the original but done earlier).
   * - Computes a safe maximum size for a square at a given top-left so we
   * never index rows beyond map.length.
   * - For each candidate size checks the target bottom row's length before
   * indexing to safely handle jagged rows (rows with different lengths).
   * - Avoids fragile loop bounds that mixed row/column lengths; behavior is
   * clear and easy to reason about.
   * - Only checks the four corner positions (matching the original intent);
   * if you need filled squares (all interior cells), the method can be
   * extended but will be more expensive.
   *
   * The method prints the same output line as getSolution so it can be used
   * as a drop-in replacement for diagnostic runs.
   */
  public void getSolutionImproved( char[][] map )
  {
    int countSquares = 0;


    for ( int row = 0;
        row < map.length;
        row++ )
    {
      for ( int col = 0;
          col < map[ row ].length;
          col++ )
      {
        // Require top-left corner to be a tree. This short-circuits many
        // positions early and matches the original method's intent.
        if ( map[ row ][ col ] != TREECHAR )
        {
          continue;
        }

        // The maximum square size (offset) that stays within the number of
        // rows and within the top row's remaining columns. We use offsets s
        // where a square of size (s+1) has corners at (row,col) and
        // (row+s,col+s).
        int maxOffset = Math.min( map.length - row - 1, map[ row ].length - col - 1 );

        // Try every possible square size (offset) from 1 .. maxOffset.
        for ( int s = 1;
            s <= maxOffset;
            s++ )
        {
          // Before indexing into the bottom row, ensure that bottom row
          // exists (it does because of maxOffset) and that it has enough
          // columns for 'col' and 'col + s'. Rows can be jagged, so we must
          // check map[row + s].length explicitly.
          int bottomRow = row + s;
          if ( map[ bottomRow ].length <= col || map[ bottomRow ].length <= col + s )
          {
            // bottom row doesn't have the required columns for this size;
            // skip this size. Do NOT break: a larger s might land on a
            // different bottom row that does have enough columns.
            continue;
          }

          // Now safe to index all four corners.
          if ( map[ row ][ col + s ] == TREECHAR && // top-right
              map[ bottomRow ][ col ] == TREECHAR && // bottom-left
              map[ bottomRow ][ col + s ] == TREECHAR ) // bottom-right
          {
            countSquares++;
          }
        }
      }
    }

    System.out.println( "Part 1: " + countSquares );
  }

  /**
   * Counts all squares whose four corner cells are trees, at any rotation
   * (including axis-aligned ones), and prints the result as "Part 2".
   *
   * Approach: a square is defined by an ordered pair of adjacent corners A and
   * B. Rotating the side vector (dRow, dCol) from A to B by 90 degrees
   * counter-clockwise gives (-dCol, dRow), so the two remaining corners are
   *   C = A + (-dCol, dRow) and D = B + (-dCol, dRow).
   * Both endpoints are rotated by the SAME vector: the quadrilateral A-B-D-C
   * then has two parallel sides of equal length joined at right angles, hence
   * it is a square. (Rotating A and B in opposite directions yields a general
   * parallelogram, not a square.)
   *
   * Uniqueness: all four sides of a square reach it (A->B, B->D, D->C, C->A).
   * The two guards below keep exactly one of those four iterations: the side
   * that starts at the lexicographically smallest corner (row first, then
   * column) and runs "upward" from it. So each square is counted exactly once.
   *
   * The four corners are distinct: (dRow, dCol) != (0, 0) because B differs
   * from A, and a 90-degree rotation of a non-zero vector is non-zero, so no
   * corner coincides with another.
   *
   * Rows may be jagged; every index is bounds-checked before use.
   */
  public void getSolutionAnyRotation( char[][] map )
  {
    int countSquares = 0;

    for ( int aRow = 0;
        aRow < map.length;
        aRow++ )
    {
      for ( int aCol = 0;
          aCol < map[ aRow ].length;
          aCol++ )
      {
        if ( map[ aRow ][ aCol ] != TREECHAR )
        {
          continue;
        }

        for ( int bRow = 0;
            bRow < map.length;
            bRow++ )
        {
          for ( int bCol = 0;
              bCol < map[ bRow ].length;
              bCol++ )
          {
            // B must be a tree and differ from A.
            if ( map[ bRow ][ bCol ] != TREECHAR || ( bRow == aRow && bCol == aCol ) )
            {
              continue;
            }

            // Keep only one traversal direction per square.
            if ( bRow < aRow || ( bRow == aRow && bCol < aCol ) )
            {
              continue;
            }

            // Rotate the side vector by 90 degrees counter-clockwise.
            int dRow = bRow - aRow;
            int dCol = bCol - aCol;

            // Remaining corners: A + (-dCol, dRow) and B + (-dCol, dRow).
            int cRow = aRow - dCol;
            int cCol = aCol + dRow;
            int dFinalRow = bRow - dCol;
            int dFinalCol = bCol + dRow;

            // A must be the lexicographically smallest corner of the square,
            // otherwise this square is counted from another side as well.
            if ( cRow < aRow || ( cRow == aRow && cCol < aCol ) )
            {
              continue;
            }
            if ( dFinalRow < aRow || ( dFinalRow == aRow && dFinalCol < aCol ) )
            {
              continue;
            }

            if ( !isTree( map, cRow, cCol ) || !isTree( map, dFinalRow, dFinalCol ) )
            {
              continue;
            }

            countSquares++;
          }
        }
      }
    }

    System.out.println( "Part 2: " + countSquares );
  }

  /**
   * Returns true if the given position exists in the (possibly jagged) map and
   * holds the tree character.
   */
  private boolean isTree( char[][] map,
      int row,
      int col )
  {
    return row >= 0 && row < map.length && col >= 0 && col < map[ row ].length && map[ row ][ col ] == TREECHAR;
  }
}
