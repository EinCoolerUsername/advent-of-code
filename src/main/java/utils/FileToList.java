package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public interface FileToList
{

  default List<String> getFileContentAsStringList(String puzzleFolder) throws IOException
  {
    // Attempt to load the resource from src/main/resources (classpath) first.
    // Resources should be placed at: src/main/resources/<puzzleFolder>/puzzleInput.txt
    String resourcePath = puzzleFolder + "/puzzleInput.txt";
    InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath);
    if (in != null)
    {
      try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)))
      {
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null)
        {
          lines.add(line);
        }
        return lines;
      }
    }

    // Fallback for running from source: try the old location under src/main/java/<package-path>/puzzleInput.txt
    String folderPath = puzzleFolder.replace('.', File.separatorChar);
    Path fileToRead = Paths.get("src", "main", "java").resolve(folderPath).resolve("puzzleInput.txt");
    if (Files.exists(fileToRead))
    {
      return Files.readAllLines(fileToRead);
    }

    throw new IOException("puzzleInput.txt not found for folder '" + puzzleFolder + "'. Expected resource: '" + resourcePath + "' or file: '" + fileToRead.toString() + "'.");
  }

  /**
   * Convert a list of strings into a 2D char array where each row is the
   * char[] representation of the corresponding string. Rows may have
   * different lengths (jagged array).
   */
  default char[][] toCharMatrix(List<String> lines)
  {
    if (lines == null)
    {
      throw new IllegalArgumentException("lines must not be null");
    }

    char[][] matrix = new char[lines.size()][];
    for (int i = 0; i < lines.size(); i++)
    {
      String s = lines.get(i);
      matrix[i] = (s == null) ? new char[0] : s.toCharArray();
    }
    return matrix;
  }

  /**
   * Overload for an array of strings.
   */
  default char[][] toCharMatrix(String[] lines)
  {
    if (lines == null)
    {
      throw new IllegalArgumentException("lines must not be null");
    }
    return toCharMatrix(Arrays.asList(lines));
  }
}
