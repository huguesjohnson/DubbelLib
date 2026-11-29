/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

public class TextParameters{
	public String tableFilePath;//where to write the lookup table
	public String textFilePath;//where to write the strings
	public ArrayList<String> filePaths;//the files with the source strings

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof TextParameters)){return(false);}
		TextParameters tp=(TextParameters)obj;
		if((this.filePaths==null)&&(tp.filePaths==null)){return(true);}
		if((this.filePaths==null)&&(tp.filePaths!=null)){return(false);}
		//filePaths is not null at this point
		if(tp.filePaths==null){return(false);}
		//neither are null at this point
		return(
			this.filePaths.containsAll(tp.filePaths)&&
			tp.filePaths.containsAll(this.filePaths)&&
			Objects.equals(this.tableFilePath,tp.tableFilePath)&&
			Objects.equals(this.textFilePath,tp.textFilePath)
		);	
	}
}