class Solution {
    public int findCenter(int[][] edges) {
        int element = 0;
        for(int j = 0; j < 2; j++) {
            if(edges[0][0] == edges[1][j]) element = edges[0][0];
            else if(edges[0][1] == edges[1][j]) element = edges[0][1];
        }
        // boolean vis[] = new boolean[edges.length];
        // vis[0] == true;
        // vis[1] == true;
        // for(int i = 2; i < edges.length; i++) {
        //     for(int j = 0; j < 2; j++) {
        //         if(!vis && element == edges[i][j]) vis[i] == true;
        //     }
        // }

        // for(int i = 0; i < vis.length; i++) {
        //     if(!vis) return 
        // }

        return element;
    }
}