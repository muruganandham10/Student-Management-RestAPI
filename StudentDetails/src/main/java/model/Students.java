package model;

public class Students {
	private int id;
	private String name;
	private String course;
	private String college;
	private int age;
	private Long phone_no;
	private String email;
	private String city;
	
	//Default constructor
	public Students(){
		
	}
	
	//Parameterized Constructor
	public Students(int id,String name,String course,String college,int age,Long phone_no,String email, String city){
		this.id=id;
		this.name=name;
		this.course=course;
		this.college=college;
		this.age=age;
		this.phone_no=phone_no;
		this.email=email;
		this.city=city;
		
	}
	
	
	//Getter and Setter
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int fees) {
		this.age = fees;
	}
	public Long getPhone_no() {
		return phone_no;
	}
	public void setPhone_no(Long phone_no) {
		this.phone_no = phone_no;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
	
	
	 

}
