/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

import com.huguesjohnson.dubbel.retailclerk.build.objects.Tileset;

public class TilesetParameters{
	public ArrayList<Tileset> tilesets;
	public String tileIncludeFilePath;
	public String patternIncludeFilePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof TilesetParameters)){return(false);}
		TilesetParameters tp=(TilesetParameters)obj;
		if((this.tilesets==null)&&(tp.tilesets==null)){return(true);}
		if((this.tilesets==null)&&(tp.tilesets!=null)){return(false);}
		//tilesets is not null at this point
		if(tp.tilesets==null){return(false);}
		//neither are null at this point
		return(
			this.tilesets.containsAll(tp.tilesets)&&
			tp.tilesets.containsAll(this.tilesets)&&
			Objects.equals(this.tileIncludeFilePath,tp.tileIncludeFilePath)&&
			Objects.equals(this.patternIncludeFilePath,tp.patternIncludeFilePath)
		);	
	}
}