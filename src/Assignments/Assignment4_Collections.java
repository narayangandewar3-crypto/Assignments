package Assignments;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Assignment4_Collections {

	public static void main(String[] args) {
		/*Inside this Excel There are 3 TestCases with each Testcase having 3 rows of data. 
		 * Now, Create Map<String, Map<String,String>> to store all the data and Print the data from Product details > Supplier Name > Office Depot  from the   Map<String, Map<String,String>>*/
		 // ---------------------- 1️.Student Details ----------------------	
		
		//JohnDoe details stored by using HashMap
		Map<String, String> JohnDoe = new HashMap<String, String>();
		
		JohnDoe.put("Age", "Twenty");
		JohnDoe.put("Gender", "Male");
		JohnDoe.put("Roll Number", "SBA12345");
		JohnDoe.put("Grade", "A++");
		JohnDoe.put("Major", "Computer");
		JohnDoe.put("GPA", "A3.8");
		JohnDoe.put("Email", "john@example.com");
		JohnDoe.put("PAN Number", "SDF6543210");
		JohnDoe.put("Address", "123 Elm St");
		
		System.out.println("John Doe details" + JohnDoe);
		
		// Jane Smith details stored by using HashMap
        Map<String, String> JaneSmith = new HashMap<String, String>();
		
		JaneSmith.put("Age", "Twenty One");
		JaneSmith.put("Gender", "Female");
		JaneSmith.put("Roll Number", "SBA123456");
		JaneSmith.put("Grade", "B+");
		JaneSmith.put("Major", "Mathematics");
		JaneSmith.put("GPA", "A3.5");
		JaneSmith.put("Email", "jane@example.com");
		JaneSmith.put("PAN Number", "SDF6543211");
		JaneSmith.put("Address", "456 Oak St");
		
		System.out.println("Jane Smith Details" + JaneSmith);
		
		//Mike Brown details stored by using HashMap
        Map<String, String> MikeBrown = new HashMap<String, String>();
		
		MikeBrown.put("Age", "Twenty Two");
		MikeBrown.put("Gender", "Male");
		MikeBrown.put("Roll Number", "SBA12347");
		MikeBrown.put("Grade", "A+");
		MikeBrown.put("Major", "Physics");
		MikeBrown.put("GPA", "A3.9");
		MikeBrown.put("Email", "mike@example.com");
		MikeBrown.put("PAN Number", "SDF6543212");
		MikeBrown.put("Address", "789 Pine St");
		
		System.out.println("Mike Brown Details" + MikeBrown);
		
		//JohnDoe,JaneSmith,MikeBrown details are added under List (studentList )
		List<Map<String, String>> studentList = new ArrayList<Map<String, String>>();
		studentList .add(JohnDoe);
		studentList .add(JaneSmith);
		studentList .add(MikeBrown);
		
		System.out.println("Full Student Details" + studentList );
		
		// ---------------------- 2️.Employee Details ----------------------	
		
		//E001 details stored by using HashMap
		Map<String, String> e1 = new HashMap<String, String>();
		e1.put("Name", "Alice Green");
		e1.put("Age", "Thirty");
		e1.put("Gender", "Female");
		e1.put("Deepartment", "Engineering");
		e1.put("Postition", "Software Engineer");
		e1.put("Salary", "75k Pounds");       
		e1.put("Email", "alice@example.com");
		e1.put("PAN Number", "SDF6543210");
		System.out.println("Employee 1 details " + e1);
		
		
		//E002 details stored by using HashMap
		Map<String, String> e2 = new HashMap<String, String>();
		e2.put("Name", "Bob Johnson");
		e2.put("Age", "Thirty Five");
		e2.put("Gender", "Male");
		e2.put("Deepartment", "Marketing");
		e2.put("Postition", "Marketing Manager");
		e2.put("Salary", "85k Pounds");       
		e2.put("Email", "bob@example.com");
		e2.put("PAN Number", "SDF6543211");
		System.out.println("Employee 2 details " + e2);
		
		//E003 details stored by using HashMap
		Map<String, String> e3 = new HashMap<String, String>();
		e3.put("Name", "Bob Johnson");
		e3.put("Age", "Thirty Five");
		e3.put("Gender", "Male");
		e3.put("Deepartment", "Marketing");
		e3.put("Postition", "Marketing Manager");
		e3.put("Salary", "85k Pounds");       
		e3.put("Email", "bob@example.com");
		e3.put("PAN Number", "SDF6543211");
		
		System.out.println("Employee 3 details " + e3);
		
		//Employee1,2,3 details are added under List (empList )
		List<Map<String, String>> empList = new ArrayList<Map<String, String>>();
		empList .add(JohnDoe);
		empList .add(JaneSmith);
		empList .add(MikeBrown);
		
		System.out.println("Full employees Details" + empList );
		
		
		// ---------------------- 2️.Product Details ----------------------	
		// Product P001 details
		Map<String, String> p1 = new HashMap<String, String>();
		p1.put("Name", "Laptop");
		p1.put("Category", "Electronics");
		p1.put("Price", "12K Pounds");
		p1.put("Stock Quantity", "Not Available");
		p1.put("Supplier", "Tech Supplies");
		p1.put("Warranty", "2 years");
		p1.put("Rating", "4.5 Stars");
		p1.put("Manufacturing Date", "Aug 2023");
		p1.put("Expiry Date", "Aug 2028");
		
		System.out.println("Product 1 details " + p1);
 
		// Product P002 details
		Map<String, String> p2 = new HashMap<String, String>();
		p2.put("Name", "Desk Chair");
		p2.put("Category", "Furniture");
		p2.put("Price", "150K Pounds");
		p2.put("Stock Quantity", "Two");
		p2.put("Supplier", "Office Depot");
		p2.put("Warranty", "1 years");
		p2.put("Rating", "4 Stars");
		p2.put("Manufacturing Date", "Sep 2024");
		p2.put("Expiry Date", "N/A");
		
		System.out.println("Product 2 details " + p2);
		
		// Product P003 details
		Map<String, String> p3 = new HashMap<String, String>();
		p3.put("Name", "Coffee Maker");
		p3.put("Category", "Kitchen");
		p3.put("Price", "75 Pounds");
		p3.put("Stock Quantity", "Two Hundred");
		p3.put("Supplier", "KitchenWorld");
		p3.put("Warranty", "6 months");
		p3.put("Rating", "4.2 Stars");
		p3.put("Manufacturing Date", "Jan 2025");
		p3.put("Expiry Date", "Jan 2027");
		
		System.out.println("Product 3 details " + p3);
		
		//Product1,2,3 details are added under List (productList )
		List<Map<String, String>> productList = new ArrayList<Map<String, String>>();
		productList .add(JohnDoe);
		productList .add(JaneSmith);
		productList .add(MikeBrown);
		
		System.out.println("Full employees Details" + productList );
		
		
		// To access all data of studentList,empList,productList are mapped under Map(HashMap)

				Map<String, List<Map<String, String>>> data = new HashMap<String, List<Map<String, String>>>();
				data.put("StudentData", studentList);
				data.put("EmployeeData", empList);
				data.put("ProductData", productList);
				System.out.println("All Data List :" + data);
				
				System.out.println("***********************************************************");
				System.out.println("Supplier Name of 2nd row of ProductData: "+ data.get("ProductData").get(1).get("Supplier"));

	}

}
