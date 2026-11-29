/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

public class SceneParameters{
	public ArrayList<String> scenePaths;
	public String includeFilePath;
	public String lookupTablePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof SceneParameters)){return(false);}
		SceneParameters sp=(SceneParameters)obj;
		if(this.scenePaths!=null){
			if(sp.scenePaths==null){return(false);}
			//neither are null
			if(!this.scenePaths.containsAll(sp.scenePaths)){return(false);}
			if(!sp.scenePaths.containsAll(this.scenePaths)){return(false);}
		}else{//this.scenePath is null
			if(sp.scenePaths!=null){return(false);}
		}
		return(
			Objects.equals(this.includeFilePath,sp.includeFilePath)&&
			Objects.equals(this.lookupTablePath,sp.lookupTablePath)
		);
	}
}