/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public class CollisionDataParameters{
	public Map<String,String> collisionMap;
	public String includeFilePath;

	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof CollisionDataParameters)){return(false);}
		CollisionDataParameters cdp=(CollisionDataParameters)obj;
		if(!Objects.equals(this.includeFilePath,cdp.includeFilePath)){return(false);}
		if((this.collisionMap==null)&&(cdp.collisionMap==null)){return(true);}
		if((this.collisionMap==null)&&(cdp.collisionMap!=null)){return(false);}
		//this.collisionMap is not null at this point
		if(cdp.collisionMap==null){return(false);}
		//neither are null at this point
		if(this.collisionMap.size()!=cdp.collisionMap.size()){return(false);}
		Iterator<String> i=this.collisionMap.keySet().iterator();
		while(i.hasNext()){
			String k=i.next();
			if(!cdp.collisionMap.containsKey(k)){return(false);}
			if(!Objects.equals(this.collisionMap.get(k),cdp.collisionMap.get(k))){return(false);}
		}
		return(true);
	}
}