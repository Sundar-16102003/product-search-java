import java.util.*;
class Main {
    
   private  int prodId;
       private  String prodName;
     private   String category;
       ;
    public int getByprodId()
    {
        return prodId;
    }
    public Main(int prodId,String prodName,String category)
            {
            this.prodId=prodId;
            this.prodName=prodName;
            this.category=category;
            }
                
    public static void main(String[] args) {
        ArrayList<Main>al=new ArrayList<>(Arrays.asList(new Main(1,"Iphone","Electronics"),new Main(2,"tomato","vegetables"),new Main(3,"sofa","furniture")));//
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter ProductId:");
    
        
     int   prodId=scan.nextInt();
      
        for(int i=0;i<al.size();i++)
            {
                if(al.get(i).getByprodId()==prodId)
                {
                    System.out.println("found");
                    return;
                    
                }
            }
        System.out.println("not found");
        
            }
    }
