package chap8;

import java.time.LocalDateTime;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppCtx.class);
		MemberDao dao = ctx.getBean(MemberDao.class);
//		Member member = new Member(null, "hong4@korea.com", "1234", "홍길사", LocalDateTime.now());
//		dao.insert2(member);
//		System.out.println("입력" + member.getId()); 
		
//		System.out.println(dao.count() + "건");
//		
//		Member member = dao.selectByEmail1("hong4@korea.com");
//		System.out.println(member);
		
		System.out.println(dao.selectAll());
	}

}
