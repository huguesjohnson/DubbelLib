/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;

public class AssemblyParameters{
	public String name;
	public String sourceDir;
	public String assemblerExe;
	public ArrayList<String> assemblerOptions;
	public ArrayList<String> moduleOptions;
	public String sourceFilePath;
	public String outputFilePath;

	/*
	 * These are used to show these entries in a list
	 * and determine if the list already contains an entry
	 * so name is all I care about right now.
	 */
	
	@Override
	public String toString(){
		if(this.name==null){return("");}
		return(this.name);
	}
	
	@Override
	public int hashCode(){
		return(this.toString().hashCode());
	}

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if((obj instanceof AssemblyParameters)==false){return(false);}
		return(this.toString().equals(obj.toString()));
	}
	
}