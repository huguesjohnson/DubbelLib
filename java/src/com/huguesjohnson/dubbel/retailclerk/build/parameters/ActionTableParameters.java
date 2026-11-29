/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.parameters;

import java.util.ArrayList;
import java.util.Objects;

import com.huguesjohnson.dubbel.retailclerk.build.objects.ActionTableEntry;

public class ActionTableParameters{
	public int dayCount;
	public int sceneCount;
	public ArrayList<ActionTableEntry> entries;
	public ArrayList<String> actions;
	public ArrayList<String> defaultLabels;
	public String filePath;
	
	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if(!(obj instanceof ActionTableParameters)){return(false);}
		ActionTableParameters at=(ActionTableParameters)obj;
		if((this.entries==null)&&(at.entries!=null)){return(false);}
		if((this.entries!=null)&&(at.entries==null)){return(false);}
		if((this.entries!=null)){
			if(!this.entries.containsAll(at.entries)){return(false);}
			if(!at.entries.containsAll(this.entries)){return(false);}
		}
		if((this.actions==null)&&(at.actions!=null)){return(false);}
		if((this.actions!=null)&&(at.actions==null)){return(false);}
		if((this.actions!=null)){
			if(!this.actions.containsAll(at.actions)){return(false);}
			if(!at.actions.containsAll(this.actions)){return(false);}
		}		
		if((this.defaultLabels==null)&&(at.defaultLabels!=null)){return(false);}
		if((this.defaultLabels!=null)&&(at.defaultLabels==null)){return(false);}
		if((this.defaultLabels!=null)){
			if(!this.defaultLabels.containsAll(at.defaultLabels)){return(false);}
			if(!at.defaultLabels.containsAll(this.defaultLabels)){return(false);}
		}			
		return(
			Objects.equals(this.filePath,at.filePath)&&
			(this.dayCount==at.dayCount)&&
			(this.sceneCount==at.sceneCount)
		);
	}	
	
	
}