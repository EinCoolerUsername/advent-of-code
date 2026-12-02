package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public interface FileToList
{

  default List<String> getFileContentAsStringList(String puzzleFolder) throws IOException
  {
    // puzzleFolder is the package/folder name (e.g. "PuzzleOne" or "com.example.PuzzleTwo").
    // Resolve to the source file under src/main/java/<package-path>/puzzleInput.txt
    String folderPath = puzzleFolder.replace('.', File.separatorChar);
    Path fileToRead = Paths.get("src", "main", "java").resolve(folderPath).resolve("puzzleInput.txt");
    return Files.readAllLines(fileToRead);
  }
}
