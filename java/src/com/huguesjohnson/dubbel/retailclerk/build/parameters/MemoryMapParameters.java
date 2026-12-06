/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

public class MemoryMapParameters{
	public ArrayList<String> sourceFiles;
	public String destinationFile;
	public String baseAddress;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if((obj instanceof MemoryMapParameters)==false){return(false);}
		MemoryMapParameters mmp=(MemoryMapParameters)obj;
		if(!Objects.equals(this.destinationFile,mmp.destinationFile)){return(false);}
		if(!Objects.equals(this.baseAddress,mmp.baseAddress)){return(false);}
		if(this.sourceFiles!=null){
			if(mmp.sourceFiles==null){return(false);}
			int l=this.sourceFiles.size();
			if(mmp.sourceFiles.size()!=l){return(false);}
			return(
					(this.sourceFiles.containsAll(mmp.sourceFiles))&&
					(mmp.sourceFiles.containsAll(this.sourceFiles))
				);			

		}else if(mmp.sourceFiles!=null){//one is null and the other is not
			return(false);
		}
		return(true);
	}

}