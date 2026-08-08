package loader;
import java.io.*;
import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import model.State;

import java.util.List;
import java.util.ArrayList;

public class ExcelSheetLoader {
    public List<State> ObjectCreatorTheGod() throws Exception{
        List<State> listOfSteps = new ArrayList<>();
            BufferedReader br = new BufferedReader(
                    new FileReader("/home/prabhav/GreedIsland/jlr/AutoTechnicalBridge/resource/Runbook_PCS - Sheet1.csv")
            );
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] rows = line.split("```@``");
                System.out.println(" \n");
               // System.out.println(rows[0]);
                String[] cols = rows[0].split("``~``");
                
                        for (int i = 0; i < cols.length; i++) {
                            cols[i] = cols[i].trim();
                            if (cols[i].startsWith(",")) {
                                cols[i] = cols[i].substring(1);
                            }
                        }

                State s = new State(cols[0],cols[1],cols[2],cols[3],cols[4],cols[5],cols[6],cols[7],Integer.parseInt(cols[8]),"","",0);
              /*System.out.println(cols[0] = cols[0].startsWith(",") ? cols[0].substring(1) : cols[0]);
                System.out.println(cols[1] = cols[1].startsWith(",") ? cols[1].substring(1) : cols[1]);
                System.out.println(cols[2] = cols[2].startsWith(",") ? cols[2].substring(1) : cols[2]);
                System.out.println(cols[3] = cols[3].startsWith(",") ? cols[3].substring(1) : cols[3]);
                System.out.println(cols[4] = cols[4].startsWith(",") ? cols[4].substring(1) : cols[4]);
                System.out.println(cols[5] = cols[5].startsWith(",") ? cols[5].substring(1) : cols[5]);
                System.out.println(cols[6] = cols[6].startsWith(",") ? cols[6].substring(1) : cols[6]);
                System.out.println(cols[7] = cols[7].startsWith(",") ? cols[7].substring(1) : cols[7]);
                System.out.println(cols[8] = cols[8].startsWith(",") ? cols[8].substring(1) : cols[8]);               
                */
                 listOfSteps.add(s);
                
            }
          //  System.out.println(listOfSteps);

            br.close();
            return listOfSteps;
    }
}
