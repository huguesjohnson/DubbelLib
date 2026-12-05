/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;

public class PackageParameters{
	public String name;
	public ArrayList<String> includeFilePaths;
	public String packagePath;
	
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
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if((obj instanceof PackageParameters)==false){return(false);}
		return(this.toString().equals(obj.toString()));
	}	
}