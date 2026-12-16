package Family1;

public class Family {
     private String surname;
     private Member[] members;
     private int count;
     
     public Family(String surname, int capacity) {
        this.surname = surname;
        members = new Member[capacity];
     }
     
     public Family(String surname) {
         this(surname, 10);
     }
     
     public boolean addMember(Member m) { 
         if (count == members.length) return false;
         members[count++] = m;
         return true;
     }

     public boolean addMember(String n, String r, int y) {
         return addMember(new Member(n, r, y));
     }
     public int getCount() { return count; }
     
     public Member findByName(String name) {
         for (int i = 0; i < count; i++) {
            if (members[i].getName().equals(name)) return members[i];
          }
         return null;
     }
     public double averageAge(int year) { 
         int sum = 0;
         for (int i = 0; i < count; i++) sum += members[i].getAge(year);
         return (double) sum / count;
     }
     public void printAll(int year) {
         System.out.println(surname + " гэр бүл ("
              + count + " гишүүн):");
         for (int i = 0; i < count; i++) {
            Member m = members[i];
            System.out.printf(" %-9s %-5s %d нас%n",
                m.getName(), m.getRelation(), m.getAge(year));
     }
   }
 }

