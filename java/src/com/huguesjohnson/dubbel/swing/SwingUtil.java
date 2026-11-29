/* https://github.com/huguesjohnson/DubbelLib/blob/main/LICENSE */

package com.huguesjohnson.dubbel.swing;

import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

//general Swing utilities
public abstract class SwingUtil{
	
	public static void setMaxLengthFilter(JTextField textField,int maxLength){
		((AbstractDocument)textField.getDocument()).setDocumentFilter(new DocumentFilter(){
			@Override
			public void insertString(FilterBypass fb,int offset,String string,AttributeSet attr) throws BadLocationException{
				if(string==null){return;}
				if((fb.getDocument().getLength()+string.length())<=maxLength){
					super.insertString(fb,offset,string,attr);
				}
			}
			@Override
			public void replace(FilterBypass fb,int offset,int length,String text,AttributeSet attrs) throws BadLocationException{
				if(text==null){
					super.replace(fb,offset,length,text,attrs);
					return;
				}
				int currentLength=fb.getDocument().getLength();
				int overLimit=(currentLength-length+text.length())-maxLength;
				if(overLimit<=0){
					super.replace(fb,offset,length,text,attrs);
				}else if((text.length()-overLimit)>0){
					super.replace(fb,offset,length,text.substring(0,text.length()-overLimit),attrs);
				}
			}
		});
	}	

}