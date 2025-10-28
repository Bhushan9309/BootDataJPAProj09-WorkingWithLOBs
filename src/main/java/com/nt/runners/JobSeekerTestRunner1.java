package com.nt.runners;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nt.BootDataJpaProj09WorkingWithLoBsApplication;
import com.nt.entity.JobSeeker;
import com.nt.service.IJobSeekerMgmtService;

@Component
public class JobSeekerTestRunner1 implements CommandLineRunner {

    private final BootDataJpaProj09WorkingWithLoBsApplication bootDataJpaProj09WorkingWithLoBsApplication;
   @Autowired
   private IJobSeekerMgmtService jsService;

    JobSeekerTestRunner1(BootDataJpaProj09WorkingWithLoBsApplication bootDataJpaProj09WorkingWithLoBsApplication) {
        this.bootDataJpaProj09WorkingWithLoBsApplication = bootDataJpaProj09WorkingWithLoBsApplication;
    }
	@Override
	public void run(String... args) throws Exception {
		try(Scanner sc=new Scanner(System.in))
		{ 
			//read inputs
			System.out.println("Enter Job Seeker ID: ===> ");
			int jsid=sc.nextInt();
			//invoke the  method
		   JobSeeker js=jsService.findJobSeekerById(jsid);
		   System.out.println(js.getJsid()+"------------------"+js.getJsname()+"--------------------"+js.getJsaddrs());
		   byte[] photoContent=js.getPhoto();
		   char[] resumeContent=js.getResume();
		   //create Photo File Having byte[] content
		   try(FileOutputStream fos=new FileOutputStream("retrieve_photo.jpeg"))
		  {
					fos.write(photoContent);
					fos.flush();
		  }
		   System.out.println("Photo is Retrived .....");
		   try(FileWriter writer=new FileWriter("retrieve_resume.txt"))
		   {
			   writer.write(resumeContent);
			   writer.flush();
		   }
			System.out.println("Resume is retrived ..... ");
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}//main

}//class
