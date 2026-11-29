/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.objects;

import java.util.Objects;

public class Sprite{
	public String name;
	public String sourceFilePath;
	public String destinationFilePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof Sprite)){return(false);}
		Sprite s=(Sprite)obj;
		return(
			Objects.equals(this.name,s.name)&&
			Objects.equals(this.sourceFilePath,s.sourceFilePath)&&
			Objects.equals(this.destinationFilePath,s.destinationFilePath)
		);
	}
}