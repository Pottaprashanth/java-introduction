package com.casestudy;

public class Bug {
 int bugId;
 String bugName;
 String priority;
public Bug(int bugId, String bugName, String priority) {
	
	this.bugId = bugId;
	this.bugName = bugName;
	this.priority = priority;
}
public int getBugId() {
	return bugId;
}
public void setBugId(int bugId) {
	this.bugId = bugId;
}
public String getBugName() {
	return bugName;
}
public void setBugName(String bugName) {
	this.bugName = bugName;
}
public String getPriority() {
	return priority;
}
public void setPriority(String priority) {
	this.priority = priority;
}
@Override
public String toString() {
	return "Bug [bugId=" + bugId + ", bugName=" + bugName + ", priority=" + priority + "]";
}


}
