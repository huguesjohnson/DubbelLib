/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

public class XmToEsfParameters{
	public ArrayList<String> mapPaths;
	public String includeFilePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof XmToEsfParameters)){return(false);}
		XmToEsfParameters xep=(XmToEsfParameters)obj;
		if((this.mapPaths==null)&&(xep.mapPaths==null)){return(true);}
		if((this.mapPaths==null)&&(xep.mapPaths!=null)){return(false);}
		//mapPaths is not null at this point
		if(xep.mapPaths==null){return(false);}
		//neither are null at this point
		return(
			this.mapPaths.containsAll(xep.mapPaths)&&
			xep.mapPaths.containsAll(this.mapPaths)&&
			Objects.equals(this.includeFilePath,xep.includeFilePath)
		);
	}
}