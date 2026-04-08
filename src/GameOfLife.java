public class GameOfLife {
    boolean[][] currentgen;
    boolean[][] nextgen;
    int width;
    int height;
    int generation;
    
    public GameOfLife(int width, int height) {
        this.width = width;
        this.height = height;
        currentgen = new boolean[height][width];
        nextgen = new boolean[height][width];
        seed();
        generation = 0;
    }
    public void seed() {
        // each cell has a 30% chance of starting out alive
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                currentgen[i][j] = Math.random() < 0.1;
            }
        }
    }
    public void tick() {
        for(int i = 0; i < height; i++) {
            for(int j = 0; j < width; j++) {
                int liveNeighbors = countLiveNeighbors(i, j);
                if(liveNeighbors<2 || liveNeighbors>3){
                    nextgen[i][j]= false;
                }
                else if (liveNeighbors==3){
                    nextgen[i][j]= true;
                }
                else {
                    nextgen[i][j]= currentgen[i][j];
                }
            }
        }
        swap();
        generation++;        
    }

    // implement this cleaner at some point
    // |<-
    private int countLiveNeighbors(int row, int col){
        
        int nRows=height;
        int nCols=width;
        int up=checkbounds(row-1, nRows);
        int down=checkbounds(row+1, nRows);
        int left=checkbounds(col-1, nCols);
        int right=checkbounds(col+1, nCols);
        int N=currentgen[up][col] ? 1 : 0;
        int S=currentgen[down][col] ? 1 : 0;
        int E=currentgen[row][right] ? 1 : 0;
        int W=currentgen[row][left] ? 1 : 0;
        int NE=currentgen[up][right] ? 1 : 0;
        int NW=currentgen[up][left] ? 1 : 0;
        int SE=currentgen[down][right] ? 1 : 0;
        int SW=currentgen[down][left] ? 1 : 0;
        return N + S + E + W + NE + NW + SE + SW;
    }

    private int checkbounds(int index, int max) {
        if (index < 0 || index >= max) return (index+max) % max;
        return index;
    }
    // |<-
    
    private void swap() {
        boolean[][] temp = currentgen;
        currentgen = nextgen;
        nextgen = temp;
    }
    
    public boolean[][] getGrid() {
        return currentgen;
    }
    
    public int getGeneration() {
        return generation;
    }
    public void setGeneration(int generation) {
        this.generation = generation;
    }
    public int getHeight() {
        return height;
    }
    public int getWidth() {
        return width;
    }
    public boolean isAlive(int i, int j){
        return currentgen[i][j];
    }
}
