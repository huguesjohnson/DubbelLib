/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.Objects;

public class MemoryMapParameters{
	public String[] sourceFiles;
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
			int l=this.sourceFiles.length;
			if(mmp.sourceFiles.length!=l){return(false);}
			for(int i=0;i<i;i++){
				if(!Objects.equals(this.sourceFiles[i],mmp.sourceFiles[i])){return(false);}
			}
		}else if(mmp.sourceFiles!=null){//one is null and the other is not
			return(false);
		}
		return(true);
	}

}