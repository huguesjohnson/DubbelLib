/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.objects;

import java.util.ArrayList;
import java.util.Objects;

public class Tileset{
	public String name;
	public String palette;
	public String sourceFilePath;
	public String destinationFilePath;
	public String allowDuplicateTiles;
	public String patternFilePath;
	public ArrayList<Tile8x8> tiles;
	
	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof Tileset)){return(false);}
		Tileset t=(Tileset)obj;
		if((this.tiles==null)&&(t.tiles==null)){return(true);}
		if((this.tiles==null)&&(t.tiles!=null)){return(false);}
		//tiles is not null at this point
		if(t.tiles==null){return(false);}
		//neither are null at this point
		return(
			this.tiles.containsAll(t.tiles)&&
			t.tiles.containsAll(this.tiles)&&
			Objects.equals(this.name,t.name)&&
			Objects.equals(this.palette,t.palette)&&
			Objects.equals(this.sourceFilePath,t.sourceFilePath)&&
			Objects.equals(this.destinationFilePath,t.destinationFilePath)&&
			Objects.equals(this.allowDuplicateTiles,t.allowDuplicateTiles)&&
			Objects.equals(this.patternFilePath,t.patternFilePath)
		);
	}
}