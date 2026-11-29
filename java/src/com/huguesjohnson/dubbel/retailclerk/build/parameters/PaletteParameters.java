/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

import com.huguesjohnson.dubbel.retailclerk.build.objects.PaletteMap;

public class PaletteParameters{
	public ArrayList<PaletteMap> paletteMap;
	public String includeFilePath;
	
	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof PaletteParameters)){return(false);}
		PaletteParameters pp=(PaletteParameters)obj;
		if(!Objects.equals(this.includeFilePath,pp.includeFilePath)){return(false);}
		if((this.paletteMap==null)&&(pp.paletteMap==null)){return(true);}
		if((this.paletteMap==null)&&(pp.paletteMap!=null)){return(false);}
		//this.paletteMap!=null at this point
		if(pp.paletteMap==null){return(false);}
		//neither are null at this point
		return(
			(this.paletteMap.containsAll(pp.paletteMap))&&
			(pp.paletteMap.containsAll(this.paletteMap))
		);
	}	
	
}