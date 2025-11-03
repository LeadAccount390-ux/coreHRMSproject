package hirearical;

public class mainclass {

	public static void main(String[] args) {
		principal p=new principal();
		//System.out.println("principal:"+p.getsal());
		p.id();
		p.address();
		p.name();
		p.evalute();
		
		
		teacher t=new teacher();
		t.setsal(300000);
	
		System.out.println("teachersal:"+t.getsal());
		student s=new student();
		s.setmarks(500);
		System.out.println("studentmarks:"+s.getmarks());
		
		
		
	}

}
