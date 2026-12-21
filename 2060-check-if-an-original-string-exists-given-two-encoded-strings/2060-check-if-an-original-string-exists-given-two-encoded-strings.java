class Solution {
    String a, b;
    boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        visited = new boolean[a.length() + 1][b.length() + 1][2001];

        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int d) {
        if (i == a.length() && j == b.length())
            return d == 0;

        if (visited[i][j][d + 1000])
            return false;

        visited[i][j][d + 1000] = true;

        if (d <= 0) {
            int num = 0;
            for (int k = i; k < a.length() &&
                    Character.isDigit(a.charAt(k)); k++) {
                num = num * 10 + a.charAt(k) - '0';

                if (dfs(k + 1, j, d + num))
                    return true;
            }
        }

        if (d >= 0) {
            int num = 0;
            for (int k = j; k < b.length() &&
                    Character.isDigit(b.charAt(k)); k++) {
                num = num * 10 + b.charAt(k) - '0';

                if (dfs(i, k + 1, d - num))
                    return true;
            }
        }

        if (d < 0 && i < a.length() &&
                Character.isLetter(a.charAt(i)))
            return dfs(i + 1, j, d + 1);

        if (d > 0 && j < b.length() &&
                Character.isLetter(b.charAt(j)))
            return dfs(i, j + 1, d - 1);

        if (d == 0 && i < a.length() && j < b.length()
                && Character.isLetter(a.charAt(i))
                && a.charAt(i) == b.charAt(j))
            return dfs(i + 1, j + 1, 0);

        return false;
    }
}