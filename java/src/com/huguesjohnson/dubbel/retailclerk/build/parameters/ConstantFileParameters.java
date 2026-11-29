/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public class ConstantFileParameters{
	public Map<String,String> fileMap;
	public String includeFilePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if((obj instanceof ConstantFileParameters)==false){return(false);}
		ConstantFileParameters cfp=(ConstantFileParameters)obj;
		if(!Objects.equals(this.includeFilePath,cfp.includeFilePath)){return(false);}
		if(this.fileMap!=null){
			if(cfp.fileMap==null){return(false);}
			if(this.fileMap.size()!=cfp.fileMap.size()){return(false);}
			Iterator<String> i=this.fileMap.keySet().iterator();
			while(i.hasNext()){
				String key=i.next();
				if(!cfp.fileMap.containsKey(key)){return(false);}
				String value=this.fileMap.get(key);
				if(!Objects.equals(value,cfp.fileMap.get(key))){return(false);}
			}
		}else if(cfp.fileMap!=null){//one is null and the other is not
			return(false);
		}
		return(true);
	}
}