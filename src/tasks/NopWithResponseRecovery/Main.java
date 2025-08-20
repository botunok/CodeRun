package tasks.NopWithResponseRecovery;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;


public class Main {

    private static int maxSequenceLength=0;
    private static String maxSequence="";
    private static int [] strMass1;
    private static int [] strMass2;
    private static int N=0;
    private static int M=0;

    public static int findFirstMatch(int elStartNumber,int element) {
        for (int j = elStartNumber; j < M; j++) {
            if(element==strMass2[j]){
                return j;
            }
        }
        return -1;
    }

    public static int findSequence(int elStartNumber1,int elStartNumber2, String sequence, int sequenceLength){
        int elNum=-1;
        for (int j = elStartNumber1; j < N; j++) {

            elNum=findFirstMatch(elStartNumber2,strMass1[j]);


            if(elNum==-1){
                //return elStartNumber2;
            }else {
                sequence = sequence + " " + strMass1[j];

                sequenceLength++;
                elStartNumber2=elNum;
                //System.out.println(sequence);
                //System.out.println("j= "+j );
                //System.out.println("elNum= "+elNum );
                //System.out.println(" strMass1[j]= "+ strMass1[j] );

                //System.out.println();
                if (sequenceLength > maxSequenceLength) {
                    maxSequenceLength = sequenceLength;
                    maxSequence = sequence.trim();
                    System.out.println(sequence);
                }
                findSequence(j+1,elNum+1,sequence,sequenceLength);
                //sequence = "";
                //sequenceLength = 0;
            }

        }

        return 0;

    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));


        String[] dimensions1 = reader.readLine().split(" ");
        N = Integer.parseInt(dimensions1[0]);
        String line1 = reader.readLine();

        strMass1 = new int[N];
        for (int j = 0; j < N; j++) {
            strMass1[j] = Integer.parseInt(line1.split(" ")[j]);
        }


        String[] dimensions2 = reader.readLine().split(" ");
        M = Integer.parseInt(dimensions2[0]);
        String line2 = reader.readLine();

        strMass2 = new int[M];
        for (int j = 0; j < M; j++) {
            strMass2[j] = Integer.parseInt(line2.split(" ")[j]);
        }
        String maxString="";
        int maxLength=0;
        for (int j = 0; j < N; j++) {
            findSequence(j, 0, "", 0);
        }

        System.out.println(maxSequence);
       // System.out.println(maxSequenceLength);

        reader.close();
        writer.close();
    }

}
