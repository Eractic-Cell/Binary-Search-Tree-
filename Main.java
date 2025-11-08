import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int[][] a = {{3,45,1},
                     {4,52,2},
                     {7,77,8},
                     {-1,17,5},
                     {-1,49,-1},
                     {6,38,-1},
                     {-1,20,10},
                     {-1,60,-1},
                     {-1,93,9},
                     {-1,95,-1},
                     {-1,25,-1}};

        char op;
        boolean valid = false;

        System.out.println("*******************************************************************");
        System.out.println("1: Print leaf nodes");
        System.out.println("2: Search for a value in the tree");
        System.out.println("3: Print parent value and child value of a give value");
        System.out.println("4: Print the values in the tree in inorder traversal");
        System.out.print("Choose an operation(1,2,3,4): ");

        op = in.next().charAt(0);

        if(op == '1' || op == '2' || op == '3' || op == '4')
        {
            switch(op)
            {
                case('1') ->{
                    System.out.println("*******************************************************************");
                    System.out.print("Leaf nodes of given tree are:");

                    for(int i=0; i<a.length ; i++)
                    {
                        if(a[i][0]<0 && a[i][2]<0)
                        {
                            System.out.print(" " + a[i][1]);
                        }
                    }
                    System.out.println("*******************************************************************");
                }

                case('2') -> {
                    System.out.println("*******************************************************************");
                    System.out.print("Enter the value you want to search: ");

                    int search=in.nextInt();
                    int r = 0;

                    while(!valid)
                    {
                        if(a[r][1] == search)
                        {
                            System.out.println(search + " is in the binary tree ");
                            valid = true;
                            break;
                        }
                        else if(a[r][1] > search && a[r][0] >=0)
                        {
                            r=a[r][0];
                        }
                        else if(a[r][1] < search && a[r][2] >=0)
                        {
                            r=a[r][2];
                        }
                        else if(a[r][0] == a[r][2] && a[r][1] != search)
                        {
                            System.out.println(search + " is not in the binary tree");
                            valid = true;
                            break;
                        }
                    }
                    System.out.println("*******************************************************************");
                }

                case('3')-> {
                    System.out.println("*******************************************************************");
                    System.out.print("Enter the value you want to get the parent and child value of: ");

                    int search = in.nextInt();
                    int r = 0;
                    boolean parent=false;

                    while(!valid)
                    {
                        if(a[r][1] == search)
                        {
                            for(int i=0; i<a.length ; i++)
                            {
                                if(a[i][0]==r || a[i][2] == r)
                                {
                                    System.out.println("The parent value of " + search + " is " + a[i][1]);
                                    parent = true;
                                    break;
                                }
                            }

                            if(!parent)
                            {
                                System.out.println(search + " is the root node");
                            }
                            if(a[r][0] < 0)
                            {
                                System.out.println(search + " Does not have a child value");
                            }
                            else
                            {
                                r=a[r][0];
                                System.out.println("The child value of "+ search + " is "+ a[r][1]);
                            }
                            valid = true;
                            break;
                        }
                        else if(a[r][1] > search && a[r][0] >=0)
                        {
                            r=a[r][0];
                        }
                        else if(a[r][1] < search && a[r][2] >=0)
                        {
                            r=a[r][2];
                        }
                        else if(a[r][0] == a[r][2] && a[r][1] != search)
                        {
                            System.out.println(search + " is not in the binary tree");
                            valid = true;
                            break;
                        }
                    }
                    System.out.println("*******************************************************************");
                }

                case('4')->{
                    System.out.println("*******************************************************************");
                    System.out.print("Inorder traversal: ");
                    inorder(a, 0);
                    System.out.println("\n*******************************************************************");
                }
            }
        }
        else
        {
            System.out.println("Invalid Operation");
            System.out.println("*******************************************************************");
        }
    }
    public static void inorder(int[][] array, int index)
    {
        if (index == -1) {
            return;
        }

        // L
        inorder(array, array[index][0]);

        // N
        System.out.print(array[index][1] + " ");

        // R
        inorder(array, array[index][2]);
    }
}