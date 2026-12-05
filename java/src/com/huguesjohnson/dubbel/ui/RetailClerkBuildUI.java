/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.huguesjohnson.dubbel.file.FileUtils;
import com.huguesjohnson.dubbel.retailclerk.build.MainBuild;
import com.huguesjohnson.dubbel.retailclerk.build.objects.BuildInstructions;
import com.huguesjohnson.dubbel.retailclerk.build.parameters.AssemblyParameters;
import com.huguesjohnson.dubbel.swing.SwingUtil;

public class RetailClerkBuildUI extends JFrame{
	private static final long serialVersionUID=666136489L;
	//global objects
	private BuildInstructions instructions=new BuildInstructions();
	private String currentDir=System.getProperty("user.home");
	//top section
	private JTextField txtBuildFilePath;
	private JButton btnOpen;
	private JButton btnSave;
	private JButton btnSaveAs;
	private JButton btnRun;
	//center section
	private JTabbedPane tabbedPane;
	//bottom section
	private JTextArea logTextArea;
	//controls for paths tab
	private JTextField txtFullPath;
	private JTextField txtBasePath;
	private JTextField txtBackupPath;
	//controls for assembly parameters tab
	private JComboBox<AssemblyParameters> cmbAssemblyConfig;
	private JTextField txtAssemblyName;
	private JTextField txtAssemblySourceDir;
	private JTextField txtAssemblySourceFile;
	private JTextField txtAssemblyOutputPath;
	private JTextField txtAssemblyExe;
	private JTextField txtAssemblyOptions;
	private JTextField txtAssemblyModuleOptions;
	private JButton btnAssemblySave;
	private JButton btnAssemblyDelete;	
	//controls for header tab
	private JTextField txtHeaderFilePath;
	private JTextField txtHeaderCopyright;
	private JTextField txtHeaderCartName;
	private JTextField txtHeaderRomStart;
	private JTextField txtHeaderRomEnd;
	private JTextField txtHeaderRamStartEnd;
	private JTextField txtHeaderSramType;
	private JTextField txtHeaderSramStart;
	private JTextField txtHeaderSramEnd;
	private JTextField txtHeaderComment;		
	
	
	public RetailClerkBuildUI(){
		super("Retail Clerk Build UI 2026-11-28");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1024,768);
		setLocationRelativeTo(null);
		initUI();
	}

	private void initUI(){
		getContentPane().setLayout(new BorderLayout());
		//top section: file selection and buttons
		JPanel topPanel=new JPanel(new FlowLayout(FlowLayout.LEFT,6,6));
		topPanel.setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
		JLabel lblFilePath=new JLabel("Build file path:");
		txtBuildFilePath=new JTextField(35);
		//create buttons
		btnOpen=new JButton("Browse...");
		btnSave=new JButton("Save");
		btnSaveAs=new JButton("Save As...");
		btnRun=new JButton("Run");
		//ActionListeners for button
		btnOpen.addActionListener(e->openFile());
		btnSave.addActionListener(e->saveFile());
		btnSaveAs.addActionListener(e->saveFileAs());
		btnRun.addActionListener(e->runBuild());
		//add stuff
		topPanel.add(lblFilePath);
		topPanel.add(txtBuildFilePath);
		topPanel.add(btnOpen);
		topPanel.add(btnSave);
		topPanel.add(btnSaveAs);
		topPanel.add(btnRun);
		getContentPane().add(topPanel,BorderLayout.NORTH);
		//center section: main content in tabbed pane
		tabbedPane=new JTabbedPane();
		//add tabs
		tabbedPane.addTab("Paths",this.getPathsPanel());
		tabbedPane.addTab("Assembly parameters",this.getAssemblyParametersPanel());
		tabbedPane.addTab("Package parameters",this.getPackageParametersPanel());
		tabbedPane.addTab("Header",this.getHeaderPanel());
		tabbedPane.addTab("Memory map",this.getMemoryMapPanel());
		tabbedPane.addTab("Constants",this.getConstantsPanel());
		tabbedPane.addTab("Palettes",this.getPalettesPanel());
		tabbedPane.addTab("Tilesets",this.getTilesetsPanel());
		tabbedPane.addTab("Patterns",this.getPatternsPanel());
		tabbedPane.addTab("Sprites",this.getSpritesPanel());
		tabbedPane.addTab("Text",this.getTextPanel());
		tabbedPane.addTab("Movement patterns",this.getMovementPatternsPanel());
		tabbedPane.addTab("Scenes",this.getScenesPanel());
		tabbedPane.addTab("Collision data",this.getCollisionDataPanel());
		tabbedPane.addTab("Action table",this.getActionTablePanel());
		tabbedPane.addTab("Scripted events",this.getScriptedEventsPanel());
		tabbedPane.addTab("XM to ESF",this.getXMtoESFPanel());
		getContentPane().add(tabbedPane,BorderLayout.CENTER);
		//bottom section: log area
		logTextArea=new JTextArea(8,50);
		logTextArea.setEditable(false);
		JScrollPane logScrollPane=new JScrollPane(logTextArea);
		JPanel bottomPanel=new JPanel(new BorderLayout());
		bottomPanel.setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
		bottomPanel.add(logScrollPane,BorderLayout.CENTER);
		setupLogContextMenu();
		getContentPane().add(bottomPanel,BorderLayout.SOUTH);
	}

	//context menu for log area
	private void setupLogContextMenu(){
		JPopupMenu popupMenu=new JPopupMenu();
		//clear text
		JMenuItem menuItemClear=new JMenuItem("Clear");
		menuItemClear.addActionListener(e->logTextArea.setText(""));
		//copy text to clipboard
		JMenuItem menuItemCopy=new JMenuItem("Copy to clipboard");
		menuItemCopy.addActionListener(e->{
			String text=logTextArea.getText();
			if(!text.isEmpty()){
				Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(text),null);
			}
		});
		popupMenu.add(menuItemClear);
		popupMenu.add(menuItemCopy);
		logTextArea.setComponentPopupMenu(popupMenu);
	}

	/*
	 * top section handlers
	 */
	
	private void openFile(){
		JFileChooser chooser=new JFileChooser(currentDir);
		if(chooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
			File selectedFile=chooser.getSelectedFile();
			currentDir=chooser.getCurrentDirectory().getPath();
			txtBuildFilePath.setText(selectedFile.getAbsolutePath());
			try{
				String json=Files.readString(Paths.get(selectedFile.getAbsolutePath()));
				instructions=(new Gson()).fromJson(json,BuildInstructions.class);
				//write values to paths panel
				txtFullPath.setText(selectedFile.getAbsolutePath());//intentionally ignores saved value
				txtBasePath.setText(instructions.basePath);
				txtBackupPath.setText(instructions.backupPath);
				//write values to assembly parameters panel
				this.cmbAssemblyConfig.removeAllItems();
				for(AssemblyParameters p:instructions.assembly){
					this.cmbAssemblyConfig.addItem(p);
				}
				//write values to header panel
				txtHeaderFilePath.setText(instructions.header.filePath);
				txtHeaderCopyright.setText(instructions.header.copyright);
				txtHeaderCartName.setText(instructions.header.cartName);
				txtHeaderRomStart.setText(instructions.header.romStart);
				txtHeaderRomEnd.setText(instructions.header.romEnd);
				txtHeaderRamStartEnd.setText(instructions.header.ramStartEnd);
				txtHeaderSramType.setText(instructions.header.sramType);
				txtHeaderSramStart.setText(instructions.header.sramStart);
				txtHeaderSramEnd.setText(instructions.header.sramEnd);
				txtHeaderComment.setText(instructions.header.comment);
				//TODO - write values to PackageParametersPanel
				//TODO - write values to MemoryMapPanel
				//TODO - write values to ConstantsPanel
				//TODO - write values to PalettesPanel
				//TODO - write values to TilesetsPanel
				//TODO - write values to PatternsPanel
				//TODO - write values to SpritesPanel
				//TODO - write values to TextPanel
				//TODO - write values to MovementPatternsPanel
				//TODO - write values to ScenesPanel
				//TODO - write values to CollisionDataPanel
				//TODO - write values to ActionTablePanel
				//TODO - write values to ScriptedEventsPanel
				//TODO - write values to XMtoESFPanel
				
				
				
				appendLog("Opened build file: "+selectedFile.getAbsolutePath());
			}catch(Exception x){
				showErrorDialog(x);
			}
		}
	}

	private void saveFile(){
		String path=txtBuildFilePath.getText().trim();
		if(path.isEmpty()){
			saveFileAs();
		}else{
			updateInstructions();
			String json=(new GsonBuilder().setPrettyPrinting().create()).toJson(instructions,BuildInstructions.class);
			try{
				FileUtils.writeStringToFile(path,json);
				appendLog("Saved build instructions to: "+path);
			}catch(Exception x){
				showErrorDialog(x);
			}
		}
	}

	private void saveFileAs(){
		JFileChooser chooser=new JFileChooser(currentDir);
		if(chooser.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){
			File selectedFile=chooser.getSelectedFile();
			currentDir=chooser.getCurrentDirectory().getPath();
			txtBuildFilePath.setText(selectedFile.getAbsolutePath());
			txtFullPath.setText(selectedFile.getAbsolutePath());//I know I implemented this badly
			String path=txtBuildFilePath.getText().trim();
			if(!path.isEmpty()){//check to prevent infinite loop calling saveFile()
				saveFile();
			}
		}
	}
	
	/*
	 * update instructions from all the fields
	 */

	private void updateInstructions(){
		//save values from PathsPanel
		instructions.fullPath=txtFullPath.getText();
		instructions.basePath=txtBasePath.getText();
		instructions.backupPath=txtBackupPath.getText();
		//save values from AssemblyParametersPanel
		int count=cmbAssemblyConfig.getItemCount();
		instructions.assembly=new ArrayList<AssemblyParameters>();
		for(int i=0;i<count;i++){
			instructions.assembly.add(cmbAssemblyConfig.getItemAt(i));
		}
		//save values from header panel
		instructions.header.filePath=txtHeaderFilePath.getText();
		instructions.header.copyright=txtHeaderCopyright.getText();
		instructions.header.cartName=txtHeaderCartName.getText();
		instructions.header.romStart=txtHeaderRomStart.getText();
		instructions.header.romEnd=txtHeaderRomEnd.getText();
		instructions.header.ramStartEnd=txtHeaderRamStartEnd.getText();
		instructions.header.sramType=txtHeaderSramType.getText();
		instructions.header.sramStart=txtHeaderSramStart.getText();
		instructions.header.sramEnd=txtHeaderSramEnd.getText();
		instructions.header.comment=txtHeaderComment.getText();

		//TODO - save values from AssemblyParametersPanel
		//TODO - save values from PackageParametersPanel
		//TODO - save values from MemoryMapPanel
		//TODO - save values from ConstantsPanel
		//TODO - save values from PalettesPanel
		//TODO - save values from TilesetsPanel
		//TODO - save values from PatternsPanel
		//TODO - save values from SpritesPanel
		//TODO - save values from TextPanel
		//TODO - save values from MovementPatternsPanel
		//TODO - save values from ScenesPanel
		//TODO - save values from CollisionDataPanel
		//TODO - save values from ActionTablePanel
		//TODO - save values from ScriptedEventsPanel
		//TODO - save values from XMtoESFPanel		
	}
	
	/*
	 * run build as a background thread
	 */
	
	private void runBuild(){
		btnRun.setEnabled(false);
		updateInstructions();
		appendLog("Starting build process...");
		SwingWorker<ArrayList<String>,Void> worker=new SwingWorker<ArrayList<String>,Void>(){
			@Override
			protected ArrayList<String> doInBackground() throws Exception{
				return(MainBuild.build(instructions));
			}
			@Override
			protected void done(){
				btnRun.setEnabled(true);
				try{
					ArrayList<String> results=get();
					if(results!=null){
						for(String line:results){
							appendLog(line);
						}
					}else{
						appendLog("Nothing returned from build() - that's not good");
					}
				}catch(Exception x){
					showErrorDialog(x);
				}
			}
		};
		worker.execute();
	}

	/*
	 * logging and error handling
	 */
	
	public void appendLog(String message){
		SwingUtilities.invokeLater(()->{
			logTextArea.append(message+"\n");
			logTextArea.setCaretPosition(logTextArea.getDocument().getLength());
		});
	}

	private void showErrorDialog(Throwable throwable){
		StringWriter sw=new StringWriter();
		throwable.printStackTrace(new PrintWriter(sw));
		JTextArea textArea=new JTextArea(sw.toString(),12,50);
		textArea.setEditable(false);
		appendLog(sw.toString());
		JScrollPane scrollPane=new JScrollPane(textArea);
		JOptionPane.showMessageDialog(this,scrollPane,"Error: "+throwable.getMessage(),JOptionPane.ERROR_MESSAGE);
	}


	/*
	 * build tabs	
	 */
	
	private JPanel getPathsPanel(){
		JPanel mainPanel=new JPanel(new GridBagLayout());
		mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		GridBagConstraints gbc=new GridBagConstraints();
		gbc.insets=new Insets(4,4,4,4);
		gbc.fill=GridBagConstraints.HORIZONTAL;
		//row 1: full path
		JLabel lblFullPath=new JLabel("Full path:");
		txtFullPath=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=0;
		gbc.weightx=0.0;
		mainPanel.add(lblFullPath,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtFullPath,gbc);
		//row 2: base path
		JLabel lblBasePath=new JLabel("Base path:");
		txtBasePath=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=1;
		gbc.weightx=0.0;
		mainPanel.add(lblBasePath,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtBasePath,gbc);
		//row 3: backup path
		JLabel lblBackupPath=new JLabel("Backup path:");
		txtBackupPath=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=2;
		gbc.weightx=0.0;
		mainPanel.add(lblBackupPath,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtBackupPath,gbc);
		//wrap in container panel to pin controls to top
		JPanel containerPanel=new JPanel(new BorderLayout());
		containerPanel.add(mainPanel,BorderLayout.NORTH);
		return(containerPanel);	
	}
	
	/*
	 * Assembly parameters tab
	 */

	private JPanel getAssemblyParametersPanel(){
		JPanel mainPanel=new JPanel(new GridBagLayout());
		mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		GridBagConstraints gbc=new GridBagConstraints();
		gbc.insets=new Insets(4,4,4,4);
		gbc.fill=GridBagConstraints.HORIZONTAL;
		//row 1: configuration dropdown
		JLabel lblConfig=new JLabel("Assembly configuration:");
		cmbAssemblyConfig=new JComboBox<>();
		cmbAssemblyConfig.addActionListener(e->onAssemblyConfigSelected());
		gbc.gridx=0;
		gbc.gridy=0;
		gbc.weightx=0.0;
		mainPanel.add(lblConfig,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(cmbAssemblyConfig,gbc);
		//row 2: name
		JLabel lblName=new JLabel("Name:");
		txtAssemblyName=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=1;
		gbc.weightx=0.0;
		mainPanel.add(lblName,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblyName,gbc);
		//row 3: source directory
		JLabel lblSourceDir=new JLabel("Source directory:");
		txtAssemblySourceDir=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=2;
		gbc.weightx=0.0;
		mainPanel.add(lblSourceDir,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblySourceDir,gbc);
		//row 4: source file
		JLabel lblSourceFile=new JLabel("Source file:");
		txtAssemblySourceFile=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=3;
		gbc.weightx=0.0;
		mainPanel.add(lblSourceFile,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblySourceFile,gbc);
		//row 5: output path
		JLabel lblOutputPath=new JLabel("Output path:");
		txtAssemblyOutputPath=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=4;
		gbc.weightx=0.0;
		mainPanel.add(lblOutputPath,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblyOutputPath,gbc);
		//row 6: assembler exe
		JLabel lblExe=new JLabel("Assembler exe:");
		txtAssemblyExe=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=5;
		gbc.weightx=0.0;
		mainPanel.add(lblExe,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblyExe,gbc);
		//row 7: assembler options
		JLabel lblOptions=new JLabel("Assembler options:");
		txtAssemblyOptions=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=6;
		gbc.weightx=0.0;
		mainPanel.add(lblOptions,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblyOptions,gbc);
		//row 8: module options
		JLabel lblModuleOptions=new JLabel("Module options:");
		txtAssemblyModuleOptions=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=7;
		gbc.weightx=0.0;
		mainPanel.add(lblModuleOptions,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtAssemblyModuleOptions,gbc);
		//row 9: save and delete buttons
		JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.LEFT,6,0));
		btnAssemblySave=new JButton("Save");
		btnAssemblyDelete=new JButton("Delete");
		btnAssemblySave.addActionListener(e->saveAssemblyParameter());
		btnAssemblyDelete.addActionListener(e->deleteAssemblyParameter());
		btnPanel.add(btnAssemblySave);
		btnPanel.add(btnAssemblyDelete);
		gbc.gridx=0;
		gbc.gridy=8;
		gbc.gridwidth=2;
		gbc.weightx=1.0;
		gbc.fill=GridBagConstraints.NONE;
		gbc.anchor=GridBagConstraints.WEST;
		mainPanel.add(btnPanel,gbc);
		//wrap in container panel to pin controls to the top
		JPanel containerPanel=new JPanel(new BorderLayout());
		containerPanel.add(mainPanel,BorderLayout.NORTH);
		return(containerPanel);
	}

	private void onAssemblyConfigSelected(){
		AssemblyParameters selected=(AssemblyParameters)cmbAssemblyConfig.getSelectedItem();
		if(selected!=null){
			txtAssemblyName.setText(selected.name!=null?selected.name:"");
			txtAssemblySourceDir.setText(selected.sourceDir!=null?selected.sourceDir:"");
			txtAssemblySourceFile.setText(selected.sourceFilePath!=null?selected.sourceFilePath:"");
			txtAssemblyOutputPath.setText(selected.outputFilePath!=null?selected.outputFilePath:"");
			txtAssemblyExe.setText(selected.assemblerExe!=null?selected.assemblerExe:"");
			txtAssemblyOptions.setText(selected.assemblerOptions!=null?String.join(" ",selected.assemblerOptions):"");
			txtAssemblyModuleOptions.setText(selected.moduleOptions!=null?String.join(" ",selected.moduleOptions):"");
		}
	}

	private void saveAssemblyParameter(){
		AssemblyParameters ap=new AssemblyParameters();
		ap.name=txtAssemblyName.getText();
		ap.sourceDir=txtAssemblySourceDir.getText();
		ap.sourceFilePath=txtAssemblySourceFile.getText();
		ap.outputFilePath=txtAssemblyOutputPath.getText();
		ap.assemblerExe=txtAssemblyExe.getText();
		ap.assemblerOptions.clear();
		Collections.addAll(ap.assemblerOptions,txtAssemblyOptions.getText().split(" "));
		ap.moduleOptions.clear();
		Collections.addAll(ap.moduleOptions,txtAssemblyModuleOptions.getText().split(" "));
		int indexOf=-1;
		int currentItem=0;
		while((indexOf<0)&&(currentItem<cmbAssemblyConfig.getItemCount())){
			if(cmbAssemblyConfig.getItemAt(currentItem).equals(ap)){
				indexOf=currentItem;
			}
			currentItem++;
		}
		//check for duplicate item
		if(indexOf>-1){
			cmbAssemblyConfig.removeItemAt(indexOf);
		}
		cmbAssemblyConfig.addItem(ap);
	}

	private void deleteAssemblyParameter(){
		AssemblyParameters selected=(AssemblyParameters)cmbAssemblyConfig.getSelectedItem();
		if(selected!=null){
			cmbAssemblyConfig.removeItem(selected);
		}
		clearAssemblyFields();
	}

	private void clearAssemblyFields(){
		txtAssemblyName.setText("");
		txtAssemblySourceDir.setText("");
		txtAssemblySourceFile.setText("");
		txtAssemblyOutputPath.setText("");
		txtAssemblyExe.setText("");
		txtAssemblyOptions.setText("");
		txtAssemblyModuleOptions.setText("");
	}
	
	private JPanel getPackageParametersPanel(){
		return(new JPanel());//TODO
	}		

	private JPanel getMemoryMapPanel(){
		return(new JPanel());//TODO
	}

	private JPanel getConstantsPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getCollisionDataPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getPalettesPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getTilesetsPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getPatternsPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getSpritesPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getScenesPanel(){
		return(new JPanel());//TODO
	}
	
	private JPanel getTextPanel(){
		return(new JPanel());//TODO
	}	
	
	private JPanel getScriptedEventsPanel(){
		return(new JPanel());//TODO
	}	
	
	private JPanel getMovementPatternsPanel(){
		return(new JPanel());//TODO
	}	
	
	private JPanel getActionTablePanel(){
		return(new JPanel());//TODO
	}	
	
	private JPanel getXMtoESFPanel(){
		return(new JPanel());//TODO
	}	

	/*
	 * Header tab
	 */

	private JPanel getHeaderPanel(){
		JPanel mainPanel=new JPanel(new GridBagLayout());
		mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		GridBagConstraints gbc=new GridBagConstraints();
		gbc.insets=new Insets(4,4,4,4);
		gbc.fill=GridBagConstraints.HORIZONTAL;
		//row 1: file path
		JLabel lblFilePath=new JLabel("File path:");
		txtHeaderFilePath=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=0;
		gbc.weightx=0.0;
		mainPanel.add(lblFilePath,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderFilePath,gbc);
		//row 2: copyright (max 16 + 2 for quotes)
		JLabel lblCopyright=new JLabel("Copyright:");
		txtHeaderCopyright=new JTextField(18);
		SwingUtil.setMaxLengthFilter(txtHeaderCopyright,18);
		gbc.gridx=0;
		gbc.gridy=1;
		gbc.weightx=0.0;
		mainPanel.add(lblCopyright,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderCopyright,gbc);
		//row 3: cart name (max 48 + 2 for quotes)
		JLabel lblCartName=new JLabel("Cart name:");
		txtHeaderCartName=new JTextField(50);
		SwingUtil.setMaxLengthFilter(txtHeaderCartName,50);
		gbc.gridx=0;
		gbc.gridy=2;
		gbc.weightx=0.0;
		mainPanel.add(lblCartName,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderCartName,gbc);
		//row 4: ROM start
		JLabel lblRomStart=new JLabel("ROM start:");
		txtHeaderRomStart=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=3;
		gbc.weightx=0.0;
		mainPanel.add(lblRomStart,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderRomStart,gbc);
		//row 5: ROM end
		JLabel lblRomEnd=new JLabel("ROM End:");
		txtHeaderRomEnd=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=4;
		gbc.weightx=0.0;
		mainPanel.add(lblRomEnd,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderRomEnd,gbc);
		//row 6: RAM start/end
		JLabel lblRamStartEnd=new JLabel("RAM start/end:");
		txtHeaderRamStartEnd=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=5;
		gbc.weightx=0.0;
		mainPanel.add(lblRamStartEnd,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderRamStartEnd,gbc);
		//row 7: SRAM type
		JLabel lblSramType=new JLabel("SRAM type:");
		txtHeaderSramType=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=6;
		gbc.weightx=0.0;
		mainPanel.add(lblSramType,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderSramType,gbc);
		//row 8: SRAM start
		JLabel lblSramStart=new JLabel("SRAM start:");
		txtHeaderSramStart=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=7;
		gbc.weightx=0.0;
		mainPanel.add(lblSramStart,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderSramStart,gbc);
		//row 9: SRAM end
		JLabel lblSramEnd=new JLabel("SRAM end:");
		txtHeaderSramEnd=new JTextField(255);
		gbc.gridx=0;
		gbc.gridy=8;
		gbc.weightx=0.0;
		mainPanel.add(lblSramEnd,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderSramEnd,gbc);
		//row 10: comment (max 40 + 2 for quotes)
		JLabel lblComment=new JLabel("Comment:");
		txtHeaderComment=new JTextField(42);
		SwingUtil.setMaxLengthFilter(txtHeaderComment,42);
		gbc.gridx=0;
		gbc.gridy=9;
		gbc.weightx=0.0;
		mainPanel.add(lblComment,gbc);
		gbc.gridx=1;
		gbc.weightx=1.0;
		mainPanel.add(txtHeaderComment,gbc);
		//wrap in container panel to pin controls to top
		JPanel containerPanel=new JPanel(new BorderLayout());
		containerPanel.add(mainPanel,BorderLayout.NORTH);
		return(containerPanel);
	}

	/*
	 * finally, main
	 */
	
	public static void main(String[] args){
		SwingUtilities.invokeLater(()->{
			try{
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			}catch(Exception ignored){ }
			new RetailClerkBuildUI().setVisible(true);
		});
	}
}