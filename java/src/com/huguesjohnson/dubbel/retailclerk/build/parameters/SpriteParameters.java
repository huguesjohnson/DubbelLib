/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

import com.huguesjohnson.dubbel.retailclerk.build.objects.Sprite;

public class SpriteParameters{
	public ArrayList<Sprite> sprites;
	public String palette;
	public String includeFilePath;
	public String characterDefinitionFilePath;
	public String constantDefinitionPath;
	public String baseId;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof SpriteParameters)){return(false);}
		SpriteParameters sp=(SpriteParameters)obj;
		if((this.sprites==null)&&(sp.sprites==null)){return(true);}
		if((this.sprites==null)&&(sp.sprites!=null)){return(false);}
		//sprites is not null at this point
		if(sp.sprites==null){return(false);}
		//neither are null at this point
		return(
			this.sprites.containsAll(sp.sprites)&&
			sp.sprites.containsAll(this.sprites)&&
			Objects.equals(this.palette,sp.palette)&&
			Objects.equals(this.includeFilePath,sp.includeFilePath)&&
			Objects.equals(this.characterDefinitionFilePath,sp.characterDefinitionFilePath)&&
			Objects.equals(this.constantDefinitionPath,sp.constantDefinitionPath)&&
			Objects.equals(this.baseId,sp.baseId)
		);
	}
}