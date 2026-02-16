package com.collectionspring;

import java.util.*;

public class Employee {
	private int id;
	private String name;
	private List<String> project;
	private Set<String> phone;
	private Map<String, String> languages;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getProject() {
		return project;
	}

	public void setProject(List<String> project) {
		this.project = project;
	}

	public Set<String> getPhone() {
		return phone;
	}

	public void setPhone(Set<String> phone) {
		this.phone = phone;
	}

	public Map<String, String> getLanguages() {
		return languages;
	}

	public void setLanguages(Map<String, String> languages) {
		this.languages = languages;
	}

	public Employee(int id, String name, List<String> project, Set<String> phone, Map<String, String> languages) {
		super();
		this.id = id;
		this.name = name;
		this.project = project;
		this.phone = phone;
		this.languages = languages;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", project=" + project + ", phone=" + phone + ", languages="
				+ languages + "]";
	}

}
