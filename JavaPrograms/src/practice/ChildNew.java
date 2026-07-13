package practice;

public class ChildNew extends ParentNew {
	static void add()
	{
		System.out.println("Static Method");
	}
	void sub()
	{
		System.out.println("Non Static Method");
	}
	ChildNew()
	{
		System.out.println("Constructor");
	}
	public static void main(String[] args) {
		ParentNew p = (ParentNew) new ChildNew();
		p.java();
		add();
		ChildNew ch = new ChildNew();
		ch.sub();
		new ChildNew();
	}

}
