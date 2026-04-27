package APRIORI;

import java.sql.*;
import java.util.*;

class DB_helper{
    public static List<Set<String>> getTransaction() throws Exception{
        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "rudra";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(url,user,password);

        Statement s = conn.createStatement();
        ResultSet rs = s.executeQuery("SELECT * FROM Transaction_DB;");

        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        List<Set<String>> transactions = new ArrayList<>();

        while (rs.next()){

            Set<String> transaction = new HashSet<>();

            for (int i=1;i<=columnCount;i++){
                String val = rs.getString(i);
                if (val != null && !val.equals("0")){
                    transaction.add(meta.getColumnName(i));
                }
            }
            transactions.add(transaction);
        }
        s.close();
        conn.close();

        return transactions;
    }
}

class Apriori {

    public static List<Set<Set<String>>> apriori(List<Set<String>> D , int min_sup){

        List<Set<Set<String>>> L = new ArrayList<>();
        Set<Set<String>> L1 = generateL1(D,min_sup);
        L.add(L1); // L1 at index 0

        int k = 1; // Go for L2 now

        while(!L.get(k-1).isEmpty()){

            // Apriori property and candidate generation
            Set<Set<String>> Ck = AprioriGen(L.get(k-1));

            // Counting
            Map<Set<String>,Integer> countMap = new HashMap<>();
            for(Set<String> t : D){
                Set<Set<String>> Ct = Subset(Ck,t); // Candidates of Ck(which are itemsets) which are subset of this transaction t.
                for(Set<String> c : Ct){
                    countMap.put(c,countMap.getOrDefault(c,0)+1);
                }
            }

            // Lk

            Set<Set<String>> Lk = new HashSet<>();

            for(Set<String> c : countMap.keySet()){
                if(countMap.get(c) >= min_sup){
                    Lk.add(c);
                }
            }
            L.add(Lk);

            k++;
        }

        return L;
    }

    public static Set<Set<String>> AprioriGen(Set<Set<String>> L1) {

        Set<Set<String>> Ck = new HashSet<>();

        List<List<String>> list = new ArrayList<>(); // using

        for (Set<String> s : L1) {
            List<String> temp = new ArrayList<>(s);
            Collections.sort(temp);
            list.add(temp);
        }

        int size = list.size();

        for (int i = 0; i < size; i++) {
            for (int j = i+1; j < size; j++) {

                List<String> l1 = list.get(i);
                List<String> l2 = list.get(j);

                boolean joinable = true;

                for (int m = 0; m < l1.size() - 1; m++) {
                    if (!l1.get(m).equals(l2.get(m))) {
                        joinable = false;
                        break;
                    }
                }

                if (joinable && l1.get(l1.size() - 1)
                        .compareTo(l2.get(l2.size() - 1)) < 0) {

                    Set<String> c = new HashSet<>(l1);
                    c.addAll(l2);

                    if (!hasInfrequentSubset(c, L1)) {
                        Ck.add(c);
                    }
                }
            }
        }

        return Ck;
    }

    public static boolean hasInfrequentSubset(Set<String> c, Set<Set<String>> Lk_1) {

        List<String> list = new ArrayList<>(c);

        // generate all (k-1) subsets
        for (int i = 0; i < list.size(); i++) {

            Set<String> subset = new HashSet<>(list);
            subset.remove(list.get(i)); // remove element 1-by-1 to get K-1 len subset !

            if (!Lk_1.contains(subset)) {
                return true; // has infrequent subset
            }
        }

        return false;
    }

    public static Set<Set<String>> Subset(Set<Set<String>> Ck, Set<String> t) {

        Set<Set<String>> Ct = new HashSet<>();

        for (Set<String> c : Ck) {
            if (t.containsAll(c)) { // T = {A,B,C} AND C = {A,B} i.e AB OR MAYBE BC then yup t contains all c...
                Ct.add(c);
            }
        }

        return Ct;
    }

    public static Set<Set<String>> generateL1(List<Set<String>> D, int minSup) {

        Map<String, Integer> countMap = new HashMap<>();

        for (Set<String> t : D) {
            for (String item : t) {
                countMap.put(item, countMap.getOrDefault(item, 0) + 1);
            }
        }

        Set<Set<String>> L1 = new HashSet<>();

        for (String item : countMap.keySet()) {
            if (countMap.get(item) >= minSup) {
                Set<String> temp = new HashSet<>();
                temp.add(item);
                L1.add(temp);
            }
        }

        return L1;
    }
}

public class apriori_algo{
    public static void main(String[] args) throws Exception{

        List<Set<String>> transactions = DB_helper.getTransaction();

        int minSup = 2;

        List<Set<Set<String>>> result = Apriori.apriori(transactions, minSup);

        int k = 1;
        for (Set<Set<String>> Lk : result) {
            System.out.println("L" + k + " : " + Lk);
            k++;
        }
    }
}