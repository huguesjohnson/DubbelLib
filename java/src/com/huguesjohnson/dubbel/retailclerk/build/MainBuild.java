/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.retailclerk.build;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;

import com.google.gson.Gson;
import com.huguesjohnson.dubbel.file.FileUtils;
import com.huguesjohnson.dubbel.file.PathResolver;
import com.huguesjohnson.dubbel.retailclerk.build.objects.BuildInstructions;
import com.huguesjohnson.dubbel.retailclerk.build.objects.PaletteMap;
import com.huguesjohnson.dubbel.retailclerk.build.objects.Tileset;
import com.huguesjohnson.dubbel.util.DateUtil;
import com.huguesjohnson.dubbel.util.ZipUtil;

public class MainBuild{
	public static void main(String[] args){
		try{
			if((args==null)||(args.length==0)){
				throw(new Exception("No build file specified, how about you try including one."));
			}
			ArrayList<String> messages=build(args[0]);
			for(String s:messages){System.out.println(s);}
		}catch(Exception x){
			System.err.println("\nFatal build error: "+x.getMessage()+"\n");
			x.printStackTrace();
		}
	}
	
	public static ArrayList<String> build(String buildFilePath) throws Exception{
		/* ***********************************************************
		* Open the build file
		*********************************************************** */
		String json=Files.readString(Paths.get(buildFilePath));
		BuildInstructions instructions=(new Gson()).fromJson(json,BuildInstructions.class);
		ArrayList<String> messages=new ArrayList<String>();
		messages.add("build called with buildFilePath="+buildFilePath);
		messages.add("instructions.fullPath will be replaced with "+buildFilePath);
		instructions.fullPath=buildFilePath;
		messages.addAll(build(instructions));
		return(messages);
	}

