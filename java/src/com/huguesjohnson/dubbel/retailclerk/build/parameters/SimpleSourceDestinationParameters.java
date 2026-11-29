/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.Objects;

public class SimpleSourceDestinationParameters{
	public String sourceFile;
	public String destinationFile;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof SimpleSourceDestinationParameters)){return(false);}
		SimpleSourceDestinationParameters ssdp=(SimpleSourceDestinationParameters)obj;
		return(
			Objects.equals(this.sourceFile,ssdp.sourceFile)&&
			Objects.equals(this.destinationFile,ssdp.destinationFile)
		);
	}

}