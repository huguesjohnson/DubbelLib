/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.objects;

import java.util.ArrayList;
import java.util.Objects;

public class PaletteMap{
	public String name;
	public String sourceFilePath;
	public String destinationFilePath;
	public String exclude;
	public String allowDuplicateColors;
	public ArrayList<String> colorsHex;
	public ArrayList<String> colorsGenesisRGB;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof PaletteMap)){return(false);}
		PaletteMap pm=(PaletteMap)obj;
		if((this.colorsHex==null)&&(pm.colorsHex!=null)){return(false);}
		if((this.colorsHex!=null)&&(pm.colorsHex==null)){return(false);}
		if((this.colorsGenesisRGB==null)&&(pm.colorsGenesisRGB!=null)){return(false);}
		if((this.colorsGenesisRGB!=null)&&(pm.colorsGenesisRGB==null)){return(false);}
		if(this.colorsHex!=null){
			if(!this.colorsHex.containsAll(pm.colorsHex)){return(false);}
			if(!pm.colorsHex.containsAll(this.colorsHex)){return(false);}
			
		}
		if(this.colorsGenesisRGB!=null){
			if(!this.colorsGenesisRGB.containsAll(pm.colorsGenesisRGB)){return(false);}
			if(!pm.colorsGenesisRGB.containsAll(this.colorsGenesisRGB)){return(false);}
			
		}
		return(
			Objects.equals(this.name,pm.name)&&
			Objects.equals(this.sourceFilePath,pm.sourceFilePath)&&
			Objects.equals(this.destinationFilePath,pm.destinationFilePath)&&
			Objects.equals(this.exclude,pm.exclude)&&
			Objects.equals(this.allowDuplicateColors,pm.allowDuplicateColors)
		);
	}
	
}