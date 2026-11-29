/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build.objects;

import java.util.ArrayList;
import java.util.Objects;

import com.huguesjohnson.dubbel.retailclerk.build.parameters.ActionTableParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.AssemblyParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.CollisionDataParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.ConstantFileParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.HeaderParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.MemoryMapParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.PackageParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.PaletteParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.PatternFromTilesetParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.SceneParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.SimpleSourceDestinationParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.SpriteParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.TextParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.TilesetParameters;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.XmToEsfParameters;


public class BuildInstructions{
	/* ***********************************************************
	* Full path
	*********************************************************** */
	public transient String fullPath;

	/* ***********************************************************
	* Base path
	*********************************************************** */
	public String basePath;

	/* ***********************************************************
	* Backup path
	*********************************************************** */
	public String backupPath;

	/* ***********************************************************
	* Memory map
	*********************************************************** */
	public MemoryMapParameters memoryMap;

	/* ***********************************************************
	* Constants
	*********************************************************** */
	public ConstantFileParameters constants;
	
	/* ***********************************************************
	* Collision data
	*********************************************************** */
	public CollisionDataParameters collision;
	
	/* ***********************************************************
	* Palettes
	*********************************************************** */
	public PaletteParameters palettes;
	
	/* ***********************************************************
	* Tiles
	*********************************************************** */
	public TilesetParameters tiles;

	/* ***********************************************************
	* Patterns based on tilesets
	*********************************************************** */
	public PatternFromTilesetParameters patterns;
	
	/* ***********************************************************
	* Sprite definitions
	*********************************************************** */
	public SpriteParameters sprites;
	
	/* ***********************************************************
	* Scene definitions
	*********************************************************** */
	public SceneParameters scenes;

	/* ***********************************************************
	* Text
	*********************************************************** */
	public TextParameters text;

	/* ***********************************************************
	* Scripted events
	*********************************************************** */
	public SimpleSourceDestinationParameters scriptedEvents;
	
	/* ***********************************************************
	* Movement patterns
	*********************************************************** */
	public SimpleSourceDestinationParameters movementPatterns;
	
	/* ***********************************************************
	* Action table
	*********************************************************** */
	public ActionTableParameters actionTable;
	
	/* ***********************************************************
	* Music conversions
	*********************************************************** */
	public XmToEsfParameters xmToEsf;

	/* ***********************************************************
	* Header
	*********************************************************** */
	public HeaderParameters header;
	
	/* ***********************************************************
	* Assembler
	*********************************************************** */	
	public ArrayList<AssemblyParameters> assembly;
	
	/* ***********************************************************
	* Package
	*********************************************************** */	
	public ArrayList<PackageParameters> packageParameters;

	/* ***********************************************************
	* Equals is used for testing only right now
	*********************************************************** */	
	@Override
	public boolean equals(Object obj){
		if(obj==null){return(false);}
		if((obj instanceof BuildInstructions)==false){return(false);}
		BuildInstructions bi=(BuildInstructions)obj;
		//Strings - fullPath is explicitly not checked
		if(this.basePath!=null){
			if(!this.basePath.equals(bi.basePath)){return(false);}
		}else if(bi.basePath!=null){//one is null and the other is not
			//blank is functionally equal to null in this case
			if(bi.basePath.length()>0){return(false);}
		}
		if(this.backupPath!=null){
			if(!this.backupPath.equals(bi.backupPath)){return(false);}
		}else if(bi.backupPath!=null){//one is null and the other is not
			//blank is functionally equal to null in this case
			if(bi.backupPath.length()>0){return(false);}
		}
		//parameters
		if(!Objects.equals(this.header,bi.header)){return(false);}
		if(!Objects.equals(this.constants,bi.constants)){return(false);}
		if(!Objects.equals(this.collision,bi.collision)){return(false);}
		if(!Objects.equals(this.palettes,bi.palettes)){return(false);}
		if(!Objects.equals(this.tiles,bi.tiles)){return(false);}
		if(!Objects.equals(this.patterns,bi.patterns)){return(false);}
		if(!Objects.equals(this.sprites,bi.sprites)){return(false);}
		if(!Objects.equals(this.scenes,bi.scenes)){return(false);}
		if(!Objects.equals(this.text,bi.text)){return(false);}
		if(!Objects.equals(this.scriptedEvents,bi.scriptedEvents)){return(false);}
		if(!Objects.equals(this.movementPatterns,bi.movementPatterns)){return(false);}
		if(!Objects.equals(this.actionTable,bi.actionTable)){return(false);}
		if(!Objects.equals(this.xmToEsf,bi.xmToEsf)){return(false);}
		if(!Objects.equals(this.header,bi.header)){return(false);}
		if(!((this.assembly.containsAll(bi.assembly))&&(bi.assembly.containsAll(this.assembly)))){return(false);}
		if(!((this.packageParameters.containsAll(bi.packageParameters))&&(bi.packageParameters.containsAll(this.packageParameters)))){return(false);}
		return(true);
	}
}