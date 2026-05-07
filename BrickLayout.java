import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class BrickLayout {

    private ArrayList<Brick> bricks;
    private boolean[][] grid;
    private int droppedBricks = 0;


    public BrickLayout(String inputFile) {
        ArrayList<String> fileData = getFileData(inputFile);
        bricks = new ArrayList<Brick>();
        for (String line : fileData) {
            String[] points = line.split(",");
            int start = Integer.parseInt(points[0]);
            int end = Integer.parseInt(points[1]);
            Brick b = new Brick(start, end);
            bricks.add(b);
        }
        grid = new boolean[30][40];
    }

    public boolean[][] getGrid() {
        return grid;
    }

    public void dropOneBrick() {
            int highPoint = highestPoint(grid, bricks.get(droppedBricks).getStart(), bricks.get(droppedBricks).getEnd());
            for (int i = bricks.get(droppedBricks).getStart(); i < bricks.get(droppedBricks).getEnd() + 1; i++) {
                grid[highPoint + 1][i] = true;
        }

        droppedBricks++;
    }

    public void droppingBricks(int droppedRows){
        boolean[] stoppedBricks = new boolean[bricks.size()];
        for(int r = 0; r < grid.length; r++){
            for (int c = 0; c < grid[0].length; c++){
                grid[r][c] = false;
            }
        }
        int[][] brickCurrentPositions = new int[bricks.size()][3];
       for(int r = 0; r < brickCurrentPositions.length; r++){
               brickCurrentPositions[r][0] = bricks.get(r).getStart();
               brickCurrentPositions[r][1] = bricks.get(r).getEnd();
               brickCurrentPositions[r][2] = -2 * r;

       }
       for(int i = 1; i <= droppedRows; i++) {
           for (int r = 0; r < brickCurrentPositions.length; r++) {
               boolean overlap = false;
               for(int z = 0; z <= r; z++){
                   if(goingToBeOverlap(brickCurrentPositions[r], brickCurrentPositions[z])){
                       overlap = true;
                   }
               }
               if (brickCurrentPositions[r][2] >= grid.length - 1){
                   overlap = true;
               }
               if(overlap){
                   stoppedBricks[r] = true;
               }
               if(!overlap && stoppedBricks[r] == false){
                   brickCurrentPositions[r][2]++;
               }
           }
       }
       for(int[] brick : brickCurrentPositions){
           for(int l = brick[0]; l <= brick[1]; l++){
               if(brick[2] >= 0) {
                   grid[brick[2]][l] = true;
               }
           }
       }
    }

    public static boolean goingToBeOverlap(int[] brick1, int[] brick2){
        boolean[] positions1 = new boolean[40];
        boolean[] positions2 = new boolean[40];
        for(int i = brick1[0]; i <= brick1[1]; i++){
            positions1[i] = true;
        }
        for(int i = brick2[0]; i <= brick2[1]; i++){
            positions2[i] = true;
        }
        for(int i = 0; i < 40; i++){
            if(positions1[i] && positions2[i]){
                if(brick1[2] + 1 == brick2[2]){
                    return true;
                }
            }
        }


        return false;
    }



    public int getDroppedBricks() {
        return droppedBricks;
    }

    private static int highestPoint(boolean[][] layout, int start, int end) {
        int highPoint = -1;
        int index = 0;
        for (boolean[] row : layout) {
            boolean containsTrue = false;
            for (int i = start; i <= end; i++) {
                if (row[i]) {
                    containsTrue = true;
                }
            }
            if (containsTrue) {
                highPoint = index;
            }
            index++;
        }
        return highPoint;
    }

    public ArrayList<String> getFileData(String fileName) {
        File f = new File(fileName);
        Scanner s = null;
        try {
            s = new Scanner(f);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            System.exit(1);
        }
        ArrayList<String> fileData = new ArrayList<String>();
        while (s.hasNextLine())
            fileData.add(s.nextLine());

        return fileData;
    }
}