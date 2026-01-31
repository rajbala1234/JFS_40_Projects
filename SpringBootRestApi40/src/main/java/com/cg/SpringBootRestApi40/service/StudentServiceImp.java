package com.cg.SpringBootRestApi40.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.SpringBootRestApi40.entity.Student;
import com.cg.SpringBootRestApi40.repository.StudentRepository;

@Service
public class StudentServiceImp implements StudentService{
	@Autowired
    StudentRepository repo;
	
	@Override
	public List<Student> getAllStudent() {
		List<Student>list=repo.findAll();
		return list;
	}

	@Override
	public Student getStudent(int id) {
		// TODO Auto-generated method stub
		Student s=repo.findById(id).get();
		return s;
	}

	@Override
	public void saveStudent(Student s) {
		// TODO Auto-generated method stub
		repo.save(s);
	}

	@Override
	public Student updateStudent(int id, Student s) {
		// TODO Auto-generated method stub
		Student s1=repo.findById(id).get();
		s1.setName(s.getName());
		s1.setBranch(s.getBranch());
		s1.setMob_num(s.getMob_num());
		return repo.save(s1);
	}

	@Override
	public void deleteStudent(int id) {
		// TODO Auto-generated method stub
		Student s=repo.findById(id).get();
		repo.delete(s);
		
	}

}
