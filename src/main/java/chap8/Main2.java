package chap8;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main2 {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppCtx.class);
		DeptDao dao = ctx.getBean(DeptDao.class);
//		Dept dept = new Dept(50, "Acc", "Korea");
//		dao.insert(dept);
//		System.out.println("입력"); 
		
//		System.out.println(dao.count() + "건");
//		
//		Dept dept = dao.selectBydeptno(10);
//		System.out.println(dept);
		
//		System.out.println(dao.selectAll());
		
//		dao.update(new Dept(50, "use", "america"));
//		System.out.println("update");
		
		dao.delete(50);
		
	}

}
