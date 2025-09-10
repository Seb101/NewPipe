import java.util.*;
import java.io.*;
//simple imports

public class practice{

    static ArrayList<String> list = new ArrayList<>(); // user list, static so it belongs to the entire class
    
    static Scanner scan = new Scanner(System.in);
    static String Menu = "\n" +"To check the list please enter C" + "\n" + "To add to the list please enter A" + "\n" + "to remove and item enter R" + "\n" + "To remove all items enter Clear" + "\n" + "To Load a file enter Load" + "\n" +"To terminate a the program enter DONE" + "\n";
    static boolean active= true;
    public static void main(String[] args)
    {
        
        System.out.println("Hello, welcome to the list application!" + "\n");
        System.out.print("Press M to see the Menu: ");

        while(active == true )
        {
            caller();
        }
       

       


    }

    public static void caller(){
        String menuText= "To see the menu again please Enter M: ";
        
       
       String UserInput = scan.nextLine();
       UserInput = UserInput.toUpperCase();

       switch(UserInput)
       {
        case "M":
            System.out.println(Menu);
            
            
        
            break;

        case "C":
            if(list.isEmpty()){

                System.out.println("the list is empty");
                System.out.println(menuText);
                break;
                
            }
            
            else{

                for(String item : list)
                {
                    System.out.println(item);
                }
                System.out.println(menuText);
                break;

            }
        case "A":
            System.out.print("type what you would like to add: ");
            String newItem = scan.nextLine();
            list.add(newItem);
            System.out.println("Your Item has been added" + "\n" + menuText);
            break;

        case "LOAD":
            readFile();
            break;

        case "CLEAR":
            if(list.isEmpty())
            {
                System.out.println("the list is empty, please enter M to see the menu or make another command");
                break;
            }
            else{
                list.clear(); 
                System.out.println("List has been cleared");
                break;
                //a
            }
            





        case "R":
            if(list.isEmpty() == false){
                System.out.println("type the item you would like to remove");
                for(String item: list)
                {
                    System.out.println(item + " ");
                }
                String removeitem = scan.nextLine();
                if(list.contains(removeitem)){

                   list.remove(removeitem);
                    System.out.println("Your Item has been removed" + "\n" + menuText);
                    break; 
                }
                else{
                    System.out.println("the item you entered is not in the list" + "\n" + menuText);
                    break;

                }
                
            }

            else{
                System.out.println("The list is empty" + "\n" + menuText);
                break;
            }

        case "DONE":
            active =  false;
            filecreation();
            break;

        default:
        System.out.println("Invalid input" + "\n" + menuText);

       }

    }


    public static void filecreation(){ 

        if(list.isEmpty())
        {
            return;
        }

        System.out.println("Do you want to have a password? Please enter yes or menu to return: ");

        String passwordSelection = scan.nextLine().toLowerCase();
        

        while(!passwordSelection.equals("yes") && !passwordSelection.equals("m") )
        {
            System.out.print("Please try again: ");
            passwordSelection = scan.nextLine().toLowerCase();

        }

        if(passwordSelection.equals("yes"))
        {
            System.out.println("Please enter a password and REMEMBER IT:");
            String filePassword = scan.nextLine(); 


            
            try{
                BufferedWriter writer = new BufferedWriter(new FileWriter("passwords.txt"));
                writer.write(Encrypter(filePassword));
                writer.close();

            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        else if(passwordSelection.equals("m")){
            return;
        }
       
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter("Mylist.txt"));
            for(String item: list){
                writer.write(item + "\n");
                
            }
            writer.close();


        }catch(Exception e){
            e.printStackTrace();
        }



    }

    public static void readFile(){

        


        System.out.print("What is the name of you file? (excluding the .txt): ");
        String nameOfFile = scan.nextLine();
        System.out.println(  '\n' +"What is your password?: ");
        String encryptedInputPassword = Encrypter(scan.nextLine());
        

        //compare each passwordd with encrypted version, if match then load file, else return 







        try{
            BufferedReader reader = new BufferedReader(new FileReader(nameOfFile + ".txt"));
            BufferedReader passReader = new BufferedReader(new FileReader("passwords.txt"));

            
            String line;
            while((line = passReader.readLine()) != null)
            {
                if(encryptedInputPassword.equals(line))
                {
                    while((line = reader.readLine()) != null)
                    {
                        list.add(line);


                    }

                    break;
                }

                

                
            }
            passReader.close();
            reader.close();
            return;

            
            
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("There was an error with the file, please try again");
            return;
        }

    }


    public static String Encrypter(String initialPassword){
        StringBuilder encryptedPass = new StringBuilder();

        for(char character: initialPassword.toCharArray())
        {
            if(Character.isLetter(character))
            {
                char base = Character.isUpperCase(character) ? 'A' : 'a';
                char shifted = (char) ((character - base + 10) % 26 + base);
                encryptedPass.append(shifted);
            }

            else{
            encryptedPass.append(character);
        }
            
        }
        

        return encryptedPass.toString();
    }
       
    public static String decrypter(String protectedPass){
        StringBuilder decrypted = new StringBuilder();

        for(char c : protectedPass.toCharArray())
        {
            if(Character.isLetter(c))
            {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char shifted = (char) ((c - base - 10 + 26) % 26 + base);
                decrypted.append(shifted);
            }
            else{
                decrypted.append(c);

            }
        }


        return decrypted.toString();
        //a
    }
    
       
}

