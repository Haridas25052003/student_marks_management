package StudentManagementSystem.StudentManagementSystem;

import java.util.Scanner;

import com.core.StudentService;
import com.dao.StudentDAO;
import com.demo.Student;
import com.model.DBConnection;

/**
 * Hello world!
 *
 *
public class App 
{
    public static void main( String[] args )
    {
        DBConnection db=new DBConnection();
        
        //db.createConnection();
        
        Scanner scn=new Scanner(System.in);
        StudentService service=new StudentService();
        
        while(true) {
        	 System.out.println("\n1.Add 2.View 3.Search 4.Update 5.Delete 6.Exit");
        	 
        	 int ch=scn.nextInt();
        	 
        	 switch(ch) {
        	 
        	 case 1:
        		 System.out.print("id: ");
        		 int id=scn.nextInt();
        		 System.out.print("name: ");
        		 String name=scn.next();
        		 System.out.println("marks: ");
        		 int marks=scn.nextInt();
        		 service.addStudent(new Student(id,name,marks));
        		 break;
        		 
        	 case 2:
        		 service.showAll();
        		 break;
        		 
        	 case 3:
        		 System.out.print("Enter id: ");
        		 service.findById(scn.nextInt());
        		 break;
        		 
        	 case 4:
                 System.out.print("ID: ");
                 id = scn.nextInt();
                 System.out.print("New Marks: ");
                 marks = scn.nextInt();
                 service.update(id, marks);
                 break;

             case 5:
                 System.out.print("ID: ");
                 service.delete(scn.nextInt());
                 break;

             case 6:
                 System.exit(0);
        	 }
        }
        
    }
}*/

import io.javalin.Javalin;
class App
{
	public static void main(String[]args) {
		

        StudentDAO dao = new StudentDAO();

        //Jvalin app = Javalin.create().start(8080);
        
        Javalin app = Javalin.create(config -> {
            config.plugins.enableCors(cors -> {
                cors.add(it -> {
                    it.anyHost();
                });
            });
        }).start(8080);




        // Fetch all
        app.get("/students", ctx -> {
            ctx.json(dao.fetchAllStudent());
        });

        // Insert
        app.post("/addStudent", ctx -> {
            Student s = ctx.bodyAsClass(Student.class);
            dao.insertStudent(s);
            ctx.result("Student added successfully");
        });

        // Search by ID
        app.get("/student/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ctx.json(dao.fetchStudentId(id));
        });

        // Update marks
        app.put("/student/{id}/{marks}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            int marks = Integer.parseInt(ctx.pathParam("marks"));
            dao.updateMarks(id, marks);
            ctx.result("Marks updated");
        });

        // Delete
        app.delete("/student/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            dao.deleteStudent(id);
            ctx.result("Deleted");
        });
	}
}























