import java.io.*;
import java.util.*;

public class A8 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine().trim());

        String[] lines = new String[n];
        String[] names = new String[n];
        String[] times = new String[n];

        for (int i = 0; i < n; i++) {
            lines[i] = br.readLine().trim();
            StringTokenizer st = new StringTokenizer(lines[i]);
            names[i] = st.nextToken();
            st.nextToken();
            st.nextToken();
            st.nextToken();
            st.nextToken();
            st.nextToken();
            times[i] = st.nextToken();
        }

        for (int i = 1; i < n; i++) {
            String tmpLine = lines[i];
            String tmpName = names[i];
            String tmpTime = times[i];

            int j = i - 1;
            while (j >= 0) {
                int nameCmp = names[j].compareTo(tmpName);

                boolean shouldShift = false;

                if (nameCmp > 0) {
                    shouldShift = true;
                } else if (nameCmp == 0) {
                    int timeCmp = times[j].compareTo(tmpTime);
                    if (timeCmp < 0) {
                        shouldShift = true;
                    }
                }

                if (shouldShift) {
                    lines[j + 1] = lines[j];
                    names[j + 1] = names[j];
                    times[j + 1] = times[j];
                    j--;
                } else {
                    break;
                }
            }

            lines[j + 1] = tmpLine;
            names[j + 1] = tmpName;
            times[j + 1] = tmpTime;
        }

        for (int i = 0; i < n; i++) {
            out.println(lines[i]);
        }

        out.flush();
    }
}