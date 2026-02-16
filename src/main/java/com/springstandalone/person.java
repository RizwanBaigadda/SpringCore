package com.springstandalone;

import java.util.List;

public class person {
	
    private List<String> friends;
    
    private List<Integer> idnumbers;
    
    
    public List<Integer> getIdnumbers(){
    	
    	return idnumbers;
    }
    
    public void setidnumbers(List<Integer> idnumbers) {
    	this.idnumbers =idnumbers;
    }
    
	public List<String> getFriends() {
		return friends;
	}

	public void setFriends(List<String> friends) {
		this.friends = friends;
	}

	
	@Override
	public String toString() {
		return "person [friends=" + friends + ",  idNumbers=" + idnumbers + "]";
	}
    
    
}

