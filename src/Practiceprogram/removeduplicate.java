package Practiceprogram;

import java.util.HashSet;

public class removeduplicate {

	public static void main(String[] args) {
		String n="programming";
		String result="";
		
		for(int i=0;i<n.length();i++)
		{
			char ch =n.charAt(i);
		
		if(result.indexOf(ch)== -1)
			result= result+ ch;
		
	}

System.out.println(result);
		

	}
}

