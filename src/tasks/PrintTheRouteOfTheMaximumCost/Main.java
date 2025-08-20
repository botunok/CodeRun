package tasks.PrintTheRouteOfTheMaximumCost;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {

    public static class Point {
        String way="";
        int cost=0;

        public String getWay(){
            return way;
        }

        public int getCost(){
            return cost;
        }

        public Point(String way, int cost) {
            this.way=way;
            this.cost=cost;
        }

    }


    public static void main(String[] args) throws IOException {
        // Создаем BufferedReader для чтения входных данных
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        // Создаем BufferedWriter для записи выходных данных
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // Чтение размеров таблицы
        String[] dimensions = reader.readLine().split(" ");
        int N = Integer.parseInt(dimensions[0]);
        int M = Integer.parseInt(dimensions[1]);

        // Чтение таблицы
        Integer[][] grid = new Integer[N][M];
        for (int i = 0; i < N; i++) {
            String[] line = reader.readLine().split(" ");
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(line[j]);
            }
        }
        Point[][] list=new Point[N][M];



        list[0][0]=new Point("",grid[0][0]);

        for (int j = 1; j < M; j++) {
            list[0][j] =new Point(list[0][j - 1].getWay()+" R",list[0][j - 1].getCost() + grid[0][j]);
        }


        // Заполнение первого столбца
        for (int i = 1; i < N; i++) {
            list[i][0] =new Point(list[i - 1][0].getWay()+" D", list[i - 1][0].getCost() + grid[i][0]);
        }

        // Заполнение остальных клеток
        for (int i = 1; i < N; i++) {
            for (int j = 1; j < M; j++) {
                if(list[i - 1][j].getCost()> list[i][j - 1].getCost()) {
                    list[i][j] = new Point(list[i - 1][j].getWay() + " D", list[i - 1][j].getCost() + grid[i][j]);
                }else{
                    list[i][j] = new Point(list[i][j - 1].getWay() + " R", list[i][j - 1].getCost() + grid[i][j]);
                }
            }
        }

        // Минимальный вес еды для достижения правого нижнего угла
        //writer.write(String.valueOf(dp[N - 1][M - 1]));
        String way="";
        if (!list[N - 1][M - 1].getWay().isEmpty()) {
            way = list[N - 1][M - 1].getWay().substring(1);
        }

        System.out.println(list[N - 1][M - 1].getCost());
        System.out.println(way);
        // Закрываем потоки ввода-вывода
        reader.close();
        writer.close();
    }

}
