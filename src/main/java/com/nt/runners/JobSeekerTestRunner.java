package com.nt.runners;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.JobSeeker;
import com.nt.service.IJobSeekerMgmtService;
//@Component
public class JobSeekerTestRunner implements CommandLineRunner {
   @Autowired
   private IJobSeekerMgmtService jsService;
	@Override
	public void run(String... args) throws Exception {
		try(Scanner sc=new Scanner(System.in))
		{ 
			//read inputs
			System.out.println("Enter Job Seeker Name : : ==> ");
			String name=sc.next();
			System.out.println("Enter Job Seeker Address : : ==> ");
			String addrs=sc.next();
			          addrs=sc.next();
			System.out.println("Enter Marital Status  : : ==> ");
			boolean flag=sc.nextBoolean();
			System.out.println("Enter Photo Path : : ==> ");
			String photopath=sc.next();
			          
			System.out.println("Enter Resume Path : : ==> ");
			String resumepath=sc.next();
			//get byte[] from the photo content
			File file=new File(photopath);
			byte[] photoContent=new byte[(int)file.length()];
			try(FileInputStream fis=new FileInputStream(photopath)){
				photoContent=fis.readAllBytes();
			}
			//get char[] from resume content
			File file1=new File(resumepath);
			char[] resumeContent=new char[(int)file1.length()];
			try(FileReader reader=new FileReader(resumepath))
			{
				reader.read(resumeContent);
			}
			//create JobSeeker Object
			JobSeeker js=new JobSeeker();
			js.setJsname(name);js.setJsaddrs(addrs);
			js.setMaritalStatus(flag);js.setPhoto(photoContent);
			js.setResume(resumeContent);
			//invoke the business method
			String msg=jsService.registerJobSeeker(js);
			System.out.println(msg);
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}//main

}//class
