import java.util.Collections;

public class Sorting
	{
		public static void sortMenu()
		{
			int choice = SortStudents.choice();
			if(choice == 1)
				{
					sortName();
				}
			else if(choice == 2)
				{
					sortGPA();
				}
			else if(choice == 3)
				{
					sortPeriod();
				}
		}
			public static void sortName()
			{
				Collections.sort(GroupProject.students, new NameSorter());
			}
			public static void sortGPA()
			{
				Collections.sort(GroupProject.students, new GPASorter());
			}
			public static void sortPeriod()
			{
				displayPeriodSorterMenu();
			}
			
			
			public static void displayPeriodSorterMenu()
				{
					System.out.println("Which period would you like to see?");
					System.out.println("(1) period 1");
					System.out.println("(2) period 2");
					System.out.println("(3) period 3");
					
				}
	}
