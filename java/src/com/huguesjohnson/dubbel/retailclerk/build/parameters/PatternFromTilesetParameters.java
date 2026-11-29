/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.Objects;

import com.huguesjohnson.dubbel.retailclerk.build.objects.PatternFromTileset;

public class PatternFromTilesetParameters{
	public PatternFromTileset[] patterns;
	public String patternIncludeFilePath;

	
	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof PatternFromTilesetParameters)){return(false);}
		PatternFromTilesetParameters pftp=(PatternFromTilesetParameters)obj;
		if(!Objects.equals(this.patternIncludeFilePath,pftp.patternIncludeFilePath)){return(false);}
		if((this.patterns==null)&&(pftp.patterns==null)){return(true);}
		if((this.patterns==null)&&(pftp.patterns!=null)){return(false);}
		//this.patterns!=null at this point
		if(pftp.patterns==null){return(false);}
		int l=this.patterns.length;
		if(pftp.patterns.length!=l){return(false);}
		for(int i=0;i<l;i++){
			if(!Objects.equals(this.patterns[i],pftp.patterns[i])){return(false);}
		}
		return(true);
	}

}