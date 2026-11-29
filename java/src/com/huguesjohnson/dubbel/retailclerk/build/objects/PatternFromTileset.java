/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.objects;

import java.util.Objects;

public class PatternFromTileset{
	public String name;
	public String tilesetName;
	public String paletteName;
	public String sourceFilePath;
	public String destinationFilePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof PatternFromTileset)){return(false);}
		PatternFromTileset pft=(PatternFromTileset)obj;
		return(
			Objects.equals(this.name,pft.name)&&
			Objects.equals(this.tilesetName,pft.tilesetName)&&
			Objects.equals(this.paletteName,pft.paletteName)&&
			Objects.equals(this.sourceFilePath,pft.sourceFilePath)&&
			Objects.equals(this.destinationFilePath,pft.destinationFilePath)
		);
	}
}