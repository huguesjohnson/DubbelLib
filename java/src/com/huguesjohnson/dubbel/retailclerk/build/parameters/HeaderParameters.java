/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.Objects;

public class HeaderParameters{
	public String filePath;
	public String copyright;
	public String cartName;
	public String romStart;
	public String romEnd;
	public String ramStartEnd;
	public String sramType;
	public String sramStart;
	public String sramEnd;
	public String comment;

	@Override
	public String toString(){
		StringBuilder sb=new StringBuilder();
		sb.append("filePath[");
		sb.append(this.filePath);
		sb.append("] copyright[");
		sb.append(this.copyright);
		sb.append("] cartName[");
		sb.append(this.cartName);
		sb.append("] romStart[");
		sb.append(this.romStart);
		sb.append("] romEnd[");
		sb.append(this.romEnd);
		sb.append("] ramStartEnd[");
		sb.append(this.ramStartEnd);
		sb.append("] sramType[");
		sb.append(this.sramType);
		sb.append("] sramStart[");
		sb.append(this.sramStart);
		sb.append("] sramEnd[");
		sb.append(this.sramEnd);
		sb.append("] comment[");
		sb.append(this.comment);
		return(sb.toString());
	}	
		
	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if((obj instanceof HeaderParameters)==false){return(false);}
		HeaderParameters hp=(HeaderParameters)obj;
		return(
			Objects.equals(this.filePath,hp.filePath)&&
			Objects.equals(this.copyright,hp.copyright)&&
			Objects.equals(this.cartName,hp.cartName)&&
			Objects.equals(this.romStart,hp.romStart)&&
			Objects.equals(this.romEnd,hp.romEnd)&&
			Objects.equals(this.ramStartEnd,hp.ramStartEnd)&&
			Objects.equals(this.sramType,hp.sramType)&&
			Objects.equals(this.sramStart,hp.sramStart)&&
			Objects.equals(this.sramEnd,hp.sramEnd)&&
			Objects.equals(this.comment,hp.comment)
		);
	}
}