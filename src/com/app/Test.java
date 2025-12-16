package com.app;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import com.model.Employee;

public class Test {
	public static void main(String[] args) throws Exception {
		
		
		Employee em=new Employee();
		em.setEid(1);
		em.setEname("Don");
		em.setSalary(7800.23);
		
		JAXBContext context = JAXBContext.newInstance(Employee.class);
		
		Marshaller marshaller = context.createMarshaller();
		marshaller.marshal(em, new File("emp.xml"));
		
		System.out.println("End");
		
		//Ummarshal
		Unmarshaller unmarshaller = context.createUnmarshaller();
		Employee un =(Employee) unmarshaller.unmarshal(new File("emp.xml"));
		
		System.out.println("Eid:-"+un.getEid());
		System.out.println("ENAme:-"+un.getEname());
		System.out.println("Salary:-"+un.getSalary());
	}

}