	public static ArrayList<String> build(BuildInstructions instructions) throws Exception{
		ArrayList<String> messages=new ArrayList<String>();

		/* ***********************************************************
		* Sort out the base path
		*********************************************************** */
		String basePath=instructions.basePath;
		if(basePath.startsWith(".")){
			String localPath=null;
			int index=instructions.fullPath.lastIndexOf(File.separator);
			if(index<0){//same directory application is running out of
				localPath=System.getProperty("user.dir");
			}else{
				localPath=instructions.fullPath.substring(0,index);
			}
			if(!localPath.endsWith(File.separator)){
				localPath=localPath+File.separator;
			}
			basePath=PathResolver.getAbsolutePath(localPath,basePath);
			if(!basePath.endsWith(File.separator)){
				basePath=basePath+File.separator;
			}
		}

		/* ***********************************************************
		* Backup
		*********************************************************** */
		if((instructions.backupPath!=null)&&(instructions.backupPath.length()>0)){
			StringBuilder errSB=new StringBuilder();
			String fullBackupPath=PathResolver.getAbsolutePath(basePath,instructions.backupPath);
			if(!fullBackupPath.endsWith(File.separator)){
				fullBackupPath=fullBackupPath+File.separator;
			}
			File f=(new File(fullBackupPath));
			FileUtils.mkdirs(f);
			int index=basePath.lastIndexOf(File.separator,basePath.length()-2)+1;
			String name=basePath.substring(index,basePath.length()-1);
			String now=DateUtil.now(DateUtil.DF_YearMonthDayHourMinuteSecondMillisecond);
			name=name+"_"+now+".tar.gz";
			String command="tar --exclude='"+name+"' "+" --exclude='*.git' -zcvf "+name+" "+".";
			ProcessBuilder pb=new ProcessBuilder(new String[]{"sh","-c",command});
			pb.directory(new File(basePath));
			Process p=pb.start();
			p.waitFor();
			BufferedReader sErr=new BufferedReader(new InputStreamReader(p.getErrorStream()));
			String line=null;
			while((line=sErr.readLine())!=null){System.out.println(line);}
			command="mv -v '"+name+"' '"+fullBackupPath+"'";
			pb=new ProcessBuilder(new String[]{"sh","-c",command});
			pb.directory(new File(basePath));
			p=pb.start();
			p.waitFor();
			sErr=new BufferedReader(new InputStreamReader(p.getErrorStream()));
			line=null;
			while((line=sErr.readLine())!=null){errSB.append(line);}
			if(errSB.length()>0){
				throw(new Exception(errSB.toString()));
			}
		}else{
			messages.add("backupPath not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build memory map
		*********************************************************** */
		if(instructions.memoryMap!=null){
			BuildMemoryMap.build(basePath,instructions.memoryMap);
		}else{
			messages.add("memoryMap not defined, skipping task.");
		}

		/* ***********************************************************
		* Build constants
		*********************************************************** */
		if(instructions.constants!=null){
			BuildConstants.build(basePath,instructions.constants);
		}else{
			messages.add("constants not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build collision data
		*********************************************************** */
		if(instructions.collision!=null){
			BuildCollisionData.build(basePath,instructions.collision);
		}else{
			messages.add("collision not defined, skipping task.");
		}

		/* ***********************************************************
		* Build scripted events data
		*********************************************************** */
		if(instructions.scriptedEvents!=null){
			BuildScriptedEvents.build(basePath,instructions.scriptedEvents);
		}else{
			messages.add("scriptedEvents not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build palettes
		*********************************************************** */
		HashMap<String,PaletteMap> paletteMap=new HashMap<String,PaletteMap>();
		if(instructions.palettes!=null){
			paletteMap=BuildPalette.build(basePath,instructions.palettes);
		}else{
			messages.add("palettes not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build tiles
		*********************************************************** */
		HashMap<String,Tileset> tileMap=new HashMap<String,Tileset>();
		if(instructions.tiles!=null){
			tileMap=BuildTiles.build(basePath,instructions.tiles,paletteMap);
		}else{
			messages.add("tiles not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build patterns from tilesets
		*********************************************************** */
		if(instructions.patterns!=null){
			BuildPatternsFromTilesets.build(basePath,instructions.patterns,tileMap,paletteMap);
		}else{
			messages.add("patterns not defined, skipping task.");
		}

		/* ***********************************************************
		* Build movement patterns
		*********************************************************** */
		if(instructions.movementPatterns!=null){
			BuildMovementPatterns.build(basePath,instructions.movementPatterns);
		}else{
			messages.add("movementPatterns not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build sprites
		*********************************************************** */
		if(instructions.sprites!=null){
			BuildSprites.build(basePath,instructions.sprites,paletteMap);
		}else{
			messages.add("sprites not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build scenes
		*********************************************************** */
		HashMap<Integer,String> sceneIDMap=new HashMap<Integer,String>();
		if(instructions.scenes!=null){
			sceneIDMap=BuildScenes.build(basePath,instructions.scenes,tileMap);
		}else{
			messages.add("scenes not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build text
		*********************************************************** */
		if(instructions.text!=null){
			BuildText.build(basePath,instructions.text);
		}else{
			messages.add("text not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Build action table
		*********************************************************** */
		if(instructions.actionTable!=null){
			BuildActionTable.build(basePath,instructions.actionTable,sceneIDMap);
		}else{
			messages.add("actionTable not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Audio conversion
		*********************************************************** */
		if(instructions.xmToEsf!=null){
			BuildXmToEsf.build(basePath,instructions.xmToEsf);
		}else{
			messages.add("xmToEsf not defined, skipping task.");
		}

		/* ***********************************************************
		* Generate header
		*********************************************************** */
		if(instructions.header!=null){
			BuildHeader.build(basePath,instructions.header);
		}else{
			messages.add("header not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Compile
		*********************************************************** */
		if(instructions.assembly!=null){
			StringBuilder errSB=new StringBuilder();
			for(int i=0;i<instructions.assembly.size();i++){
				//relative paths to absolute paths
				String sourceDirPathAbs=PathResolver.getAbsolutePath(basePath,instructions.assembly.get(i).sourceDir);
				String outputFilePathAbs=PathResolver.getAbsolutePath(sourceDirPathAbs,instructions.assembly.get(i).outputFilePath);
				FileUtils.mkdirs(outputFilePathAbs);//ensure this exists
				//start building the command
				StringBuilder cmd=new StringBuilder();
				cmd.append(instructions.assembly.get(i).assemblerExe);
				for(String option:instructions.assembly.get(i).assemblerOptions){
					cmd.append(" ");
					cmd.append(option);
				}
				cmd.append(" ");
				cmd.append(instructions.assembly.get(i).outputFilePath);
				for(String option:instructions.assembly.get(i).moduleOptions){
					cmd.append(" ");
					cmd.append(option);
				}
				cmd.append(" ");
				cmd.append(instructions.assembly.get(i).sourceFilePath);
				//now run the process
				ProcessBuilder pb=new ProcessBuilder(new String[]{"sh","-c",cmd.toString()});
				pb.directory(new File(sourceDirPathAbs));
				Process p=pb.start();
				p.waitFor();
				BufferedReader sErr=new BufferedReader(new InputStreamReader(p.getErrorStream()));
				String line=null;
				while((line=sErr.readLine())!=null){errSB.append(line);}
			}
			if(errSB.length()>0){
				throw(new Exception(errSB.toString()));
			}
		}else{
			messages.add("assembly not defined, skipping task.");
		}

		/* ***********************************************************
		* Package
		*********************************************************** */
		if(instructions.packageParameters!=null){
			for(int i=0;i<instructions.packageParameters.size();i++){
				ZipUtil.zip(
						basePath,
						instructions.packageParameters.get(i).includeFilePaths,
						instructions.packageParameters.get(i).packagePath);
			}
		}else{
			messages.add("package not defined, skipping task.");
		}
		
		/* ***********************************************************
		* Done
		*********************************************************** */
		messages.add("Build finished, have a nice day or whatever.");
		return(messages);
	}
}